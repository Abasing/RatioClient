/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package net.badlion.clientcommon.util;

import java.lang.reflect.Field;
import net.badlion.clientcommon.util.Internals;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import sun.misc.Unsafe;

public class av {
    private static final Logger LOGGER = LogManager.getLogger(av.class);

    public static void bBp() {
        try {
            int n2;
            Math.class.getDeclaredMethod("fma", Float.TYPE, Float.TYPE, Float.TYPE);
            Class<?> clazz = Class.forName("org.joml.Runtime");
            Field field = clazz.getField("HAS_Math_fma");
            Unsafe unsafe = Internals.UNSAFE;
            long l2 = unsafe.staticFieldOffset(field);
            unsafe.putBoolean(clazz, l2, false);
            Matrix4f matrix4f = new Matrix4f(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f, 11.0f, 12.0f, 13.0f, 14.0f, 15.0f, 16.0f);
            Matrix4f matrix4f2 = new Matrix4f((Matrix4fc)matrix4f);
            for (int i2 = 0; i2 < 100; ++i2) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            long l3 = System.nanoTime();
            for (int i3 = 0; i3 < 100; ++i3) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            long l4 = System.nanoTime();
            long l5 = l4 - l3;
            unsafe.putBoolean(clazz, l2, true);
            matrix4f = new Matrix4f(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 7.0f, 8.0f, 9.0f, 10.0f, 11.0f, 12.0f, 13.0f, 14.0f, 15.0f, 16.0f);
            matrix4f2 = new Matrix4f((Matrix4fc)matrix4f);
            for (n2 = 0; n2 < 100; ++n2) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            l3 = System.nanoTime();
            for (n2 = 0; n2 < 100; ++n2) {
                matrix4f.mul((Matrix4fc)matrix4f2, matrix4f2);
            }
            l4 = System.nanoTime();
            long l6 = l4 - l3;
            boolean bl2 = l6 * 2L < l5;
            LOGGER.info("fma: {} nofma {}", (Object)l6, (Object)l5);
            LOGGER.info("Setting fma to: {}", (Object)bl2);
            if (!bl2) {
                unsafe.putBoolean(clazz, l2, false);
            }
        }
        catch (Throwable throwable) {
            LOGGER.info("FMA DISABLED");
        }
    }
}

