package net.badlion.java.loader;

import java.util.*;
import java.io.*;

/**
 * Test harness for BadlionClassLoader - tests Bitmap.class first in isolation.
 */
public class ClassLoaderTest2 {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";

    public static void main(String[] args) throws Exception {
        List<String> archives = new ArrayList<>();
        archives.add(BIN);
        archives.add(DAT);

        try (BadlionClassLoader cl = new BadlionClassLoader(archives, ClassLoader.getSystemClassLoader())) {
            // Test Bitmap.class FIRST, in isolation
            String cls = "com.mlomb.freetypejni.Bitmap";
            System.out.println("=== Loading " + cls + " first ===");
            try {
                Class<?> c = cl.loadClass(cls);
                System.out.println("OK   " + cls + " -> " + c.getName());
            } catch (Throwable t) {
                System.out.println("FAIL " + cls + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
                t.printStackTrace();
            }
        }
    }
}
