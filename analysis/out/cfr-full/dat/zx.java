/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  aaj
 *  aba
 *  acg
 *  aci
 *  ack
 *  cj
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Multimap
 *  com.mojang.authlib.GameProfile
 *  di
 *  du
 *  eb
 *  ew
 *  ew$a
 *  jy
 *  na
 *  pw
 *  qd
 *  uo
 *  vy
 *  yt
 *  zy
 */
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import com.mojang.authlib.GameProfile;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.badlion.a.Vg;
import net.badlion.a.aOO;
import net.badlion.clientcommon.main.Launch;

public final class zx {
    public static final DecimalFormat a = new DecimalFormat("#.###");
    public int b;
    public int c;
    private zw d;
    private dn e;
    private int f;
    private uo g;
    private afh h = null;
    private boolean i = false;
    private afh j = null;
    private boolean k = false;
    private Vg badlionItemStack;
    private GameProfile gameProfileCache;
    public final int[] customItems = Launch.OPTIFINE_LOADED ? new int[8] : null;
    public byte customItemsId = (byte)-1;

    public zx(afh afh2) {
        this(afh2, 1);
    }

    public zx(afh afh2, int n2) {
        this(afh2, n2, 0);
    }

    public zx(afh afh2, int n2, int n3) {
        this(zw.a(afh2), n2, n3);
    }

    public zx(zw zw2) {
        this(zw2, 1);
    }

    public zx(zw zw2, int n2) {
        this(zw2, n2, 0);
    }

    public zx(zw zw2, int n2, int n3) {
        this.d = zw2;
        this.b = n2;
        this.f = n3;
        if (this.f < 0) {
            this.f = 0;
        }
    }

    public static zx a(dn dn2) {
        zx zx2 = new zx();
        zx2.c(dn2);
        return zx2.b() != null ? zx2 : null;
    }

    private zx() {
    }

    public zx a(int n2) {
        zx zx2 = new zx(this.d, n2, this.f);
        if (this.e != null) {
            zx2.e = (dn)this.e.b();
        }
        this.b -= n2;
        this.resetCache();
        return zx2;
    }

    public zw b() {
        return this.d;
    }

    public boolean a(wn wn2, adm adm2, cj cj2, cq cq2, float f2, float f3, float f4) {
        boolean bl2 = this.b().a(this, wn2, adm2, cj2, cq2, f2, f3, f4);
        if (bl2) {
            wn2.b(na.ad[zw.b(this.d)]);
        }
        return bl2;
    }

    public float a(afh afh2) {
        return this.b().a(this, afh2);
    }

    public zx a(adm adm2, wn wn2) {
        return this.b().a(this, adm2, wn2);
    }

    public zx b(adm adm2, wn wn2) {
        return this.b().b(this, adm2, wn2);
    }

    public dn b(dn dn2) {
        jy jy2 = (jy)zw.e.c((Object)this.d);
        dn2.a("id", jy2 == null ? "minecraft:air" : jy2.toString());
        dn2.a("Count", (byte)this.b);
        dn2.a("Damage", (short)this.f);
        if (this.e != null) {
            dn2.a("tag", this.e);
        }
        return dn2;
    }

    public void c(dn dn2) {
        this.d = dn2.b("id", 8) ? zw.d(dn2.j("id")) : zw.b(dn2.e("id"));
        this.b = dn2.d("Count");
        this.f = dn2.e("Damage");
        if (this.f < 0) {
            this.f = 0;
        }
        if (dn2.b("tag", 10)) {
            this.e = dn2.m("tag");
            if (this.d != null) {
                this.d.a(this.e);
            }
        }
        this.resetCache();
    }

    public int c() {
        return this.b().j();
    }

    public boolean d() {
        return this.c() > 1 && (!this.e() || !this.g());
    }

    public boolean e() {
        return this.d == null ? false : (this.d.l() <= 0 ? false : !this.n() || !this.o().n("Unbreakable"));
    }

    public boolean f() {
        return this.d.k();
    }

    public boolean g() {
        return this.e() && this.f > 0;
    }

    public int h() {
        return this.f;
    }

    public int i() {
        return this.f;
    }

    public void b(int n2) {
        this.f = n2;
        if (this.f < 0) {
            this.f = 0;
        }
        this.resetCache();
    }

    public int j() {
        return this.d.l();
    }

    public boolean a(int n2, Random random) {
        if (!this.e()) {
            return false;
        }
        if (n2 > 0) {
            int n3 = ack.a((int)aci.t.B, (zx)this);
            int n4 = 0;
            for (int i2 = 0; n3 > 0 && i2 < n2; ++i2) {
                if (!acg.a((zx)this, (int)n3, (Random)random)) continue;
                ++n4;
            }
            if ((n2 -= n4) <= 0) {
                return false;
            }
        }
        this.f += n2;
        this.resetCache();
        return this.f > this.j();
    }

