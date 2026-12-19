/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  atf
 *  atg
 *  em
 *  ff
 *  fj
 */
import java.util.Collection;

public class gu
implements ff<fj> {
    private int a;
    private byte b;
    private atf[] c;
    private int d;
    private int e;
    private int f;
    private int g;
    private byte[] h;

    public gu() {
    }

    public gu(int n2, byte by2, Collection<atf> collection, byte[] byArray, int n3, int n4, int n5, int n6) {
        this.a = n2;
        this.b = by2;
        this.c = collection.toArray(new atf[collection.size()]);
        this.d = n3;
        this.e = n4;
        this.f = n5;
        this.g = n6;
        this.h = new byte[n5 * n6];
        for (int i2 = 0; i2 < n5; ++i2) {
            for (int i3 = 0; i3 < n6; ++i3) {
                this.h[i2 + i3 * n5] = byArray[n3 + i2 + (n4 + i3) * 128];
            }
        }
    }

    public void a(em em2) {
        this.a = em2.e();
        this.b = em2.readByte();
        this.c = new atf[em2.e()];
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            short s2 = em2.readByte();
            this.c[i2] = new atf((byte)(s2 >> 4 & 0xF), em2.readByte(), em2.readByte(), (byte)(s2 & 0xF));
        }
        this.f = em2.readUnsignedByte();
        if (this.f > 0) {
            this.g = em2.readUnsignedByte();
            this.d = em2.readUnsignedByte();
            this.e = em2.readUnsignedByte();
            this.h = em2.a();
        }
    }

    public void b(em em2) {
        em2.b(this.a);
        em2.writeByte((int)this.b);
        em2.b(this.c.length);
        for (atf atf2 : this.c) {
            em2.writeByte((atf2.a() & 0xF) << 4 | atf2.d() & 0xF);
            em2.writeByte((int)atf2.b());
            em2.writeByte((int)atf2.c());
        }
        em2.writeByte(this.f);
        if (this.f > 0) {
            em2.writeByte(this.g);
            em2.writeByte(this.d);
            em2.writeByte(this.e);
            em2.a(this.h);
        }
    }

    public void a(fj fj2) {
        fj2.a(this);
    }

    public int a() {
        return this.a;
    }

    public void a(atg atg2) {
        int n2;
        atg2.e = this.b;
        atg2.h.clear();
        for (n2 = 0; n2 < this.c.length; ++n2) {
            atf atf2 = this.c[n2];
            atg2.h.put("icon-" + n2, atf2);
        }
        for (n2 = 0; n2 < this.f; ++n2) {
            for (int i2 = 0; i2 < this.g; ++i2) {
                int n3 = n2 + i2 * this.f;
                if (n3 < 0 || n3 >= this.h.length) continue;
                atg2.f[this.d + n2 + (this.e + i2) * 128] = this.h[n3];
            }
        }
    }
}

