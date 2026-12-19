/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.List;
import java.util.stream.Stream;
import net.badlion.a.UA;
import net.badlion.a.Xi;
import net.badlion.a.adU;
import net.badlion.a.aeD;
import net.badlion.a.db;
import net.badlion.clientcommon.manager.buffer.g;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL15;

public class aex {
    private final int aZq;
    private final a[] aZr = new a[UA.VALUES.length];
    private final a[] aZs = new a[UA.VALUES.length];
    private g.a aZt;
    private ByteBuffer aYf;
    private final Xi aZu;
    private g aZv;
    private boolean aZw;

    public aex(List<a> list, ByteBuffer byteBuffer, Xi xi2) {
        int n2 = 0;
        for (a a2 : list) {
            n2 += a2.aXF;
            if (a2.transparent) {
                this.aZr[((a)a2).direction] = a2;
                continue;
            }
            this.aZs[((a)a2).direction] = a2;
        }
        this.aZq = n2;
        this.aYf = byteBuffer;
        this.aZu = xi2;
    }

    public boolean b(g g2) {
        if (!aeD.bae) {
            return this.avm();
        }
        if (this.aZt != null) {
            if (this.aZt.MG()) {
                return true;
            }
            if (this.aYf != null) {
                this.aYf = null;
            }
            return false;
        }
        if (this.aZq == 0) {
            return false;
        }
        this.aZv = g2;
        this.aZt = adU.auK() ? g2.d(this.aYf) : g2.c(this.aYf);
        return true;
    }

    private boolean avm() {
        if (this.aZw) {
            return false;
        }
        for (a a2 : this.aZs) {
            a2.f(this.aYf);
        }
        for (a a2 : this.aZr) {
            a2.f(this.aYf);
        }
        this.aZw = true;
        return true;
    }

    public void delete() {
        if (this.aZt == null) {
            return;
        }
        this.aZv.a(this.aZt);
        this.aZt = null;
        for (a a2 : this.aZs) {
            a2.delete();
        }
        for (a a2 : this.aZr) {
            a2.delete();
        }
    }

    public boolean a(int n2, Vector3dc vector3dc) {
        return a.a(n2, vector3dc, this.aZu);
    }

    public void a(int n2, aeD aeD2) {
        a a2 = this.aZs[n2];
        if (aeD.bae) {
            a2.a(aeD2, this.aZt.getAddress());
        } else {
            a2.a(aeD2);
        }
    }

    public void b(int n2, aeD aeD2) {
        a a2 = this.aZr[n2];
        if (aeD.bae) {
            a2.a(aeD2, this.aZt.getAddress());
        } else {
            a2.a(aeD2);
        }
    }

    public void a(int n2, IntBuffer intBuffer, boolean bl2) {
        a a2 = this.aZs[n2];
        a2.a(intBuffer, this.aZt.getAddress(), bl2);
    }

    public void b(int n2, IntBuffer intBuffer, boolean bl2) {
        a a2 = this.aZr[n2];
        a2.a(intBuffer, this.aZt.getAddress(), bl2);
    }

    public Xi avn() {
        return this.aZu;
    }

    public int avo() {
        return this.aZq;
    }

    public boolean avp() {
        return db.minecraft.getRenderManager().c((float)this.aZu.aje(), (float)this.aZu.ajf(), (float)this.aZu.ajg(), (float)this.aZu.ajh(), (float)this.aZu.aji(), (float)this.aZu.ajj());
    }

    public boolean JV() {
        if (!aeD.bae) {
            return this.aZw;
        }
        return this.aZt != null && !this.aZt.MG();
    }

    public int avq() {
        int n2 = Stream.of(this.aZs).mapToInt(a2 -> ((a)a2).aXF * 6).max().orElse(0);
        int n3 = Stream.of(this.aZs).mapToInt(a2 -> ((a)a2).aXF * 6).max().orElse(0);
        return Math.max(n2, n3);
    }

    public static class a {
        private final int direction;
        private final boolean transparent;
        private final int aXF;
        private final int aZx;
        private final int[] data;
        private final int[] aZy;
        private int aZz;

        public a(UA uA2, boolean bl2, int n2, int n3) {
            this.direction = uA2.ordinal();
            this.transparent = bl2;
            this.aXF = n2;
            this.aZx = n3;
            this.data = new int[]{n2 * 6, 1, 0, 0, 0};
            this.aZy = new int[]{4, this.aXF, 0, 0};
        }

        public static boolean a(int n2, Vector3dc vector3dc, Xi xi2) {
            switch (n2) {
                case 0: {
                    return vector3dc.y() < xi2.aji();
                }
                case 1: {
                    return vector3dc.y() > xi2.ajf();
                }
                case 2: {
                    return vector3dc.z() < xi2.ajj();
                }
                case 3: {
                    return vector3dc.z() > xi2.ajg();
                }
                case 4: {
                    return vector3dc.x() < xi2.ajh();
                }
                case 5: {
                    return vector3dc.x() > xi2.aje();
                }
            }
            return false;
        }

        public static boolean b(int n2, Vector3dc vector3dc, Xi xi2) {
            switch (n2) {
                case 0: {
                    return vector3dc.y() < xi2.aji();
                }
                case 1: {
                    return vector3dc.y() > xi2.ajf();
                }
                case 2: {
                    return vector3dc.z() < xi2.ajg();
                }
                case 3: {
                    return vector3dc.z() > xi2.ajj();
                }
                case 4: {
                    return vector3dc.x() < xi2.aje();
                }
                case 5: {
                    return vector3dc.x() > xi2.ajh();
                }
            }
            return false;
        }

        public void a(aeD aeD2, long l2) {
            if (this.aXF == 0) {
                return;
            }
            if (aeD2.auJ()) {
                this.aZy[3] = (int)(l2 / 17L) + this.aZx;
                aeD2.g(this.aZy);
            } else {
                this.data[3] = (int)(l2 / 10L) + this.aZx * 4;
                aeD2.g(this.data);
            }
        }

        public void a(IntBuffer intBuffer, long l2, boolean bl2) {
            if (this.aXF == 0) {
                return;
            }
            if (bl2) {
                this.aZy[3] = (int)(l2 / 17L) + this.aZx;
                intBuffer.put(this.aZy);
            } else {
                this.data[3] = (int)(l2 / 10L) + this.aZx * 4;
                intBuffer.put(this.data);
            }
        }

        public void f(ByteBuffer byteBuffer) {
            if (this.aXF == 0) {
                return;
            }
            int n2 = this.aZx * 4 * 10;
            int n3 = this.aXF * 4 * 10;
            ByteBuffer byteBuffer2 = byteBuffer.asReadOnlyBuffer();
            byteBuffer2.position(n2);
            byteBuffer2.limit(n3 + n2);
            this.aZz = GL15.glGenBuffers();
            GL15.glBindBuffer((int)34962, (int)this.aZz);
            GL15.glBufferData((int)34962, (ByteBuffer)byteBuffer2, (int)35044);
        }

        public void a(aeD aeD2) {
            if (this.aXF == 0 || this.aZz == 0) {
                return;
            }
            aeD2.bk(this.aZz, this.aXF * 6);
        }

        public void delete() {
            if (this.aXF == 0 || this.aZz == 0) {
                return;
            }
            GL15.glDeleteBuffers((int)this.aZz);
            this.aZz = 0;
        }
    }
}

