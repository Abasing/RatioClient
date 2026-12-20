package net.badlion.java.loader;

import java.util.*;
import java.io.*;

/**
 * Test harness for BadlionClassLoader. Loads key classes from the decrypted
 * archives and reports success/failure for each.
 */
public class ClassLoaderTest {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";

    public static void main(String[] args) throws Exception {
        List<String> archives = new ArrayList<>();
        archives.add(BIN);   // lower precedence first
        archives.add(DAT);   // higher precedence (wins collisions)

        try (BadlionClassLoader cl = new BadlionClassLoader(archives, ClassLoader.getSystemClassLoader())) {
            // Key classes to test loading
            String[] keyClasses = {
                "net.badlion.a.db",
                "net.badlion.client.Wrapper",
                "net.badlion.clientcommon.main.Launch",
                "net.minecraft.client.main.Main",
                "com.mlomb.freetypejni.Bitmap",
                "net.badlion.a.Yl",
                "net.badlion.a.YC",
                "net.badlion.a.Config",
                "net.badlion.clientcommon.event.Event",
                "net.badlion.clientcommon.hooks.EncryptionHooks",
            };

            int loaded = 0;
            int failed = 0;
            for (String cls : keyClasses) {
                try {
                    Class<?> c = cl.loadClass(cls);
                    System.out.println("OK   " + cls + " -> " + c.getName());
                    loaded++;
                } catch (Throwable t) {
                    System.out.println("FAIL " + cls + " -> " + t.getClass().getSimpleName() + ": " + t.getMessage());
                    failed++;
                }
            }

            System.out.println();
            System.out.println("Loaded: " + loaded + ", Failed: " + failed);

            // Also verify class identity - load same class by different case
            System.out.println();
            System.out.println("Case-identity test:");
            try {
                Class<?> c1 = cl.loadClass("net.badlion.a.db");
                Class<?> c2 = cl.loadClass("net.badlion.a.DB");
                System.out.println("  db  -> " + c1.getName());
                System.out.println("  DB  -> " + c2.getName());
                System.out.println("  Same class? " + (c1 == c2));
            } catch (Throwable t) {
                System.out.println("  Case test failed: " + t.getMessage());
            }

            if (failed > 0) {
                System.exit(1);
            }
        }
    }
}
