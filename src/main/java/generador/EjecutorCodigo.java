package generador;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.prefs.Preferences;

public class EjecutorCodigo {

    private static final String PREF_GCC_PATH = "codex_gcc_path";
    private static final String PREF_RARS_PATH = "codex_rars_path";
    private static final int TIMEOUT_COMPILACION_SEG = 20;

    private final Preferences prefs = Preferences.userNodeForPackage(EjecutorCodigo.class);
    private final AtomicReference<Process> procesoActivo = new AtomicReference<>(null);
    private final AtomicReference<BufferedWriter> stdinActivo = new AtomicReference<>(null);

    public String getRutaCompiladorC() {
        return prefs.get(PREF_GCC_PATH, "");
    }

    public void setRutaCompiladorC(String ruta) {
        if (ruta == null || ruta.trim().isEmpty()) {
            prefs.remove(PREF_GCC_PATH);
        } else {
            prefs.put(PREF_GCC_PATH, ruta.trim());
        }
    }

    public String getRutaRarsJar() {
        return prefs.get(PREF_RARS_PATH, "");
    }

    public void setRutaRarsJar(String ruta) {
        if (ruta == null || ruta.trim().isEmpty()) {
            prefs.remove(PREF_RARS_PATH);
        } else {
            prefs.put(PREF_RARS_PATH, ruta.trim());
        }
    }

    public boolean estaEjecutando() {
        Process p = procesoActivo.get();
        return p != null && p.isAlive();
    }

    /**
     * Envía una línea de entrada estándar en tiempo real al proceso vivo (C o RARS).
     */
    public boolean enviarEntrada(String linea) {
        BufferedWriter writer = stdinActivo.get();
        Process p = procesoActivo.get();
        if (writer == null || p == null || !p.isAlive()) {
            return false;
        }
        try {
            synchronized (writer) {
                writer.write(linea != null ? linea : "");
                writer.write("\n");
                writer.flush();
            }
            return true;
        } catch (IOException ex) {
            return false;
        }
    }

    public void detenerProcesoActual() {
        BufferedWriter writer = stdinActivo.getAndSet(null);
        if (writer != null) {
            try { writer.close(); } catch (IOException ignored) {}
        }
        Process p = procesoActivo.getAndSet(null);
        if (p != null && p.isAlive()) {
            p.destroyForcibly();
        }
    }

    /**
     * Busca un compilador C disponible (ruta configurada, PATH o rutas comunes en Windows).
     */
    public String detectarCompiladorC() {
        String configurado = getRutaCompiladorC();
        if (!configurado.isEmpty() && new File(configurado).isFile()) {
            return configurado;
        }

        for (String cmd : new String[]{"gcc", "clang"}) {
            if (comandoDisponible(cmd, "--version")) {
                return cmd;
            }
        }

        String[] rutasComunes = {
                "C:\\msys64\\ucrt64\\bin\\gcc.exe",
                "C:\\msys64\\mingw64\\bin\\gcc.exe",
                "C:\\msys64\\mingw32\\bin\\gcc.exe",
                "C:\\MinGW\\bin\\gcc.exe",
                "C:\\TDM-GCC-64\\bin\\gcc.exe",
                "C:\\Program Files\\LLVM\\bin\\clang.exe",
                "C:\\Program Files (x86)\\Dev-Cpp\\MinGW64\\bin\\gcc.exe"
        };
        for (String ruta : rutasComunes) {
            if (new File(ruta).isFile()) {
                return ruta;
            }
        }

        // Detectar MinGW incluido con CLion (C:\Program Files\JetBrains\CLion*\bin\mingw\bin\gcc.exe)
        File jetbrainsDir = new File("C:\\Program Files\\JetBrains");
        if (jetbrainsDir.isDirectory()) {
            File[] carpetas = jetbrainsDir.listFiles((d, name) -> name.toLowerCase().startsWith("clion"));
            if (carpetas != null) {
                for (File clion : carpetas) {
                    File gccClion = new File(clion, "bin\\mingw\\bin\\gcc.exe");
                    if (gccClion.isFile()) {
                        return gccClion.getAbsolutePath();
                    }
                }
            }
        }
        return null;
    }

