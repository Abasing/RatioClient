/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  alz
 *  amo
 *  avd
 *  ns
 *  org.lwjgl.util.glu.GLU
 */
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import org.lwjgl.util.glu.GLU;

public class auz {
    private static final IntBuffer a = avd.f((int)16);
    private static final FloatBuffer b = avd.h((int)16);
    private static final FloatBuffer c = avd.h((int)16);
    private static final FloatBuffer d = avd.h((int)3);
    private static final aui e = new aui(0.0, 0.0, 0.0);
    private static final aui projectVec = new aui(0.0, 0.0, 0.0);
    private static float f;
    private static float g;
    private static float h;
    private static float i;
    private static float j;

    public static void a(wn wn2, boolean bl2) {
        float f2 = (aF.cFX[0] + aF.cFX[2]) / 2;
        float f3 = (aF.cFX[1] + aF.cFX[3]) / 2;
        a.put(aF.cFX);
        a.rewind();
        GLU.gluUnProject((float)f2, (float)f3, (float)0.0f, (FloatBuffer)aF.getMatrixBuffer(5888), (FloatBuffer)aF.getMatrixBuffer(5889), (IntBuffer)a, (FloatBuffer)d);
        auz.e.a = d.get(0);
        auz.e.b = d.get(1);
        auz.e.c = d.get(2);
        int n2 = bl2 ? 1 : 0;
        float f4 = db.minecraft.getRenderManager().getPlayerViewX();
        float f5 = db.minecraft.getRenderManager().getPlayerViewY();
        f = ns.b((float)(f5 * (float)Math.PI / 180.0f)) * (float)(1 - n2 * 2);
        h = ns.a((float)(f5 * (float)Math.PI / 180.0f)) * (float)(1 - n2 * 2);
        i = -h * ns.a((float)(f4 * (float)Math.PI / 180.0f)) * (float)(1 - n2 * 2);
        j = f * ns.a((float)(f4 * (float)Math.PI / 180.0f)) * (float)(1 - n2 * 2);
        g = ns.b((float)(f4 * (float)Math.PI / 180.0f));
    }

    public static aui a(pk pk2, double d2) {
        double d3 = pk2.p + (pk2.s - pk2.p) * d2;
        double d4 = pk2.q + (pk2.t - pk2.q) * d2;
        double d5 = pk2.r + (pk2.u - pk2.r) * d2;
        double d6 = d3 + auz.e.a;
        double d7 = d4 + auz.e.b;
        double d8 = d5 + auz.e.c;
        return projectVec.set(d6, d7, d8);
    }

    public static afh a(adm adm2, pk pk2, float f2) {
        int n2;
        int n3;
        aui aui2 = auz.a(pk2, f2);
        int n4 = ns.c((double)aui2.a);
        alz alz2 = adm2.getBlockState(n4, n3 = ns.c((double)aui2.b), n2 = ns.c((double)aui2.c));
        afh afh2 = alz2.c();
        if (afh2.t().d()) {
            float f3;
            float f4 = 0.0f;
            if (alz2.c() instanceof ahv) {
                f4 = ahv.b((Integer)alz2.b((amo)ahv.b)) - 0.11111111f;
            }
            if (aui2.b >= (double)(f3 = (float)(n3 + 1) - f4)) {
                afh2 = adm2.getBlockState(n4, n3 + 1, n2).c();
            }
        }
        return afh2;
    }

    public static aui a() {
        return e;
    }

    public static float b() {
        if (ave.A().t.aB == 2) {
            return -f;
        }
        return f;
    }

    public static float c() {
        return g;
    }

    public static float d() {
        if (ave.A().t.aB == 2) {
            return -h;
        }
        return h;
    }

    public static float e() {
        return i;
    }

    public static float f() {
        return j;
    }
}

