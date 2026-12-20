package net.badlion.java.loader;

import java.util.*;
import java.io.*;
import java.util.zip.*;

/**
 * Comprehensive test for BadlionClassLoader. Loads a sample of classes from
 * the decrypted archives and verifies they all load successfully.
 */
public class ClassLoaderStressTest {
    // BadlionClassLoader is in the same package, no import needed

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";

    public static void main(String[] args) throws Exception {
        List<String> archives = new ArrayList<>();
        archives.add(BIN);
        archives.add(DAT);

        try (BadlionClassLoader cl = new BadlionClassLoader(archives, ClassLoader.getSystemClassLoader())) {
            // Collect all class names from the dat archive
            List<String> classNames = new ArrayList<>();
            try (ZipFile zf = new ZipFile(DAT)) {
                Enumeration<? extends ZipEntry> entries = zf.entries();
                while (entries.hasMoreElements()) {
                    ZipEntry e = entries.nextElement();
                    String name = e.getName();
                    if (name.endsWith(".class") && !name.endsWith("/") && !name.startsWith("META-INF/")) {
                        classNames.add(name.replace('/', '.').replace(".class", ""));
                    }
                }
            }

            System.out.println("Total classes in archive: " + classNames.size());

            int loaded = 0;
            int failed = 0;
            List<String> failures = new ArrayList<>();

            // Test all classes (or a sample if too many)
            int testCount = Math.min(classNames.size(), 500);
            for (int i = 0; i < testCount; i++) {
                String cls = classNames.get(i);
                try {
                    Class<?> c = cl.loadClass(cls);
                    loaded++;
                } catch (Throwable t) {
                    failed++;
                    failures.add(cls + ": " + t.getClass().getSimpleName() + ": " + t.getMessage());
                }
            }

            System.out.println("Tested: " + testCount);
            System.out.println("Loaded: " + loaded);
            System.out.println("Failed: " + failed);

            if (failed > 0) {
                System.out.println("\nFailures:");
                for (String f : failures.subList(0, Math.min(20, failures.size()))) {
                    System.out.println("  " + f);
                }
            }

            // Test case-identity preservation
            System.out.println("\nCase-identity test:");
            List<String> casePairs = new ArrayList<>();
            for (String cls : classNames) {
                String upper = cls.toUpperCase();
                if (!cls.equals(upper) && classNames.contains(upper)) {
                    casePairs.add(cls + " / " + upper);
                    if (casePairs.size() >= 10) break;
                }
            }
            for (String pair : casePairs) {
                String[] parts = pair.split(" / ");
                try {
                    Class<?> c1 = cl.loadClass(parts[0]);
                    Class<?> c2 = cl.loadClass(parts[1]);
                    System.out.println("  " + parts[0] + " -> " + c1.getName());
                    System.out.println("  " + parts[1] + " -> " + c2.getName());
                    System.out.println("  Same class? " + (c1 == c2) + " (expected: false)");
                } catch (Throwable t) {
                    System.out.println("  " + pair + ": " + t.getMessage());
                }
            }

            if (failed > 0) {
                System.exit(1);
            }
        }
    }
}
