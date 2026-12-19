/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 */
package net.badlion.clientcommon.hooks;

import net.badlion.a.UI;
import net.badlion.a.aBO;
import net.badlion.a.aCN;
import net.badlion.a.aDk;
import net.badlion.a.aKu;
import net.badlion.clientcommon.util.co;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class k {
    public static co<Integer> aoR;
    public static a aoS;
    public static Runnable aoT;
    public static Matrix4f aoU;

    public static int KV() {
        return aoR == null ? -1 : aoR.get();
    }

    public static boolean KW() {
        if (aoT != null) {
            aoT.run();
            aoT = null;
            return true;
        }
        return false;
    }

    public static class b<T> {
        public final aKu<T> aoV;
        public final aKu<Vector2f> aoW;
        public final aKu<Vector3f> aoX;
        public final Runnable aoY;
        public final boolean aoZ;
        public Object apa;
        public String apb;
        public UI qw;
        public aCN modColor;
        public aDk glintData;

        public b(aKu<T> aKu2, aKu<Vector2f> aKu3, aKu<Vector3f> aKu4, Runnable runnable, boolean bl2, aCN aCN2) {
            this.aoV = aKu2;
            this.aoW = aKu3;
            this.aoX = aKu4;
            this.aoY = runnable;
            this.aoZ = bl2;
            this.modColor = aCN2;
        }

        public b<T> a(aDk aDk2) {
            this.glintData = aDk2;
            return this;
        }
    }

    @aBO
    public static interface a {
        public void renderAsEntity(b<?> var1);
    }
}

