/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bcg
 */
import java.nio.ByteBuffer;

public class bcr {
    private bcg[] h;
    private bbs[] i;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public String g;
    public int boxID = -1;

    public bcr(bct bct2, int n2, int n3, float f2, float f3, float f4, int n4, int n5, int n6, float f5) {
        this(bct2, n2, n3, f2, f3, f4, n4, n5, n6, f5, bct2.i);
    }

    public bcr(bct bct2, int n2, int n3, float f2, float f3, float f4, int n4, int n5, int n6, float f5, boolean bl2) {
        this.a = f2;
        this.b = f3;
        this.c = f4;
        this.d = f2 + (float)n4;
        this.e = f3 + (float)n5;
        this.f = f4 + (float)n6;
        this.h = new bcg[8];
        this.i = new bbs[6];
        float f6 = f2 + (float)n4;
        float f7 = f3 + (float)n5;
        float f8 = f4 + (float)n6;
        f2 -= f5;
        f3 -= f5;
        f4 -= f5;
        f6 += f5;
        f7 += f5;
        f8 += f5;
        if (bl2) {
            float f9 = f6;
            f6 = f2;
            f2 = f9;
        }
        bcg bcg2 = new bcg(f2, f3, f4, 0.0f, 0.0f);
        bcg bcg3 = new bcg(f6, f3, f4, 0.0f, 8.0f);
        bcg bcg4 = new bcg(f6, f7, f4, 8.0f, 8.0f);
        bcg bcg5 = new bcg(f2, f7, f4, 8.0f, 0.0f);
        bcg bcg6 = new bcg(f2, f3, f8, 0.0f, 0.0f);
        bcg bcg7 = new bcg(f6, f3, f8, 0.0f, 8.0f);
        bcg bcg8 = new bcg(f6, f7, f8, 8.0f, 8.0f);
        bcg bcg9 = new bcg(f2, f7, f8, 8.0f, 0.0f);
        this.h[0] = bcg2;
        this.h[1] = bcg3;
        this.h[2] = bcg4;
        this.h[3] = bcg5;
        this.h[4] = bcg6;
        this.h[5] = bcg7;
        this.h[6] = bcg8;
        this.h[7] = bcg9;
        this.i[0] = new bbs(new bcg[]{bcg7, bcg3, bcg4, bcg8}, n2 + n6 + n4, n3 + n6, n2 + n6 + n4 + n6, n3 + n6 + n5, bct2.a, bct2.b);
        this.i[1] = new bbs(new bcg[]{bcg2, bcg6, bcg9, bcg5}, n2, n3 + n6, n2 + n6, n3 + n6 + n5, bct2.a, bct2.b);
        this.i[2] = new bbs(new bcg[]{bcg7, bcg6, bcg2, bcg3}, n2 + n6, n3, n2 + n6 + n4, n3 + n6, bct2.a, bct2.b);
        this.i[3] = new bbs(new bcg[]{bcg4, bcg5, bcg9, bcg8}, n2 + n6 + n4, n3 + n6, n2 + n6 + n4 + n4, n3, bct2.a, bct2.b);
        this.i[4] = new bbs(new bcg[]{bcg3, bcg2, bcg5, bcg4}, n2 + n6, n3 + n6, n2 + n6 + n4, n3 + n6 + n5, bct2.a, bct2.b);
        this.i[5] = new bbs(new bcg[]{bcg6, bcg7, bcg8, bcg9}, n2 + n6 + n4 + n6, n3 + n6, n2 + n6 + n4 + n6 + n4, n3 + n6 + n5, bct2.a, bct2.b);
        if (bl2) {
            for (int i2 = 0; i2 < this.i.length; ++i2) {
                this.i[i2].a();
            }
        }
    }

    public void a(bfd bfd2, float f2) {
        for (int i2 = 0; i2 < this.i.length; ++i2) {
            this.i[i2].a(bfd2, f2);
        }
    }

    public bcr a(String string) {
        this.g = string;
        return this;
    }

    public void draw(ByteBuffer byteBuffer, float f2) {
        for (int i2 = 0; i2 < this.i.length; ++i2) {
            this.i[i2].addVertexData(byteBuffer, f2);
        }
    }
}

