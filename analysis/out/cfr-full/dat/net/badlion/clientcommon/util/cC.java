/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cd;
import org.lwjgl.opengl.GL11;

public class cc {
    public static final a cJe = new a(-5000, -5000, 0, 0, null);
    private static final Deque<a> cJf = new LinkedBlockingDeque<a>();

    public static void V(int n2, int n3, int n4, int n5) {
        a a2;
        if (cJf.isEmpty()) {
            a2 = new a(n2, n3, n4, n5, null);
            GL11.glEnable((int)3089);
        } else {
            a a3 = cJf.getFirst();
            a2 = a3.W(n2, n3, n4, n5);
        }
        cJf.addFirst(a2);
        GL11.glScissor((int)a2.x, (int)(db.minecraft.UI() - a2.y - a2.height), (int)a2.width, (int)a2.height);
    }

    public static void bCY() {
        if (cJf.isEmpty()) {
            throw new IllegalStateException("Scissor stack is empty");
        }
        cJf.removeFirst();
        if (cJf.isEmpty()) {
            GL11.glDisable((int)3089);
        } else {
            a a2 = cJf.getFirst();
            GL11.glScissor((int)a2.x, (int)(db.minecraft.UI() - a2.y - a2.height), (int)a2.width, (int)a2.height);
        }
    }

    public static a bCZ() {
        return cJf.peek();
    }

    public static class a {
        private final int x;
        private final int y;
        private final int width;
        private final int height;

        private a(int n2, int n3, int n4, int n5) {
            this.x = n2;
            this.y = n3;
            this.width = n4;
            this.height = n5;
        }

        public a W(int n2, int n3, int n4, int n5) {
            int n6 = this.x;
            int n7 = this.y;
            int n8 = n6 + this.width;
            int n9 = n7 + this.height;
            int n10 = n2 + n4;
            int n11 = n3 + n5;
            if (n6 < n2) {
                n6 = n2;
            }
            if (n7 < n3) {
                n7 = n3;
            }
            if (n8 > n10) {
                n8 = n10;
            }
            if (n9 > n11) {
                n9 = n11;
            }
            if ((n8 -= n6) <= 0 || (n9 -= n7) <= 0) {
                return cJe;
            }
            return new a(n6, n7, n8, n9);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)object;
            return this.x == a2.x && this.y == a2.y && this.width == a2.width && this.height == a2.height;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }

        /* synthetic */ a(int n2, int n3, int n4, int n5, cd cd2) {
            this(n2, n3, n4, n5);
        }
    }
}