    /**
     * Busca rars*.jar en la ruta configurada, el directorio del proyecto, lib/ o carpetas del usuario.
     */
    public File detectarRarsJar(File directorioProyecto) {
        String configurado = getRutaRarsJar();
        if (!configurado.isEmpty()) {
            File f = new File(configurado);
            if (f.isFile()) return f;
        }

        List<File> directoriosBusqueda = new ArrayList<>();
        if (directorioProyecto != null) {
            directoriosBusqueda.add(directorioProyecto);
            directoriosBusqueda.add(new File(directorioProyecto, "lib"));
        }
        File cwd = new File(System.getProperty("user.dir"));
        directoriosBusqueda.add(cwd);
        directoriosBusqueda.add(new File(cwd, "lib"));
        directoriosBusqueda.add(new File(cwd, "tools"));

        String home = System.getProperty("user.home");
        if (home != null) {
            directoriosBusqueda.add(new File(home, "Downloads"));
            directoriosBusqueda.add(new File(home, "Descargas"));
            directoriosBusqueda.add(new File(home, "Desktop"));
            directoriosBusqueda.add(new File(home, "Escritorio"));
            directoriosBusqueda.add(new File(home, "Documents"));
        }

        for (File dir : directoriosBusqueda) {
            if (dir != null && dir.isDirectory()) {
                File[] encontrados = dir.listFiles((d, name) -> {
                    String lower = name.toLowerCase();
                    return lower.contains("rars") && lower.endsWith(".jar");
                });
                if (encontrados != null && encontrados.length > 0) {
                    return encontrados[0];
                }
            }
        }
        return null;
    }

    /**
     * Compila un archivo .c a ejecutable y lo corre de forma interactiva en vivo.
     * onOutput recibe fragmentos de texto tal como llegan (incluyendo prompts sin salto de línea).
     */
    public void compilarYEjecutarCInteractivo(File archivoC, Consumer<String> onOutput, Runnable onFinish) {
        detenerProcesoActual();
        Thread hilo = new Thread(() -> {
            try {
                if (archivoC == null || !archivoC.isFile()) {
                    onOutput.accept("✖ No existe el archivo C para compilar. Compila primero tu archivo .pig.\n");
                    return;
                }

                String compilador = detectarCompiladorC();
                if (compilador == null) {
                    onOutput.accept("✖ No se encontró ningún compilador C (gcc / clang) en el sistema.\n");
                    onOutput.accept("  Instala MinGW/MSYS2 (gcc) o selecciona la ruta en: Configuración -> Configurar ruta de gcc/clang...\n");
                    return;
                }

                boolean esWindows = System.getProperty("os.name").toLowerCase().contains("win");
                String nombreBase = archivoC.getName().replaceAll("\\.c$", "");
                File ejecutable = new File(archivoC.getParentFile(), nombreBase + (esWindows ? ".exe" : ".out"));

                File dirBinCompilador = resolverDirBinCompilador(compilador);
                onOutput.accept("=== COMPILANDO CÓDIGO C (" + compilador + ") ===\n");
                int codigoCompilacion = ejecutarNoInteractivo(
                        List.of(compilador, archivoC.getAbsolutePath(), "-o", ejecutable.getAbsolutePath()),
                        archivoC.getParentFile(),
                        dirBinCompilador,
                        onOutput
                );

                if (codigoCompilacion != 0) {
                    onOutput.accept("✖ La compilación de C falló (código de salida: " + codigoCompilacion + ").\n");
                    return;
                }

                onOutput.accept("✔ Compilación C exitosa: " + ejecutable.getName() + "\n");
                onOutput.accept("=== EJECUTANDO BINARIO C (Consola interactiva) ===\n");

                int codigoEjecucion = ejecutarInteractivo(
                        List.of(ejecutable.getAbsolutePath()),
                        archivoC.getParentFile(),
                        dirBinCompilador,
                        onOutput
                );
                onOutput.accept("\n--- Ejecución C finalizada (código: " + codigoEjecucion + ") ---\n");
            } catch (Exception ex) {
                onOutput.accept("\n✖ Error al ejecutar código C: " + ex.getMessage() + "\n");
            } finally {
                limpiarReferenciasProceso();
                if (onFinish != null) onFinish.run();
            }
        }, "Codex-Exec-C");
        hilo.setDaemon(true);
        hilo.start();
    }

