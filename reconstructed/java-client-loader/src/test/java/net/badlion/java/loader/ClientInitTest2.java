package net.badlion.java.loader;

import java.util.*;
import java.io.*;
import java.util.zip.*;

/**
 * Phase 11 - JVM initialization test (extended).
 *
 * Attempts to load and initialize key Badlion client classes through the
 * standalone classloader, with log4j added as an additional archive to
 * resolve logging dependencies.
 */
public class ClientInitTest2 {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";
    private static final String LOG4J_API = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar";
    private static final String LOG4J_CORE = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-core\\2.17.0\\log4j-core-2.17.0.jar";

    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add(BIN);
        archivePaths.add(DAT);
        archivePaths.add(LOG4J_API);
        archivePaths.add(LOG4J_CORE);

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 11 - JVM Initialization Test (with log4j) ===");
            System.out.println("Classloader: " + cl.getClass().getName());
            System.out.println("Parent: " + cl.getParent().getClass().getName());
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
            };

            int loaded = 0;
            int initialized = 0;
            int failed = 0;

            for (String className : keyClasses) {
                try {
                    Class<?> c = cl.loadClass(className);
                    System.out.println("  LOADED: " + className);
                    loaded++;

                    // Try static initialization
                    try {
                        // Force class initialization by accessing the class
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
