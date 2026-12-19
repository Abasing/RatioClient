/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bfj
 *  bfj$a
 *  bfj$b
 *  bgg
 *  bgi
 *  bgj
 *  bgk
 *  bor
 *  df
 *  ns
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
        cq cq3 = bgo.a(nArray);
        if (bl2) {
            this.a(nArray, cq3, bgi2.e, bmi2);
        }
        if (bgj2 == null) {
            this.a(nArray, cq3);
        }
        return new bgg(nArray, bgi2.c, cq3);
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
        int n2 = ns.a((int)((int)(f2 * 255.0f)), (int)0, (int)255);
        return 0xFF000000 | n2 << 16 | n2 << 8 | n2;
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
        float[] fArray = new float[cq.n.length];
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
        int n3 = bl3 ? this.a(cq3) : -1;
        bfj.b b2 = bfj.a((cq)cq2).a(n2);
        Vector3f vector3f = new Vector3f(fArray[b2.a], fArray[b2.b], fArray[b2.c]);
        this.a(vector3f, bgj2);
        int n4 = this.a(vector3f, cq2, n2, bor2, bl2);
        this.a(nArray, n4, n2, vector3f, n3, bmi2, bgi2.e);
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
        if (bgj2 != null) {
            Matrix4f matrix4f = this.a();
            Vector3f vector3f2 = new Vector3f(0.0f, 0.0f, 0.0f);
            switch (bgj2.b) {
                case a: {
                    Matrix4f.rotate((float)(bgj2.c * ((float)Math.PI / 180)), (Vector3f)new Vector3f(1.0f, 0.0f, 0.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                    vector3f2.set(0.0f, 1.0f, 1.0f);
                    break;
                }
                case b: {
                    Matrix4f.rotate((float)(bgj2.c * ((float)Math.PI / 180)), (Vector3f)new Vector3f(0.0f, 1.0f, 0.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                    vector3f2.set(1.0f, 0.0f, 1.0f);
                    break;
                }
                case c: {
                    Matrix4f.rotate((float)(bgj2.c * ((float)Math.PI / 180)), (Vector3f)new Vector3f(0.0f, 0.0f, 1.0f), (Matrix4f)matrix4f, (Matrix4f)matrix4f);
                    vector3f2.set(1.0f, 1.0f, 0.0f);
                }
            }
            if (bgj2.d) {
                if (Math.abs(bgj2.c) == 22.5f) {
                    vector3f2.scale(a);
                } else {
                    vector3f2.scale(b);
                }
                Vector3f.add((Vector3f)vector3f2, (Vector3f)new Vector3f(1.0f, 1.0f, 1.0f), (Vector3f)vector3f2);
            } else {
                vector3f2.set(1.0f, 1.0f, 1.0f);
            }
            this.a(vector3f, new Vector3f((ReadableVector3f)bgj2.a), matrix4f, vector3f2);
        }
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
        Vector3f vector3f2 = new Vector3f(Float.intBitsToFloat(nArray[7]), Float.intBitsToFloat(nArray[8]), Float.intBitsToFloat(nArray[9]));
        Vector3f vector3f3 = new Vector3f(Float.intBitsToFloat(nArray[14]), Float.intBitsToFloat(nArray[15]), Float.intBitsToFloat(nArray[16]));
        Vector3f vector3f4 = new Vector3f();
        Vector3f vector3f5 = new Vector3f();
        Vector3f vector3f6 = new Vector3f();
        Vector3f.sub((Vector3f)vector3f, (Vector3f)vector3f2, (Vector3f)vector3f4);
        Vector3f.sub((Vector3f)vector3f3, (Vector3f)vector3f2, (Vector3f)vector3f5);
        Vector3f.cross((Vector3f)vector3f5, (Vector3f)vector3f4, (Vector3f)vector3f6);
        float f2 = (float)Math.sqrt(vector3f6.x * vector3f6.x + vector3f6.y * vector3f6.y + vector3f6.z * vector3f6.z);
        vector3f6.x /= f2;
        vector3f6.y /= f2;
        vector3f6.z /= f2;
        cq cq2 = null;
        float f3 = 0.0f;
        for (cq cq3 : cq.n) {
            df df2 = cq3.m();
            Vector3f vector3f7 = new Vector3f((float)df2.n(), (float)df2.o(), (float)df2.p());
            float f4 = Vector3f.dot((Vector3f)vector3f6, (Vector3f)vector3f7);
            if (!(f4 >= 0.0f) || !(f4 > f3)) continue;
            f3 = f4;
            cq2 = cq3;
        }
        if (cq2 == null) {
            return cq.b;
        }
        return cq2;
    }

    public void a(int[] nArray, cq cq2, bgk bgk2, bmi bmi2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            this.a(i2, nArray, cq2, bgk2, bmi2);
        }
    }

    private void a(int[] nArray, cq cq2) {
        float f2;
        int n2;
        int[] nArray2 = new int[nArray.length];
        System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
        float[] fArray = new float[cq.n.length];
        fArray[bfj.a.f] = 999.0f;
        fArray[bfj.a.e] = 999.0f;
        fArray[bfj.a.d] = 999.0f;
        fArray[bfj.a.c] = -999.0f;
        fArray[bfj.a.b] = -999.0f;
        fArray[bfj.a.a] = -999.0f;
        for (int i2 = 0; i2 < 4; ++i2) {
            n2 = 7 * i2;
            float f3 = Float.intBitsToFloat(nArray2[n2]);
            float f4 = Float.intBitsToFloat(nArray2[n2 + 1]);
            f2 = Float.intBitsToFloat(nArray2[n2 + 2]);
            if (f3 < fArray[bfj.a.f]) {
                fArray[bfj.a.f] = f3;
            }
            if (f4 < fArray[bfj.a.e]) {
                fArray[bfj.a.e] = f4;
            }
            if (f2 < fArray[bfj.a.d]) {
                fArray[bfj.a.d] = f2;
            }
            if (f3 > fArray[bfj.a.c]) {
                fArray[bfj.a.c] = f3;
            }
            if (f4 > fArray[bfj.a.b]) {
                fArray[bfj.a.b] = f4;
            }
            if (!(f2 > fArray[bfj.a.a])) continue;
            fArray[bfj.a.a] = f2;
        }
        bfj bfj2 = bfj.a((cq)cq2);
        for (n2 = 0; n2 < 4; ++n2) {
            int n3 = 7 * n2;
            bfj.b b2 = bfj2.a(n2);
            f2 = fArray[b2.a];
            float f5 = fArray[b2.b];
            float f6 = fArray[b2.c];
            nArray[n3] = Float.floatToRawIntBits(f2);
            nArray[n3 + 1] = Float.floatToRawIntBits(f5);
            nArray[n3 + 2] = Float.floatToRawIntBits(f6);
            for (int i3 = 0; i3 < 4; ++i3) {
                int n4 = 7 * i3;
                float f7 = Float.intBitsToFloat(nArray2[n4]);
                float f8 = Float.intBitsToFloat(nArray2[n4 + 1]);
                float f9 = Float.intBitsToFloat(nArray2[n4 + 2]);
                if (!ns.a((float)f2, (float)f7) || !ns.a((float)f5, (float)f8) || !ns.a((float)f6, (float)f9)) continue;
                nArray[n3 + 4] = nArray2[n4 + 4];
                nArray[n3 + 4 + 1] = nArray2[n4 + 4 + 1];
            }
        }
    }

    private void a(int n2, int[] nArray, cq cq2, bgk bgk2, bmi bmi2) {
        int n3 = 7 * n2;
        float f2 = Float.intBitsToFloat(nArray[n3]);
        float f3 = Float.intBitsToFloat(nArray[n3 + 1]);
        float f4 = Float.intBitsToFloat(nArray[n3 + 2]);
        if (f2 < -0.1f || f2 >= 1.1f) {
            f2 -= (float)ns.d((float)f2);
        }
        if (f3 < -0.1f || f3 >= 1.1f) {
            f3 -= (float)ns.d((float)f3);
        }
        if (f4 < -0.1f || f4 >= 1.1f) {
            f4 -= (float)ns.d((float)f4);
        }
        float f5 = 0.0f;
        float f6 = 0.0f;
        switch (cq2) {
            case a: {
                f5 = f2 * 16.0f;
                f6 = (1.0f - f4) * 16.0f;
                break;
            }
            case b: {
                f5 = f2 * 16.0f;
                f6 = f4 * 16.0f;
                break;
            }
            case c: {
                f5 = (1.0f - f2) * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
                break;
            }
            case d: {
                f5 = f2 * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
                break;
            }
            case e: {
                f5 = f4 * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
                break;
            }
            case f: {
                f5 = (1.0f - f4) * 16.0f;
                f6 = (1.0f - f3) * 16.0f;
            }
        }
        int n4 = bgk2.c(n2) * 7;
        nArray[n4 + 4] = Float.floatToRawIntBits(bmi2.a(f5));
        nArray[n4 + 4 + 1] = Float.floatToRawIntBits(bmi2.b(f6));
    }
}

