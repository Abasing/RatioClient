package net.badlion.java.loader;

import java.util.*;
import java.io.*;
import java.util.zip.*;

/**
 * Phase 11 - JVM initialization test (extended with more dependencies).
 */
public class ClientInitTest3 {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";
    private static final String LOG4J_API = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar";
    private static final String LOG4J_CORE = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-core\\2.17.0\\log4j-core-2.17.0.jar";
    private static final String COMMONS_LANG3 = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\commons\\commons-lang3\\3.3.2\\commons-lang3-3.3.2.jar";
    private static final String GUAVA = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\com\\google\\guava\\guava\\17.0\\guava-17.0.jar";

    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add(BIN);
        archivePaths.add(DAT);
        archivePaths.add(LOG4J_API);
        archivePaths.add(LOG4J_CORE);
        archivePaths.add(COMMONS_LANG3);
        archivePaths.add(GUAVA);

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 11 - JVM Initialization Test (extended) ===");
            System.out.println("Classloader: " + cl.getClass().getName());
            System.out.println();

            String[] keyClasses = {
                // Core bootstrap
                "net.badlion.clientcommon.main.Launch",
                "net.badlion.client.Wrapper",
                // Central state
                "net.badlion.a.db",
                "net.badlion.a.aBP",
                // Event system
                "net.badlion.clientcommon.event.Event",
                // Class-loading hooks
                "net.badlion.clientcommon.hooks.EncryptionHooks",
                // Networking
                "net.badlion.a.ek",
                // Rendering
                "com.mlomb.freetypejni.Bitmap",
                "com.mlomb.freetypejni.FreeType",
                // Cosmetics
                "net.badlion.clientcommon.type.cosmetics.response.SelectCosmeticsResponse",
                // Main base classes
                "net.badlion.a.A",
                "net.badlion.a.B",
            };

            int loaded = 0;
            int initialized = 0;
            int failed = 0;

            for (String className : keyClasses) {
                try {
                    Class<?> c = cl.loadClass(className);
                    System.out.println("  LOADED: " + className);
                    loaded++;

                    try {
                        Class.forName(c.getName(), true, cl);
                        System.out.println("    INIT:   " + className);
                        initialized++;
                    } catch (Throwable t) {
                        System.out.println("    INIT-FAIL: " + className + " -> " +
                            t.getClass().getSimpleName() + ": " + t.getMessage());
                    }
                } catch (Throwable t) {
                    System.out.println("  LOAD-FAIL: " + className + " -> " +
                        t.getClass().getSimpleName() + ": " + t.getMessage());
                    failed++;
                }
            }

            System.out.println();
            System.out.println("=== Results ===");
            System.out.println("Classes loaded:  " + loaded + "/" + keyClasses.length);
            System.out.println("Classes init'd:  " + initialized + "/" + keyClasses.length);
            System.out.println("Classes failed:  " + failed + "/" + keyClasses.length);

            if (failed > 0) {
                System.exit(1);
            }
        }
    }
}
