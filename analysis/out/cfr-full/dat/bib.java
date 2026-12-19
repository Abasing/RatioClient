/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  avd
 *  bid
 *  ns
 */
import java.nio.FloatBuffer;
import net.badlion.clientcommon.util.aF;

public class bib
extends bid {
    private static bib e = new bib();
    private FloatBuffer f = avd.h((int)16);
    private FloatBuffer g = avd.h((int)16);
    private FloatBuffer h = avd.h((int)16);

    public static bid a() {
        e.b();
        return e;
    }

    private void a(float[] fArray) {
        float f2 = ns.c((float)(fArray[0] * fArray[0] + fArray[1] * fArray[1] + fArray[2] * fArray[2]));
        fArray[0] = fArray[0] / f2;
        fArray[1] = fArray[1] / f2;
        fArray[2] = fArray[2] / f2;
        fArray[3] = fArray[3] / f2;
    }

    public void b() {
        this.f.clear();
        this.g.clear();
        this.h.clear();
        float[] fArray = this.b;
        float[] fArray2 = this.c;
        aF.getMatrix(5889).get(fArray);
        aF.getMatrix(5888).get(fArray2);
        this.d[0] = fArray2[0] * fArray[0] + fArray2[1] * fArray[4] + fArray2[2] * fArray[8] + fArray2[3] * fArray[12];
        this.d[1] = fArray2[0] * fArray[1] + fArray2[1] * fArray[5] + fArray2[2] * fArray[9] + fArray2[3] * fArray[13];
        this.d[2] = fArray2[0] * fArray[2] + fArray2[1] * fArray[6] + fArray2[2] * fArray[10] + fArray2[3] * fArray[14];
        this.d[3] = fArray2[0] * fArray[3] + fArray2[1] * fArray[7] + fArray2[2] * fArray[11] + fArray2[3] * fArray[15];
        this.d[4] = fArray2[4] * fArray[0] + fArray2[5] * fArray[4] + fArray2[6] * fArray[8] + fArray2[7] * fArray[12];
        this.d[5] = fArray2[4] * fArray[1] + fArray2[5] * fArray[5] + fArray2[6] * fArray[9] + fArray2[7] * fArray[13];
        this.d[6] = fArray2[4] * fArray[2] + fArray2[5] * fArray[6] + fArray2[6] * fArray[10] + fArray2[7] * fArray[14];
        this.d[7] = fArray2[4] * fArray[3] + fArray2[5] * fArray[7] + fArray2[6] * fArray[11] + fArray2[7] * fArray[15];
        this.d[8] = fArray2[8] * fArray[0] + fArray2[9] * fArray[4] + fArray2[10] * fArray[8] + fArray2[11] * fArray[12];
        this.d[9] = fArray2[8] * fArray[1] + fArray2[9] * fArray[5] + fArray2[10] * fArray[9] + fArray2[11] * fArray[13];
        this.d[10] = fArray2[8] * fArray[2] + fArray2[9] * fArray[6] + fArray2[10] * fArray[10] + fArray2[11] * fArray[14];
        this.d[11] = fArray2[8] * fArray[3] + fArray2[9] * fArray[7] + fArray2[10] * fArray[11] + fArray2[11] * fArray[15];
        this.d[12] = fArray2[12] * fArray[0] + fArray2[13] * fArray[4] + fArray2[14] * fArray[8] + fArray2[15] * fArray[12];
        this.d[13] = fArray2[12] * fArray[1] + fArray2[13] * fArray[5] + fArray2[14] * fArray[9] + fArray2[15] * fArray[13];
        this.d[14] = fArray2[12] * fArray[2] + fArray2[13] * fArray[6] + fArray2[14] * fArray[10] + fArray2[15] * fArray[14];
        this.d[15] = fArray2[12] * fArray[3] + fArray2[13] * fArray[7] + fArray2[14] * fArray[11] + fArray2[15] * fArray[15];
        float[] fArray3 = this.a[0];
        fArray3[0] = this.d[3] - this.d[0];
        fArray3[1] = this.d[7] - this.d[4];
        fArray3[2] = this.d[11] - this.d[8];
        fArray3[3] = this.d[15] - this.d[12];
        this.a(fArray3);
        float[] fArray4 = this.a[1];
        fArray4[0] = this.d[3] + this.d[0];
        fArray4[1] = this.d[7] + this.d[4];
        fArray4[2] = this.d[11] + this.d[8];
        fArray4[3] = this.d[15] + this.d[12];
        this.a(fArray4);
        float[] fArray5 = this.a[2];
        fArray5[0] = this.d[3] + this.d[1];
        fArray5[1] = this.d[7] + this.d[5];
        fArray5[2] = this.d[11] + this.d[9];
        fArray5[3] = this.d[15] + this.d[13];
        this.a(fArray5);
        float[] fArray6 = this.a[3];
        fArray6[0] = this.d[3] - this.d[1];
        fArray6[1] = this.d[7] - this.d[5];
        fArray6[2] = this.d[11] - this.d[9];
        fArray6[3] = this.d[15] - this.d[13];
        this.a(fArray6);
        float[] fArray7 = this.a[4];
        fArray7[0] = this.d[3] - this.d[2];
        fArray7[1] = this.d[7] - this.d[6];
        fArray7[2] = this.d[11] - this.d[10];
        fArray7[3] = this.d[15] - this.d[14];
        this.a(fArray7);
        float[] fArray8 = this.a[5];
        fArray8[0] = this.d[3] + this.d[2];
        fArray8[1] = this.d[7] + this.d[6];
        fArray8[2] = this.d[11] + this.d[10];
        fArray8[3] = this.d[15] + this.d[14];
        this.a(fArray8);
    }
}

