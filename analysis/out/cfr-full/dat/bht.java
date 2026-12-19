/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  adf
 *  adq
 *  afg
 *  alz
 *  bff
 *  bhd
 *  bhq
 *  bhw
 *  bms
 *  cj
 *  cj$a
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  df
 *  org.joml.Vector3i
 *  zd
 */
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.aQq;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.c;
import net.badlion.clientcommon.mods.render.w;
import org.joml.Vector3i;

public class bht {
    private static final adf[] BLOCK_LAYERS = adf.values();
    protected adm d;
    private final bfr e;
    public static int a;
    private final cj f = new cj.a();
    public bhq b = bhq.a;
    private final ReentrantLock g = new ReentrantLock();
    private final ReentrantLock h = new ReentrantLock();
    private bhn i = null;
    private final Set<akw> j = Sets.newHashSet();
    private final int k;
    private final bmt[] m = new bmt[BLOCK_LAYERS.length];
    public aug c;
    private int n = -1;
    public boolean o = true;
    private EnumMap<cq, cj> p = Maps.newEnumMap(cq.class);

    public bht(adm adm2, bfr bfr2, cj cj2, int n2) {
        this.d = adm2;
        this.e = bfr2;
        this.k = n2;
        if (!cj2.equals((Object)this.j())) {
            this.a(cj2);
        }
        if (bqs.f()) {
            for (int i2 = 0; i2 < BLOCK_LAYERS.length; ++i2) {
                this.m[i2] = new bmt(bms.a);
            }
        }
    }

    public boolean a(int n2) {
        if (this.n == n2) {
            return false;
        }
        this.n = n2;
        return true;
    }

    public bmt b(int n2) {
        return this.m[n2];
    }

    public void setPosition(int n2, int n3, int n4) {
        this.h();
        ((cj.a)this.f).c(n2, n3, n4);
        this.c = new aug(n2, n3, n4, n2 + 16, n3 + 16, n4 + 16);
        for (cq cq2 : cq.n) {
            this.p.put(cq2, this.f.a(cq2, 16));
        }
        this.m();
    }

    public void a(cj cj2) {
        this.setPosition(cj2.n(), cj2.o(), cj2.p());
    }

    public void a(float f2, float f3, float f4, bhn bhn2) {
        bhq bhq2 = bhn2.c();
        if (bhq2.c() != null && !bhq2.b(adf.d)) {
            this.a(bhn2.d().a(adf.d), this.f);
            bhn2.d().a(adf.d).a(bhq2.c());
            this.a(adf.d, f2, f3, f4, bhn2.d().a(adf.d), bhq2);
        }
    }

