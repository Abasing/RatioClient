/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  cj
 *  com.google.common.collect.Lists
 *  cy
 *  du
 *  eb
 *  nx
 *  oa
 *  oa$a
 *  pm
 *  ps
 *  pu
 *  va$a
 */
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.badlion.a.db;

public abstract class add {
    private int a = 20;
    private String b = "Pig";
    private final List<a> c = Lists.newArrayList();
    private a d;
    private double e;
    private double f;
    private int g = 200;
    private int h = 800;
    private int i = 4;
    private pk j;
    private int k = 6;
    private int l = 16;
    private int m = 4;

    private String f() {
        if (this.i() == null) {
            if (this.b != null && this.b.equals("Minecart")) {
                this.b = "MinecartRideable";
            }
            return this.b;
        }
        return this.i().d;
    }

    public void a(String string) {
        this.b = string;
    }

    private boolean g() {
        cj cj2 = this.b();
        return this.a().b((double)cj2.n() + 0.5, (double)cj2.o() + 0.5, (double)cj2.p() + 0.5, (double)this.l);
    }

    public void c() {
        if (this.g()) {
            cj cj2 = this.b();
            if (this.a().D) {
                if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSpawnerParticles().booleanValue()) {
                    double d2 = (float)cj2.n() + this.a().s.nextFloat();
                    double d3 = (float)cj2.o() + this.a().s.nextFloat();
                    double d4 = (float)cj2.p() + this.a().s.nextFloat();
                    this.a().a(cy.l, d2, d3, d4, 0.0, 0.0, 0.0, new int[0]);
                    this.a().a(cy.A, d2, d3, d4, 0.0, 0.0, 0.0, new int[0]);
                }
                if (this.a > 0) {
                    --this.a;
                }
                this.f = this.e;
                this.e = (this.e + (double)(1000.0f / ((float)this.a + 200.0f))) % 360.0;
            } else {
                if (this.a == -1) {
                    this.h();
                }
                if (this.a > 0) {
                    --this.a;
                    return;
                }
                boolean bl2 = false;
                for (int i2 = 0; i2 < this.i; ++i2) {
                    pk pk2 = pm.a((String)this.f(), (adm)this.a());
                    if (pk2 == null) {
                        return;
                    }
                    int n2 = this.a().a(pk2.getClass(), new aug(cj2.n(), cj2.o(), cj2.p(), cj2.n() + 1, cj2.o() + 1, cj2.p() + 1).b(this.m, this.m, this.m)).size();
                    if (n2 >= this.k) {
                        this.h();
                        return;
                    }
                    double d5 = (double)cj2.n() + (this.a().s.nextDouble() - this.a().s.nextDouble()) * (double)this.m + 0.5;
                    double d6 = cj2.o() + this.a().s.nextInt(3) - 1;
                    double d7 = (double)cj2.p() + (this.a().s.nextDouble() - this.a().s.nextDouble()) * (double)this.m + 0.5;
                    ps ps2 = pk2 instanceof ps ? (ps)pk2 : null;
                    pk2.b(d5, d6, d7, this.a().s.nextFloat() * 360.0f, 0.0f);
                    if (ps2 != null && (!ps2.bR() || !ps2.bS())) continue;
                    this.a(pk2, true);
                    if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSpawnerParticles().booleanValue()) {
                        this.a().b(2004, cj2, 0);
                    }
                    if (ps2 != null) {
                        ps2.y();
                    }
                    bl2 = true;
                }
                if (bl2) {
                    this.h();
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private pk a(pk pk2, boolean bl2) {
        if (this.i() != null) {
            Object object;
            Object object3 = new dn();
            pk2.d((dn)((Object)object3));
            for (String object22 : this.i().c.c()) {
                object = this.i().c.a(object22);
                object3.a(object22, object.b());
            }
            pk2.f((dn)((Object)object3));
            if (pk2.o != null && bl2) {
                pk2.o.d(pk2);
            }
            pk pk3 = pk2;
            while (object3.b("Riding", 10)) {
                Object object4 = object3.m("Riding");
                object = pm.a((String)((dn)((Object)object4)).j("id"), (adm)pk2.o);
                if (object != null) {
                    void var5_7;
                    dn dn2 = new dn();
                    ((pk)object).d(dn2);
                    for (String string : ((dn)((Object)object4)).c()) {
                        eb eb2 = ((dn)((Object)object4)).a(string);
                        dn2.a(string, eb2.b());
                    }
                    ((pk)object).f(dn2);
                    ((pk)object).b(var5_7.s, var5_7.t, var5_7.u, var5_7.y, var5_7.z);
                    if (pk2.o != null && bl2) {
                        pk2.o.d((pk)object);
                    }
                    var5_7.a((pk)object);
                }
                Object object2 = object;
                object3 = object4;
            }
        } else if (pk2 instanceof pr && pk2.o != null && bl2) {
            if (pk2 instanceof ps) {
                ((ps)pk2).a(pk2.o.E(new cj(pk2)), (pu)null);
            }
            pk2.o.d(pk2);
        }
        return pk2;
    }

    private void h() {
        if (this.h <= this.g) {
            this.a = this.g;
        } else {
            int n2 = this.h - this.g;
            this.a = this.g + this.a().s.nextInt(n2);
        }
        if (this.c.size() > 0) {
            this.a((a)oa.a((Random)this.a().s, this.c));
        }
        this.a(1);
    }

    public void a(dn dn2) {
        this.b = dn2.j("EntityId");
        this.a = dn2.e("Delay");
        this.c.clear();
        if (dn2.b("SpawnPotentials", 9)) {
            du du2 = dn2.c("SpawnPotentials", 10);
            for (int i2 = 0; i2 < du2.c(); ++i2) {
                this.c.add(new a(du2.b(i2)));
            }
        }
        if (dn2.b("SpawnData", 10)) {
            this.a(new a(dn2.m("SpawnData"), this.b));
        } else {
            this.a((a)null);
        }
        if (dn2.b("MinSpawnDelay", 99)) {
            this.g = dn2.e("MinSpawnDelay");
            this.h = dn2.e("MaxSpawnDelay");
            this.i = dn2.e("SpawnCount");
        }
        if (dn2.b("MaxNearbyEntities", 99)) {
            this.k = dn2.e("MaxNearbyEntities");
            this.l = dn2.e("RequiredPlayerRange");
        }
        if (dn2.b("SpawnRange", 99)) {
            this.m = dn2.e("SpawnRange");
        }
        if (this.a() != null) {
            this.j = null;
        }
    }

    public void b(dn dn2) {
        String string = this.f();
        if (!nx.b((String)string)) {
            dn2.a("EntityId", string);
            dn2.a("Delay", (short)this.a);
            dn2.a("MinSpawnDelay", (short)this.g);
            dn2.a("MaxSpawnDelay", (short)this.h);
            dn2.a("SpawnCount", (short)this.i);
            dn2.a("MaxNearbyEntities", (short)this.k);
            dn2.a("RequiredPlayerRange", (short)this.l);
            dn2.a("SpawnRange", (short)this.m);
            if (this.i() != null) {
                dn2.a("SpawnData", this.i().c.b());
            }
            if (this.i() != null || this.c.size() > 0) {
                du du2 = new du();
                if (this.c.size() > 0) {
                    for (a a2 : this.c) {
                        du2.a((eb)a2.a());
                    }
                } else {
                    du2.a((eb)this.i().a());
                }
                dn2.a("SpawnPotentials", (eb)du2);
            }
        }
    }

    public pk a(adm adm2) {
        pk pk2;
        if (this.j == null && (pk2 = pm.a((String)this.f(), (adm)adm2)) != null) {
            this.j = pk2 = this.a(pk2, false);
        }
        return this.j;
    }

    public boolean b(int n2) {
        if (n2 == 1 && this.a().D) {
            this.a = this.g;
            return true;
        }
        return false;
    }

    private a i() {
        return this.d;
    }

    public void a(a a2) {
        this.d = a2;
    }

    public abstract void a(int var1);

    public abstract adm a();

    public abstract cj b();

    public double d() {
        return this.e;
    }

    public double e() {
        return this.f;
    }

    public class a
    extends oa.a {
        private final dn c;
        private final String d;

        public a(dn dn2) {
            this(dn2.m("Properties"), dn2.j("Type"), dn2.f("Weight"));
        }

        public a(dn dn2, String string) {
            this(dn2, string, 1);
        }

        private a(dn dn2, String string, int n2) {
            super(n2);
            if (string.equals("Minecart")) {
                string = dn2 != null ? va.a.a((int)dn2.f("Type")).b() : "MinecartRideable";
            }
            this.c = dn2;
            this.d = string;
        }

        public dn a() {
            dn dn2 = new dn();
            dn2.a("Properties", this.c);
            dn2.a("Type", this.d);
            dn2.a("Weight", this.a);
            return dn2;
        }
    }
}

