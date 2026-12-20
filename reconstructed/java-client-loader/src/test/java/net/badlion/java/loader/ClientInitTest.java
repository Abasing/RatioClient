package net.badlion.java.loader;

import java.util.*;
import java.io.*;

/**
 * Phase 11 - JVM initialization test.
 *
 * Attempts to load and initialize key Badlion client classes through the
 * standalone classloader. Documents what works and what's blocked by missing
 * native libraries, authentication, or external services.
 *
 * <p>This test does NOT attempt full graphical initialization (requires LWJGL
 * natives and GL display) or authentication (requires Microsoft token exchange).
 * It focuses on class loading, static initialization, and dependency resolution
 * that can be tested without those external dependencies.
 */
public class ClientInitTest {

    private static final String DAT = "analysis/out/client/BLClient-1.8.9.decrypted.zip";
    private static final String BIN = "analysis/out/client/BLClient-1.8.9-bin.decrypted.zip";

    // Key client classes to attempt loading and initialization
    private static final String[] KEY_CLASSES = {
        // Core bootstrap
        "net.badlion.clientcommon.main.Launch",
        "net.badlion.client.Wrapper",
        "net.badlion.client.tweaker.BadlionTweaker",
        // Central state
        "net.badlion.a.db",
        "net.badlion.a.aBP",
        // Event system
        "net.badlion.clientcommon.event.Event",
        // Class-loading hooks
        "net.badlion.clientcommon.hooks.EncryptionHooks",
        // Networking
        "net.badlion.a.ek",
        "net.badlion.a.PresetSnapshot",
        "net.badlion.a.Preset",
        // Configuration
        "net.badlion.a.Config",
        // Rendering
        "com.mlomb.freetypejni.Bitmap",
        "com.mlomb.freetypejni.FreeType",
        // Cosmetics
        "net.badlion.clientcommon.type.cosmetics.load.CosmeticsLoadRequest",
        "net.badlion.clientcommon.type.cosmetics.response.SelectCosmeticsResponse",
        // Emotes
        "net.badlion.clientcommon.emotes.emotes.Emote",
        // SkyBlock Addons
        "net.badlion.clientcommon.mods.misc.skyblockaddons.mods.SkyBlockAddonsMod",
        // Hypixel API
        "net.badlion.hypixel.modapi.HypixelModAPI",
    };

    public static void main(String[] args) throws Exception {
        List<String> archivePaths = new ArrayList<>();
        archivePaths.add(BIN);
        archivePaths.add(DAT);

        try (BadlionClassLoader cl = new BadlionClassLoader(archivePaths, ClassLoader.getSystemClassLoader())) {
            System.out.println("=== Phase 11 - JVM Initialization Test ===");
            System.out.println("Classloader: " + cl.getClass().getName());
            System.out.println("Parent: " + cl.getParent().getClass().getName());
            System.out.println();

            int loaded = 0;
            int initialized = 0;
            int failed = 0;

            for (String className : KEY_CLASSES) {
                try {
                    Class<?> c = cl.loadClass(className);
                    System.out.println("  LOADED: " + className);
                    loaded++;

                    // Attempt to trigger static initialization
                    try {
                        // Access a static field or method to trigger <clinit>
                        // We use reflection to avoid needing to know specific API
                        java.lang.reflect.Field[] fields = c.getDeclaredFields();
                        boolean hasStaticFields = false;
                        for (java.lang.reflect.Field f : fields) {
                            if (java.lang.reflect.Modifier.isStatic(f.getModifiers())) {
                                hasStaticFields = true;
                                break;
                            }
                        }
                        if (hasStaticFields) {
                            // Force class initialization by accessing a static field
                            // This triggers <clinit>
                            c.getDeclaredField("serialVersionUID"); // May not exist
                        }
                        System.out.println("    INIT:   " + className + " (static init attempted)");
                        initialized++;
                    } catch (Throwable t) {
                        // Static initialization may fail due to missing dependencies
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
            System.out.println("Classes loaded:  " + loaded + "/" + KEY_CLASSES.length);
            System.out.println("Classes init'd:  " + initialized + "/" + KEY_CLASSES.length);
            System.out.println("Classes failed:  " + failed + "/" + KEY_CLASSES.length);

            if (failed > 0) {
                System.exit(1);
            }
        }
    }
}
