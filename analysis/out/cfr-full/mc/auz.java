/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.glu.GLU
 */
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public class auz {
    private static final IntBuffer a = avd.f(16);
    private static final FloatBuffer b = avd.h(16);
    private static final FloatBuffer c = avd.h(16);
    private static final FloatBuffer d = avd.h(3);
    private static aui e = new aui(0.0, 0.0, 0.0);
    private static float f;
    private static float g;
    private static float h;
    private static float i;
    private static float j;

    public static void a(wn wn2, boolean bl2) {
        bfl.a(2982, b);
        bfl.a(2983, c);
        GL11.glGetInteger((int)2978, (IntBuffer)a);
        float f2 = (a.get(0) + a.get(2)) / 2;
        cfr_renamed_1 = (a.get(1) + a.get(3)) / 2;
        GLU.gluUnProject((float)f2, (float)cfr_renamed_1, (float)0.0f, (FloatBuffer)b, (FloatBuffer)c, (IntBuffer)a, (FloatBuffer)d);
        e = new aui(d.get(0), d.get(1), d.get(2));
        int cfr_renamed_0 = bl2 ? 1 : 0;
        cfr_renamed_1 = wn2.z;
        cfr_renamed_1 = wn2.y;
        f = ns.b(cfr_renamed_1 * (float)Math.PI / 180.0f) * (float)(1 - cfr_renamed_0 * 2);
        h = ns.a(cfr_renamed_1 * (float)Math.PI / 180.0f) * (float)(1 - cfr_renamed_0 * 2);
        i = -h * ns.a(cfr_renamed_1 * (float)Math.PI / 180.0f) * (float)(1 - cfr_renamed_0 * 2);
        j = f * ns.a(cfr_renamed_1 * (float)Math.PI / 180.0f) * (float)(1 - cfr_renamed_0 * 2);
        g = ns.b(cfr_renamed_1 * (float)Math.PI / 180.0f);
    }

    public static aui a(pk pk2, double d2) {
        cfr_renamed_1 = pk2.p + (pk2.s - pk2.p) * d2;
        cfr_renamed_1 = pk2.q + (pk2.t - pk2.q) * d2;
        cfr_renamed_1 = pk2.r + (pk2.u - pk2.r) * d2;
        cfr_renamed_1 = cfr_renamed_1 + auz.e.a;
        cfr_renamed_1 = cfr_renamed_1 + auz.e.b;
        cfr_renamed_1 = cfr_renamed_1 + auz.e.c;
        return new aui(cfr_renamed_1, cfr_renamed_1, cfr_renamed_1);
    }

    public static afh a(adm adm2, pk pk2, float f2) {
        aui aui2 = auz.a(pk2, f2);
        cj cfr_renamed_0 = new cj(aui2);
        alz cfr_renamed_2 = adm2.p(cfr_renamed_0);
        afh cfr_renamed_4 = cfr_renamed_2.c();
        if (cfr_renamed_4.t().d()) {
            float f3 = 0.0f;
            if (cfr_renamed_2.c() instanceof ahv) {
                f3 = ahv.b(cfr_renamed_2.b(ahv.b)) - 0.11111111f;
            }
            if (aui2.b >= (double)(cfr_renamed_1 = (float)(cfr_renamed_0.o() + 1) - f3)) {
                cfr_renamed_4 = adm2.p(cfr_renamed_0.a()).c();
            }
        }
        return cfr_renamed_4;
    }

    public static aui a() {
        return e;
    }

    public static float b() {
        return f;
    }

    public static float c() {
        return g;
    }

    public static float d() {
        return h;
    }

    public static float e() {
        return i;
    }

    public static float f() {
        return j;
    }
}