    protected bff createRegionRenderCache(adm adm2, cj cj2, cj cj3, int n2) {
        return new bff(this.d, cj2, cj3, n2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(float f2, float f3, float f4, bhn bhn2) {
        Object object;
        Object object2;
        bff bff2;
        bhq bhq2 = new bhq();
        boolean bl2 = true;
        cj cj2 = new cj((df)this.f);
        cj cj3 = cj2.a(15, 15, 15);
        bhn2.f().lock();
        try {
            if (bhn2.a() != bhn.a.b) {
                return;
            }
            bff2 = this.createRegionRenderCache(this.d, cj2.a(-1, -1, -1), cj3.a(1, 1, 1), 1);
            bhn2.a(bhq2);
        }
        finally {
            bhn2.f().unlock();
        }
        bhw bhw2 = new bhw();
        HashSet hashSet = Sets.newHashSet();
        net.badlion.clientcommon.hooks.c.aoz.remove(new Vector3i(this.f.n() >> 4, this.f.o() / 16, this.f.p() >> 4));
        w w2 = Wrapper.getInstance().getActiveModProfile().getBedColorChanger();
        if (!bff2.W()) {
            ++a;
            object2 = new boolean[BLOCK_LAYERS.length];
            object = ave.A().ae();
            for (cj.a a2 : cj.b((cj)cj2, (cj)cj3)) {
                Object object3;
                alz alz2 = bff2.p((cj)a2);
                afh afh2 = alz2.c();
                if (afh2.c()) {
                    bhw2.a((cj)a2);
                }
                boolean bl3 = w2.gi(afh2 instanceof afg);
                if (afh2.z() || bl3) {
                    bhd bhd2;
                    if (bl3) {
                        bhd2 = new bhd((df)a2);
                        object3 = new aQq(zd.o, (cj)bhd2, this.d);
                        bhq2.a((akw)object3);
                        hashSet.add(object3);
                    } else {
                        object3 = bff2.s(new cj((df)a2));
                    }
                    bhd2 = bhc.a.b((akw)object3);
                    if (object3 != null && bhd2 != null) {
                        bhq2.a((akw)object3);
                        if (bhd2.a()) {
                            hashSet.add(object3);
                        }
                    }
                }
                if (bl3) continue;
                object3 = afh2.m();
                int n2 = object3.ordinal();
                if (afh2.b() == -1) continue;
                bfd bfd2 = bhn2.d().a(n2);
                if (!bhq2.d(object3)) {
                    bhq2.c(object3);
                    this.a(bfd2, cj2);
                }
                Object object4 = object2;
                int n3 = n2;
                object4[n3] = object4[n3] | ((bgd)object).a(alz2, (cj)a2, (adq)bff2, bfd2);
            }
            for (adf adf2 : adf.values()) {
                if (object2[adf2.ordinal()] != false) {
                    bhq2.a(adf2);
                }
                if (!bhq2.d(adf2)) continue;
                this.a(adf2, f2, f3, f4, bhn2.d().a(adf2), bhq2);
            }
            for (adf adf3 : adf.values()) {
                if (!bhn2.d().a((adf)adf3).n) continue;
                throw new RuntimeException("All world renderers should be finished drawing by now. Layer used:" + (boolean)object2[adf3.ordinal()]);
            }
        }
        bhq2.a(bhw2.a());
        this.g.lock();
        try {
            object2 = Sets.newHashSet((Iterable)hashSet);
            object = Sets.newHashSet(this.j);
            object2.removeAll(this.j);
            object.removeAll(hashSet);
            this.j.clear();
            this.j.addAll(hashSet);
            this.e.a((Collection<akw>)object, (Collection<akw>)object2);
        }
        finally {
            this.g.unlock();
        }
    }

    protected void b() {
        this.g.lock();
        try {
            if (this.i != null && this.i.a() != bhn.a.d) {
                this.i.e();
                this.i = null;
            }
        }
        finally {
            this.g.unlock();
        }
    }

    public ReentrantLock c() {
        return this.g;
    }

    public bhn d() {
        bhn bhn2;
        this.g.lock();
        try {
            this.b();
            bhn2 = this.i = new bhn(this, bhn.b.a);
        }
        finally {
            this.g.unlock();
        }
        return bhn2;
    }

    public bhn e() {
        bhn bhn2;
        this.g.lock();
        try {
            if (this.i == null || this.i.a() != bhn.a.a) {
                bhn bhn3;
                if (this.i != null && this.i.a() != bhn.a.d) {
                    this.i.e();
                    this.i = null;
                }
                this.i = new bhn(this, bhn.b.b);
                this.i.a(this.b);
                bhn bhn4 = bhn3 = this.i;
                return bhn4;
            }
            bhn2 = null;
        }
        finally {
            this.g.unlock();
        }
        return bhn2;
    }

    protected void a(bfd bfd2, cj cj2) {
        bfd2.a(7, bms.a);
        bfd2.c((double)(-cj2.n()), (double)(-cj2.o()), (double)(-cj2.p()));
    }

    protected void a(adf adf2, float f2, float f3, float f4, bfd bfd2, bhq bhq2) {
        if (adf2 == adf.d && !bhq2.b(adf2)) {
            bfd2.a(f2, f3, f4);
            bhq2.a(bfd2.a());
        }
        bfd2.e();
    }

    private void m() {
    }

    public void f() {
        bfl.b(-8.0f, -8.0f, -8.0f);
        bfl.a(1.000001f, 1.000001f, 1.000001f);
        bfl.b(8.0f, 8.0f, 8.0f);
    }

    public bhq g() {
        return this.b;
    }

    public void a(bhq bhq2) {
        this.h.lock();
        try {
            this.b = bhq2;
        }
        finally {
            this.h.unlock();
        }
    }

    public void h() {
        this.b();
        this.b = bhq.a;
    }

    public void a() {
        this.h();
        for (int i2 = 0; i2 < BLOCK_LAYERS.length; ++i2) {
            if (this.m[i2] == null) continue;
            this.m[i2].c();
        }
    }

    public cj j() {
        return this.f;
    }

    public void a(boolean bl2) {
        this.o = bl2;
    }

    public void clearNeedsUpdate() {
        this.o = false;
    }

    public boolean l() {
        return this.o;
    }

    public cj a(cq cq2) {
        return this.p.get((Object)cq2);
    }
}

