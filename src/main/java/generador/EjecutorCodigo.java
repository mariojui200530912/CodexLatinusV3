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
    private static final int TIMEOUT_SEGUNDOS = 15;

    private final Preferences prefs = Preferences.userNodeForPackage(EjecutorCodigo.class);
    private final AtomicReference<Process> procesoActivo = new AtomicReference<>(null);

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

    public void detenerProcesoActual() {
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

        // Probar comandos directos en PATH
        for (String cmd : new String[]{"gcc", "clang"}) {
            if (comandoDisponible(cmd, "--version")) {
                return cmd;
            }
        }

        // Rutas comunes en Windows (MSYS2 / MinGW / TDM-GCC / LLVM)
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
     * Compila un archivo .c a ejecutable y lo ejecuta en segundo plano.
     */
    public void compilarYEjecutarC(File archivoC, String stdinTexto, Consumer<String> onLog, Runnable onFinish) {
        Thread hilo = new Thread(() -> {
            try {
                if (archivoC == null || !archivoC.isFile()) {
                    onLog.accept("✖ No existe el archivo C para compilar. Compila primero tu archivo .pig.");
                    return;
                }

                String compilador = detectarCompiladorC();
                if (compilador == null) {
                    onLog.accept("✖ No se encontró ningún compilador C (gcc / clang) en el sistema.");
                    onLog.accept("  Instala MinGW/MSYS2 (gcc) o selecciona la ruta en: Configuración -> Configurar ruta de gcc/clang...");
                    return;
                }

                boolean esWindows = System.getProperty("os.name").toLowerCase().contains("win");
                String nombreBase = archivoC.getName().replaceAll("\\.c$", "");
                File ejecutable = new File(archivoC.getParentFile(), nombreBase + (esWindows ? ".exe" : ".out"));

                onLog.accept("=== COMPILANDO CÓDIGO C (" + compilador + ") ===");
                int codigoCompilacion = ejecutarComando(
                        List.of(compilador, archivoC.getAbsolutePath(), "-o", ejecutable.getAbsolutePath()),
                        archivoC.getParentFile(),
                        null,
                        onLog
                );

                if (codigoCompilacion != 0) {
                    onLog.accept("✖ La compilación de C falló (código de salida: " + codigoCompilacion + ").");
                    return;
                }

                onLog.accept("✔ Compilación C exitosa: " + ejecutable.getName());
                onLog.accept("=== EJECUTANDO BINARIO C ===");

                int codigoEjecucion = ejecutarComando(
                        List.of(ejecutable.getAbsolutePath()),
                        archivoC.getParentFile(),
                        stdinTexto,
                        onLog
                );
                onLog.accept("\n--- Ejecución C finalizada (código: " + codigoEjecucion + ") ---");
            } catch (Exception ex) {
                onLog.accept("✖ Error al ejecutar código C: " + ex.getMessage());
            } finally {
                procesoActivo.set(null);
                if (onFinish != null) onFinish.run();
            }
        }, "Codex-Exec-C");
        hilo.setDaemon(true);
        hilo.start();
    }

    /**
     * Ejecuta un archivo .s (RISC-V) en modo consola usando RARS (java -jar rars.jar nc sm archivo.s).
     */
    public void ejecutarRiscV(File archivoS, File directorioProyecto, String stdinTexto, Consumer<String> onLog, Runnable onFinish) {
        Thread hilo = new Thread(() -> {
            try {
                if (archivoS == null || !archivoS.isFile()) {
                    onLog.accept("✖ No existe el archivo RISC-V (.s) para ejecutar. Compila primero tu archivo .pig.");
                    return;
                }

                File rarsJar = detectarRarsJar(directorioProyecto);
                if (rarsJar == null) {
                    onLog.accept("✖ No se encontró RARS (rars*.jar).");
                    onLog.accept("  Descarga rars.jar desde GitHub (TheThirdOne/rars) y configúralo en:");
                    onLog.accept("  Configuración -> Configurar ruta de RARS (.jar)...");
                    return;
                }

                String javaBin = obtenerBinarioJava();
                onLog.accept("=== EJECUTANDO ENSAMBLADOR RISC-V (RARS: " + rarsJar.getName() + ") ===");

                // nc = no copyright notice, sm = start execution at global main
                int codigo = ejecutarComando(
                        List.of(javaBin, "-jar", rarsJar.getAbsolutePath(), "nc", "sm", archivoS.getAbsolutePath()),
                        archivoS.getParentFile(),
                        stdinTexto,
                        onLog
                );
                onLog.accept("\n--- Ejecución RISC-V finalizada (código: " + codigo + ") ---");
            } catch (Exception ex) {
                onLog.accept("✖ Error al ejecutar RISC-V en RARS: " + ex.getMessage());
            } finally {
                procesoActivo.set(null);
                if (onFinish != null) onFinish.run();
            }
        }, "Codex-Exec-RISCV");
        hilo.setDaemon(true);
        hilo.start();
    }

    /**
     * Abre el archivo .s directamente en la interfaz gráfica de RARS para depuración paso a paso.
     */
    public void abrirEnRarsGui(File archivoS, File directorioProyecto, Consumer<String> onLog) {
        if (archivoS == null || !archivoS.isFile()) {
            onLog.accept("✖ No existe el archivo RISC-V (.s). Compila primero tu archivo .pig.");
            return;
        }
        File rarsJar = detectarRarsJar(directorioProyecto);
        if (rarsJar == null) {
            onLog.accept("✖ No se encontró RARS (rars*.jar). Configúralo en: Configuración -> Configurar ruta de RARS (.jar)...");
            return;
        }
        try {
            String javaBin = obtenerBinarioJava();
            new ProcessBuilder(javaBin, "-jar", rarsJar.getAbsolutePath(), archivoS.getAbsolutePath())
                    .directory(archivoS.getParentFile())
                    .start();
            onLog.accept("✔ Abriendo " + archivoS.getName() + " en RARS GUI...");
        } catch (IOException ex) {
            onLog.accept("✖ No se pudo abrir RARS GUI: " + ex.getMessage());
        }
    }

    private int ejecutarComando(List<String> comando, File directorio, String stdinTexto, Consumer<String> onLog) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(comando);
        if (directorio != null && directorio.isDirectory()) {
            pb.directory(directorio);
        }
        pb.redirectErrorStream(true);

        Process proceso = pb.start();
        procesoActivo.set(proceso);

        // Enviar stdin si el usuario escribió datos de entrada
        try (OutputStream os = proceso.getOutputStream()) {
            if (stdinTexto != null && !stdinTexto.isEmpty()) {
                String normalizado = stdinTexto.replace("\r\n", "\n");
                if (!normalizado.endsWith("\n")) normalizado += "\n";
                os.write(normalizado.getBytes(StandardCharsets.UTF_8));
                os.flush();
            }
        } catch (IOException ignored) {}

        // Leer salida en un hilo para evitar bloqueo con timeout
        Thread lector = new Thread(() -> {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream(), StandardCharsets.UTF_8))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    onLog.accept(linea);
                }
            } catch (IOException ignored) {}
        });
        lector.setDaemon(true);
        lector.start();

        boolean termino = proceso.waitFor(TIMEOUT_SEGUNDOS, TimeUnit.SECONDS);
        if (!termino) {
            proceso.destroyForcibly();
            onLog.accept("\n⚠ Proceso detenido automáticamente: excedió el límite de " + TIMEOUT_SEGUNDOS + " segundos (posible ciclo infinito o espera de entrada).");
            lector.join(500);
            return -1;
        }

        lector.join(1000);
        return proceso.exitValue();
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
