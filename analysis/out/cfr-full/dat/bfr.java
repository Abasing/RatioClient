/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  aak
 *  adf
 *  ado
 *  adq
 *  afi
 *  afs
 *  agp
 *  ajl
 *  ajm
 *  aky
 *  alo
 *  alz
 *  ams
 *  arm
 *  auh
 *  auh$a
 *  avc
 *  avd
 *  bhq
 *  bhr
 *  bhu
 *  bhv
 *  bhw
 *  bia
 *  bic
 *  bid
 *  blu
 *  bms
 *  bmu
 *  bmv
 *  bmv$a
 *  bmv$b
 *  bnj
 *  bpf
 *  bpj
 *  bqq
 *  bqr
 *  c
 *  cj
 *  cj$a
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonSyntaxException
 *  cy
 *  e
 *  jy
 *  kw
 *  ns
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.util.vector.Matrix4f
 *  org.lwjgl.util.vector.Vector3f
 *  org.lwjgl.util.vector.Vector4f
 *  xd
 *  ze
 *  zy
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.stream.Collectors;
import net.badlion.a.LE;
import net.badlion.a.WJ;
import net.badlion.a.Ys;
import net.badlion.a.aKl;
import net.badlion.a.aQl;
import net.badlion.a.aQt;
import net.badlion.a.aS;
import net.badlion.a.abS;
import net.badlion.a.agf;
import net.badlion.a.ais;
import net.badlion.a.ana;
import net.badlion.a.anb;
import net.badlion.a.asw;
import net.badlion.a.cI;
import net.badlion.a.db;
import net.badlion.a.dt;
import net.badlion.a.fg;
import net.badlion.client.Wrapper;
import net.badlion.client.mods.misc.BlockOverlay;
import net.badlion.clientcommon.hooks.d;
import net.badlion.clientcommon.manager.buffer.c;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import net.badlion.clientcommon.util.v;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