    /**
     * Ejecuta un archivo .s (RISC-V) de forma interactiva en vivo usando RARS (java -jar rars.jar nc sm).
     */
    public void ejecutarRiscVInteractivo(File archivoS, File directorioProyecto, Consumer<String> onOutput, Runnable onFinish) {
        detenerProcesoActual();
        Thread hilo = new Thread(() -> {
            try {
                if (archivoS == null || !archivoS.isFile()) {
                    onOutput.accept("✖ No existe el archivo RISC-V (.s) para ejecutar. Compila primero tu archivo .pig.\n");
                    return;
                }

                File rarsJar = detectarRarsJar(directorioProyecto);
                if (rarsJar == null) {
                    onOutput.accept("✖ No se encontró RARS (rars*.jar).\n");
                    onOutput.accept("  Descarga rars.jar (TheThirdOne/rars) o configúralo en: Configuración -> Configurar ruta de RARS (.jar)...\n");
                    return;
                }

                String javaBin = obtenerBinarioJava();
                onOutput.accept("=== EJECUTANDO RISC-V EN VIVO (RARS: " + rarsJar.getName() + ") ===\n");

                int codigo = ejecutarInteractivo(
                        List.of(javaBin, "-jar", rarsJar.getAbsolutePath(), "nc", "sm", archivoS.getAbsolutePath()),
                        archivoS.getParentFile(),
                        null,
                        onOutput
                );
                onOutput.accept("\n--- Ejecución RISC-V finalizada (código: " + codigo + ") ---\n");
            } catch (Exception ex) {
                onOutput.accept("\n✖ Error al ejecutar RISC-V en RARS: " + ex.getMessage() + "\n");
            } finally {
                limpiarReferenciasProceso();
                if (onFinish != null) onFinish.run();
            }
        }, "Codex-Exec-RISCV");
        hilo.setDaemon(true);
        hilo.start();
    }

    /**
     * Abre el archivo .s directamente en la interfaz gráfica de RARS para depuración paso a paso.
     */
    public void abrirEnRarsGui(File archivoS, File directorioProyecto, Consumer<String> onOutput) {
        if (archivoS == null || !archivoS.isFile()) {
            onOutput.accept("✖ No existe el archivo RISC-V (.s). Compila primero tu archivo .pig.\n");
            return;
        }
        File rarsJar = detectarRarsJar(directorioProyecto);
        if (rarsJar == null) {
            onOutput.accept("✖ No se encontró RARS (rars*.jar). Configúralo en: Configuración -> Configurar ruta de RARS (.jar)...\n");
            return;
        }
        try {
            String javaBin = obtenerBinarioJava();
            new ProcessBuilder(javaBin, "-jar", rarsJar.getAbsolutePath(), archivoS.getAbsolutePath())
                    .directory(archivoS.getParentFile())
                    .start();
            onOutput.accept("✔ Abriendo " + archivoS.getName() + " en RARS GUI...\n");
        } catch (IOException ex) {
            onOutput.accept("✖ No se pudo abrir RARS GUI: " + ex.getMessage() + "\n");
        }
    }

    private File resolverDirBinCompilador(String compilador) {
        if (compilador == null || compilador.isEmpty()) return null;
        File f = new File(compilador);
        File padre = f.getParentFile();
        return (padre != null && padre.isDirectory()) ? padre : null;
    }