    public void a(int n2, pr pr2) {
        if ((!(pr2 instanceof wn) || !((wn)pr2).bA.d) && this.e() && this.a(n2, pr2.bc())) {
            pr2.b(this);
            --this.b;
            if (pr2 instanceof wn) {
                wn wn2 = (wn)pr2;
                wn2.b(na.ae[zw.b(this.d)]);
                if (this.b == 0 && this.b() instanceof yt) {
                    wn2.ca();
                }
            }
            if (this.b < 0) {
                this.b = 0;
            }
            this.f = 0;
            this.resetCache();
        }
    }

    public void a(pr pr2, wn wn2) {
        boolean bl2 = this.d.a(this, pr2, (pr)wn2);
        if (bl2) {
            wn2.b(na.ad[zw.b(this.d)]);
        }
    }

    public void a(adm adm2, afh afh2, cj cj2, wn wn2) {
        boolean bl2 = this.d.a(this, adm2, afh2, cj2, wn2);
        if (bl2) {
            wn2.b(na.ad[zw.b(this.d)]);
        }
    }

    public boolean b(afh afh2) {
        return this.d.b(afh2);
    }

    public boolean a(wn wn2, pr pr2) {
        return this.d.a(this, wn2, pr2);
    }

    public zx k() {
        zx zx2 = new zx(this.d, this.b, this.f);
        if (this.e != null) {
            zx2.e = (dn)this.e.b();
        }
        return zx2;
    }

    public static boolean a(zx zx2, zx zx3) {
        return zx2 == null && zx3 == null ? true : (zx2 != null && zx3 != null ? (zx2.e == null && zx3.e != null ? false : zx2.e == null || zx2.e.equals((Object)zx3.e)) : false);
    }

    public static boolean b(zx zx2, zx zx3) {
        return zx2 == null && zx3 == null ? true : (zx2 != null && zx3 != null ? zx2.d(zx3) : false);
    }

    private boolean d(zx zx2) {
        return this.b != zx2.b ? false : (this.d != zx2.d ? false : (this.f != zx2.f ? false : (this.e == null && zx2.e != null ? false : this.e == null || this.e.equals((Object)zx2.e))));
    }

    public static boolean c(zx zx2, zx zx3) {
        return zx2 == null && zx3 == null ? true : (zx2 != null && zx3 != null ? zx2.a(zx3) : false);
    }

    public boolean a(zx zx2) {
        return zx2 != null && this.d == zx2.d && this.f == zx2.f;
    }

    public String a() {
        return this.d.e_(this);
    }

    public static zx b(zx zx2) {
        return zx2 == null ? null : zx2.k();
    }

    public String toString() {
        return this.b + "x" + this.d.a() + "@" + this.f;
    }

    public void a(adm adm2, pk pk2, int n2, boolean bl2) {
        if (this.c > 0) {
            --this.c;
        }
        this.d.a(this, adm2, pk2, n2, bl2);
    }

    public void a(adm adm2, wn wn2, int n2) {
        wn2.a(na.ac[zw.b(this.d)], n2);
        this.d.d(this, adm2, wn2);
    }

    public boolean c(zx zx2) {
        return this.d(zx2);
    }

    public int l() {
        return this.b().d(this);
    }

    public aba m() {
        return this.b().e(this);
    }

    public void b(adm adm2, wn wn2, int n2) {
        this.b().a(this, adm2, wn2, n2);
    }

    public boolean n() {
        return this.e != null;
    }

    public dn o() {
        return this.e;
    }

    public dn a(String string, boolean bl2) {
        if (this.e != null && this.e.b(string, 10)) {
            return this.e.m(string);
        }
        if (bl2) {
            dn dn2 = new dn();
            this.a(string, dn2);
            this.resetCache();
            return dn2;
        }
        return null;
    }

    public du p() {
        return this.e == null ? null : this.e.c("ench", 10);
    }

    public void d(dn dn2) {
        this.e = dn2;
    }

    public String q() {
        dn dn2;
        String string = this.b().a(this);
        if (this.e != null && this.e.b("display", 10) && (dn2 = this.e.m("display")).b("Name", 8)) {
            string = dn2.j("Name");
        }
        return string;
    }

    public zx c(String string) {
        if (this.e == null) {
            this.e = new dn();
        }
        if (!this.e.b("display", 10)) {
            this.e.a("display", new dn());
        }
        this.e.m("display").a("Name", string);
        this.resetCache();
        return this;
    }

    public void r() {
        if (this.e != null && this.e.b("display", 10)) {
            dn dn2 = this.e.m("display");
            dn2.o("Name");
            if (dn2.c_()) {
                this.e.o("display");
                if (this.e.c_()) {
                    this.d((dn)null);
                }
            }
            this.resetCache();
        }
    }

