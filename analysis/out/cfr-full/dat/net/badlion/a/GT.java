/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.Xv;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.aiQ;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.gE;
import net.badlion.a.gq;
import net.badlion.a.gv;
import net.badlion.a.gw;
import net.badlion.a.gy;
import net.badlion.a.h;
import net.badlion.a.i;
import net.badlion.a.l;
import net.badlion.a.lB;
import net.badlion.a.lC;
import net.badlion.a.nc;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.mods.render.aY;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.dq;
import net.badlion.clientcommon.util.ap;
import net.badlion.clientcommon.util.cb;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class gt {
    private static final Logger LOGGER = LogManager.getLogger(gt.class);
    private final Map<d, Float> sm = new HashMap<d, Float>();
    public final List<gE> sn = new ArrayList<gE>();
    private final Set<gq> so = new HashSet<gq>();
    private final gv kE;
    public gw sp;
    private boolean sq = false;
    private double sr = 0.0;
    private double ss = 0.0;
    private boolean st = false;
    private double su;
    private int sv;
    private int sw;

    public gt(gv gv2) {
        this.kE = gv2;
    }

    public void r(int n2, int n3) {
        boolean bl2 = db.minecraft.cG(0);
        if (this.st && bl2) {
            this.s(n2, n3);
        } else if (!this.st && bl2) {
            lC lC2;
            if (db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isTrue() && (lC2 = (lC)((Object)db.getInstance().fI().r(lB.qS()))) != null && lC2.qR() != null && lC2.qR().H(n2, n3)) {
                return;
            }
            this.st = true;
            this.u(n2, n3);
        } else if (this.st && !bl2) {
            this.st = false;
            this.t(n2, n3);
        }
    }

    private void s(int n2, int n3) {
        if (this.sn.size() > 0) {
            double d3 = (double)n2 - this.su;
            for (gE gE2 : this.sn) {
                double d4 = gE2.ng() - d3;
                switch (this.sp) {
                    case TOP_RIGHT: 
                    case BOTTOM_RIGHT: {
                        d4 = gE2.ng() + d3;
                    }
                }
                int n4 = db.minecraft.UH();
                if (d4 > (double)n4) {
                    d4 = n4;
                } else if (d4 < 25.0) {
                    d4 = 25.0;
                }
                double d5 = gE2.nh() / gE2.ng();
                double d6 = d4 * d5;
                int n5 = db.minecraft.UI();
                if (d6 > (double)n5) {
                    d6 = n5;
                    d4 = d6 / d5;
                }
                int n6 = (int)Math.round(d4);
                int n7 = (int)Math.round(d6);
                if (gE2.ng() == (double)n6 && gE2.nh() == (double)n7 || n6 < 1 || n7 < 1) continue;
                double d7 = (double)n6 - gE2.ng();
                double d8 = (double)n7 - gE2.nh();
                double d9 = gE2.ne();
                double d10 = gE2.nf();
                switch (this.sp) {
                    case TOP_LEFT: {
                        d9 = gE2.ne() - d7;
                        d10 = gE2.nf() - d8;
                        break;
                    }
                    case BOTTOM_LEFT: {
                        d9 = gE2.ne() - d7;
                        break;
                    }
                    case TOP_RIGHT: {
                        d10 = gE2.nf() - d8;
                    }
                }
                if (gE2.mz() instanceof d) {
                    d d11 = (d)gE2.mz();
                    float f2 = this.sm.computeIfAbsent(d11, d2 -> Float.valueOf(d2.getWidth() / d2.getScale())).floatValue();
                    d11.setScale((float)n6 / f2);
                } else {
                    gE2.mz().setSize(n6, n7);
                }
                this.a(gE2.mz(), d9, d10);
            }
        } else if (this.mL()) {
            this.kE.y(n2, n3);
        }
    }

    public void t(int n2, int n3) {
        if (this.sn.size() > 0) {
            this.sn.clear();
        }
        this.sm.clear();
        if (this.sq) {
            LOGGER.info("Mouse drag selection box finished!");
            this.sq = false;
            double d2 = this.sr;
            double d3 = this.ss;
            double d4 = Math.min(d2, (double)n2);
            double d5 = Math.max(d2, (double)n2);
            double d6 = Math.max(d3, (double)n3);
            double d7 = Math.min(d3, (double)n3);
            for (f f2 : db.getInstance().getModProfileManager().aon().cr()) {
                double d8 = f2.getX();
                double d9 = f2.getY();
                double d10 = f2.getWidth();
                double d11 = f2.getHeight();
                if (!(d8 > d4 && d8 < d5) && (!(d8 + d10 > d4) || !(d8 + d10 < d5)) || !(d9 > d7 && d9 < d6) && (!(d9 + d11 > d7) || !(d9 + d11 < d6))) continue;
                this.d(f2);
            }
        }
    }

    private void u(int n2, int n3) {
        double d2;
        double d3;
        double d4;
        double d5;
        int n4;
        boolean bl2 = false;
        this.sr = n2;
        this.ss = n3;
        int n5 = this.mJ();
        if (this.v(n2, n3) || this.x(n2, n3) || this.w(n2, n3)) {
            this.mM();
            return;
        }
        for (n4 = n5; n4 >= 0; --n4) {
            for (f object : db.getInstance().getModProfileManager().aon().cr()) {
                boolean bl3;
                int n6;
                d5 = object.getX();
                d4 = object.getY();
                d3 = object.getWidth();
                d2 = object.getHeight();
                if ((double)n2 >= d5 && (double)n2 <= d5 + d3 && (double)n3 >= d4 && (double)n3 <= d4 + d2) {
                    this.su = -((double)n2 - d5);
                    if (db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_LCONTROL)) || this.e(object)) {
                        for (gq gq2 : this.so) {
                            gq2.q(n2, n3);
                        }
                    } else {
                        this.mM();
                    }
                    this.a(new gq(object, -((double)n2 - d5), -((double)n3 - d4)));
                    this.sv = cb.kY();
                    this.sw = cb.kZ();
                    bl2 = true;
                }
                boolean bl4 = (double)n3 >= d4 + d2 - (double)(n6 = 8) && (double)n3 <= d4 + d2 + (double)n6;
                boolean bl5 = bl3 = (double)n3 >= d4 - (double)n6 && (double)n3 <= d4 + (double)n6;
                if ((double)n2 >= d5 - (double)n6 && (double)n2 <= d5 + (double)n6) {
                    if (bl3) {
                        this.a(object, gw.TOP_LEFT, n2, n3);
                        bl2 = true;
                    }
                    if (bl4) {
                        this.a(object, gw.BOTTOM_LEFT, n2, n3);
                        bl2 = true;
                    }
                }
                if (!((double)n2 >= d5 + d3 - (double)n6) || !((double)n2 <= d5 + d3 + (double)n6)) continue;
                if (bl3) {
                    this.a(object, gw.TOP_RIGHT, n2, n3);
                    bl2 = true;
                }
                if (bl4) {
                    this.a(object, gw.BOTTOM_RIGHT, n2, n3);
                    bl2 = true;
                }
                if (this.sn.size() <= 0) continue;
                return;
            }
        }
        if (this.mL() && !bl2) {
            n4 = 1;
            for (gq gq3 : this.so) {
                d5 = gq3.mz().getX();
                d4 = gq3.mz().getY();
                d3 = gq3.mz().getWidth();
                d2 = gq3.mz().getHeight();
                if (!((double)n2 >= d5) || !((double)n2 <= d5 + d3) || !((double)n3 >= d4) || !((double)n3 <= d4 + d2)) continue;
                n4 = 0;
            }
            if (n4 != 0) {
                LOGGER.info("Clear selected mods! " + this.so.size());
                this.mM();
            }
        }
        if (!bl2) {
            this.sq = true;
        }
    }

    public boolean v(int n2, int n3) {
        if (!db.eX()) {
            return false;
        }
        for (f f2 : db.getInstance().getWrapper().getModProfileManager().aon().cr()) {
            Object object;
            int n4 = this.kE.mZ();
            int n5 = this.kE.mY();
            float f3 = this.kE.j(f2.getY(), f2.getHeight());
            int n6 = (int)f2.getX() + n4;
            int n7 = (int)f2.getWidth();
            if (ap.b(n2, n3, (double)n6, f3, (double)n5, n5)) {
                Ys ys2 = (Ys)db.getInstance().getWrapper().getActiveModProfile().getModFromBox(f2);
                Optional<aiQ> optional = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().f(f2);
                if (ys2 != null || optional.isPresent()) {
                    Ys ys3;
                    String string = optional.map(aiQ::aDP).orElse(null);
                    Ys ys4 = ys3 = ys2 == null ? null : ys2.getParentMod();
                    if (ys3 != null) {
                        if (ys3 instanceof ais && ys2 instanceof ait) {
                            string = ((ait)ys2).aDP();
                        }
                        ys2 = ys3;
                    }
                    if (optional.isPresent()) {
                        ys2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                    }
                    db.getInstance().fI().o(lB.qS());
                    nc nc2 = (nc)db.getInstance().fI().k(nc.rb());
                    if (nc2 != null) {
                        nc2.aY(true);
                        if (string != null) {
                            if (ys3 != null) {
                                ys3.setCurrentCategoryShown("");
                            }
                            nc2.e(ys2, string);
                        } else {
                            nc2.d(ys2);
                        }
                    }
                }
                return true;
            }
            if (!ap.b(n2, n3, (double)(n6 += n7 - n5 - n4), f3, (double)n5, n5)) continue;
            Object object2 = (Ys)db.getInstance().getWrapper().getActiveModProfile().getModFromBox(f2);
            Optional<aiQ> optional = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().f(f2);
            if (object2 != null) {
                object = ((Ys)object2).getParentMod();
                if (object != null && !(object instanceof ais) && !(object instanceof aO)) {
                    object2 = object;
                }
                ((Ys)object2).setDisabled();
            } else {
                optional.ifPresent(aiQ::disable);
            }
            object = db.getInstance().fI().r(nc.rb());
            if (object != null) {
                ((nc)object).sf();
            }
            return true;
        }
        return false;
    }

    private boolean w(int n2, int n3) {
        for (f f2 : db.getInstance().getModProfileManager().aon().cr()) {
            h h2;
            if (!(f2 instanceof h) || !(h2 = (h)f2).isEditable()) continue;
            int n4 = (int)h2.getX();
            int n5 = (int)h2.getY();
            int n6 = (int)h2.getWidth();
            int n7 = (int)h2.getHeight();
            int n8 = n4 + n6 - 13;
            int n9 = n5 - 13;
            int n10 = 26;
            int n11 = 26;
            if (ap.l(n2, n3, n8, n9, n10, n11)) {
                gy.b(h2);
                return true;
            }
            if (h2.getBoxes().size() <= 2) continue;
            for (i i2 : h2.getBoxes()) {
                int n12;
                int n13;
                int n14;
                int n15;
                int n16 = (int)i2.getX();
                int n17 = (int)i2.getY();
                int n18 = (int)i2.getWidth();
                int n19 = n16 + n18 / 2 - 10;
                if (!ap.l(n2, n3, n19, n15 = n17 + (n14 = (int)i2.getHeight()) / 2 - 10, n13 = 20, n12 = 20)) continue;
                gy.a(i2);
                return true;
            }
        }
        return false;
    }

    private boolean x(int n2, int n3) {
        Set<gq> set = this.mO();
        if (set.size() >= 2) {
            int n4 = Integer.MAX_VALUE;
            int n5 = Integer.MIN_VALUE;
            int n6 = Integer.MAX_VALUE;
            int n7 = Integer.MIN_VALUE;
            ArrayList<f> arrayList = new ArrayList<f>();
            for (gq gq2 : set) {
                f f2 = gq2.mz();
                n4 = (int)Math.min((float)n4, f2.getX());
                n5 = (int)Math.max((float)n5, f2.getX() + f2.getWidth());
                n6 = (int)Math.min((float)n6, f2.getY());
                n7 = (int)Math.max((float)n7, f2.getY() + f2.getHeight());
                arrayList.add(f2);
            }
            int n8 = n4 + (n5 - n4) / 2 - 13;
            int n9 = n6 + (n7 - n6) / 2 - 13;
            int n10 = 26;
            int n11 = 26;
            if (ap.l(n2, n3, n8, n9, n10, n11)) {
                gy.g(arrayList);
                return true;
            }
        }
        return false;
    }

    public int mJ() {
        int n2 = 0;
        for (Yq yq2 : db.getInstance().getActiveModProfile().getAllMods()) {
            if (yq2.getZIndex() <= n2) continue;
            n2 = yq2.getZIndex();
        }
        return n2;
    }

    public void a(f f2, gw gw2, int n2, int n3) {
        if (!this.e(f2)) {
            this.mM();
            this.d(f2);
        }
        this.sp = gw2;
        for (gq gq2 : this.so) {
            this.sn.add(new gE(gq2.mz()));
        }
        this.su = n2;
    }

    public List<gE> mK() {
        return this.sn;
    }

    public void a(gq gq2) {
        this.so.add(gq2);
        if (db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse()) {
            return;
        }
        lC lC2 = (lC)((Object)db.getInstance().fI().r(lB.qS()));
        if (lC2 != null && lC2.qR() != null) {
            lC2.af(false);
            boolean bl2 = false;
            aY aY2 = null;
            dq dq2 = null;
            block0: for (gq gq3 : this.mN()) {
                for (Yq yq2 : db.getInstance().getActiveModProfile().getAllMods()) {
                    if (yq2 == null || !yq2.isEnabled() || !(yq2 instanceof bF)) continue;
                    bF bF2 = (bF)yq2;
                    if (gq3.mz() != bF2.mz()) continue;
                    if (bF2.bfs() == null && bF2.bft() == null) {
                        lC2.qR().b((aY)null, (dq)null);
                        return;
                    }
                    if (!bl2) {
                        aY2 = bF2.bfs();
                        dq2 = bF2.bft();
                        bl2 = true;
                        continue block0;
                    }
                    if (bF2.bfs() == aY2 && bF2.bft() == dq2) continue block0;
                    lC2.qR().b((aY)null, (dq)null);
                    return;
                }
            }
            lC2.qR().b(aY2, dq2);
        }
    }

    public void d(f f2) {
        this.a(new gq(f2, 0.0, 0.0));
    }

    public boolean mL() {
        return !this.so.isEmpty();
    }

    public void mM() {
        this.so.clear();
        if (db.getInstance().getActiveModProfile().getBetterframesConfig().getEditAlignment().isFalse()) {
            return;
        }
        lC lC2 = (lC)((Object)db.getInstance().fI().r(lB.qS()));
        if (lC2 != null && lC2.qR() != null) {
            lC2.qR().b((aY)null, (dq)null);
            lC2.af(true);
        }
    }

    protected boolean e(f f2) {
        for (gq gq2 : this.so) {
            if (!gq2.mz().equals(f2)) continue;
            return true;
        }
        return false;
    }

    public Set<gq> mN() {
        return this.so;
    }

    public Set<gq> mO() {
        HashSet<gq> hashSet = new HashSet<gq>();
        for (gq gq2 : this.so) {
            bF bF2;
            f f2 = gq2.mz();
            if (f2 instanceof h) {
                if (!((h)f2).isEditable()) continue;
                hashSet.add(gq2);
                continue;
            }
            Yq yq2 = db.getInstance().getActiveModProfile().getModFromBox(f2);
            if (!(yq2 instanceof bF) || !(bF2 = (bF)yq2).apI()) continue;
            hashSet.add(gq2);
        }
        return hashSet;
    }

    public boolean mP() {
        return this.sq;
    }

    public double mQ() {
        return this.sr;
    }

    public double mR() {
        return this.ss;
    }

    protected boolean mS() {
        return cb.kY() != this.sv || cb.kZ() != this.sw;
    }

    public boolean mT() {
        return this.st;
    }

    public void a(f f2, double d2, double d3) {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        if (f2 instanceof i) {
            i i2 = (i)f2;
            f2 = i2.getParent();
            d2 = (double)f2.getX() + d2 - (double)i2.getX();
            d3 = (double)f2.getY() + d3 - (double)i2.getY();
        }
        if (d2 + (double)f2.getWidth() > (double)n2) {
            d2 -= d2 + (double)f2.getWidth() - (double)n2;
        } else if (d2 < 0.0) {
            d2 = 0.0;
        }
        if (d3 + (double)f2.getHeight() > (double)n3) {
            d3 -= d3 + (double)f2.getHeight() - (double)n3;
        } else if (d3 < 0.0) {
            d3 = 0.0;
        }
        double d4 = d2 + (double)f2.getWidth() / 2.0;
        double d5 = d3 + (double)f2.getHeight() / 2.0;
        l l2 = l.fromDisplay(d4, d5);
        float f3 = l2.getRelativeX(d2, f2.getWidth());
        float f4 = l2.getRelativeY(d3, f2.getHeight());
        try {
            f2.setPosition(l2, f3, f4);
        }
        catch (RuntimeException runtimeException) {
            LOGGER.debug("swidth: " + n2);
            LOGGER.debug("sheight: " + n3);
            LOGGER.debug("center x: " + d4);
            LOGGER.debug("center y: " + d5);
            LOGGER.debug("x: " + d2);
            LOGGER.debug("y: " + d3);
            LOGGER.debug("width: " + f2.getWidth());
            LOGGER.debug("height: " + f2.getHeight());
            LOGGER.debug("quadrant: " + l2.name());
            LOGGER.debug("xpercent: " + f3);
            LOGGER.debug("ypercent: " + f4);
            throw runtimeException;
        }
    }
}

