/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  awd$a
 *  awx
 *  awy
 *  bnq
 *  jy
 */
import java.util.List;

public abstract class azp
implements awd.a {
    private static final jy c = new jy("textures/gui/resource_packs.png");
    public static final eu d = new fb("resourcePack.incompatible", new Object[0]);
    public static final eu e = new fb("resourcePack.incompatible.old", new Object[0]);
    public static final eu f = new fb("resourcePack.incompatible.new", new Object[0]);
    protected final ave a;
    protected final azo b;

    public azp(azo azo2) {
        this.b = azo2;
        this.a = ave.A();
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, boolean bl2) {
        int n9;
        int n10 = this.a();
        if (n10 != 1) {
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            avp.a(n3 - 1, n4 - 1, n3 + n5 - 9, n4 + n6 + 1, -8978432);
        }
        this.d();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        avp.a(n3, n4, 0.0f, 0.0f, 32, 32, 32.0f, 32.0f);
        String string = this.c();
        String string2 = this.b();
        if ((this.a.t.A || bl2) && this.e()) {
            this.a.P().a(c);
            avp.a(n3, n4, n3 + 32, n4 + 32, -1601138544);
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            n9 = n7 - n3;
            int n11 = n8 - n4;
            if (n10 < 1) {
                string = d.d();
                string2 = e.d();
            } else if (n10 > 1) {
                string = d.d();
                string2 = f.d();
            }
            if (this.f()) {
                if (n9 < 32) {
                    avp.a(n3, n4, 0.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                } else {
                    avp.a(n3, n4, 0.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                }
            } else {
                if (this.g()) {
                    if (n9 < 16) {
                        avp.a(n3, n4, 32.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                    } else {
                        avp.a(n3, n4, 32.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                    }
                }
                if (this.h()) {
                    if (n9 < 32 && n9 > 16 && n11 < 16) {
                        avp.a(n3, n4, 96.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                    } else {
                        avp.a(n3, n4, 96.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                    }
                }
                if (this.i()) {
                    if (n9 < 32 && n9 > 16 && n11 > 16) {
                        avp.a(n3, n4, 64.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                    } else {
                        avp.a(n3, n4, 64.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                    }
                }
            }
        }
        if ((n9 = this.a.k.a(string)) > 157) {
            string = this.a.k.a(string, 157 - this.a.k.a("...")) + "...";
        }
        this.a.k.a(string, (float)(n3 + 32 + 2), (float)(n4 + 1), 0xFFFFFF);
        List<String> list = this.a.k.c(string2, 157);
        for (int i2 = 0; i2 < 2 && i2 < list.size(); ++i2) {
            this.a.k.a(list.get(i2), (float)(n3 + 32 + 2), (float)(n4 + 12 + 10 * i2), 0x808080);
        }
    }

    protected abstract int a();

    protected abstract String b();

    protected abstract String c();

    protected abstract void d();

    protected boolean e() {
        return true;
    }

    protected boolean f() {
        return !this.b.a(this);
    }

    protected boolean g() {
        return this.b.a(this);
    }

    protected boolean h() {
        List<azp> list = this.b.b(this);
        int n2 = list.indexOf(this);
        return n2 > 0 && list.get(n2 - 1).e();
    }

    protected boolean i() {
        List<azp> list = this.b.b(this);
        int n2 = list.indexOf(this);
        return n2 >= 0 && n2 < list.size() - 1 && list.get(n2 + 1).e();
    }

    public boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
        if (this.e() && n6 <= 32) {
            if (this.f()) {
                this.b.g();
                int n8 = this.a();
                if (n8 != 1) {
                    String string = bnq.a((String)"resourcePack.incompatible.confirm.title", (Object[])new Object[0]);
                    String string2 = bnq.a((String)("resourcePack.incompatible.confirm." + (n8 > 1 ? "new" : "old")), (Object[])new Object[0]);
                    this.a.a((axu)new awy(new awx(){

                        public void a(boolean bl2, int n2) {
                            List<azp> list = azp.this.b.b(azp.this);
                            azp.this.a.a(azp.this.b);
                            if (bl2) {
                                list.remove(azp.this);
                                azp.this.b.f().add(0, azp.this);
                            }
                        }
                    }, string, string2, 0));
                } else {
                    this.b.b(this).remove(this);
                    this.b.f().add(0, this);
                }
                return true;
            }
            if (n6 < 16 && this.g()) {
                this.b.b(this).remove(this);
                this.b.a().add(0, this);
                this.b.g();
                return true;
            }
            if (n6 > 16 && n7 < 16 && this.h()) {
                List<azp> list = this.b.b(this);
                int n9 = list.indexOf(this);
                list.remove(this);
                list.add(n9 - 1, this);
                this.b.g();
                return true;
            }
            if (n6 > 16 && n7 > 16 && this.i()) {
                List<azp> list = this.b.b(this);
                int n10 = list.indexOf(this);
                list.remove(this);
                list.add(n10 + 1, this);
                this.b.g();
                return true;
            }
        }
        return false;
    }

    public void a(int n2, int n3, int n4) {
    }

    public void b(int n2, int n3, int n4, int n5, int n6, int n7) {
    }
}

