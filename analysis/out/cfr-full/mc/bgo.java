/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.vector.Matrix4f
 *  org.lwjgl.util.vector.ReadableVector3f
 *  org.lwjgl.util.vector.Vector3f
 *  org.lwjgl.util.vector.Vector4f
 */
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.ReadableVector3f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bgo {
    private static final float a = 1.0f / (float)Math.cos(0.3926991f) - 1.0f;
    private static final float b = 1.0f / (float)Math.cos(0.7853981852531433) - 1.0f;

    public bgg a(Vector3f vector3f, Vector3f vector3f2, bgi bgi2, bmi bmi2, cq cq2, bor bor2, bgj bgj2, boolean bl2, boolean bl3) {
        int[] nArray = this.a(bgi2, bmi2, cq2, this.a(vector3f, vector3f2), bor2, bgj2, bl2, bl3);
        cq cfr_renamed_0 = bgo.a(nArray);
        if (bl2) {
            this.a(nArray, cfr_renamed_0, bgi2.e, bmi2);
        }
        if (bgj2 == null) {
            this.a(nArray, cfr_renamed_0);
        }
        return new bgg(nArray, bgi2.c, cfr_renamed_0);
    }

    private int[] a(bgi bgi2, bmi bmi2, cq cq2, float[] fArray, bor bor2, bgj bgj2, boolean bl2, boolean bl3) {
        int[] nArray = new int[28];
        for (int i2 = 0; i2 < 4; ++i2) {
            this.a(nArray, i2, cq2, bgi2, fArray, bmi2, bor2, bgj2, bl2, bl3);
        }
        return nArray;
    }

    private int a(cq cq2) {
        float f2 = this.b(cq2);
        int cfr_renamed_0 = ns.a((int)(f2 * 255.0f), 0, 255);
        return 0xFF000000 | cfr_renamed_0 << 16 | cfr_renamed_0 << 8 | cfr_renamed_0;
    }

    private float b(cq cq2) {
        switch (cq2) {
            case a: {
                return 0.5f;
            }
            case b: {
                return 1.0f;
            }
            case c: 
            case d: {
                return 0.8f;
            }
            case e: 
            case f: {
                return 0.6f;
            }
        }
        return 1.0f;
    }

    private float[] a(Vector3f vector3f, Vector3f vector3f2) {
        float[] fArray = new float[cq.values().length];
        fArray[bfj.a.f] = vector3f.x / 16.0f;
        fArray[bfj.a.e] = vector3f.y / 16.0f;
        fArray[bfj.a.d] = vector3f.z / 16.0f;
        fArray[bfj.a.c] = vector3f2.x / 16.0f;
        fArray[bfj.a.b] = vector3f2.y / 16.0f;
        fArray[bfj.a.a] = vector3f2.z / 16.0f;
        return fArray;
    }

    private void a(int[] nArray, int n2, cq cq2, bgi bgi2, float[] fArray, bmi bmi2, bor bor2, bgj bgj2, boolean bl2, boolean bl3) {
        cq cq3 = bor2.a(cq2);
        int cfr_renamed_0 = bl3 ? this.a(cq3) : -1;
        bfj.b cfr_renamed_2 = bfj.a(cq2).a(n2);
        Vector3f cfr_renamed_4 = new Vector3f(fArray[cfr_renamed_2.a], fArray[cfr_renamed_2.b], fArray[cfr_renamed_2.c]);
        this.a(cfr_renamed_4, bgj2);
        int cfr_renamed_5 = this.a(cfr_renamed_4, cq2, n2, bor2, bl2);
        this.a(nArray, cfr_renamed_5, n2, cfr_renamed_4, cfr_renamed_0, bmi2, bgi2.e);
    }

    private void a(int[] nArray, int n2, int n3, Vector3f vector3f, int n4, bmi bmi2, bgk bgk2) {
        int n5 = n2 * 7;
        nArray[n5] = Float.floatToRawIntBits(vector3f.x);
        nArray[n5 + 1] = Float.floatToRawIntBits(vector3f.y);
        nArray[n5 + 2] = Float.floatToRawIntBits(vector3f.z);
        nArray[n5 + 3] = n4;
        nArray[n5 + 4] = Float.floatToRawIntBits(bmi2.a(bgk2.a(n3)));
        nArray[n5 + 4 + 1] = Float.floatToRawIntBits(bmi2.b(bgk2.b(n3)));
    }

    private void a(Vector3f vector3f, bgj bgj2) {
        if (bgj2 == null) {
            return;
        }
        Matrix4f matrix4f = this.a();
        Vector3f cfr_renamed_0 = new Vector3f(0.0f, 0.0f, 0.0f);
        switch (bgj2.b) {
            case a: {
                Matrix4f.rotate((float)(bgj2.c * ((float)Math.PI / 180)), (Vector3f)new Vector3f(1.0f, 0.0f, 0.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                cfr_renamed_0.set(0.0f, 1.0f, 1.0f);
                break;
            }
            case b: {
                Matrix4f.rotate((float)(bgj2.c * ((float)Math.PI / 180)), (Vector3f)new Vector3f(0.0f, 1.0f, 0.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                cfr_renamed_0.set(1.0f, 0.0f, 1.0f);
                break;
            }
            case c: {
                Matrix4f.rotate((float)(bgj2.c * ((float)Math.PI / 180)), (Vector3f)new Vector3f(0.0f, 0.0f, 1.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                cfr_renamed_0.set(1.0f, 1.0f, 0.0f);
            }
        }
        if (bgj2.d) {
            if (Math.abs(bgj2.c) == 22.5f) {
                cfr_renamed_0.scale(a);
            } else {
                cfr_renamed_0.scale(b);
            }
            Vector3f.add((Vector3f)cfr_renamed_0, (Vector3f)new Vector3f(1.0f, 1.0f, 1.0f), (Vector3f)cfr_renamed_0);
        } else {
            cfr_renamed_0.set(1.0f, 1.0f, 1.0f);
        }
        this.a(vector3f, new Vector3f((ReadableVector3f)bgj2.a), matrix4f, cfr_renamed_0);
    }

    public int a(Vector3f vector3f, cq cq2, int n2, bor bor2, boolean bl2) {
        if (bor2 == bor.a) {
            return n2;
        }
        this.a(vector3f, new Vector3f(0.5f, 0.5f, 0.5f), bor2.a(), new Vector3f(1.0f, 1.0f, 1.0f));
        return bor2.a(cq2, n2);
    }

    private void a(Vector3f vector3f, Vector3f vector3f2, Matrix4f matrix4f, Vector3f vector3f3) {
        Vector4f vector4f = new Vector4f(vector3f.x - vector3f2.x, vector3f.y - vector3f2.y, vector3f.z - vector3f2.z, 1.0f);
        Matrix4f.transform((Matrix4f)matrix4f, (Vector4f)vector4f, (Vector4f)vector4f);
        vector4f.x *= vector3f3.x;
        vector4f.y *= vector3f3.y;
        vector4f.z *= vector3f3.z;
        vector3f.set(vector4f.x + vector3f2.x, vector4f.y + vector3f2.y, vector4f.z + vector3f2.z);
    }

    private Matrix4f a() {
        Matrix4f matrix4f = new Matrix4f();
        matrix4f.setIdentity();
        return matrix4f;
    }

    public static cq a(int[] nArray) {
        Vector3f vector3f = new Vector3f(Float.intBitsToFloat(nArray[0]), Float.intBitsToFloat(nArray[1]), Float.intBitsToFloat(nArray[2]));
        cfr_renamed_1 = new Vector3f(Float.intBitsToFloat(nArray[7]), Float.intBitsToFloat(nArray[8]), Float.intBitsToFloat(nArray[9]));
        cfr_renamed_1 = new Vector3f(Float.intBitsToFloat(nArray[14]), Float.intBitsToFloat(nArray[15]), Float.intBitsToFloat(nArray[16]));
        cfr_renamed_1 = new Vector3f();
        cfr_renamed_1 = new Vector3f();
        cfr_renamed_1 = new Vector3f();
        Vector3f.sub((Vector3f)vector3f, (Vector3f)cfr_renamed_1, (Vector3f)cfr_renamed_1);
        Vector3f.sub((Vector3f)cfr_renamed_1, (Vector3f)cfr_renamed_1, (Vector3f)cfr_renamed_1);
        Vector3f.cross((Vector3f)cfr_renamed_1, (Vector3f)cfr_renamed_1, (Vector3f)cfr_renamed_1);
        float cfr_renamed_0 = (float)Math.sqrt(cfr_renamed_1.x * cfr_renamed_1.x + cfr_renamed_1.y * cfr_renamed_1.y + cfr_renamed_1.z * cfr_renamed_1.z);
        cfr_renamed_1.x /= cfr_renamed_0;
        cfr_renamed_1.y /= cfr_renamed_0;
        cfr_renamed_1.z /= cfr_renamed_0;
        cq cfr_renamed_2 = null;
        float cfr_renamed_4 = 0.0f;
        for (cq cq2 : cq.values()) {
            df df2 = cq2.m();
            Vector3f cfr_renamed_5 = new Vector3f((float)df2.n(), (float)df2.o(), (float)df2.p());
            float cfr_renamed_6 = Vector3f.dot((Vector3f)cfr_renamed_1, (Vector3f)cfr_renamed_5);
            if (!(cfr_renamed_6 >= 0.0f) || !(cfr_renamed_6 > cfr_renamed_4)) continue;
            cfr_renamed_4 = cfr_renamed_6;
            cfr_renamed_2 = cq2;
        }
        if (cfr_renamed_2 == null) {
            return cq.b;
        }
        return cfr_renamed_2;
    }

    public void a(int[] nArray, cq cq2, bgk bgk2, bmi bmi2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            this.a(i2, nArray, cq2, bgk2, bmi2);
        }
    }

    private void a(int[] nArray, cq cq22) {
        cq cq22;
        int[] nArray2 = new int[nArray.length];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        float[] cfr_renamed_0 = new float[cq.values().length];
        cfr_renamed_0[bfj.a.f] = 999.0f;
        cfr_renamed_0[bfj.a.e] = 999.0f;
        cfr_renamed_0[bfj.a.d] = 999.0f;
        cfr_renamed_0[bfj.a.c] = -999.0f;
        cfr_renamed_0[bfj.a.b] = -999.0f;
        cfr_renamed_0[bfj.a.a] = -999.0f;
        for (int i2 = 0; i2 < 4; ++i2) {
            i3 = 7 * i2;
            float f2 = Float.intBitsToFloat(nArray2[i3]);
            cfr_renamed_1 = Float.intBitsToFloat(nArray2[i3 + 1]);
            cfr_renamed_4 = Float.intBitsToFloat(nArray2[i3 + 2]);
            if (f2 < cfr_renamed_0[bfj.a.f]) {
                cfr_renamed_0[bfj.a.f] = f2;
            }
            if (cfr_renamed_1 < cfr_renamed_0[bfj.a.e]) {
                cfr_renamed_0[bfj.a.e] = cfr_renamed_1;
            }
            if (cfr_renamed_4 < cfr_renamed_0[bfj.a.d]) {
                cfr_renamed_0[bfj.a.d] = cfr_renamed_4;
            }
            if (f2 > cfr_renamed_0[bfj.a.c]) {
                cfr_renamed_0[bfj.a.c] = f2;
            }
            if (cfr_renamed_1 > cfr_renamed_0[bfj.a.b]) {
                cfr_renamed_0[bfj.a.b] = cfr_renamed_1;
            }
            if (!(cfr_renamed_4 > cfr_renamed_0[bfj.a.a])) continue;
            cfr_renamed_0[bfj.a.a] = cfr_renamed_4;
        }
        bfj cfr_renamed_2 = bfj.a(cq22);
        for (int i3 = 0; i3 < 4; ++i3) {
            cfr_renamed_1 = 7 * i3;
            bfj.b b2 = cfr_renamed_2.a(i3);
            float cfr_renamed_4 = cfr_renamed_0[b2.a];
            float cfr_renamed_5 = cfr_renamed_0[b2.b];
            float cfr_renamed_6 = cfr_renamed_0[b2.c];
            nArray[cfr_renamed_1] = Float.floatToRawIntBits(cfr_renamed_4);
            nArray[cfr_renamed_1 + 1] = Float.floatToRawIntBits(cfr_renamed_5);
            nArray[cfr_renamed_1 + 2] = Float.floatToRawIntBits(cfr_renamed_6);
            for (int i4 = 0; i4 < 4; ++i4) {
                cfr_renamed_1 = 7 * i4;
                float f3 = Float.intBitsToFloat(nArray2[cfr_renamed_1]);
                cfr_renamed_1 = Float.intBitsToFloat(nArray2[cfr_renamed_1 + 1]);
                cfr_renamed_1 = Float.intBitsToFloat(nArray2[cfr_renamed_1 + 2]);
                if (!ns.a(cfr_renamed_4, f3) || !ns.a(cfr_renamed_5, cfr_renamed_1) || !ns.a(cfr_renamed_6, cfr_renamed_1)) continue;
                nArray[cfr_renamed_1 + 4] = nArray2[cfr_renamed_1 + 4];
                nArray[cfr_renamed_1 + 4 + 1] = nArray2[cfr_renamed_1 + 4 + 1];
            }
        }
    }

    private void a(int n2, int[] nArray, cq cq2, bgk bgk2, bmi bmi2) {
        int n3 = 7 * n2;
        float cfr_renamed_0 = Float.intBitsToFloat(nArray[n3]);
        float cfr_renamed_2 = Float.intBitsToFloat(nArray[n3 + 1]);
        float cfr_renamed_4 = Float.intBitsToFloat(nArray[n3 + 2]);
        if (cfr_renamed_0 < -0.1f || cfr_renamed_0 >= 1.1f) {
            cfr_renamed_0 -= (float)ns.d(cfr_renamed_0);
        }
        if (cfr_renamed_2 < -0.1f || cfr_renamed_2 >= 1.1f) {
            cfr_renamed_2 -= (float)ns.d(cfr_renamed_2);
        }
        if (cfr_renamed_4 < -0.1f || cfr_renamed_4 >= 1.1f) {
            cfr_renamed_4 -= (float)ns.d(cfr_renamed_4);
        }
        float cfr_renamed_5 = 0.0f;
        float cfr_renamed_6 = 0.0f;
        switch (cq2) {
            case a: {
                cfr_renamed_5 = cfr_renamed_0 * 16.0f;
                cfr_renamed_6 = (1.0f - cfr_renamed_4) * 16.0f;
                break;
            }
            case b: {
                cfr_renamed_5 = cfr_renamed_0 * 16.0f;
                cfr_renamed_6 = cfr_renamed_4 * 16.0f;
                break;
            }
            case c: {
                cfr_renamed_5 = (1.0f - cfr_renamed_0) * 16.0f;
                cfr_renamed_6 = (1.0f - cfr_renamed_2) * 16.0f;
                break;
            }
            case d: {
                cfr_renamed_5 = cfr_renamed_0 * 16.0f;
                cfr_renamed_6 = (1.0f - cfr_renamed_2) * 16.0f;
                break;
            }
            case e: {
                cfr_renamed_5 = cfr_renamed_4 * 16.0f;
                cfr_renamed_6 = (1.0f - cfr_renamed_2) * 16.0f;
                break;
            }
            case f: {
                cfr_renamed_5 = (1.0f - cfr_renamed_4) * 16.0f;
                cfr_renamed_6 = (1.0f - cfr_renamed_2) * 16.0f;
            }
        }
        cfr_renamed_1 = bgk2.c(n2) * 7;
        nArray[cfr_renamed_1 + 4] = Float.floatToRawIntBits(bmi2.a(cfr_renamed_5));
        nArray[cfr_renamed_1 + 4 + 1] = Float.floatToRawIntBits(bmi2.b(cfr_renamed_6));
    }
}