public class bfr
implements ado,
bnj {
    private static final Logger b = LogManager.getLogger();
    private static final jy c = new jy("textures/environment/moon_phases.png");
    private static final jy d = new jy("textures/environment/sun.png");
    private static final jy e = new jy("textures/environment/clouds.png");
    private static final jy f = new jy("textures/environment/end_sky.png");
    private static final jy g = new jy("textures/misc/forcefield.png");
    private final ave h;
    private final bmj i;
    private final biu j;
    private bdb k;
    public Set<bht> l = Sets.newLinkedHashSet();
    private List<a> m = Lists.newArrayListWithCapacity((int)69696);
    private final Set<akw> n = Sets.newHashSet();
    public bga o;
    private int p = -1;
    private int q = -1;
    private int r = -1;
    private bmu s;
    private bmt t;
    private bmt u;
    private bmt v;
    private int w;
    public final Map<Integer, kw> x = Maps.newHashMap();
    private final Map<cj, bpj> y = Maps.newHashMap();
    private final bmi[] z = new bmi[10];
    private bfw A;
    private blr B;
    private double C = Double.MIN_VALUE;
    private double D = Double.MIN_VALUE;
    private double E = Double.MIN_VALUE;
    private int F = Integer.MIN_VALUE;
    private int G = Integer.MIN_VALUE;
    private int H = Integer.MIN_VALUE;
    private double I = Double.MIN_VALUE;
    private double J = Double.MIN_VALUE;
    private double K = Double.MIN_VALUE;
    private double L = Double.MIN_VALUE;
    private double M = Double.MIN_VALUE;
    private final bho N = new bho();
    private bfh O;
    private int P = -1;
    private int Q = 2;
    private int R;
    private int S;
    private int T;
    private boolean U = false;
    private bid V;
    private final Vector4f[] W = new Vector4f[8];
    private final bqr X = new bqr();
    private boolean Y = false;
    bhu a;
    private double Z;
    private double aa;
    private double ab;
    private boolean ac = true;
    public c tileEntityData;
    public boolean renderingTileEntities = false;

    public bfr(ave ave2) {
        this.h = ave2;
        this.j = ave2.af();
        this.i = ave2.P();
        this.i.a(g);
        GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        bfl.i(0);
        this.n();
        this.Y = bqs.f();
        if (this.Y) {
            this.O = new bfy();
            this.a = new bhv();
        } else {
            this.O = new bft();
            this.a = new bhr();
        }
        this.s = new bmu();
        this.s.a(new bmv(0, bmv.a.a, bmv.b.a, 3));
        this.q();
        this.p();
        this.o();
        if (aKl.cKt) {
            this.tileEntityData = new c("te-vbo", false);
        }
    }

    public void a(bni bni2) {
        db.jo.Qi();
        this.n();
    }

    private void n() {
        bmh bmh2 = this.h.T();
        for (int i2 = 0; i2 < this.z.length; ++i2) {
            this.z[i2] = bmh2.a("minecraft:blocks/destroy_stage_" + i2);
        }
    }

    public void b() {
        if (bqs.O) {
            if (blu.b() == null) {
                blu.a();
            }
            jy jy2 = new jy("shaders/post/entity_outline.json");
            try {
                this.B = new blr(this.h.P(), this.h.Q(), this.h.b(), jy2);
                this.B.a(this.h.d, this.h.e);
                this.A = this.B.a("final");
            }
            catch (IOException iOException) {
                b.warn("Failed to load shader: " + jy2, (Throwable)iOException);
                this.B = null;
                this.A = null;
            }
            catch (JsonSyntaxException jsonSyntaxException) {
                b.warn("Failed to load shader: " + jy2, (Throwable)jsonSyntaxException);
                this.B = null;
                this.A = null;
            }
        } else {
            this.B = null;
            this.A = null;
        }
    }

    public void c() {
        if (this.d()) {
            bfl.l();
            bfl.a(770, 771, 0, 1);
            this.A.a(this.h.d, this.h.e, false);
            bfl.k();
            bfl.j();
        }
    }

    protected boolean d() {
        if (this.A == null || this.B == null || this.h.h == null) {
            return false;
        }
        if (!asw.isOnSkyblock()) {
            return this.h.h.v() && this.h.t.ar.d();
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && (ais2.aCy() || ais2.glowingDungeonTeammates.isTrue() || ais2.realLividTracker.isTrue());
    }

    private void o() {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        if (this.v != null) {
            this.v.c();
        }
        if (this.r >= 0) {
            avd.b((int)this.r);
            this.r = -1;
        }
        if (this.Y) {
            this.v = new bmt(this.s);
            this.a(bfd2, -16.0f, true);
            bfd2.e();
            bfd2.b();
            this.v.a(bfd2.f());
        } else {
            this.r = avd.a((int)1);
            GL11.glNewList((int)this.r, (int)4864);
            this.a(bfd2, -16.0f, true);
            bfx2.b();
            GL11.glEndList();
        }
    }

    private void p() {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        if (this.u != null) {
            this.u.c();
        }
        if (this.q >= 0) {
            avd.b((int)this.q);
            this.q = -1;
        }
        if (this.Y) {
            this.u = new bmt(this.s);
            this.a(bfd2, 16.0f, false);
            bfd2.e();
            bfd2.b();
            this.u.a(bfd2.f());
        } else {
            this.q = avd.a((int)1);
            GL11.glNewList((int)this.q, (int)4864);
            this.a(bfd2, 16.0f, false);
            bfx2.b();
            GL11.glEndList();
        }
    }

    private void a(bfd bfd2, float f2, boolean bl2) {
        int n2 = 64;
        int n3 = 6;
        bfd2.a(7, bms.e);
        for (int i2 = -384; i2 <= 384; i2 += 64) {
            for (int i3 = -384; i3 <= 384; i3 += 64) {
                float f3 = i2;
                float f4 = i2 + 64;
                if (bl2) {
                    f4 = i2;
                    f3 = i2 + 64;
                }
                bfd2.b((double)f3, (double)f2, (double)i3).d();
                bfd2.b((double)f4, (double)f2, (double)i3).d();
                bfd2.b((double)f4, (double)f2, (double)(i3 + 64)).d();
                bfd2.b((double)f3, (double)f2, (double)(i3 + 64)).d();
            }
        }
    }

    private void q() {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        if (this.t != null) {
            this.t.c();
        }
        if (this.p >= 0) {
            avd.b((int)this.p);
            this.p = -1;
        }
        if (this.Y) {
            this.t = new bmt(this.s);
            this.a(bfd2);
            bfd2.e();
            bfd2.b();
            this.t.a(bfd2.f());
        } else {
            this.p = avd.a((int)1);
            bfl.E();
            GL11.glNewList((int)this.p, (int)4864);
            this.a(bfd2);
            bfx2.b();
            GL11.glEndList();
            bfl.F();
        }
    }

    private void a(bfd bfd2) {
        Random random = new Random(10842L);
        bfd2.a(7, bms.e);
        for (int i2 = 0; i2 < 1500; ++i2) {
            double d2 = random.nextFloat() * 2.0f - 1.0f;
            double d3 = random.nextFloat() * 2.0f - 1.0f;
            double d4 = random.nextFloat() * 2.0f - 1.0f;
            double d5 = 0.15f + random.nextFloat() * 0.1f;
            double d6 = d2 * d2 + d3 * d3 + d4 * d4;
            if (!(d6 < 1.0) || !(d6 > 0.01)) continue;
            d6 = 1.0 / Math.sqrt(d6);
            double d7 = (d2 *= d6) * 100.0;
            double d8 = (d3 *= d6) * 100.0;
            double d9 = (d4 *= d6) * 100.0;
            double d10 = Math.atan2(d2, d4);
            double d11 = Math.sin(d10);
            double d12 = Math.cos(d10);
            double d13 = Math.atan2(Math.sqrt(d2 * d2 + d4 * d4), d3);
            double d14 = Math.sin(d13);
            double d15 = Math.cos(d13);
            double d16 = random.nextDouble() * Math.PI * 2.0;
            double d17 = Math.sin(d16);
            double d18 = Math.cos(d16);
            for (int i3 = 0; i3 < 4; ++i3) {
                double d19 = 0.0;
                double d20 = (double)((i3 & 2) - 1) * d5;
                double d21 = (double)((i3 + 1 & 2) - 1) * d5;
                double d22 = 0.0;
                double d23 = d20 * d18 - d21 * d17;
                double d24 = d21 * d18 + d20 * d17;
                double d25 = d23 * d14 + 0.0 * d15;
                double d26 = 0.0 * d14 - d23 * d15;
                double d27 = d26 * d11 - d24 * d12;
                double d28 = d24 * d11 + d26 * d12;
                bfd2.b(d7 + d27, d8 + d25, d9 + d28).d();
            }
        }
    }

    public void a(bdb bdb2) {
        net.badlion.clientcommon.util.v.a(v.b.cDo);
        if (this.k != null) {
            this.k.b(this);
        }
        this.C = Double.MIN_VALUE;
        this.D = Double.MIN_VALUE;
        this.E = Double.MIN_VALUE;
        this.F = Integer.MIN_VALUE;
        this.G = Integer.MIN_VALUE;
        this.H = Integer.MIN_VALUE;
        this.j.a(bdb2);
        this.k = bdb2;
        if (bdb2 != null) {
            bdb2.a(this);
            this.a();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a() {
        if (this.k != null) {
            this.ac = true;
            afi.t.b(this.h.t.i);
            afi.u.b(this.h.t.i);
            this.P = this.h.t.c;
            boolean bl2 = this.Y;
            this.Y = bqs.f();
            if (bl2 && !this.Y) {
                this.O = new bft();
                this.a = new bhr();
            } else if (!bl2 && this.Y) {
                this.O = new bfy();
                this.a = new bhv();
            }
            if (bl2 != this.Y) {
                this.q();
                this.p();
                this.o();
            }
            if (this.o != null) {
                this.o.a();
            }
            this.e();
            Object object = this.n;
            synchronized (object) {
                this.n.clear();
            }
            this.o = new bga(this.k, this.h.t.c, this, this.a);
            if (this.k != null && (object = this.h.ac()) != null) {
                this.o.a(((pk)object).s, ((pk)object).u);
            }
            this.Q = 2;
        }
    }

    protected void e() {
        this.l.clear();
        this.N.b();
    }

    public void a(int n2, int n3) {
        if (bqs.O && this.B != null) {
            this.B.a(n2, n3);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(pk pk2, bia bia2, float f2) {
        if (this.Q > 0) {
            --this.Q;
        } else {
            int akw4;
            int n3;
            int n4;
            double d2 = pk2.p + (pk2.s - pk2.p) * (double)f2;
            double d3 = pk2.q + (pk2.t - pk2.q) * (double)f2;
            double d4 = pk2.r + (pk2.u - pk2.r) * (double)f2;
            this.k.B.a("prepare");
            dt.w("prepare");
            bhc.a.a(this.k, this.h.P(), this.h.k, this.h.ac(), f2);
            this.j.a(this.k, this.h.k, this.h.ac(), this.h.i, this.h.t, f2);
            this.R = 0;
            this.S = 0;
            this.T = 0;
            pk pk3 = this.h.ac();
            double d5 = pk3.P + (pk3.s - pk3.P) * (double)f2;
            double d6 = pk3.Q + (pk3.t - pk3.Q) * (double)f2;
            double d7 = pk3.R + (pk3.u - pk3.R) * (double)f2;
            bhc.b = d5;
            bhc.c = d6;
            bhc.d = d7;
            this.j.a(d5, d6, d7);
            this.h.o.i();
            dt.x("prepare");
            this.k.B.c("global");
            List<pk> list = this.k.E();
            this.R = list.size();
            if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() && this.h.o.fogNormal) {
                bfl.n();
            }
            biu biu2 = this.j;
            bdb bdb2 = this.k;
            ave ave2 = this.h;
            int n5 = ave2.t.aB;
            bew bew2 = ave2.h;
            dt.w("weather");
            List list2 = bdb2.k;
            for (n4 = 0; n4 < list2.size(); ++n4) {
                pk pk4 = (pk)list2.get(n4);
                ++this.S;
                if (!pk4.h(d2, d3, d4)) continue;
                biu2.a(pk4, f2);
            }
            dt.x("weather");
            if (this.d()) {
                bfl.c(519);
                bfl.n();
                this.A.f();
                this.A.a(false);
                this.k.B.c("entityOutlines");
                dt.w("outline");
                avc.a();
                this.j.c(true);
                n4 = pk3 instanceof pr && ((pr)pk3).bJ() ? 1 : 0;
                boolean bl2 = this.h.t.ar.d();
                for (n3 = 0; n3 < list.size(); ++n3) {
                    boolean list3;
                    pk pk5 = list.get(n3);
                    boolean bl3 = list3 = pk5.h(d2, d3, d4) && (pk5.ah || bia2.a(pk5.aR()) || pk5.l == this.h.h);
                    if (!list3) continue;
                    akw4 = 0;
                    if (asw.isOnSkyblock()) {
                        if (!aS.a(this.h, pk5)) continue;
                        akw4 = 1;
                    } else if (!bl2 || !(pk5 instanceof wn)) continue;
                    if (pk5 != this.h.ac() || this.h.t.aB != 0 || n4 != 0) {
                        this.j.a(pk5, f2);
                    }
                    if (akw4 == 0) continue;
                    aS.dT();
                }
                this.j.c(false);
                avc.b();
                bfl.a(false);
                this.B.a(f2);
                bfl.e();
                bfl.a(true);
                this.h.b().a(false);
                bfl.m();
                bfl.l();
                bfl.g();
                bfl.c(515);
                bfl.j();
                bfl.d();
                dt.x("outline");
            }
            this.k.B.c("entities");
            dt.w("entities");
            n4 = this.S;
            boolean bl5 = pk3 instanceof pr && ((pr)pk3).bJ();
            int n6 = list.size();
            for (n3 = 0; n3 < n6; ++n3) {
                pk akw3 = list.get(n3);
                if (n5 > 0 && akw3 == pk3) {
                    aug object2 = akw3.aR();
                    akw3.a(object2.a(object2.c(-akw3.s + akw3.P, -akw3.t + akw3.Q, -akw3.u + akw3.R)));
                    akw4 = biu2.a(akw3, bia2, d2, d3, d4) || akw3.l == bew2 ? 1 : 0;
                    akw3.a(object2);
                } else {
                    int n2 = akw4 = biu2.a(akw3, bia2, d2, d3, d4) || akw3.l == bew2 ? 1 : 0;
                }
                if (akw4 != 0) {
                    if (akw3 == pk3 && n5 == 0 && !bl5 || !(akw3.t < 0.0) && !(akw3.t >= 256.0) && !bdb2.isBlockLoaded(ns.c((double)akw3.s), ns.c((double)akw3.t), ns.c((double)akw3.u))) continue;
                    ++n4;
                    biu2.a(akw3, f2);
                    continue;
                }
                if (!(akw3 instanceof xd)) continue;
                biu2.b(akw3, f2);
            }
            this.S = n4;
            db.getInstance().fc().JM();
            dt.x("entities");
            if (db.kH == null) {
                db.kH = new LE();
            }
            if (LE.Mm()) {
                bfl.g(33985);
                if (db.getInstance().getWrapper().getActiveModProfile().getFullbright().useFullbright()) {
                    this.h.P().a(((aQl)db.getInstance().getWrapper().getActiveModProfile().getFullbright().getFullbrightLightmapTexture()).getResourceLocation());
                } else {
                    bfl.i(ave.A().o.G.b());
                }
                bfl.g(33984);
                bfl.i(ave.A().P().b(bmh.g).b());
                db.kH.render();
            }
            this.k.B.c("blockentities");
            avc.b();
            dt.w("render-tile-entities");
            this.startTileEntities();
            for (a a2 : this.m) {
                List cj2 = a2.a.g().b();
                if (cj2.isEmpty()) continue;
                int n7 = cj2.size();
                for (akw4 = 0; akw4 < n7; ++akw4) {
                    akw akw2 = (akw)cj2.get(akw4);
                    if (akw2 instanceof alo && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSkulls().getValue().booleanValue()) continue;
                    bhc.a.a(akw2, f2, -1);
                }
            }
            dt.x("render-tile-entities");
            Wrapper.getInstance().getActiveModProfile().passEvent(new fg());
            dt.w("set-tile-entities");
            Set<akw> set = this.n;
            synchronized (set) {
                for (akw akw3 : this.n) {
                    bhc.a.a(akw3, f2, -1);
                }
            }
            this.finishTileEntities();
            if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
                boolean bl6 = net.badlion.clientcommon.util.h.cCx;
                net.badlion.clientcommon.util.h.cCx = true;
                db.jn.b(bk.b.SIGN);
                net.badlion.clientcommon.util.h.cCx = bl6;
            }
            dt.x("set-tile-entities");
            dt.w("destroy-progress");
            this.s();
            for (anb anb2 : this.getRenderedDamagedBlocks()) {
                Object object;
                cj cj2 = (cj)anb2.kB().ajl();
                akw akw5 = this.k.s(cj2);
                if (akw5 instanceof aky) {
                    object = (aky)akw5;
                    if (object.h != null) {
                        cj2 = cj2.a(cq.e);
                        akw5 = this.k.s(cj2);
                    } else if (object.f != null) {
                        cj2 = cj2.a(cq.c);
                        akw5 = this.k.s(cj2);
                    }
                }
                object = this.k.p(cj2).c();
                if (akw5 == null || !(object instanceof afs) && !(object instanceof agp) && !(object instanceof ajl) && !(object instanceof ajm)) continue;
                bhc.a.a(akw5, f2, anb2.aPp());
            }
            this.t();
            this.h.o.h();
            this.h.A.b();
            dt.x("destroy-progress");
        }
    }

    public Collection<anb> getRenderedDamagedBlocks() {
        Collection collection = this.x.values().stream().map(kw2 -> new anb(new aQt(kw2.b()), kw2.c())).collect(Collectors.toList());
        return ana.aPn().s(collection);
    }

    public String f() {
        int n2 = this.o.f.length;
        int n3 = 0;
        for (a a2 : this.m) {
            bhq bhq2 = a2.a.b;
            if (bhq2 == bhq.a || bhq2.a()) continue;
            ++n3;
        }
        return String.format("C: %d/%d %sD: %d, %s", n3, n2, this.h.G ? "(s) " : "", this.P, this.N.a());
    }

    public String g() {
        return "E: " + this.S + "/" + this.R + ", B: " + this.T + ", I: " + (this.R - this.T - this.S);
    }

    public void a(pk pk2, double d2, bia bia2, int n2, boolean bl2) {
        Object object;
        Object object3;
        boolean bl3;
        bic bic2;
        if (this.h.t.c != this.P) {
            this.a();
        }
        bl2 |= db.getInstance().fC().wr().aBP();
        this.k.B.a("camera");
        double d3 = pk2.s - this.C;
        double d4 = pk2.t - this.D;
        double d5 = pk2.u - this.E;
        if (this.F != pk2.ae || this.G != pk2.af || this.H != pk2.ag || d3 * d3 + d4 * d4 + d5 * d5 > 16.0) {
            this.C = pk2.s;
            this.D = pk2.t;
            this.E = pk2.u;
            this.F = pk2.ae;
            this.G = pk2.af;
            this.H = pk2.ag;
            this.o.a(pk2.s, pk2.u);
        }
        this.k.B.c("renderlistcamera");
        double d6 = pk2.P + (pk2.s - pk2.P) * d2;
        double d7 = pk2.Q + (pk2.t - pk2.Q) * d2;
        double d8 = pk2.R + (pk2.u - pk2.R) * d2;
        this.O.a(d6, d7, d8);
        this.k.B.c("cull");
        if (this.V != null) {
            bic2 = new bic(this.V);
            bic2.a(this.X.a, this.X.b, this.X.c);
            bia2 = bic2;
        }
        this.h.A.c("culling");
        bic2 = new cj(d6, d7 + (double)pk2.aS(), d8);
        bht bht2 = this.o.a((cj)bic2);
        cj cj2 = new cj(ns.c((double)(d6 / 16.0)) * 16, ns.c((double)(d7 / 16.0)) * 16, ns.c((double)(d8 / 16.0)) * 16);
        this.ac = this.ac || !this.l.isEmpty();
        this.I = pk2.s;
        this.J = pk2.t;
        this.K = pk2.u;
        this.L = pk2.z;
        this.M = pk2.y;
        if (net.badlion.clientcommon.hooks.d.a(pk2.s, pk2.t, pk2.u, pk2.y, pk2.z, this.ac, this.h.t.aB > 0)) {
            this.h.A.b();
            return;
        }
        this.ac = true;
        boolean bl4 = bl3 = this.V != null;
        if (!bl3 && this.ac) {
            Object object2;
            Object object4;
            Object object5;
            this.ac = false;
            this.m = Lists.newArrayList();
            object3 = Lists.newLinkedList();
            boolean bl5 = this.h.G;
            bht object22 = this.o.getRenderChunk(ns.c((double)pk2.s), ns.c((double)Math.min(248.0, Math.max(0.0, pk2.t))), ns.c((double)pk2.u));
            if (bht2 != null) {
                if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue()) {
                    object = new a(bht2, null, 0);
                    if (bl2 && this.k.p((cj)bic2).c().c()) {
                        bl5 = false;
                    }
                    bht2.a(n2);
                    object3.add(object);
                    if (this.h.t.aB > 0 && object22 != null && !object22.equals(bht2)) {
                        object22.a(n2);
                        object3.add(new a(object22, null, 0));
                    }
                } else {
                    boolean bl6 = false;
                    object5 = new a(bht2, null, 0);
                    object4 = this.c((cj)bic2);
                    if (object4.size() == 1) {
                        object2 = this.a(pk2, d2);
                        cq[] cqArray = cq.a(((Vector3f)object2).x, ((Vector3f)object2).y, ((Vector3f)object2).z).d();
                        object4.remove(cqArray);
                    }
                    if (object4.isEmpty()) {
                        bl6 = true;
                    }
                    if (bl6 && !bl2) {
                        this.m.add((a)object5);
                    } else {
                        if (bl2 && this.k.p((cj)bic2).c().c()) {
                            bl5 = false;
                        }
                        bht2.a(n2);
                        object3.add(object5);
                        if (this.h.t.aB > 0 && object22 != null && !object22.equals(bht2)) {
                            object22.a(n2);
                            object3.add(new a(object22, null, 0));
                        }
                    }
                }
            } else {
                int n3 = bic2.o() > 0 ? 248 : 8;
                for (int i2 = -this.P; i2 <= this.P; ++i2) {
                    for (int i3 = -this.P; i3 <= this.P; ++i3) {
                        object2 = this.o.getRenderChunk((i2 << 4) + 8, n3, (i3 << 4) + 8);
                        if (object2 == null || !bia2.a(((bht)object2).c)) continue;
                        ((bht)object2).a(n2);
                        object3.add(new a((bht)object2, null, 0));
                    }
                }
                if (this.h.t.aB > 0 && object22 != null && !bia2.a(object22.c)) {
                    object22.a(n2);
                    object3.add(new a(object22, null, 0));
                }
            }
            while (!object3.isEmpty()) {
                object = (a)object3.poll();
                object5 = ((a)object).a;
                object4 = ((a)object).b;
                object2 = ((bht)object5).j();
                this.m.add((a)object);
                for (cq cq2 : cq.n) {
                    bht bht3 = this.a(cj2, (bht)object5, cq2);
                    if (bl5 && ((a)object).c.contains((Object)cq2.d()) || bl5 && object4 != null && !((bht)object5).g().a(((cq)((Object)object4)).d(), cq2) || bht3 == null || !bht3.a(n2) || !bia2.a(bht3.c) || !Wrapper.getInstance().shouldRenderChunk(bht3)) continue;
                    a a2 = new a(bht3, cq2, ((a)object).d + 1);
                    a2.c.addAll(((a)object).c);
                    a2.c.add(cq2);
                    object3.add(a2);
                }
            }
        }
        if (this.U) {
            this.a(d6, d7, d8);
            this.U = false;
        }
        if (agf.aAa()) {
            this.l.clear();
            for (a a3 : this.m) {
                bht bht4 = a3.a;
                if (!bht4.l() && bht4.b != null && bht4.b != bhq.a) continue;
                this.ac = true;
                this.N.b(bht4);
                if (bht4.b != null && bht4.b != bhq.a) {
                    bht4.a(false);
                    continue;
                }
                bht4.a(true);
            }
            this.N.e();
            return;
        }
        this.N.e();
        object3 = this.l;
        this.l = Sets.newLinkedHashSet();
        for (a a3 : this.m) {
            object = a3.a;
            if (!((bht)object).l() && (object3.isEmpty() || !object3.contains(object))) continue;
            this.ac = true;
            if (this.a(cj2, a3.a)) {
                this.h.A.a("build near");
                this.N.b((bht)object);
                ((bht)object).a(false);
                this.h.A.b();
                continue;
            }
            this.l.add((bht)object);
        }
        this.l.addAll((Collection<bht>)object3);
        this.h.A.b();
    }

    private boolean a(cj cj2, bht bht2) {
        cj cj3 = bht2.j();
        return ns.a((int)(cj2.n() - cj3.n())) > 16 ? false : (ns.a((int)(cj2.o() - cj3.o())) > 16 ? false : ns.a((int)(cj2.p() - cj3.p())) <= 16);
    }

    private Set<cq> c(cj cj2) {
        bhw bhw2 = new bhw();
        cj cj3 = new cj(cj2.n() >> 4 << 4, cj2.o() >> 4 << 4, cj2.p() >> 4 << 4);
        amy amy2 = this.k.f(cj3);
        for (cj.a a2 : cj.b((cj)cj3, (cj)cj3.a(15, 15, 15))) {
            if (!amy2.a((cj)a2).c()) continue;
            bhw2.a((cj)a2);
        }
        return bhw2.b(cj2);
    }

    private bht a(cj cj2, bht bht2, cq cq2) {
        cj cj3 = bht2.a(cq2);
        return ns.a((int)(cj2.n() - cj3.n())) > this.P * 16 ? null : (cj3.o() >= 0 && cj3.o() < 256 ? (ns.a((int)(cj2.p() - cj3.p())) > this.P * 16 ? null : this.o.a(cj3)) : null);
    }

    private void a(double d2, double d3, double d4) {
        this.V = new bib();
        ((bib)this.V).b();
        bqq bqq2 = new bqq(this.V.c);
        bqq2.transpose();
        bqq bqq3 = new bqq(this.V.b);
        bqq3.transpose();
        bqq bqq4 = new bqq();
        bqq.mul((Matrix4f)bqq3, (Matrix4f)bqq2, (Matrix4f)bqq4);
        bqq4.invert();
        this.X.a = d2;
        this.X.b = d3;
        this.X.c = d4;
        this.W[0] = new Vector4f(-1.0f, -1.0f, -1.0f, 1.0f);
        this.W[1] = new Vector4f(1.0f, -1.0f, -1.0f, 1.0f);
        this.W[2] = new Vector4f(1.0f, 1.0f, -1.0f, 1.0f);
        this.W[3] = new Vector4f(-1.0f, 1.0f, -1.0f, 1.0f);
        this.W[4] = new Vector4f(-1.0f, -1.0f, 1.0f, 1.0f);
        this.W[5] = new Vector4f(1.0f, -1.0f, 1.0f, 1.0f);
        this.W[6] = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.W[7] = new Vector4f(-1.0f, 1.0f, 1.0f, 1.0f);
        for (int i2 = 0; i2 < 8; ++i2) {
            bqq.transform((Matrix4f)bqq4, (Vector4f)this.W[i2], (Vector4f)this.W[i2]);
            this.W[i2].x /= this.W[i2].w;
            this.W[i2].y /= this.W[i2].w;
            this.W[i2].z /= this.W[i2].w;
            this.W[i2].w = 1.0f;
        }
    }

    protected Vector3f a(pk pk2, double d2) {
        float f2 = (float)((double)pk2.B + (double)(pk2.z - pk2.B) * d2);
        float f3 = (float)((double)pk2.A + (double)(pk2.y - pk2.A) * d2);
        if (ave.A().t.aB == 2) {
            f2 += 180.0f;
        }
        float f4 = ns.b((float)(-f3 * ((float)Math.PI / 180) - (float)Math.PI));
        float f5 = ns.a((float)(-f3 * ((float)Math.PI / 180) - (float)Math.PI));
        float f6 = -ns.b((float)(-f2 * ((float)Math.PI / 180)));
        float f7 = ns.a((float)(-f2 * ((float)Math.PI / 180)));
        return new Vector3f(f5 * f6, f7, f4 * f6);
    }

    public int a(adf adf2, double d2, int n2, pk pk2) {
        avc.a();
        if (adf2 == adf.d) {
            this.h.A.a("translucent_sort");
            double d3 = pk2.s - this.Z;
            double d4 = pk2.t - this.aa;
            double d5 = pk2.u - this.ab;
            if (d3 * d3 + d4 * d4 + d5 * d5 > 1.0) {
                this.Z = pk2.s;
                this.aa = pk2.t;
                this.ab = pk2.u;
                int n3 = 0;
                List<a> list = this.m;
                int n4 = list.size();
                for (int i2 = 0; i2 < n4; ++i2) {
                    a a2 = list.get(i2);
                    if (n3 == 16) break;
                    if (!a2.a.b.d(adf2) || n3++ >= 15) continue;
                    this.N.c(a2.a);
                }
            }
            this.h.A.b();
        }
        this.h.A.a("filterempty");
        int n5 = 0;
        boolean bl2 = adf2 == adf.d;
        int n6 = bl2 ? this.m.size() - 1 : 0;
        int n7 = bl2 ? -1 : this.m.size();
        int n8 = bl2 ? -1 : 1;
        for (int i3 = n6; i3 != n7; i3 += n8) {
            bht bht2 = this.m.get((int)i3).a;
            if (bht2.g().b(adf2)) continue;
            ++n5;
            this.O.a(bht2, adf2);
        }
        if (Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() && this.h.o.fogNormal) {
            bfl.n();
        }
        this.h.A.c("render_" + adf2);
        this.a(adf2);
        this.h.A.b();
        return n5;
    }

    private void a(adf adf2) {
        this.h.o.i();
        if (bqs.f()) {
            GL11.glEnableClientState((int)32884);
            bqs.l(bqs.q);
            GL11.glEnableClientState((int)32888);
            bqs.l(bqs.r);
            GL11.glEnableClientState((int)32888);
            bqs.l(bqs.q);
            GL11.glEnableClientState((int)32886);
        }
        this.O.a(adf2);
        if (bqs.f()) {
            for (bmv bmv2 : bms.a.h()) {
                bmv.b b2 = bmv2.b();
                int n2 = bmv2.d();
                switch (b2) {
                    case a: {
                        GL11.glDisableClientState((int)32884);
                        break;
                    }
                    case d: {
                        bqs.l(bqs.q + n2);
                        GL11.glDisableClientState((int)32888);
                        bqs.l(bqs.q);
                        break;
                    }
                    case c: {
                        GL11.glDisableClientState((int)32886);
                        bfl.G();
                    }
                }
            }
        }
        this.h.o.h();
    }

    private void a(Iterator<kw> iterator) {
        while (iterator.hasNext()) {
            kw kw2 = iterator.next();
            int n2 = kw2.d();
            if (this.w - n2 <= 400) continue;
            iterator.remove();
        }
    }

    public void j() {
        ++this.w;
        if (this.w % 20 == 0) {
            this.a(this.x.values().iterator());
        }
    }

    private void r() {
        bfl.n();
        bfl.c();
        if (!this.h.f.t.d()) {
            bfl.l();
        }
        bfl.a(770, 771, 1, 0);
        avc.a();
        bfl.a(false);
        this.i.a(f);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        for (int i2 = 0; i2 < 6; ++i2) {
            bfl.E();
            if (i2 == 1) {
                bfl.b(90.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i2 == 2) {
                bfl.b(-90.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i2 == 3) {
                bfl.b(180.0f, 1.0f, 0.0f, 0.0f);
            }
            if (i2 == 4) {
                bfl.b(90.0f, 0.0f, 0.0f, 1.0f);
            }
            if (i2 == 5) {
                bfl.b(-90.0f, 0.0f, 0.0f, 1.0f);
            }
            bfd2.a(7, bms.i);
            bfd2.b(-100.0, -100.0, -100.0).a(0.0, 0.0).b(40, 40, 40, 255).d();
            bfd2.b(-100.0, -100.0, 100.0).a(0.0, 16.0).b(40, 40, 40, 255).d();
            bfd2.b(100.0, -100.0, 100.0).a(16.0, 16.0).b(40, 40, 40, 255).d();
            bfd2.b(100.0, -100.0, -100.0).a(16.0, 0.0).b(40, 40, 40, 255).d();
            bfx2.b();
            bfl.F();
        }
        bfl.a(true);
        bfl.w();
        bfl.d();
    }

    public void a(float f2, int n2) {
        Object object;
        Object object2;
        if (Wrapper.getInstance().getActiveModProfile().getPackTweaks().arr()) {
            object2 = new aQl(d);
            object = new aQl(c);
            if (db.jz.a(this.k.getBadlionWorld(), (WJ)object2, (WJ)object, f2)) {
                return;
            }
        }
        if (this.h.f.t.q() == 1) {
            this.r();
        } else if (this.h.f.t.d()) {
            float f3;
            float f4;
            int n3;
            int n4;
            float f5;
            float f6;
            float f7;
            object2 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
            if (((Ys)object2).isEnabled()) {
                if (((abS)object2).ash() == abS.a.NETHER) {
                    return;
                }
                if (((abS)object2).ash() == abS.a.END) {
                    this.r();
                    return;
                }
            }
            bfl.x();
            object = this.k.a(this.h.ac(), f2);
            float f8 = (float)((aui)object).a;
            float f9 = (float)((aui)object).b;
            float f10 = (float)((aui)object).c;
            if (n2 != 2) {
                float f11 = (f8 * 30.0f + f9 * 59.0f + f10 * 11.0f) / 100.0f;
                float f12 = (f8 * 30.0f + f9 * 70.0f) / 100.0f;
                float f13 = (f8 * 30.0f + f10 * 70.0f) / 100.0f;
                f8 = f11;
                f9 = f12;
                f10 = f13;
            }
            bfl.c(f8, f9, f10);
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            bfl.a(false);
            bfl.m();
            bfl.c(f8, f9, f10);
            if (this.Y) {
                this.u.a();
                GL11.glEnableClientState((int)32884);
                GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                this.u.a(7);
                this.u.b();
                GL11.glDisableClientState((int)32884);
            } else {
                bfl.o(this.q);
            }
            bfl.n();
            bfl.c();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            avc.a();
            float[] fArray = this.k.t.a(this.k.c(f2), f2);
            if (fArray != null) {
                bfl.x();
                bfl.j(7425);
                bfl.E();
                bfl.b(90.0f, 1.0f, 0.0f, 0.0f);
                bfl.b(ns.a((float)this.k.d(f2)) < 0.0f ? 180.0f : 0.0f, 0.0f, 0.0f, 1.0f);
                bfl.b(90.0f, 0.0f, 0.0f, 1.0f);
                f7 = fArray[0];
                f6 = fArray[1];
                float f14 = fArray[2];
                if (n2 != 2) {
                    float f15 = (f7 * 30.0f + f6 * 59.0f + f14 * 11.0f) / 100.0f;
                    float f16 = (f7 * 30.0f + f6 * 70.0f) / 100.0f;
                    f5 = (f7 * 30.0f + f14 * 70.0f) / 100.0f;
                    f7 = f15;
                    f6 = f16;
                    f14 = f5;
                }
                bfd2.a(6, bms.f);
                bfd2.b(0.0, 100.0, 0.0).a(f7, f6, f14, fArray[3]).d();
                n4 = 16;
                for (n3 = 0; n3 <= 16; ++n3) {
                    f5 = (float)n3 * (float)Math.PI * 2.0f / 16.0f;
                    f4 = ns.a((float)f5);
                    f3 = ns.b((float)f5);
                    bfd2.b((double)(f4 * 120.0f), (double)(f3 * 120.0f), (double)(-f3 * 40.0f * fArray[3])).a(fArray[0], fArray[1], fArray[2], 0.0f).d();
                }
                bfx2.b();
                bfl.F();
                bfl.j(7424);
            }
            bfl.w();
            bfl.a(770, 1, 1, 0);
            bfl.E();
            f7 = 1.0f - this.k.j(f2);
            bfl.c(1.0f, 1.0f, 1.0f, f7);
            bfl.b(-90.0f, 0.0f, 1.0f, 0.0f);
            bfl.b(this.k.c(f2) * 360.0f, 1.0f, 0.0f, 0.0f);
            f6 = 30.0f;
            this.i.a(d);
            bfd2.a(7, bms.g);
            bfd2.b((double)(-f6), 100.0, (double)(-f6)).a(0.0, 0.0).d();
            bfd2.b((double)f6, 100.0, (double)(-f6)).a(1.0, 0.0).d();
            bfd2.b((double)f6, 100.0, (double)f6).a(1.0, 1.0).d();
            bfd2.b((double)(-f6), 100.0, (double)f6).a(0.0, 1.0).d();
            bfx2.b();
            f6 = 20.0f;
            this.i.a(c);
            int n5 = this.k.x();
            n4 = n5 % 4;
            n3 = n5 / 4 % 2;
            f5 = (float)(n4 + 0) / 4.0f;
            f4 = (float)(n3 + 0) / 2.0f;
            f3 = (float)(n4 + 1) / 4.0f;
            float f17 = (float)(n3 + 1) / 2.0f;
            bfd2.a(7, bms.g);
            bfd2.b((double)(-f6), -100.0, (double)f6).a(f3, f17).d();
            bfd2.b((double)f6, -100.0, (double)f6).a(f5, f17).d();
            bfd2.b((double)f6, -100.0, (double)(-f6)).a(f5, f4).d();
            bfd2.b((double)(-f6), -100.0, (double)(-f6)).a(f3, f4).d();
            bfx2.b();
            bfl.x();
            float f18 = this.k.g(f2) * f7;
            if (f18 > 0.0f) {
                bfl.c(f18, f18, f18, f18);
                if (this.Y) {
                    this.t.a();
                    GL11.glEnableClientState((int)32884);
                    GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                    this.t.a(7);
                    this.t.b();
                    GL11.glDisableClientState((int)32884);
                } else {
                    bfl.o(this.p);
                }
            }
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            bfl.k();
            bfl.d();
            bfl.m();
            bfl.F();
            bfl.x();
            bfl.c(0.0f, 0.0f, 0.0f);
            double d2 = this.h.h.e((float)f2).b - this.k.X();
            if (d2 < 0.0) {
                bfl.E();
                bfl.b(0.0f, 12.0f, 0.0f);
                if (this.Y) {
                    this.v.a();
                    GL11.glEnableClientState((int)32884);
                    GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                    this.v.a(7);
                    this.v.b();
                    GL11.glDisableClientState((int)32884);
                } else {
                    bfl.o(this.r);
                }
                bfl.F();
                float f19 = 1.0f;
                float f20 = -((float)(d2 + 65.0));
                float f21 = -1.0f;
                bfd2.a(7, bms.f);
                bfd2.b(-1.0, (double)f20, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, (double)f20, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, (double)f20, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, (double)f20, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, (double)f20, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, (double)f20, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, (double)f20, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, (double)f20, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
                bfd2.b(-1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, -1.0, 1.0).b(0, 0, 0, 255).d();
                bfd2.b(1.0, -1.0, -1.0).b(0, 0, 0, 255).d();
                bfx2.b();
            }
            if (this.k.t.g()) {
                bfl.c(f8 * 0.2f + 0.04f, f9 * 0.2f + 0.04f, f10 * 0.6f + 0.1f);
            } else {
                bfl.c(f8, f9, f10);
            }
            bfl.E();
            bfl.b(0.0f, -((float)(d2 - 16.0)), 0.0f);
            bfl.o(this.r);
            bfl.F();
            bfl.w();
            bfl.a(true);
        }
    }

    public void b(float f2, int n2) {
        abS abS2 = db.getInstance().getWrapper().getActiveModProfile().getTimeChanger();
        if (this.h.f.t.d() && (!abS2.isEnabled() || abS2.ash() == abS.a.REGULAR)) {
            bfx bfx2 = bfx.a();
            bfd bfd2 = bfx2.c();
            bfl.p();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            aui aui2 = this.k.e(f2);
            float f3 = (float)(this.h.ac().Q + (this.h.ac().t - this.h.ac().Q) * (double)f2);
            float f4 = (float)aui2.a;
            float f5 = (float)aui2.b;
            float f6 = (float)aui2.c;
            float f7 = this.k.t.f() - f3 + 0.33f;
            if (n2 != 2) {
                float f8 = (f4 * 30.0f + f5 * 59.0f + f6 * 11.0f) / 100.0f;
                float f9 = (f4 * 30.0f + f5 * 70.0f) / 100.0f;
                float f10 = (f4 * 30.0f + f6 * 70.0f) / 100.0f;
                f4 = f8;
                f5 = f9;
                f6 = f10;
            }
            double d2 = (float)this.w + f2;
            double d3 = this.h.ac().p + (this.h.ac().s - this.h.ac().p) * (double)f2 + d2 * (double)0.03f;
            double d4 = this.h.ac().r + (this.h.ac().u - this.h.ac().r) * (double)f2 + 3.96;
            int n3 = 12;
            float f11 = (float)n3 * 256.0f;
            int n4 = ns.c((double)(d3 / (double)f11));
            int n5 = ns.c((double)(d4 / (double)f11));
            d3 -= (double)((float)n4 * f11);
            d4 -= (double)((float)n5 * f11);
            this.i.a(e);
            if (this.h.t.e() == 2) {
                for (int i2 = 0; i2 < 2; ++i2) {
                    if (i2 == 0) {
                        bfl.a(false, false, false, false);
                    } else {
                        switch (n2) {
                            case 0: {
                                bfl.a(false, true, true, true);
                                break;
                            }
                            case 1: {
                                bfl.a(true, false, false, true);
                                break;
                            }
                            case 2: {
                                bfl.a(true, true, true, true);
                            }
                        }
                    }
                    cI.a(bfd2, (float)d3, f7, (float)d4, f4, f5, f6, true, n3);
                }
            } else {
                cI.a(bfd2, (float)d3, f7, (float)d4, f4, f5, f6, false, n3);
            }
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            bfl.k();
            bfl.o();
        }
    }

    public boolean a(double d2, double d3, double d4, float f2) {
        return false;
    }

    public void a(long l2) {
        this.ac |= this.N.a(l2);
        if (!this.l.isEmpty()) {
            bht bht2;
            Iterator<bht> iterator = this.l.iterator();
            while (iterator.hasNext() && this.N.a(bht2 = iterator.next())) {
                bht2.a(false);
                iterator.remove();
                long l3 = l2 - System.nanoTime();
                if (l3 >= 0L) continue;
                break;
            }
        }
    }

    public void a(pk pk2, float f2) {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        ams ams2 = this.k.af();
        double d2 = this.h.t.c * 16;
        if (pk2.s >= ams2.d() - d2 || pk2.s <= ams2.b() + d2 || pk2.u >= ams2.e() - d2 || pk2.u <= ams2.c() + d2) {
            float f3;
            double d3;
            double d4;
            float f4;
            double d5 = 1.0 - ams2.a(pk2) / d2;
            d5 = Math.pow(d5, 4.0);
            double d6 = pk2.P + (pk2.s - pk2.P) * (double)f2;
            double d7 = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
            double d8 = pk2.R + (pk2.u - pk2.R) * (double)f2;
            bfl.l();
            bfl.a(770, 1, 1, 0);
            this.i.a(g);
            bfl.a(false);
            bfl.E();
            int n2 = ams2.a().a();
            float f5 = (float)(n2 >> 16 & 0xFF) / 255.0f;
            float f6 = (float)(n2 >> 8 & 0xFF) / 255.0f;
            float f7 = (float)(n2 & 0xFF) / 255.0f;
            bfl.c(f5, f6, f7, (float)d5);
            bfl.a(-3.0f, -3.0f);
            bfl.q();
            bfl.a(516, 0.1f);
            bfl.d();
            bfl.p();
            float f8 = (float)(ave.J() % 3000L) / 3000.0f;
            float f9 = 0.0f;
            float f10 = 0.0f;
            float f11 = 128.0f;
            bfd2.a(7, bms.g);
            bfd2.c(-d6, -d7, -d8);
            double d9 = Math.max((double)ns.c((double)(d8 - d2)), ams2.c());
            double d10 = Math.min((double)ns.f((double)(d8 + d2)), ams2.e());
            if (d6 > ams2.d() - d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    bfd2.b(ams2.d(), 256.0, d4).a(f8 + f4, f8 + 0.0f).d();
                    bfd2.b(ams2.d(), 256.0, d4 + d3).a(f8 + f3 + f4, f8 + 0.0f).d();
                    bfd2.b(ams2.d(), 0.0, d4 + d3).a(f8 + f3 + f4, f8 + 128.0f).d();
                    bfd2.b(ams2.d(), 0.0, d4).a(f8 + f4, f8 + 128.0f).d();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            if (d6 < ams2.b() + d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    bfd2.b(ams2.b(), 256.0, d4).a(f8 + f4, f8 + 0.0f).d();
                    bfd2.b(ams2.b(), 256.0, d4 + d3).a(f8 + f3 + f4, f8 + 0.0f).d();
                    bfd2.b(ams2.b(), 0.0, d4 + d3).a(f8 + f3 + f4, f8 + 128.0f).d();
                    bfd2.b(ams2.b(), 0.0, d4).a(f8 + f4, f8 + 128.0f).d();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            d9 = Math.max((double)ns.c((double)(d6 - d2)), ams2.b());
            d10 = Math.min((double)ns.f((double)(d6 + d2)), ams2.d());
            if (d8 > ams2.e() - d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    bfd2.b(d4, 256.0, ams2.e()).a(f8 + f4, f8 + 0.0f).d();
                    bfd2.b(d4 + d3, 256.0, ams2.e()).a(f8 + f3 + f4, f8 + 0.0f).d();
                    bfd2.b(d4 + d3, 0.0, ams2.e()).a(f8 + f3 + f4, f8 + 128.0f).d();
                    bfd2.b(d4, 0.0, ams2.e()).a(f8 + f4, f8 + 128.0f).d();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            if (d8 < ams2.c() + d2) {
                f4 = 0.0f;
                d4 = d9;
                while (d4 < d10) {
                    d3 = Math.min(1.0, d10 - d4);
                    f3 = (float)d3 * 0.5f;
                    bfd2.b(d4, 256.0, ams2.c()).a(f8 + f4, f8 + 0.0f).d();
                    bfd2.b(d4 + d3, 256.0, ams2.c()).a(f8 + f3 + f4, f8 + 0.0f).d();
                    bfd2.b(d4 + d3, 0.0, ams2.c()).a(f8 + f3 + f4, f8 + 128.0f).d();
                    bfd2.b(d4, 0.0, ams2.c()).a(f8 + f4, f8 + 128.0f).d();
                    d4 += 1.0;
                    f4 += 0.5f;
                }
            }
            bfx2.b();
            bfd2.c(0.0, 0.0, 0.0);
            bfl.o();
            bfl.c();
            bfl.a(0.0f, 0.0f);
            bfl.r();
            bfl.d();
            bfl.k();
            bfl.F();
            bfl.a(true);
        }
    }

    private void s() {
        bfl.a(774, 768, 1, 0);
        bfl.l();
        bfl.c(1.0f, 1.0f, 1.0f, 0.5f);
        bfl.a(-3.0f, -3.0f);
        bfl.q();
        bfl.a(516, 0.1f);
        bfl.d();
        bfl.E();
    }

    private void t() {
        bfl.c();
        bfl.a(0.0f, 0.0f);
        bfl.r();
        bfl.d();
        bfl.a(true);
        bfl.F();
    }

    public void a(bfx bfx2, bfd bfd2, pk pk2, float f2) {
        double d2 = pk2.P + (pk2.s - pk2.P) * (double)f2;
        double d3 = pk2.Q + (pk2.t - pk2.Q) * (double)f2;
        double d4 = pk2.R + (pk2.u - pk2.R) * (double)f2;
        Collection<anb> collection = this.getRenderedDamagedBlocks();
        if (!collection.isEmpty()) {
            this.i.a(bmh.g);
            this.s();
            bfd2.a(7, bms.a);
            bfd2.c(-d2, -d3, -d4);
            bfd2.c();
            Iterator<anb> iterator = collection.iterator();
            while (iterator.hasNext()) {
                anb anb2 = iterator.next();
                cj cj2 = (cj)anb2.kB().ajl();
                double d5 = (double)cj2.n() - d2;
                double d6 = (double)cj2.o() - d3;
                double d7 = (double)cj2.p() - d4;
                afh afh2 = this.k.p(cj2).c();
                if (afh2 instanceof afs || afh2 instanceof agp || afh2 instanceof ajl || afh2 instanceof ajm) continue;
                if (d5 * d5 + d6 * d6 + d7 * d7 > 1024.0) {
                    iterator.remove();
                    continue;
                }
                alz alz2 = this.k.p(cj2);
                if (alz2.c().t() == arm.a) continue;
                int n2 = anb2.aPp();
                bmi bmi2 = this.z[n2];
                bgd bgd2 = this.h.ae();
                bgd2.a(alz2, cj2, bmi2, this.k);
            }
            bfx2.b();
            bfd2.c(0.0, 0.0, 0.0);
            this.t();
        }
    }

    public void a(wn wn2, auh auh2, int n2, float f2) {
        if (!BlockOverlay.drawSelectionBox(auh2, n2) && n2 == 0 && auh2.a == auh.a.b) {
            bfl.l();
            bfl.a(770, 771, 1, 0);
            bfl.c(0.0f, 0.0f, 0.0f, 0.4f);
            GL11.glLineWidth((float)2.0f);
            bfl.x();
            bfl.a(false);
            float f3 = 0.002f;
            cj cj2 = auh2.a();
            afh afh2 = this.k.p(cj2).c();
            if (afh2.t() != arm.a && this.k.af().a(cj2)) {
                afh2.a((adq)this.k, cj2);
                double d2 = wn2.P + (wn2.s - wn2.P) * (double)f2;
                double d3 = wn2.Q + (wn2.t - wn2.Q) * (double)f2;
                double d4 = wn2.R + (wn2.u - wn2.R) * (double)f2;
                bfr.a(afh2.b(this.k, cj2).b(0.002f, 0.002f, 0.002f).c(-d2, -d3, -d4));
            }
            bfl.a(true);
            bfl.w();
            bfl.k();
        }
    }

    public static void a(aug aug2) {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(3, bms.e);
        bfd2.b(aug2.a, aug2.b, aug2.c).d();
        bfd2.b(aug2.d, aug2.b, aug2.c).d();
        bfd2.b(aug2.d, aug2.b, aug2.f).d();
        bfd2.b(aug2.a, aug2.b, aug2.f).d();
        bfd2.b(aug2.a, aug2.b, aug2.c).d();
        bfx2.b();
        bfd2.a(3, bms.e);
        bfd2.b(aug2.a, aug2.e, aug2.c).d();
        bfd2.b(aug2.d, aug2.e, aug2.c).d();
        bfd2.b(aug2.d, aug2.e, aug2.f).d();
        bfd2.b(aug2.a, aug2.e, aug2.f).d();
        bfd2.b(aug2.a, aug2.e, aug2.c).d();
        bfx2.b();
        bfd2.a(1, bms.e);
        bfd2.b(aug2.a, aug2.b, aug2.c).d();
        bfd2.b(aug2.a, aug2.e, aug2.c).d();
        bfd2.b(aug2.d, aug2.b, aug2.c).d();
        bfd2.b(aug2.d, aug2.e, aug2.c).d();
        bfd2.b(aug2.d, aug2.b, aug2.f).d();
        bfd2.b(aug2.d, aug2.e, aug2.f).d();
        bfd2.b(aug2.a, aug2.b, aug2.f).d();
        bfd2.b(aug2.a, aug2.e, aug2.f).d();
        bfx2.b();
    }

    public static void a(aug aug2, int n2, int n3, int n4, int n5) {
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(3, bms.f);
        bfd2.b(aug2.a, aug2.b, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.b, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.b, aug2.f).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.a, aug2.b, aug2.f).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.a, aug2.b, aug2.c).b(n2, n3, n4, n5).d();
        bfx2.b();
        bfd2.a(3, bms.f);
        bfd2.b(aug2.a, aug2.e, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.e, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.e, aug2.f).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.a, aug2.e, aug2.f).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.a, aug2.e, aug2.c).b(n2, n3, n4, n5).d();
        bfx2.b();
        bfd2.a(1, bms.f);
        bfd2.b(aug2.a, aug2.b, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.a, aug2.e, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.b, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.e, aug2.c).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.b, aug2.f).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.d, aug2.e, aug2.f).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.a, aug2.b, aug2.f).b(n2, n3, n4, n5).d();
        bfd2.b(aug2.a, aug2.e, aug2.f).b(n2, n3, n4, n5).d();
        bfx2.b();
    }

    private void b(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.o.a(n2, n3, n4, n5, n6, n7);
    }

    public void a(cj cj2) {
        int n2 = cj2.n();
        int n3 = cj2.o();
        int n4 = cj2.p();
        this.b(n2 - 1, n3 - 1, n4 - 1, n2 + 1, n3 + 1, n4 + 1);
    }

    public void b(cj cj2) {
        int n2 = cj2.n();
        int n3 = cj2.o();
        int n4 = cj2.p();
        this.b(n2 - 1, n3 - 1, n4 - 1, n2 + 1, n3 + 1, n4 + 1);
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.b(n2 - 1, n3 - 1, n4 - 1, n5 + 1, n6 + 1, n7 + 1);
    }

    public void a(String string, cj cj2) {
        bpj bpj2 = this.y.get(cj2);
        if (bpj2 != null) {
            this.h.W().b(bpj2);
            this.y.remove(cj2);
        }
        if (string != null) {
            aak aak2 = aak.b((String)string);
            if (aak2 != null) {
                this.h.q.a(aak2.g());
            }
            bpf bpf2 = bpf.a((jy)new jy(string), (float)cj2.n(), (float)cj2.o(), (float)cj2.p());
            this.y.put(cj2, (bpj)bpf2);
            this.h.W().a((bpj)bpf2);
        }
    }

    public void a(String string, double d2, double d3, double d4, float f2, float f3) {
    }

    public void a(wn wn2, String string, double d2, double d3, double d4, float f2, float f3) {
    }

    public void a(int n2, boolean bl2, final double d2, final double d3, final double d4, double d5, double d6, double d7, int ... nArray) {
        try {
            this.b(n2, bl2, d2, d3, d4, d5, d6, d7, nArray);
        }
        catch (Throwable throwable) {
            b b2 = b.a(throwable, "Exception while adding particle");
            c c2 = b2.a("Particle being added");
            c2.a("ID", (Object)n2);
            if (nArray != null) {
                c2.a("Parameters", (Object)nArray);
            }
            c2.a("Position", (Callable)new Callable<String>(){

                public String a() {
                    return c.a((double)d2, (double)d3, (double)d4);
                }

                @Override
                public /* synthetic */ Object call() {
                    return this.a();
                }
            });
            throw new e(b2);
        }
    }

    private void a(cy cy2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        this.a(cy2.c(), cy2.e(), d2, d3, d4, d5, d6, d7, nArray);
    }

    private beb b(int n2, boolean bl2, double d2, double d3, double d4, double d5, double d6, double d7, int ... nArray) {
        if (this.h != null && this.h.ac() != null && this.h.j != null) {
            int n3 = this.h.t.aM;
            if (n3 == 1 && this.k.s.nextInt(3) == 0) {
                n3 = 2;
            }
            double d8 = this.h.ac().s - d2;
            double d9 = this.h.ac().t - d3;
            double d10 = this.h.ac().u - d4;
            if (bl2) {
                return this.h.j.a(n2, d2, d3, d4, d5, d6, d7, nArray);
            }
            double d11 = 16.0;
            return d8 * d8 + d9 * d9 + d10 * d10 > 256.0 ? null : (n3 > 1 ? null : this.h.j.a(n2, d2, d3, d4, d5, d6, d7, nArray));
        }
        return null;
    }

    public void a(pk pk2) {
    }

    public void b(pk pk2) {
        db.getInstance().getWrapper().getActiveModProfile().getOofMod().axv().p(pk2.getBadlionEntity());
    }

    public void k() {
    }

    public void a(int n2, cj cj2, int n3) {
        switch (n2) {
            case 1013: 
            case 1018: {
                if (this.h.ac() == null) break;
                double d2 = (double)cj2.n() - this.h.ac().s;
                double d3 = (double)cj2.o() - this.h.ac().t;
                double d4 = (double)cj2.p() - this.h.ac().u;
                double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
                double d6 = this.h.ac().s;
                double d7 = this.h.ac().t;
                double d8 = this.h.ac().u;
                if (d5 > 0.0) {
                    d6 += d2 / d5 * 2.0;
                    d7 += d3 / d5 * 2.0;
                    d8 += d4 / d5 * 2.0;
                }
                if (n2 == 1013) {
                    this.k.a(d6, d7, d8, "mob.wither.spawn", 1.0f, 1.0f, false);
                    break;
                }
                this.k.a(d6, d7, d8, "mob.enderdragon.end", 5.0f, 1.0f, false);
            }
        }
    }

    public void a(wn wn2, int n2, cj cj2, int n3) {
        Random random = this.k.s;
        switch (n2) {
            case 1000: {
                this.k.a(cj2, "random.click", 1.0f, 1.0f, false);
                break;
            }
            case 1001: {
                this.k.a(cj2, "random.click", 1.0f, 1.2f, false);
                break;
            }
            case 1002: {
                this.k.a(cj2, "random.bow", 1.0f, 1.2f, false);
                break;
            }
            case 1003: {
                this.k.a(cj2, "random.door_open", 1.0f, this.k.s.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1004: {
                this.k.a(cj2, "random.fizz", 0.5f, 2.6f + (random.nextFloat() - random.nextFloat()) * 0.8f, false);
                break;
            }
            case 1005: {
                if (zw.b(n3) instanceof aak) {
                    this.k.a(cj2, "records." + ((aak)zw.b((int)n3)).a);
                    break;
                }
                this.k.a(cj2, (String)null);
                break;
            }
            case 1006: {
                this.k.a(cj2, "random.door_close", 1.0f, this.k.s.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1007: {
                this.k.a(cj2, "mob.ghast.charge", 10.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1008: {
                this.k.a(cj2, "mob.ghast.fireball", 10.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1009: {
                this.k.a(cj2, "mob.ghast.fireball", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1010: {
                this.k.a(cj2, "mob.zombie.wood", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1011: {
                this.k.a(cj2, "mob.zombie.metal", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1012: {
                this.k.a(cj2, "mob.zombie.woodbreak", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1014: {
                this.k.a(cj2, "mob.wither.shoot", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1015: {
                this.k.a(cj2, "mob.bat.takeoff", 0.05f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1016: {
                this.k.a(cj2, "mob.zombie.infect", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1017: {
                this.k.a(cj2, "mob.zombie.unfect", 2.0f, (random.nextFloat() - random.nextFloat()) * 0.2f + 1.0f, false);
                break;
            }
            case 1020: {
                this.k.a(cj2, "random.anvil_break", 1.0f, this.k.s.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1021: {
                this.k.a(cj2, "random.anvil_use", 1.0f, this.k.s.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 1022: {
                this.k.a(cj2, "random.anvil_land", 0.3f, this.k.s.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 2000: {
                int n4 = n3 % 3 - 1;
                int n5 = n3 / 3 % 3 - 1;
                double d2 = (double)cj2.n() + (double)n4 * 0.6 + 0.5;
                double d3 = (double)cj2.o() + 0.5;
                double d4 = (double)cj2.p() + (double)n5 * 0.6 + 0.5;
                for (int i2 = 0; i2 < 10; ++i2) {
                    double d5 = random.nextDouble() * 0.2 + 0.01;
                    double d6 = d2 + (double)n4 * 0.01 + (random.nextDouble() - 0.5) * (double)n5 * 0.5;
                    double d7 = d3 + (random.nextDouble() - 0.5) * 0.5;
                    double d8 = d4 + (double)n5 * 0.01 + (random.nextDouble() - 0.5) * (double)n4 * 0.5;
                    double d9 = (double)n4 * d5 + random.nextGaussian() * 0.01;
                    double d10 = -0.03 + random.nextGaussian() * 0.01;
                    double d11 = (double)n5 * d5 + random.nextGaussian() * 0.01;
                    this.a(cy.l, d6, d7, d8, d9, d10, d11, new int[0]);
                }
                return;
            }
            case 2001: {
                afh afh2 = afh.c(n3 & 0xFFF);
                if (afh2.t() != arm.a) {
                    this.h.W().a((bpj)new bpf(new jy(afh2.H.a()), (afh2.H.d() + 1.0f) / 2.0f, afh2.H.e() * 0.8f, (float)cj2.n() + 0.5f, (float)cj2.o() + 0.5f, (float)cj2.p() + 0.5f));
                }
                this.h.j.a(cj2, afh2.a(n3 >> 12 & 0xFF));
                break;
            }
            case 2002: {
                int n6;
                double d12 = cj2.n();
                double d13 = cj2.o();
                double d14 = cj2.p();
                for (n6 = 0; n6 < 8; ++n6) {
                    this.a(cy.K, d12, d13, d14, random.nextGaussian() * 0.15, random.nextDouble() * 0.2, random.nextGaussian() * 0.15, zw.b((zw)zy.bz), n3);
                }
                n6 = zy.bz.g(n3);
                float f2 = (float)(n6 >> 16 & 0xFF) / 255.0f;
                float f3 = (float)(n6 >> 8 & 0xFF) / 255.0f;
                float f4 = (float)(n6 >> 0 & 0xFF) / 255.0f;
                cy cy2 = cy.n;
                if (zy.bz.h(n3)) {
                    cy2 = cy.o;
                }
                for (int i3 = 0; i3 < 100; ++i3) {
                    double d15 = random.nextDouble() * 4.0;
                    double d16 = random.nextDouble() * Math.PI * 2.0;
                    double d17 = Math.cos(d16) * d15;
                    double d18 = 0.01 + random.nextDouble() * 0.5;
                    double d19 = Math.sin(d16) * d15;
                    beb beb2 = this.b(cy2.c(), cy2.e(), d12 + d17 * 0.1, d13 + 0.3, d14 + d19 * 0.1, d17, d18, d19, new int[0]);
                    if (beb2 == null) continue;
                    float f5 = 0.75f + random.nextFloat() * 0.25f;
                    beb2.b(f2 * f5, f3 * f5, f4 * f5);
                    beb2.a((float)d15);
                }
                this.k.a(cj2, "game.potion.smash", 1.0f, this.k.s.nextFloat() * 0.1f + 0.9f, false);
                break;
            }
            case 2003: {
                double d20 = (double)cj2.n() + 0.5;
                double d21 = cj2.o();
                double d22 = (double)cj2.p() + 0.5;
                for (int i4 = 0; i4 < 8; ++i4) {
                    this.a(cy.K, d20, d21, d22, random.nextGaussian() * 0.15, random.nextDouble() * 0.2, random.nextGaussian() * 0.15, zw.b(zy.bH));
                }
                for (double d23 = 0.0; d23 < Math.PI * 2; d23 += 0.15707963267948966) {
                    this.a(cy.y, d20 + Math.cos(d23) * 5.0, d21 - 0.4, d22 + Math.sin(d23) * 5.0, Math.cos(d23) * -5.0, 0.0, Math.sin(d23) * -5.0, new int[0]);
                    this.a(cy.y, d20 + Math.cos(d23) * 5.0, d21 - 0.4, d22 + Math.sin(d23) * 5.0, Math.cos(d23) * -7.0, 0.0, Math.sin(d23) * -7.0, new int[0]);
                }
                return;
            }
            case 2004: {
                for (int i5 = 0; i5 < 20; ++i5) {
                    double d24 = (double)cj2.n() + 0.5 + ((double)this.k.s.nextFloat() - 0.5) * 2.0;
                    double d25 = (double)cj2.o() + 0.5 + ((double)this.k.s.nextFloat() - 0.5) * 2.0;
                    double d26 = (double)cj2.p() + 0.5 + ((double)this.k.s.nextFloat() - 0.5) * 2.0;
                    this.k.a(cy.l, d24, d25, d26, 0.0, 0.0, 0.0, new int[0]);
                    this.k.a(cy.A, d24, d25, d26, 0.0, 0.0, 0.0, new int[0]);
                }
                return;
            }
            case 2005: {
                ze.a((adm)this.k, (cj)cj2, (int)n3);
            }
        }
    }

    public void b(int n2, cj cj2, int n3) {
        if (n3 >= 0 && n3 < 10) {
            kw kw2 = this.x.get(n2);
            if (kw2 == null || kw2.b().n() != cj2.n() || kw2.b().o() != cj2.o() || kw2.b().p() != cj2.p()) {
                kw2 = new kw(n2, cj2);
                this.x.put(n2, kw2);
            }
            kw2.a(n3);
            kw2.b(this.w);
        } else {
            this.x.remove(n2);
        }
    }

    public void m() {
        this.ac = true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(Collection<akw> collection, Collection<akw> collection2) {
        Set<akw> set = this.n;
        synchronized (set) {
            this.n.removeAll(collection);
            this.n.addAll(collection2);
        }
    }

    public void startTileEntities() {
        if (this.tileEntityData == null) {
            return;
        }
        this.renderingTileEntities = true;
        GL15.glBindBuffer((int)34962, (int)this.tileEntityData.Mx());
        GL11.glVertexPointer((int)3, (int)5126, (int)24, (long)0L);
        GL11.glEnableClientState((int)32884);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)24, (long)12L);
        GL11.glEnableClientState((int)32888);
        GL11.glNormalPointer((int)5120, (int)24, (long)20L);
        GL11.glEnableClientState((int)32885);
    }

    public void finishTileEntities() {
        if (this.tileEntityData == null) {
            return;
        }
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32888);
        GL11.glDisableClientState((int)32885);
        GL15.glBindBuffer((int)34962, (int)0);
        this.renderingTileEntities = false;
    }

    class a {
        final bht a;
        final cq b;
        final Set<cq> c = EnumSet.noneOf(cq.class);
        final int d;

        private a(bht bht2, cq cq2, int n2) {
            this.a = bht2;
            this.b = cq2;
            this.d = n2;
        }
    }
}

