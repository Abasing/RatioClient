/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bgr$b
 *  blb
 *  yo
 *  zy
 */
public class bky
implements blb<pr> {
    public final bjl<?> a;

    public bky(bjl<?> bjl2) {
        this.a = bjl2;
    }

    public void a(pr pr2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        zx zx2 = pr2.bA();
        if (zx2 != null) {
            bfl.E();
            if (this.a.b().r) {
                float f9 = 0.5f;
                bfl.b(0.0f, 0.625f, 0.0f);
                bfl.b(-20.0f, -1.0f, 0.0f, 0.0f);
                bfl.a(f9, f9, f9);
            }
            ((bbj)this.a.b()).a(0.0625f);
            bfl.b(-0.0625f, 0.4375f, 0.0625f);
            if (pr2 instanceof wn && ((wn)pr2).bG != null) {
                zx2 = new zx(zy.aR, 0);
            }
            zw zw2 = zx2.b();
            ave ave2 = ave.A();
            if (zw2 instanceof yo && afh.a(zw2).b() == 2) {
                bfl.b(0.0f, 0.1875f, -0.3125f);
                bfl.b(20.0f, 1.0f, 0.0f, 0.0f);
                bfl.b(45.0f, 0.0f, 1.0f, 0.0f);
                float f10 = 0.375f;
                bfl.a(-f10, -f10, f10);
            }
            if (pr2.av()) {
                bfl.b(0.0f, 0.203125f, 0.0f);
            }
            ave2.ah().a(pr2, zx2, bgr.b.b);
            bfl.F();
        }
    }

    public boolean b() {
        return false;
    }
}