    public boolean s() {
        return this.e == null ? false : (!this.e.b("display", 10) ? false : this.e.m("display").b("Name", 8));
    }

    public List<String> a(wn wn2, boolean bl2) {
        du du2;
        du du3;
        Multimap<String, qd> multimap;
        ArrayList arrayList = Lists.newArrayList();
        String string = this.q();
        if (this.s()) {
            string = a.u + string;
        }
        string = string + a.v;
        if (bl2) {
            String string2 = "";
            if (string.length() > 0) {
                string = string + " (";
                string2 = ")";
            }
            int n2 = zw.b(this.d);
            string = this.f() ? string + String.format("#%04d/%d%s", n2, this.f, string2) : string + String.format("#%04d%s", n2, string2);
        } else if (!this.s() && this.d == zy.bd) {
            string = string + " #" + this.f;
        }
        arrayList.add(string);
        int n3 = 0;
        if (this.n() && this.e.b("HideFlags", 99)) {
            n3 = this.e.f("HideFlags");
        }
        if ((n3 & 0x20) == 0) {
            this.d.a(this, wn2, arrayList, bl2);
        }
        if (this.n()) {
            int n4;
            du du4;
            if ((n3 & 1) == 0 && (du4 = this.p()) != null) {
                for (int i2 = 0; i2 < du4.c(); ++i2) {
                    n4 = du4.b(i2).e("id");
                    short s2 = du4.b(i2).e("lvl");
                    if (aci.c((int)n4) == null) continue;
                    arrayList.add(aci.c((int)n4).d((int)s2));
                }
            }
            if (this.e.b("display", 10)) {
                du du5;
                dn dn2 = this.e.m("display");
                if (dn2.b("color", 3)) {
                    if (bl2) {
                        arrayList.add("Color: #" + Integer.toHexString(dn2.f("color")).toUpperCase());
                    } else {
                        arrayList.add(a.u + di.a((String)"item.dyed"));
                    }
                }
                if (dn2.b("Lore") == 9 && (du5 = dn2.c("Lore", 8)).c() > 0) {
                    for (n4 = 0; n4 < du5.c(); ++n4) {
                        arrayList.add(a.f + "" + a.u + du5.f(n4));
                    }
                }
            }
        }
        if (!(multimap = this.B()).isEmpty() && (n3 & 2) == 0) {
            arrayList.add("");
            for (Map.Entry entry : multimap.entries()) {
                qd qd2 = (qd)entry.getValue();
                double d2 = qd2.d();
                if (qd2.a() == zw.f) {
                    d2 += (double)ack.a((zx)this, (pw)pw.a);
                }
                double d3 = qd2.c() != 1 && qd2.c() != 2 ? d2 : d2 * 100.0;
                if (d2 > 0.0) {
                    arrayList.add(a.j + di.a((String)("attribute.modifier.plus." + qd2.c()), (Object[])new Object[]{a.format(d3), di.a((String)("attribute.name." + (String)entry.getKey()))}));
                    continue;
                }
                if (!(d2 < 0.0)) continue;
                arrayList.add(a.m + di.a((String)("attribute.modifier.take." + qd2.c()), (Object[])new Object[]{a.format(d3 *= -1.0), di.a((String)("attribute.name." + (String)entry.getKey()))}));
            }
        }
        if (this.n() && this.o().n("Unbreakable") && (n3 & 4) == 0) {
            arrayList.add(a.j + di.a((String)"item.unbreakable"));
        }
        if (this.n() && this.e.b("CanDestroy", 9) && (n3 & 8) == 0 && (du3 = this.e.c("CanDestroy", 8)).c() > 0) {
            arrayList.add("");
            arrayList.add(a.h + di.a((String)"item.canBreak"));
            for (int i3 = 0; i3 < du3.c(); ++i3) {
                afh afh2 = afh.b(du3.f(i3));
                if (afh2 != null) {
                    arrayList.add(a.i + afh2.f());
                    continue;
                }
                arrayList.add(a.i + "missingno");
            }
        }
        if (this.n() && this.e.b("CanPlaceOn", 9) && (n3 & 0x10) == 0 && (du2 = this.e.c("CanPlaceOn", 8)).c() > 0) {
            arrayList.add("");
            arrayList.add(a.h + di.a((String)"item.canPlace"));
            for (int i4 = 0; i4 < du2.c(); ++i4) {
                afh afh3 = afh.b(du2.f(i4));
                if (afh3 != null) {
                    arrayList.add(a.i + afh3.f());
                    continue;
                }
                arrayList.add(a.i + "missingno");
            }
        }
        if (bl2) {
            if (this.g()) {
                arrayList.add("Durability: " + (this.j() - this.h()) + " / " + this.j());
            }
            arrayList.add(a.i + ((jy)zw.e.c((Object)this.d)).toString());
            if (this.n()) {
                arrayList.add(a.i + "NBT: " + this.o().c().size() + " tag(s)");
            }
        }
        return arrayList;
    }

