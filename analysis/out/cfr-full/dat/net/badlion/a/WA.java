/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.Wb;
import org.joml.Matrix4f;

public interface Wa {
    public void b(String var1, int var2, int var3);

    public void a(a var1, float var2);

    public void b(a var1, float var2);

    public void a(Wb var1);

    public Wb a(a var1);

    public Matrix4f p(String var1);

    public static enum a {
        BIPED_HEAD,
        BIPED_HEADWEAR,
        BIPED_BODY,
        BIPED_RIGHT_ARM,
        BIPED_LEFT_ARM,
        BIPED_RIGHT_LEG,
        BIPED_LEFT_LEG,
        PLAYER_LEFT_ARMWEAR,
        PLAYER_RIGHT_ARMWEAR,
        PLAYER_LEFT_LEGWEAR,
        PLAYER_RIGHT_LEGWEAR,
        PLAYER_BODY_WEAR,
        PLAYER_CLOAK;

        public static final a[] BODY_PARTS;

        static {
            BODY_PARTS = a.values();
        }
    }
}

