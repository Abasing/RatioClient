package net.badlion.java.loader;

import java.util.*;
import java.io.*;
import java.net.URL;

/**
 * Phase 15 - Complete Functional Integration Test.
 *
 * Integration test that exercises the full reconstruction pipeline through
 * the standalone classloader. Tests class loading, static initialization,
 * resource loading, and shutdown/cleanup.
 *
 * <p>This test does NOT attempt full graphical initialization (requires
 * LWJGL natives and GL display) or authentication (requires credentials).
 * It focuses on what can be tested without external dependencies.
 */
public class IntegrationTest {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";
    private static final String LOG4J_API = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-api\\2.17.0\\log4j-api-2.17.0.jar";
    private static final String LOG4J_CORE = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\logging\\log4j\\log4j-core\\2.17.0\\log4j-core-2.17.0.jar";
    private static final String COMMONS_LANG3 = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\org\\apache\\commons\\commons-lang3\\3.3.2\\commons-lang3-3.3.2.jar";
    private static final String GUAVA = "C:\\Users\\Zamin\\AppData\\Roaming\\.minecraft\\libraries\\com\\google\\guava\\guava\\17.0\\guava-17.0.jar";

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add(BIN);
        archivePaths.add(DAT);
        archivePaths.add(LOG4J_API);
        archivePaths.add(LOG4J_CORE);
        archivePaths.add(COMMONS_LANG3);
        archivePaths.add(GUAVA);

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 15 - Complete Functional Integration Test ===");
            System.out.println("Classloader: " + cl.getClass().getName());
            System.out.println();

            // Test 1: Load all key classes
            System.out.println("--- Test 1: Class Loading ---");
            testClassLoading(cl);

            // Test 2: Initialize key classes
            System.out.println();
            System.out.println("--- Test 2: Static Initialization ---");
            testClassInitialization(cl);

            // Test 3: Resource loading
            System.out.println();
            System.out.println("--- Test 3: Resource Loading ---");
            testResourceLoading(cl);

            // Test 4: Shutdown and cleanup
            System.out.println();
            System.out.println("--- Test 4: Shutdown and Cleanup ---");
            testShutdown(cl);

            // Summary
            System.out.println();
            System.out.println("=== Integration Test Summary ===");
            System.out.println("Passed: " + passed);
            System.out.println("Failed: " + failed);

            if (failed > 0) {
                System.exit(1);
            }
        }
    }

    private static void testClassLoading(BadlionClassLoader cl) throws Exception {
        String[] classes = {
            "net.badlion.clientcommon.main.Launch",
            "net.badlion.client.Wrapper",
            "net.badlion.a.db",
            "net.badlion.a.aBP",
            "net.badlion.clientcommon.event.Event",
            "net.badlion.clientcommon.hooks.EncryptionHooks",
            "net.badlion.a.ek",
            "com.mlomb.freetypejni.Bitmap",
            "com.mlomb.freetypejni.FreeType",
            "net.badlion.clientcommon.type.cosmetics.response.SelectCosmeticsResponse",
        };

        for (String className : classes) {
            try {
                Class<?> c = cl.loadClass(className);
                System.out.println("  LOADED: " + className);
                passed++;
            } catch (Throwable t) {
                System.out.println("  LOAD-FAIL: " + className + " -> " +
                    t.getClass().getSimpleName() + ": " + t.getMessage());
                failed++;
            }
        }
    }

    private static void testClassInitialization(BadlionClassLoader cl) throws Exception {
        String[] classes = {
            "net.badlion.a.aBP",
            "net.badlion.clientcommon.event.Event",
            "net.badlion.clientcommon.hooks.EncryptionHooks",
            "net.badlion.a.ek",
            "com.mlomb.freetypejni.Bitmap",
            "net.badlion.clientcommon.type.cosmetics.response.SelectCosmeticsResponse",
        };

        for (String className : classes) {
            try {
                Class.forName(className, true, cl);
                System.out.println("  INIT:   " + className);
                passed++;
            } catch (Throwable t) {
                System.out.println("  INIT-FAIL: " + className + " -> " +
                    t.getClass().getSimpleName() + ": " + t.getMessage());
                failed++;
            }
        }
    }

    private static void testResourceLoading(BadlionClassLoader cl) throws Exception {
        // Test that resources can be loaded from the classloader
        String[] resources = {
            "assets/minecraft/models/item/7_bow_pulling_0.json",
            "assets/minecraft/textures/entity/bed/black.png",
            "assets/minecraft/textures/entity/bed/blue.png",
        };

        for (String resource : resources) {
            try {
                URL url = cl.findResource(resource);
                if (url != null) {
                    System.out.println("  RESOURCE: " + resource + " -> " + url);
                    passed++;
                } else {
                    System.out.println("  RESOURCE-MISSING: " + resource);
                    failed++;
                }
            } catch (Throwable t) {
                System.out.println("  RESOURCE-FAIL: " + resource + " -> " +
                    t.getClass().getSimpleName() + ": " + t.getMessage());
                failed++;
            }
        }
    }

    private static void testShutdown(BadlionClassLoader cl) throws Exception {
        // The classloader implements AutoCloseable
        cl.close();
        System.out.println("  SHUTDOWN: Classloader closed successfully");
        passed++;
    }
}