    public boolean t() {
        return this.b().f(this);
    }

    public aaj u() {
        return this.b().g(this);
    }

    public boolean v() {
        return !this.b().f_(this) ? false : !this.w();
    }

    public void a(aci aci2, int n2) {
        if (this.e == null) {
            this.d(new dn());
        }
        if (!this.e.b("ench", 9)) {
            this.e.a("ench", (eb)new du());
        }
        du du2 = this.e.c("ench", 10);
        dn dn2 = new dn();
        dn2.a("id", (short)aci2.B);
        dn2.a("lvl", (short)((byte)n2));
        du2.a((eb)dn2);
        this.resetCache();
    }

    public boolean w() {
        return this.e != null && this.e.b("ench", 9);
    }

    public void a(String string, eb eb2) {
        if (this.e == null) {
            this.d(new dn());
        }
        this.e.a(string, eb2);
        this.resetCache();
    }

    public boolean x() {
        return this.b().s();
    }

    public boolean y() {
        return this.g != null;
    }

    public void a(uo uo2) {
        this.g = uo2;
    }

    public uo z() {
        return this.g;
    }

    public int A() {
        return this.n() && this.e.b("RepairCost", 3) ? this.e.f("RepairCost") : 0;
    }

    public void c(int n2) {
        if (!this.n()) {
            this.e = new dn();
        }
        this.e.a("RepairCost", n2);
        this.resetCache();
    }

    public Multimap<String, qd> B() {
        HashMultimap hashMultimap;
        if (this.n() && this.e.b("AttributeModifiers", 9)) {
            hashMultimap = HashMultimap.create();
            du du2 = this.e.c("AttributeModifiers", 10);
            for (int i2 = 0; i2 < du2.c(); ++i2) {
                dn dn2 = du2.b(i2);
                qd qd2 = vy.a((dn)dn2);
                if (qd2 == null || qd2.a().getLeastSignificantBits() == 0L || qd2.a().getMostSignificantBits() == 0L) continue;
                hashMultimap.put((Object)dn2.j("AttributeName"), (Object)qd2);
            }
        } else {
            hashMultimap = this.b().i();
        }
        return hashMultimap;
    }

    public void a(zw zw2) {
        this.d = zw2;
    }

    public eu C() {
        fa fa2 = new fa(this.q());
        if (this.s()) {
            fa2.b().b(Boolean.valueOf(true));
        }
        eu eu2 = new fa("[").a((eu)((Object)fa2)).a("]");
        if (this.d != null) {
            dn dn2 = new dn();
            this.b(dn2);
            eu2.b().a(new ew(ew.a.c, (eu)((Object)new fa(dn2.toString()))));
            eu2.b().a(this.u().e);
        }
        return eu2;
    }

    public boolean c(afh afh2) {
        if (afh2 == this.h) {
            return this.i;
        }
        this.h = afh2;
        if (this.n() && this.e.b("CanDestroy", 9)) {
            du du2 = this.e.c("CanDestroy", 8);
            for (int i2 = 0; i2 < du2.c(); ++i2) {
                afh afh3 = afh.b(du2.f(i2));
                if (afh3 != afh2) continue;
                this.i = true;
                return true;
            }
        }
        this.i = false;
        return false;
    }

    public boolean d(afh afh2) {
        if (afh2 == this.j) {
            return this.k;
        }
        this.j = afh2;
        if (this.n() && this.e.b("CanPlaceOn", 9)) {
            du du2 = this.e.c("CanPlaceOn", 8);
            for (int i2 = 0; i2 < du2.c(); ++i2) {
                afh afh3 = afh.b(du2.f(i2));
                if (afh3 != afh2) continue;
                this.k = true;
                return true;
            }
        }
        this.k = false;
        return false;
    }

    public Vg getBadlionItemStack() {
        if (this.badlionItemStack == null) {
            this.badlionItemStack = new aOO(this);
        }
        return this.badlionItemStack;
    }

    public void setGameProfileCache(GameProfile gameProfile) {
        this.gameProfileCache = gameProfile;
    }

    public GameProfile getGameProfileCache() {
        return this.gameProfileCache;
    }

    public void resetCache() {
        this.gameProfileCache = null;
        int[] nArray = this.customItems;
        if (nArray != null) {
            int n2 = 0;
            while (n2 < 8) {
                nArray[n2++] = -1;
            }
        }
    }
}

