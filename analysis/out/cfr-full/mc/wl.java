/*
 * Decompiled with CFR 0.152.
 */
public class wl {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    private float f = 0.05f;
    private float g = 0.1f;

    public void a(dn dn2) {
        cfr_renamed_1 = new dn();
        cfr_renamed_1.a("invulnerable", this.a);
        cfr_renamed_1.a("flying", this.b);
        cfr_renamed_1.a("mayfly", this.c);
        cfr_renamed_1.a("instabuild", this.d);
        cfr_renamed_1.a("mayBuild", this.e);
        cfr_renamed_1.a("flySpeed", this.f);
        cfr_renamed_1.a("walkSpeed", this.g);
        dn2.a("abilities", cfr_renamed_1);
    }

    public void b(dn dn2) {
        if (dn2.b("abilities", 10)) {
            cfr_renamed_1 = dn2.m("abilities");
            this.a = cfr_renamed_1.n("invulnerable");
            this.b = cfr_renamed_1.n("flying");
            this.c = cfr_renamed_1.n("mayfly");
            this.d = cfr_renamed_1.n("instabuild");
            if (cfr_renamed_1.b("flySpeed", 99)) {
                this.f = cfr_renamed_1.h("flySpeed");
                this.g = cfr_renamed_1.h("walkSpeed");
            }
            if (cfr_renamed_1.b("mayBuild", 1)) {
                this.e = cfr_renamed_1.n("mayBuild");
            }
        }
    }

    public float a() {
        return this.f;
    }

    public void a(float f2) {
        this.f = f2;
    }

    public float b() {
        return this.g;
    }

    public void b(float f2) {
        this.g = f2;
    }
}

