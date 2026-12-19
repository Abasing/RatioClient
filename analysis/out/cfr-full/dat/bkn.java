/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  blb
 *  jy
 *  yj
 *  yj$a
 */
import net.badlion.a.G;
import net.badlion.a.R;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.f;

public abstract class bkn<T extends bbo>
implements blb<pr> {
    protected static final jy b = new jy("textures/misc/enchanted_item_glint.png");
    protected T c;
    protected T d;
    private final bjl<?> a;
    private float e = 1.0f;
    private float f = 1.0f;
    private float g = 1.0f;
    private float h = 1.0f;
    private boolean i;
    private static final jy[] ARMOR_TEXTURES = new jy[20];

    public bkn(bjl<?> bjl2) {
        this.a = bjl2;
        this.a();
    }

    public void a(pr pr2, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.a(pr2, f2, f3, f4, f5, f6, f7, f8, 4);
        this.a(pr2, f2, f3, f4, f5, f6, f7, f8, 3);
        this.a(pr2, f2, f3, f4, f5, f6, f7, f8, 2);
        this.a(pr2, f2, f3, f4, f5, f6, f7, f8, 1);
    }

    public boolean b() {
        return G.hasLegacyDamageAnimation();
    }

    private void a(pr pr2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int n2) {
        zx zx2 = this.a(pr2, n2);
        if (zx2 != null && zx2.b() instanceof yj) {
            f f9;
            yj yj2 = (yj)zx2.b();
            T t2 = this.a(n2);
            ((bbo)t2).a(this.a.b());
            ((bbo)t2).a(pr2, f2, f3, f4);
            this.a(t2, n2);
            boolean bl2 = this.b(n2);
            this.a.a(this.a(yj2, bl2));
            switch (yj2.x_()) {
                case a: {
                    int n3 = yj2.b(zx2);
                    float f10 = (float)(n3 >> 16 & 0xFF) / 255.0f;
                    float f11 = (float)(n3 >> 8 & 0xFF) / 255.0f;
                    float f12 = (float)(n3 & 0xFF) / 255.0f;
                    bfl.c(this.f * f10, this.g * f11, this.h * f12, this.e);
                    ((bbo)t2).a(pr2, f2, f3, f5, f6, f7, f8);
                    this.a.a(this.a(yj2, bl2, "overlay"));
                }
                case b: 
                case c: 
                case d: 
                case e: {
                    bfl.c(this.f, this.g, this.h, this.e);
                    ((bbo)t2).a(pr2, f2, f3, f5, f6, f7, f8);
                }
            }
            if (!(this.i || !zx2.w() || Wrapper.getInstance().getActiveModProfile().getEnchantGlint().isDisableAllGlints() || (f9 = db.getInstance().getWrapper().getActiveModProfile().getAnimations()).isEnabled() && !f9.bcI().isFalse() && pr2.au > 0)) {
                this.renderGlint(pr2, t2, f2, f3, f4, f5, f6, f7, f8, zx2);
            }
        }
    }

    public zx a(pr pr2, int n2) {
        return pr2.q(n2 - 1);
    }

    public T a(int n2) {
        return this.b(n2) ? this.c : this.d;
    }

    private boolean b(int n2) {
        return n2 == 2;
    }

    private void renderGlint(pr pr2, T t2, float f2, float f3, float f4, float f5, float f6, float f7, float f8, zx zx2) {
        float f9 = (float)pr2.W + f4;
        this.a.a(b);
        bfl.l();
        bfl.c(514);
        bfl.a(false);
        float f10 = 0.5f;
        bfl.c(f10, f10, f10, 1.0f);
        for (int i2 = 0; i2 < 2; ++i2) {
            bfl.f();
            bfl.b(768, 1);
            R.setGlintColor(zx2);
            bfl.n(5890);
            bfl.D();
            float f11 = 0.33333334f;
            bfl.a(f11, f11, f11);
            bfl.b(30.0f - (float)i2 * 60.0f, 0.0f, 0.0f, 1.0f);
            bfl.b(0.0f, f9 * (0.001f + (float)i2 * 0.003f) * 20.0f, 0.0f);
            bfl.n(5888);
            ((bbo)t2).a(pr2, f2, f3, f5, f6, f7, f8);
        }
        bfl.n(5890);
        bfl.D();
        bfl.n(5888);
        bfl.e();
        bfl.a(true);
        bfl.c(515);
        bfl.k();
    }

    private jy a(yj yj2, boolean bl2) {
        return this.a(yj2, bl2, null);
    }

    private jy a(yj yj2, boolean bl2, String string) {
        jy jy2;
        yj.a a2 = yj2.x_();
        int n2 = 4 * a2.ordinal();
        if (bl2) {
            n2 += 2;
        }
        if (string != null) {
            ++n2;
        }
        if ((jy2 = ARMOR_TEXTURES[n2]) == null) {
            String string2 = "textures/models/armor/" + a2.c() + "_layer_" + (bl2 ? 2 : 1) + (string == null ? "" : "_" + string) + ".png";
            jy2 = bkn.ARMOR_TEXTURES[n2] = new jy(string2);
        }
        return jy2;
    }

    protected abstract void a();

    protected abstract void a(T var1, int var2);

    public jy getArmorResource(pk pk2, zx zx2, int n2, String string) {
        return this.a((yj)zx2.b(), this.b(n2), string);
    }
}

