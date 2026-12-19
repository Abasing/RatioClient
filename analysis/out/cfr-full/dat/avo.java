/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  a
 *  afi
 *  ams
 *  arm
 *  auh$a
 *  auk
 *  avc
 *  awk
 *  awm
 *  bms
 *  bnq
 *  cj
 *  jy
 *  ns
 *  nx
 *  og
 *  org.apache.commons.lang3.mutable.MutableInt
 *  pe
 *  qc
 *  vy
 *  xg
 */
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.badlion.a.A;
import net.badlion.a.G;
import net.badlion.a.Mu;
import net.badlion.a.Ni;
import net.badlion.a.Nl;
import net.badlion.a.Xv;
import net.badlion.a.YC;
import net.badlion.a.aQl;
import net.badlion.a.aaW;
import net.badlion.a.afn;
import net.badlion.a.ais;
import net.badlion.a.as;
import net.badlion.a.asE;
import net.badlion.a.awy;
import net.badlion.a.axF;
import net.badlion.a.db;
import net.badlion.a.fE;
import net.badlion.a.yQ;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.m;
import net.badlion.clientcommon.mods.render.BedwarsTweaks;
import net.badlion.clientcommon.mods.render.aq;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import org.apache.commons.lang3.mutable.MutableInt;

public class avo
extends avp {
    private static final jy f = new jy("textures/misc/vignette.png");
    private static final jy g = new jy("textures/gui/widgets.png");
    private static final jy h = new jy("textures/misc/pumpkinblur.png");
    private final Random i = new Random();
    private final ave j;
    private final bjh k;
    private final avt l;
    private final awk m;
    private int n;
    private String o = "";
    private int p;
    private boolean q;
    public float a = 1.0f;
    public int r;
    private zx s;
    private final avv t;
    private final awm u;
    private final awh v;
    private int w;
    private String x = "";
    private String y = "";
    private int z;
    private int A;
    private int B;
    private int C = 0;
    private int D = 0;
    private long E = 0L;
    private long F = 0L;
    private MutableInt expBar1 = new MutableInt(-1);
    private MutableInt expBar2 = new MutableInt(-1);
    private MutableInt expBar3 = new MutableInt(-1);
    private MutableInt expBar4 = new MutableInt(-1);
    private MutableInt expBar5 = new MutableInt(-1);
    private MutableInt itemStackName = new MutableInt(-1);
    private Nl hotbarFull = new Nl(new aQl(g), "hotbar_full", true);
    private Nl hotbarSingle = new Nl(new aQl(g), "hotbar_single", true);
    private Map<String, Nl> playerStatQuads = new HashMap<String, Nl>();
    private Nl expBarQuad1 = new Nl(new aQl(d), "exp_bar_1", true);
    private Nl expBarQuad2 = new Nl(new aQl(d), "exp_bar_2", true);
    private Nl horseBar1 = new Nl(new aQl(d), "horse_bar_1", true);
    private Nl horseBar2 = new Nl(new aQl(d), "horse_bar_2", true);

    public avo(ave ave2) {
        this.j = ave2;
        this.k = ave2.ag();
        this.t = new avv(ave2);
        this.u = new awm(ave2);
        this.l = new avt(ave2);
        this.m = new awk(ave2);
        this.v = new awh(ave2, this);
        this.a();
    }

    public void a() {
        this.z = 10;
        this.A = 70;
        this.B = 20;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(float f2) {
        int n2;
        int n3;
        float f3;
        if (net.badlion.clientcommon.hooks.m.GuiIngameRenderGameOverlayPre(f2)) {
            return;
        }
        avr avr2 = new avr(this.j);
        int n4 = avr2.a();
        int n5 = avr2.b();
        this.j.o.j();
        db.getInstance().getWrapper().getActiveModProfile().passEvent(new fE());
        bfl.l();
        if (ave.w()) {
            this.a(this.j.h.c(f2), avr2);
        } else {
            bfl.a(770, 771, 1, 0);
        }
        zx zx2 = this.j.h.bi.e(3);
        if (this.j.t.aB == 0 && zx2 != null && zx2.b() == zw.a(afi.aU)) {
            this.e(avr2);
        }
        if (!this.j.h.a(pe.k) && (f3 = this.j.h.bI + (this.j.h.bH - this.j.h.bI) * f2) > 0.0f) {
            this.b(f3, avr2);
        }
        db.jo.a(Ni.b.GUI_INGAME_OVERLAY);
        as as2 = as.eF;
        if (as2.NY()) {
            if (this.j.c.a()) {
                this.u.a(avr2, f2);
            } else {
                this.a(avr2, f2);
            }
        }
        as2.endSection();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.j.P().a(d);
        bfl.l();
        if (this.b()) {
            bfl.a(775, 769, 1, 0);
            bfl.d();
            aq.renderDefaultCrosshair(n4, n5);
        }
        bfl.a(770, 771, 1, 0);
        this.j.A.a("bossHealth");
        this.j();
        this.j.A.b();
        if (this.j.c.b()) {
            this.d(avr2);
        }
        bfl.k();
        if (this.j.h.cg() > 0) {
            this.j.A.a("sleep");
            bfl.i();
            bfl.c();
            n3 = this.j.h.cg();
            float f4 = (float)n3 / 100.0f;
            if (f4 > 1.0f) {
                f4 = 1.0f - (float)(n3 - 100) / 10.0f;
            }
            int n6 = (int)(220.0f * f4) << 24 | 0x101020;
            avo.a(0, 0, n4, n5, n6);
            bfl.d();
            bfl.j();
            this.j.A.b();
        }
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        n3 = n4 / 2 - 91;
        boolean bl2 = net.badlion.clientcommon.util.h.cCx;
        net.badlion.clientcommon.util.h.cCx = db.jn.bBY();
        try {
            if (this.j.h.y()) {
                this.a(avr2, n3);
            } else if (this.j.c.f()) {
                this.b(avr2, n3);
            }
            if (this.j.t.D && !this.j.c.a()) {
                this.a(avr2);
            } else if (this.j.h.v()) {
                this.u.a(avr2);
            }
        }
        finally {
            net.badlion.clientcommon.util.h.cCx = bl2;
        }
        if (this.j.t()) {
            this.b(avr2);
        }
        if (this.j.t.aC) {
            this.t.a(avr2);
        }
        if (this.p > 0) {
            this.j.A.a("overlayMessage");
            float f5 = (float)this.p - f2;
            int n7 = (int)(f5 * 255.0f / 20.0f);
            if (n7 > 255) {
                n7 = 255;
            }
            if (n7 > 8) {
                bfl.E();
                bfl.b(n4 / 2, n5 - 68, 0.0f);
                bfl.l();
                bfl.a(770, 771, 1, 0);
                n2 = 0xFFFFFF;
                if (this.q) {
                    n2 = ns.c((float)(f5 / 50.0f), (float)0.7f, (float)0.6f) & 0xFFFFFF;
                }
                this.f().a(this.o, -this.f().a(this.o) / 2, -4, n2 + (n7 << 24 & 0xFF000000));
                bfl.k();
                bfl.F();
            }
            this.j.A.b();
        }
        f f6 = db.getInstance().getWrapper().getActiveModProfile().getAnimations();
        BedwarsTweaks bedwarsTweaks = db.getInstance().getWrapper().getActiveModProfile().getBedwarsUI();
        n2 = bedwarsTweaks.isMovableTitles();
        if (!f6.isEnabled() || f6.bcU().isFalse()) {
            if (this.w > 0) {
                this.j.A.a("titleAndSubtitle");
                float f7 = (float)this.w - f2;
                int n8 = 255;
                if (this.w > this.B + this.A) {
                    float f8 = (float)(this.z + this.A + this.B) - f7;
                    n8 = (int)(f8 * 255.0f / (float)this.z);
                }
                if (this.w <= this.B) {
                    n8 = (int)(f7 * 255.0f / (float)this.B);
                }
                if ((n8 = ns.a((int)n8, (int)0, (int)255)) > 8) {
                    if (f6.isMovableTitles() || n2 != 0) {
                        if (n2 != 0) {
                            bedwarsTweaks.setTitle(axF.TITLE_TRAP, this.x, n8);
                            bedwarsTweaks.setTitle(axF.SUBTITLE_TRAP, this.y, n8);
                        } else {
                            f6.setTitle(axF.TITLE, this.x, n8);
                            f6.setTitle(axF.SUBTITLE, this.y, n8);
                        }
                    } else {
                        bfl.E();
                        bfl.b(n4 / 2, n5 / 2, 0.0f);
                        bfl.l();
                        bfl.a(770, 771, 1, 0);
                        bfl.E();
                        bfl.a(4.0f, 4.0f, 4.0f);
                        int n9 = n8 << 24 & 0xFF000000;
                        this.f().a(this.x, (float)(-this.f().a(this.x) / 2), -10.0f, 0xFFFFFF | n9, true);
                        bfl.F();
                        bfl.E();
                        bfl.a(2.0f, 2.0f, 2.0f);
                        this.f().a(this.y, (float)(-this.f().a(this.y) / 2), 5.0f, 0xFFFFFF | n9, true);
                        bfl.F();
                        bfl.k();
                        bfl.F();
                    }
                } else if (n2 != 0) {
                    bedwarsTweaks.clearTitle(axF.TITLE_TRAP);
                    bedwarsTweaks.clearTitle(axF.SUBTITLE_TRAP);
                } else {
                    f6.clearTitle(axF.TITLE);
                    f6.clearTitle(axF.SUBTITLE);
                }
                this.j.A.b();
            } else if (n2 != 0) {
                bedwarsTweaks.clearTitle(axF.TITLE_TRAP);
                bedwarsTweaks.clearTitle(axF.SUBTITLE_TRAP);
            } else {
                f6.clearTitle(axF.TITLE);
                f6.clearTitle(axF.SUBTITLE);
            }
        }
        auo auo2 = this.j.f.Z();
        db.getInstance().getWrapper().getActiveModProfile().getScoreboard().bfO();
        bfl.l();
        bfl.a(770, 771, 1, 0);
        bfl.c();
        aF.glPushMatrix();
        aF.glTranslatef(0.0f, (float)n5 - 48.0f, 0.0f);
        bl2 = net.badlion.clientcommon.util.h.cCx;
        net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
        boolean bl3 = db.minecraft.UO().ace();
        try {
            this.j.A.a("chat");
            db.minecraft.UO().dF(db.getInstance().getWrapper().getActiveModProfile().getChat().arK());
            this.l.a(this.n);
            this.j.A.b();
            aF.glPopMatrix();
        }
        finally {
            net.badlion.clientcommon.util.h.cCx = bl2;
            db.minecraft.UO().dF(bl3);
        }
        this.j.p.a();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.f();
        YC.callRenderGame();
        bfl.d();
        try {
            bl3 = db.minecraft.UO().ace();
            bl2 = net.badlion.clientcommon.util.h.cCx;
            net.badlion.clientcommon.util.h.cCx = db.jn.Mm();
            auk auk2 = auo2.a(0);
            Xv.a a2 = db.jG.dL(this.j.t.al.i());
            if (!db.jG.k(a2) || this.j.E() && this.j.h.a.d().size() <= 1 && auk2 == null) {
                this.v.a(false);
            } else if (!yQ.Ai() && ave.A().m == null) {
                db.minecraft.UO().dF(db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arK());
                aF.glPushMatrix();
                aF.glTranslatef(0.0f, 0.0f, 1000.0f);
                this.v.a(true);
                this.v.a(n4, auo2, auk2);
                aF.glPopMatrix();
            }
        }
        finally {
            net.badlion.clientcommon.util.h.cCx = bl2;
            db.minecraft.UO().dF(bl3);
        }
        db.jn.b(bk.b.POST_HUD);
        net.badlion.clientcommon.hooks.m.GuiIngameRenderGameOverlayPost(f2);
    }

    protected void a(avr avr2, float f2) {
        Object object;
        boolean bl2 = aaW.a(aaW.c.HOTBAR);
        if (bl2) {
            object = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            avr2 = new A(((aaW)object).aqf(), ((aaW)object).aqe());
        }
        if (this.j.ac() instanceof wn) {
            int n2;
            bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
            object = (wn)this.j.ac();
            int n3 = n2 = avr2.a() / 2;
            int n4 = avr2.b();
            Object object2 = object;
            float f3 = this.e;
            if (!Mu.awC.isEnabled() && db.jo.Mm()) {
                db.jo.a(this.hotbarFull, n3 - 91, n4 - 22, -90, 182, 22, 0, 0, 256, 256);
                db.jo.a(this.hotbarSingle, n3 - 91 - 1 + ((wn)object2).bi.c * 20, n4 - 22 - 1, -90, 24, 22, 0, 22, 256, 256);
            } else {
                this.j.P().a(g);
                this.e = -90.0f;
                this.b(n3 - 91, n4 - 22, 0, 0, 182, 22);
                this.b(n3 - 91 - 1 + ((wn)object2).bi.c * 20, n4 - 22 - 1, 0, 22, 24, 22);
                this.e = f3;
            }
            bfl.B();
            bfl.l();
            bfl.a(770, 771, 1, 0);
            avc.c();
            for (int i2 = 0; i2 < 9; ++i2) {
                int n5 = avr2.a() / 2 - 90 + i2 * 20 + 2;
                int n6 = avr2.b() - 16 - 3;
                this.a(i2, n5, n6, f2, (wn)object);
            }
            avc.a();
            bfl.C();
            bfl.k();
        }
        aaW.eG(bl2);
    }

    public void a(avr avr2, int n2) {
        boolean bl2 = aaW.a(aaW.c.HOTBAR);
        if (bl2) {
            aaW aaW2 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            avr2 = new A(aaW2.aqf(), aaW2.aqe());
            n2 = avr2.a() / 2 - 91;
        }
        this.j.A.a("jumpBar");
        this.j.P().a(avp.d);
        float f2 = this.j.h.z();
        int n3 = 182;
        int n4 = (int)(f2 * (float)(n3 + 1));
        int n5 = avr2.b() - 32 + 3;
        int n6 = n2;
        int n7 = n5;
        int n8 = n4;
        if (db.jo.Mm()) {
            db.jo.a(this.horseBar1, n6, n7, 0, 182, 5, 0, 84, 256, 256);
        } else {
            this.b(n6, n7, 0, 84, 182, 5);
        }
        if (n8 > 0) {
            if (db.jo.Mm()) {
                db.jo.a(this.horseBar2, n6, n7, 0, n8, 5, 0, 89, 256, 256);
            } else {
                this.b(n6, n7, 0, 89, n8, 5);
            }
        }
        this.j.A.b();
        aaW.eG(bl2);
    }

    public void b(avr avr2, int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        if (!ais.bhe.shouldRenderExperienceBar()) {
            return;
        }
        boolean bl2 = aaW.a(aaW.c.HOTBAR);
        if (bl2) {
            aaW aaW2 = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            avr2 = new A(aaW2.aqf(), aaW2.aqe());
            n2 = avr2.a() / 2 - 91;
        }
        this.j.A.a("expBar");
        this.j.P().a(avp.d);
        int n7 = this.j.h.ck();
        if (n7 > 0) {
            n6 = 182;
            int n8 = (int)(this.j.h.bD * (float)(n6 + 1));
            n5 = avr2.b() - 32 + 3;
            n4 = n2;
            n3 = n5;
            int n9 = n8;
            if (db.jo.Mm()) {
                db.jo.a(this.expBarQuad1, n4, n3, 0, 182, 5, 0, 64, 256, 256);
            } else {
                this.b(n4, n3, 0, 64, 182, 5);
            }
            if (n9 > 0) {
                if (db.jo.Mm()) {
                    db.jo.a(this.expBarQuad2, n4, n3, 0, n9, 5, 0, 69, 256, 256);
                } else {
                    this.b(n4, n3, 0, 69, n9, 5);
                }
            }
        }
        this.j.A.b();
        if (this.j.h.bB > 0) {
            this.j.A.a("expLevel");
            n6 = 8453920;
            String string = "" + this.j.h.bB;
            n5 = (avr2.a() - this.f().a(string)) / 2;
            n4 = avr2.b() - 31 - 4;
            n3 = 0;
            if (db.jn.bBY()) {
                db.jn.a(this.expBar1, string, n5 + 1, n4, 0, false);
                db.jn.a(this.expBar2, string, n5 - 1, n4, 0, false);
                db.jn.a(this.expBar3, string, n5, n4 + 1, 0, false);
                db.jn.a(this.expBar4, string, n5, n4 - 1, 0, false);
                db.jn.a(this.expBar5, string, n5, n4, n6, false);
            } else {
                this.f().a(string, n5 + 1, n4, 0);
                this.f().a(string, n5 - 1, n4, 0);
                this.f().a(string, n5, n4 + 1, 0);
                this.f().a(string, n5, n4 - 1, 0);
                this.f().a(string, n5, n4, n6);
            }
            this.j.A.b();
        }
        aaW.eG(bl2);
    }

    public void a(avr avr2) {
        Object object;
        boolean bl2 = aaW.a(aaW.c.HOTBAR);
        if (bl2) {
            object = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            avr2 = new A(((aaW)object).aqf(), ((aaW)object).aqe());
        }
        this.j.A.a("selectedItemName");
        if (this.r > 0 && this.s != null) {
            int n2;
            object = this.s.q();
            if (this.s.s()) {
                object = a.u + (String)object;
            }
            int n3 = (avr2.a() - this.f().a((String)object)) / 2;
            int n4 = avr2.b() - 59;
            if (!this.j.c.b()) {
                n4 += 14;
            }
            if ((n2 = (int)((float)this.r * 256.0f / 10.0f)) > 255) {
                n2 = 255;
            }
            if (n2 > 0) {
                if (db.jn.bBY() && this.r > 10) {
                    db.jn.a(this.itemStackName, (String)object, n3, n4, 0xFFFFFF + (n2 << 24), true);
                } else {
                    bfl.E();
                    bfl.l();
                    bfl.a(770, 771, 1, 0);
                    this.f().a((String)object, (float)n3, (float)n4, 0xFFFFFF + (n2 << 24));
                    bfl.k();
                    bfl.F();
                }
            }
        }
        this.j.A.b();
        aaW.eG(bl2);
    }

    public void b(avr avr2) {
        this.j.A.a("demo");
        String string = "";
        string = this.j.f.K() >= 120500L ? bnq.a((String)"demo.demoExpired", (Object[])new Object[0]) : bnq.a((String)"demo.remainingTime", (Object[])new Object[]{nx.a((int)((int)(120500L - this.j.f.K())))});
        int n2 = this.f().a(string);
        this.f().a(string, (float)(avr2.a() - n2 - 10), 5.0f, 0xFFFFFF);
        this.j.A.b();
    }

    protected boolean b() {
        if (this.j.t.aC && !this.j.h.cq() && !this.j.t.w) {
            return false;
        }
        if (this.j.c.a()) {
            cj cj2;
            if (this.j.i != null) {
                return true;
            }
            return this.j.s != null && this.j.s.a == auh.a.b && this.j.f.s(cj2 = this.j.s.a()) instanceof og;
        }
        return true;
    }

    public void c(avr avr2) {
        this.m.a(avr2.a() - 10, 10);
    }

    private void a(auk auk2, avr avr2) {
        db.getInstance().getWrapper().getActiveModProfile().getScoreboard().bfO();
    }

    private void d(avr avr2) {
        Object object;
        boolean bl2 = aaW.a(aaW.c.HOTBAR);
        if (bl2) {
            object = Wrapper.getInstance().getActiveModProfile().getGuiMod();
            avr2 = new A(((aaW)object).aqf(), ((aaW)object).aqe());
        }
        if (this.j.ac() instanceof wn) {
            pk pk2;
            Object object2;
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            int n8;
            int n9;
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            boolean bl3;
            object = (wn)this.j.ac();
            int n15 = ns.f((float)((pr)object).bn());
            boolean bl4 = bl3 = this.F > (long)this.n && (this.F - (long)this.n) / 3L % 2L == 1L;
            if (G.hasLegacyHeartAnimation() && n15 >= this.D) {
                bl3 = false;
            }
            if (n15 < this.C && ((wn)object).Z > 0) {
                this.E = ave.J();
                this.F = this.n + 20;
            } else if (n15 > this.C && ((wn)object).Z > 0) {
                this.E = ave.J();
                this.F = this.n + 10;
            }
            if (ave.J() - this.E > 1000L) {
                this.C = n15;
                this.D = n15;
                this.E = ave.J();
            }
            this.C = n15;
            int n16 = this.D;
            this.i.setSeed(this.n * 312871);
            boolean bl5 = false;
            xg xg2 = ((wn)object).cl();
            int n17 = xg2.a();
            int n18 = xg2.b();
            qc qc2 = ((pr)object).a(vy.a);
            int n19 = avr2.a() / 2 - 91;
            int n20 = avr2.a() / 2 + 91;
            int n21 = avr2.b() - 39;
            float f2 = (float)qc2.e();
            float f3 = ((wn)object).bN();
            int n22 = ns.f((float)((f2 + f3) / 2.0f / 10.0f));
            int n23 = Math.max(10 - (n22 - 2), 3);
            int n24 = n21 - (n22 - 1) * n23 - 10;
            float f4 = f3;
            int n25 = ais.bhe.shouldRenderFoodAndArmorBars() ? ((wn)object).br() : 0;
            int n26 = -1;
            if (((pr)object).a(pe.l)) {
                n26 = this.n % ns.f((float)(f2 + 5.0f));
            }
            this.j.A.a("armor");
            for (int i2 = 0; i2 < 10; ++i2) {
                Nl nl2;
                String string;
                if (n25 <= 0) continue;
                n14 = n19 + i2 * 8;
                n13 = i2;
                n12 = n14;
                n11 = n24;
                n10 = n25;
                if (n13 * 2 + 1 < n10) {
                    if (db.jo.Mm()) {
                        string = "armor-" + n13 + "-0";
                        nl2 = this.playerStatQuads.get(string);
                        if (nl2 == null) {
                            nl2 = new Nl(new aQl(d), string, true);
                            this.playerStatQuads.put(string, nl2);
                        }
                        db.jo.a(nl2, n12, n11, 0, 9, 9, 34, 9, 256, 256);
                    } else {
                        this.b(n12, n11, 34, 9, 9, 9);
                    }
                }
                if (n13 * 2 + 1 == n10) {
                    if (db.jo.Mm()) {
                        string = "armor-" + n13 + "-1";
                        nl2 = this.playerStatQuads.get(string);
                        if (nl2 == null) {
                            nl2 = new Nl(new aQl(d), string, true);
                            this.playerStatQuads.put(string, nl2);
                        }
                        db.jo.a(nl2, n12, n11, 0, 9, 9, 25, 9, 256, 256);
                    } else {
                        this.b(n12, n11, 25, 9, 9, 9);
                    }
                }
                if (n13 * 2 + 1 <= n10) continue;
                if (db.jo.Mm()) {
                    string = "armor-" + n13 + "-2";
                    nl2 = this.playerStatQuads.get(string);
                    if (nl2 == null) {
                        nl2 = new Nl(new aQl(d), string, true);
                        this.playerStatQuads.put(string, nl2);
                    }
                    db.jo.a(nl2, n12, n11, 0, 9, 9, 16, 9, 256, 256);
                    continue;
                }
                this.b(n12, n11, 16, 9, 9, 9);
            }
            this.j.A.c("health");
            if (ais.bhe.shouldRenderHealthBar()) {
                float f5 = f3;
                for (n14 = ns.f((float)((f2 + f5) / 2.0f)) - 1; n14 >= 0; --n14) {
                    String string;
                    n13 = 16;
                    if (((pr)object).a(pe.u)) {
                        n13 += 36;
                    } else if (((pr)object).a(pe.v)) {
                        n13 += 72;
                    }
                    n12 = 0;
                    if (bl3) {
                        n12 = 1;
                    }
                    n11 = ns.f((float)((float)(n14 + 1) / 10.0f)) - 1;
                    n10 = n19 + n14 % 10 * 8;
                    int n27 = n21 - n11 * n23;
                    if (n15 <= 4) {
                        n27 += this.i.nextInt(2);
                    }
                    if (n14 == n26) {
                        n27 -= 2;
                    }
                    int n28 = 0;
                    if (((wn)object).o.P().t()) {
                        n28 = 5;
                    }
                    n9 = n14;
                    n8 = n10;
                    n7 = n27;
                    n6 = n13;
                    n5 = n12;
                    n4 = n28;
                    n3 = n16;
                    n2 = n15;
                    float f6 = f3;
                    if (db.jo.Mm()) {
                        string = "health-" + n9 + "-0";
                        object2 = this.playerStatQuads.get(string);
                        if (object2 == null) {
                            object2 = new Nl(new aQl(d), string, true);
                            this.playerStatQuads.put(string, (Nl)object2);
                        }
                        db.jo.a((Nl)object2, n8, n7, 0, 9, 9, 16 + n5 * 9, 9 * n4, 256, 256);
                    } else {
                        this.b(n8, n7, 16 + n5 * 9, 9 * n4, 9, 9);
                    }
                    if (bl3) {
                        if (db.jo.Mm()) {
                            string = "health-" + n9 + "-1";
                            object2 = this.playerStatQuads.get(string);
                            if (object2 == null) {
                                object2 = new Nl(new aQl(d), string, true);
                                this.playerStatQuads.put(string, (Nl)object2);
                            }
                            if (n9 * 2 + 1 < n3) {
                                db.jo.a((Nl)object2, n8, n7, 0, 9, 9, n6 + 54, 9 * n4, 256, 256);
                            }
                            if (n9 * 2 + 1 == n3) {
                                db.jo.a((Nl)object2, n8, n7, 0, 9, 9, n6 + 63, 9 * n4, 256, 256);
                            }
                        } else {
                            if (n9 * 2 + 1 < n3) {
                                this.b(n8, n7, n6 + 54, 9 * n4, 9, 9);
                            }
                            if (n9 * 2 + 1 == n3) {
                                this.b(n8, n7, n6 + 63, 9 * n4, 9, 9);
                            }
                        }
                    }
                    if (db.jo.Mm()) {
                        string = "health-" + n9 + "-2";
                        object2 = this.playerStatQuads.get(string);
                        if (object2 == null) {
                            object2 = new Nl(new aQl(d), string, true);
                            this.playerStatQuads.put(string, (Nl)object2);
                        }
                        if (f5 > 0.0f) {
                            if (f5 == f6 && f6 % 2.0f == 1.0f) {
                                db.jo.a((Nl)object2, n8, n7, 0, 9, 9, n6 + 153, 9 * n4, 256, 256);
                            } else {
                                db.jo.a((Nl)object2, n8, n7, 0, 9, 9, n6 + 144, 9 * n4, 256, 256);
                            }
                            f5 -= 2.0f;
                            continue;
                        }
                        if (n9 * 2 + 1 < n2) {
                            db.jo.a((Nl)object2, n8, n7, 0, 9, 9, n6 + 36, 9 * n4, 256, 256);
                        }
                        if (n9 * 2 + 1 != n2) continue;
                        db.jo.a((Nl)object2, n8, n7, 0, 9, 9, n6 + 45, 9 * n4, 256, 256);
                        continue;
                    }
                    if (f5 > 0.0f) {
                        if (f5 == f6 && f6 % 2.0f == 1.0f) {
                            this.b(n8, n7, n6 + 153, 9 * n4, 9, 9);
                        } else {
                            this.b(n8, n7, n6 + 144, 9 * n4, 9, 9);
                        }
                        f5 -= 2.0f;
                        continue;
                    }
                    if (n9 * 2 + 1 < n2) {
                        aP.b(n8, n7, n6 + 36, 9 * n4, 9, 9, (int)this.e);
                    }
                    if (n9 * 2 + 1 != n2) continue;
                    aP.b(n8, n7, n6 + 45, 9 * n4, 9, 9, (int)this.e);
                }
            }
            if ((pk2 = ((wn)object).m) == null && ais.bhe.shouldRenderFoodAndArmorBars()) {
                this.j.A.c("food");
                for (n14 = 0; n14 < 10; ++n14) {
                    Nl nl3;
                    String string;
                    n13 = n21;
                    n12 = 16;
                    n11 = 0;
                    if (((pr)object).a(pe.s)) {
                        n12 += 36;
                        n11 = 13;
                    }
                    if (((wn)object).cl().e() <= 0.0f && this.n % (n17 * 3 + 1) == 0) {
                        n13 = n21 + (this.i.nextInt(3) - 1);
                    }
                    if (bl5) {
                        n11 = 1;
                    }
                    n10 = n20 - n14 * 8 - 9;
                    int n29 = n14;
                    int n30 = n10;
                    n9 = n13;
                    n8 = n11;
                    n7 = n12;
                    n6 = n17;
                    float f7 = db.minecraft.UP().YY();
                    if (db.jo.Mm() && !awy.bkJ().dC(f7)) {
                        string = "food-" + n29 + "-0";
                        nl3 = this.playerStatQuads.get(string);
                        if (nl3 == null) {
                            nl3 = new Nl(new aQl(d), string, true);
                            this.playerStatQuads.put(string, nl3);
                        }
                        db.jo.a(nl3, n30, n9, 0, 9, 9, 16 + n8 * 9, 27, 256, 256);
                    } else {
                        this.b(n30, n9, 16 + n8 * 9, 27, 9, 9);
                    }
                    if (awy.bkJ().dC(f7)) {
                        awy.bkJ().a(n30, n9, 16 + n8 * 9, 27, 9, 9, this.e, n29, f7);
                    }
                    if (db.jo.Mm() && !awy.bkJ().dC(f7)) {
                        string = "food-" + n29 + "-2";
                        nl3 = this.playerStatQuads.get(string);
                        if (nl3 == null) {
                            nl3 = new Nl(new aQl(d), string, true);
                            this.playerStatQuads.put(string, nl3);
                        }
                        if (n29 * 2 + 1 < n6) {
                            db.jo.a(nl3, n30, n9, 0, 9, 9, n7 + 36, 27, 256, 256);
                        }
                        if (n29 * 2 + 1 != n6) continue;
                        db.jo.a(nl3, n30, n9, 0, 9, 9, n7 + 45, 27, 256, 256);
                        continue;
                    }
                    if (n29 * 2 + 1 < n6) {
                        this.b(n30, n9, n7 + 36, 27, 9, 9);
                    }
                    if (n29 * 2 + 1 != n6) continue;
                    this.b(n30, n9, n7 + 45, 27, 9, 9);
                }
            } else if (pk2 instanceof pr && net.badlion.clientcommon.hooks.m.shouldRenderMountHealth()) {
                this.j.A.c("mountHealth");
                pr pr2 = (pr)pk2;
                n13 = (int)Math.ceil(pr2.bn());
                float f8 = pr2.bu();
                n11 = (int)(f8 + 0.5f) / 2;
                if (n11 > 30) {
                    n11 = 30;
                }
                n10 = n21;
                int n31 = 0;
                while (n11 > 0) {
                    int n32 = Math.min(n11, 10);
                    n11 -= n32;
                    for (n9 = 0; n9 < n32; ++n9) {
                        Nl nl4;
                        n8 = 52;
                        n7 = 0;
                        if (bl5) {
                            n7 = 1;
                        }
                        n5 = n6 = n20 - n9 * 8 - 9;
                        n4 = n10;
                        n3 = n7;
                        n2 = n9;
                        int n33 = n13;
                        int n34 = n31;
                        if (db.jo.Mm()) {
                            object2 = "mounthealth-" + n34 + "-" + n2 + "-0";
                            nl4 = this.playerStatQuads.get(object2);
                            if (nl4 == null) {
                                nl4 = new Nl(new aQl(d), (String)object2, true);
                                this.playerStatQuads.put((String)object2, nl4);
                            }
                            db.jo.a(nl4, n5, n4, 0, 9, 9, 52 + n3 * 9, 9, 256, 256);
                        } else {
                            this.b(n5, n4, 52 + n3 * 9, 9, 9, 9);
                        }
                        if (db.jo.Mm()) {
                            object2 = "mounthealth-" + n34 + "-" + n2 + "-1";
                            nl4 = this.playerStatQuads.get(object2);
                            if (nl4 == null) {
                                nl4 = new Nl(new aQl(d), (String)object2, true);
                                this.playerStatQuads.put((String)object2, nl4);
                            }
                            if (n2 * 2 + 1 + n34 < n33) {
                                db.jo.a(nl4, n5, n4, 0, 9, 9, 88, 9, 256, 256);
                            }
                            if (n2 * 2 + 1 + n34 != n33) continue;
                            db.jo.a(nl4, n5, n4, 0, 9, 9, 97, 9, 256, 256);
                            continue;
                        }
                        if (n2 * 2 + 1 + n34 < n33) {
                            this.b(n5, n4, 88, 9, 9, 9);
                        }
                        if (n2 * 2 + 1 + n34 != n33) continue;
                        this.b(n5, n4, 97, 9, 9, 9);
                    }
                    n10 -= 10;
                    n31 += 20;
                }
            }
            this.j.A.c("air");
            if (((pk)object).a(arm.h)) {
                int n35 = this.j.h.az();
                n13 = ns.f((double)((double)(n35 - 2) * 10.0 / 300.0));
                int n36 = ns.f((double)((double)n35 * 10.0 / 300.0)) - n13;
                for (n11 = 0; n11 < n13 + n36; ++n11) {
                    n10 = n11;
                    int n37 = n20 - n11 * 8 - 9;
                    int n38 = n24;
                    n9 = n13;
                    if (db.jo.Mm()) {
                        String string = "air-" + n10 + "-0";
                        Nl nl5 = this.playerStatQuads.get(string);
                        if (nl5 == null) {
                            nl5 = new Nl(new aQl(d), string, true);
                            this.playerStatQuads.put(string, nl5);
                        }
                        if (n10 < n9) {
                            db.jo.a(nl5, n37, n38, 0, 9, 9, 16, 18, 256, 256);
                            continue;
                        }
                        db.jo.a(nl5, n37, n38, 0, 9, 9, 25, 18, 256, 256);
                        continue;
                    }
                    if (n10 < n9) {
                        this.b(n37, n38, 16, 18, 9, 9);
                        continue;
                    }
                    this.b(n37, n38, 25, 18, 9, 9);
                }
            }
            this.j.A.b();
        }
        aaW.eG(bl2);
    }

    private void j() {
        Wrapper.bossBarRender(this);
    }

    private void e(avr avr2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arb()) {
            return;
        }
        bfl.i();
        bfl.a(false);
        bfl.a(770, 771, 1, 0);
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.c();
        this.j.P().a(h);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b(0.0, (double)avr2.b(), -90.0).a(0.0, 1.0).d();
        bfd2.b((double)avr2.a(), (double)avr2.b(), -90.0).a(1.0, 1.0).d();
        bfd2.b((double)avr2.a(), 0.0, -90.0).a(1.0, 0.0).d();
        bfd2.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
        bfx2.b();
        bfl.a(true);
        bfl.j();
        bfl.d();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(float f2, avr avr2) {
        f2 = 1.0f - f2;
        f2 = ns.a((float)f2, (float)0.0f, (float)1.0f);
        ams ams2 = this.j.f.af();
        float f3 = (float)ams2.a((pk)this.j.h);
        double d2 = Math.min(ams2.o() * (double)ams2.p() * 1000.0, Math.abs(ams2.j() - ams2.h()));
        double d3 = Math.max((double)ams2.q(), d2);
        f3 = (double)f3 < d3 ? 1.0f - (float)((double)f3 / d3) : 0.0f;
        this.a = (float)((double)this.a + (double)(f2 - this.a) * 0.01);
        bfl.i();
        bfl.a(false);
        bfl.a(0, 769, 1, 0);
        if (f3 > 0.0f) {
            bfl.c(0.0f, f3, f3, 1.0f);
        } else {
            bfl.c(this.a, this.a, this.a, 1.0f);
        }
        if (net.badlion.clientcommon.hooks.m.KZ()) {
            bfl.c(0.0f, 1.0f, 1.0f, 1.0f);
        }
        this.j.P().a(f);
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b(0.0, (double)avr2.b(), -90.0).a(0.0, 1.0).d();
        bfd2.b((double)avr2.a(), (double)avr2.b(), -90.0).a(1.0, 1.0).d();
        bfd2.b((double)avr2.a(), 0.0, -90.0).a(1.0, 0.0).d();
        bfd2.b(0.0, 0.0, -90.0).a(0.0, 0.0).d();
        bfx2.b();
        bfl.a(true);
        bfl.j();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
        bfl.a(770, 771, 1, 0);
    }

    private void b(float f2, avr avr2) {
        if (f2 < 1.0f) {
            f2 *= f2;
            f2 *= f2;
            f2 = f2 * 0.8f + 0.2f;
        }
        bfl.c();
        bfl.i();
        bfl.a(false);
        bfl.a(770, 771, 1, 0);
        bfl.c(1.0f, 1.0f, 1.0f, f2);
        this.j.P().a(bmh.g);
        bmi bmi2 = this.j.ae().a().a(afi.aY.Q());
        float f3 = bmi2.e();
        float f4 = bmi2.g();
        float f5 = bmi2.f();
        float f6 = bmi2.h();
        bfx bfx2 = bfx.a();
        bfd bfd2 = bfx2.c();
        bfd2.a(7, bms.g);
        bfd2.b(0.0, (double)avr2.b(), -90.0).a(f3, f6).d();
        bfd2.b((double)avr2.a(), (double)avr2.b(), -90.0).a(f5, f6).d();
        bfd2.b((double)avr2.a(), 0.0, -90.0).a(f5, f4).d();
        bfd2.b(0.0, 0.0, -90.0).a(f3, f4).d();
        bfx2.b();
        bfl.a(true);
        bfl.j();
        bfl.d();
        bfl.c(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void a(int n2, int n3, int n4, float f2, wn wn2) {
        zx zx2 = wn2.bi.a[n2];
        if (zx2 != null) {
            asE.b(n3, n4, zx2.getBadlionItemStack());
            float f3 = (float)zx2.c - f2;
            if (f3 > 0.0f) {
                bfl.E();
                float f4 = 1.0f + f3 / 5.0f;
                bfl.b(n3 + 8, n4 + 12, 0.0f);
                bfl.a(1.0f / f4, (f4 + 1.0f) / 2.0f, 1.0f);
                bfl.b(-(n3 + 8), -(n4 + 12), 0.0f);
            }
            this.k.b(zx2, n3, n4);
            if (f3 > 0.0f) {
                bfl.F();
            }
            this.k.a(this.j.k, zx2, n3, n4);
        }
    }

    public void c() {
        if (this.p > 0) {
            --this.p;
        }
        if (this.w > 0) {
            --this.w;
            if (this.w <= 0) {
                this.x = "";
                this.y = "";
            }
        }
        ++this.n;
        this.m.a();
        if (this.j.h != null) {
            zx zx2 = this.j.h.bi.h();
            if (zx2 == null) {
                this.r = 0;
            } else if (this.s != null && zx2.b() == this.s.b() && zx.a(zx2, this.s) && (zx2.e() || zx2.i() == this.s.i())) {
                if (this.r > 0) {
                    --this.r;
                }
            } else {
                this.r = 40;
            }
            this.s = zx2;
        }
    }

    public void a(String string) {
        this.a(bnq.a((String)"record.nowPlaying", (Object[])new Object[]{string}), true);
    }

    public void a(String string, boolean bl2) {
        this.o = string;
        this.p = 60;
        this.q = bl2;
    }

    public void a(String string, String string2, int n2, int n3, int n4) {
        if (string == null && string2 == null && n2 < 0 && n3 < 0 && n4 < 0) {
            this.x = "";
            this.y = "";
            this.w = 0;
        } else if (string != null) {
            this.x = afn.nickManager.apply(string);
            this.w = this.z + this.A + this.B;
        } else if (string2 != null) {
            this.y = afn.nickManager.apply(string2);
        } else {
            if (n2 >= 0) {
                this.z = n2;
            }
            if (n3 >= 0) {
                this.A = n3;
            }
            if (n4 >= 0) {
                this.B = n4;
            }
            if (this.w > 0) {
                this.w = this.z + this.A + this.B;
            }
        }
    }

    public void a(eu eu2, boolean bl2) {
        this.a(eu2.c(), bl2);
    }

    public avt d() {
        return this.l;
    }

    public int e() {
        return this.n;
    }

    public avn f() {
        return this.j.k;
    }

    public awm g() {
        return this.u;
    }

    public awh h() {
        return this.v;
    }

    public void i() {
        this.v.a();
        if (!this.x.isEmpty() || !this.y.isEmpty()) {
            this.x = "";
            this.y = "";
        }
        this.a();
    }
}