    /**
     * Antepone la carpeta bin del compilador (ej. ...\mingw\bin) al PATH del proceso hijo.
     * En Windows esto es indispensable para que cc1.exe / ld.exe y el .exe compilado encuentren
     * las DLLs de MinGW (libwinpthread-1.dll, libgmp, etc.) cuando MinGW no está en el PATH global.
     */
    private void agregarAlPath(ProcessBuilder pb, File dirExtra) {
        if (dirExtra == null || !dirExtra.isDirectory()) return;
        java.util.Map<String, String> env = pb.environment();
        String clavePath = "PATH";
        for (String k : env.keySet()) {
            if ("PATH".equalsIgnoreCase(k)) {
                clavePath = k;
                break;
            }
        }
        String actual = env.getOrDefault(clavePath, "");
        String rutaExtra = dirExtra.getAbsolutePath();
        if (!actual.toLowerCase().contains(rutaExtra.toLowerCase())) {
            env.put(clavePath, actual.isEmpty() ? rutaExtra : (rutaExtra + File.pathSeparator + actual));
        }
    }

    private int ejecutarNoInteractivo(List<String> comando, File directorio, File dirExtraPath, Consumer<String> onOutput) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(comando);
        if (directorio != null && directorio.isDirectory()) {
            pb.directory(directorio);
        }
        agregarAlPath(pb, dirExtraPath);
        pb.redirectErrorStream(true);

        Process proceso = pb.start();
        procesoActivo.set(proceso);
        try { proceso.getOutputStream().close(); } catch (IOException ignored) {}

        Thread lector = iniciarLectorStream(proceso.getInputStream(), onOutput);

        boolean termino = proceso.waitFor(TIMEOUT_COMPILACION_SEG, TimeUnit.SECONDS);
        if (!termino) {
            proceso.destroyForcibly();
            onOutput.accept("\n⚠ Compilación cancelada por superar " + TIMEOUT_COMPILACION_SEG + "s.\n");
            lector.join(500);
            return -1;
        }
        lector.join(2000);
        return proceso.exitValue();
    }

    private int ejecutarInteractivo(List<String> comando, File directorio, File dirExtraPath, Consumer<String> onOutput) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(comando);
        if (directorio != null && directorio.isDirectory()) {
            pb.directory(directorio);
        }
        agregarAlPath(pb, dirExtraPath);
        pb.redirectErrorStream(true);

        Process proceso = pb.start();
        procesoActivo.set(proceso);
        stdinActivo.set(new BufferedWriter(new OutputStreamWriter(proceso.getOutputStream(), StandardCharsets.UTF_8)));

        Thread lector = iniciarLectorStream(proceso.getInputStream(), onOutput);

        int exitCode = proceso.waitFor();
        lector.join(2000);
        return exitCode;
    }

    private Thread iniciarLectorStream(InputStream is, Consumer<String> onOutput) {
        Thread lector = new Thread(() -> {
            try (InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
                char[] buffer = new char[256];
                int leidos;
                while ((leidos = reader.read(buffer)) != -1) {
                    if (leidos > 0) {
                        onOutput.accept(new String(buffer, 0, leidos).replace("\r\n", "\n"));
                    }
                }
            } catch (IOException ignored) {}
        }, "Codex-Stream-Reader");
        lector.setDaemon(true);
        lector.start();
        return lector;
    }

    private void limpiarReferenciasProceso() {
        BufferedWriter w = stdinActivo.getAndSet(null);
        if (w != null) {
            try { w.close(); } catch (IOException ignored) {}
        }
        procesoActivo.set(null);
    }

    private boolean comandoDisponible(String cmd, String arg) {
        try {
            Process p = new ProcessBuilder(cmd, arg).redirectErrorStream(true).start();
            boolean ok = p.waitFor(3, TimeUnit.SECONDS);
            if (!ok) {
                p.destroyForcibly();
                return false;
            }
            return p.exitValue() == 0;
        } catch (Exception e) {
            return false;
        }
    }

    private String obtenerBinarioJava() {
        String javaHome = System.getProperty("java.home");
        if (javaHome != null) {
            boolean esWin = System.getProperty("os.name").toLowerCase().contains("win");
            File bin = new File(javaHome, "bin" + File.separator + (esWin ? "java.exe" : "java"));
            if (bin.isFile()) return bin.getAbsolutePath();
        }
        return "java";
    }
}
