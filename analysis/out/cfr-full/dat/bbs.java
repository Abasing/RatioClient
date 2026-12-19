/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bcg
 *  bms
 */
import java.nio.ByteBuffer;

public class bbs {
    public bcg[] a;
    public int b;
    private boolean c;

    public bbs(bcg[] bcgArray) {
        this.a = bcgArray;
        this.b = bcgArray.length;
    }

    public bbs(bcg[] bcgArray, int n2, int n3, int n4, int n5, float f2, float f3) {
        this(bcgArray);
        float f4 = 0.0f / f2;
        float f5 = 0.0f / f3;
        bcgArray[0] = bcgArray[0].a((float)n4 / f2 - f4, (float)n3 / f3 + f5);
        bcgArray[1] = bcgArray[1].a((float)n2 / f2 + f4, (float)n3 / f3 + f5);
        bcgArray[2] = bcgArray[2].a((float)n2 / f2 + f4, (float)n5 / f3 - f5);
        bcgArray[3] = bcgArray[3].a((float)n4 / f2 - f4, (float)n5 / f3 - f5);
    }

    public void a() {
        bcg[] bcgArray = new bcg[this.a.length];
        for (int i2 = 0; i2 < this.a.length; ++i2) {
            bcgArray[i2] = this.a[this.a.length - i2 - 1];
        }
        this.a = bcgArray;
    }

    public void a(bfd bfd2, float f2) {
        aui aui2 = this.a[1].a.a(this.a[0].a);
        aui aui3 = this.a[1].a.a(this.a[2].a);
        aui aui4 = aui3.c(aui2).a();
        float f3 = (float)aui4.a;
        float f4 = (float)aui4.b;
        float f5 = (float)aui4.c;
        if (this.c) {
            f3 = -f3;
            f4 = -f4;
            f5 = -f5;
        }
        bfd2.a(7, bms.c);
        for (int i2 = 0; i2 < 4; ++i2) {
            bcg bcg2 = this.a[i2];
            bfd2.b(bcg2.a.a * (double)f2, bcg2.a.b * (double)f2, bcg2.a.c * (double)f2).a(bcg2.b, bcg2.c).c(f3, f4, f5).d();
        }
        bfx.a().b();
    }

    public void addVertexData(ByteBuffer byteBuffer, float f2) {
        aui aui2 = this.a[1].a.a(this.a[0].a);
        aui aui3 = this.a[1].a.a(this.a[2].a);
        aui aui4 = aui3.c(aui2).a();
        float f3 = (float)aui4.a;
        float f4 = (float)aui4.b;
        float f5 = (float)aui4.c;
        if (this.c) {
            f3 = -f3;
            f4 = -f4;
            f5 = -f5;
        }
        for (int i2 = 0; i2 < 4; ++i2) {
            bcg bcg2 = this.a[i2];
            byteBuffer.putFloat((float)(bcg2.a.a * (double)f2));
            byteBuffer.putFloat((float)(bcg2.a.b * (double)f2));
            byteBuffer.putFloat((float)(bcg2.a.c * (double)f2));
            byteBuffer.putFloat(bcg2.b);
            byteBuffer.putFloat(bcg2.c);
            byteBuffer.put((byte)((int)f3 * 127 & 0xFF));
            byteBuffer.put((byte)((int)f4 * 127 & 0xFF));
            byteBuffer.put((byte)((int)f5 * 127 & 0xFF));
            byteBuffer.put((byte)0);
        }
    }
}

