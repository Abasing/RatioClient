/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.clientcommon.util;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.db;
import org.lwjgl.opengl.GL15;

public class bg {
    private final a cGG;
    private final int target;
    private final int anx;
    private final int cGH;
    private final float cGI;
    private long cGJ = -1L;

    public bg(int n2, int n3, int n4, float f2, int n5) {
        this.target = n2;
        this.anx = n3;
        this.cGH = n4;
        this.cGI = f2;
        this.cGJ = n5 == 0 ? -1L : (long)n5;
        this.cGG = a.getBufferObjectType(n2);
        if (n2 != 34962 && n2 != 34963 && n2 != 37074) {
            throw new RuntimeException("Unsupported target: " + this.target);
        }
    }

    public bg(int n2, int n3) {
        this(n2, n3, 0.75f);
    }

    public bg(int n2, int n3, float f2) {
        this.target = n2;
        this.anx = GL15.glGenBuffers();
        this.cGH = n3;
        this.cGI = f2;
        this.cGG = a.getBufferObjectType(n2);
    }

    public void h(ByteBuffer byteBuffer) {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
        long l2 = byteBuffer.remaining();
        if (this.aI(l2)) {
            GL15.glBufferData((int)this.target, (ByteBuffer)byteBuffer, (int)this.cGH);
            this.cGJ = l2;
            return;
        }
        GL15.glBufferSubData((int)this.target, (long)0L, (ByteBuffer)byteBuffer);
    }

    public void b(IntBuffer intBuffer) {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
        long l2 = (long)intBuffer.remaining() * 4L;
        if (this.aI(l2)) {
            GL15.glBufferData((int)this.target, (IntBuffer)intBuffer, (int)this.cGH);
            this.cGJ = l2;
            return;
        }
        GL15.glBufferSubData((int)this.target, (long)0L, (IntBuffer)intBuffer);
    }

    public void d(FloatBuffer floatBuffer) {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
        long l2 = (long)floatBuffer.remaining() * 4L;
        if (this.aI(l2)) {
            GL15.glBufferData((int)this.target, (FloatBuffer)floatBuffer, (int)this.cGH);
            this.cGJ = l2;
            return;
        }
        GL15.glBufferSubData((int)this.target, (long)0L, (FloatBuffer)floatBuffer);
    }

    public int byK() {
        return this.anx;
    }

    public void delete() {
        GL15.glDeleteBuffers((int)this.anx);
    }

    public void aWD() {
        GL15.glBindBuffer((int)this.target, (int)this.anx);
    }

    public void restore() {
        this.cGG.restore();
    }

    private boolean aI(long l2) {
        return this.cGJ == -1L || l2 > this.cGJ || (float)((double)l2 / (double)this.cGJ) < this.cGI;
    }

    private static enum a {
        VERTEX(34962),
        ELEMENT(34963),
        DRAW_INDIRECT(36671),
        SHADER(37074);

        private static final a[] VALUES;
        private final int target;

        private a(int n3) {
            this.target = n3;
        }

        public void restore() {
            switch (this) {
                case VERTEX: {
                    GL15.glBindBuffer((int)this.target, (int)db.iW.aeJ());
                    break;
                }
                case ELEMENT: {
                    GL15.glBindBuffer((int)this.target, (int)db.iW.aeK());
                }
            }
        }

        public static a getBufferObjectType(int n2) {
            for (a a2 : VALUES) {
                if (a2.target != n2) continue;
                return a2;
            }
            throw new RuntimeException("Unsupported buffer target: " + n2);
        }

        static {
            VALUES = a.values();
        }
    }
}

