/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.At;
import net.badlion.a.Fi;
import net.badlion.a.Fj;
import net.badlion.a.Jm;
import net.badlion.a.dE;
import net.badlion.a.db;
import net.badlion.a.ml;
import net.badlion.a.ri;
import net.badlion.a.yM;
import net.badlion.a.zt;
import net.badlion.a.zu;
import net.badlion.clientcommon.hooks.e;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.co;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mk
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(mk.class);
    protected final zu<?> EY;
    private co<Float> EZ;
    private co<Boolean> Fa;
    private cx<Boolean> Fb;
    private cx<Boolean> Fc;
    private final Fi Fd;
    private final Ah<?> Fe;
    private Fj<?> Ff;
    private final Ah<?> Fg;
    private boolean Fh = false;
    private boolean Fi = false;
    private boolean Fj = false;
    private boolean Fk = false;
    private long Fl;
    private final long startTime;
    private final boolean Fm;
    private final boolean Fn;
    private final boolean Fo;
    private boolean cancelled;
    protected final ml Fp;

    public mk(String string, boolean bl2, ml ml2) {
        this(string, bl2, null, true, ml2);
    }

    public mk(String string, boolean bl2, Pair<String, At.a> pair, boolean bl3, ml ml2) {
        Object object;
        this.aI(false);
        this.Fm = bl2;
        this.Fn = bl3;
        this.Fo = pair != null;
        this.Fp = ml2;
        Ab ab2 = (Ab)new Ab().bT("loading-menu-container");
        zu[] zuArray = new zu[4];
        zu[] zuArray2 = new zu[2];
        this.Fd = (Fi)((Fi)new Fi(false).bT("loading-menu-logo-icon")).aH(2);
        zuArray2[0] = this.Fd;
        this.Fe = (Ah)((Ah)new Ah("BADLION CLIENT").bT("loading-menu-logo-text")).aH(2);
        zuArray2[1] = this.Fe;
        zuArray[0] = ((zt)new zt().bT("loading-menu-logo-anchor")).d(zuArray2);
        if (bl2) {
            this.Ff = (Fj)new Fj().bT("loading-menu-loading-bar");
            object = this.Ff;
        } else {
            object = new zt().bT("loading-menu-loading-bar");
        }
        zuArray[1] = object;
        this.Fg = (Ah)new Ah(string).bT("loading-menu-text");
        zuArray[2] = this.Fg;
        zuArray[3] = pair != null ? new AO("loading-menu", pair.getA()).f(pair.getB()) : null;
        this.EY = ab2.d(zuArray);
        this.p(this.EY);
        this.init();
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        int n4 = db.minecraft.UF();
        int n5 = db.minecraft.UG();
        if ((SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX) && db.getInstance().fr().is1_14AndUp() && db.getInstance().getActiveModProfile().getBetterframesConfig().getForceDisableRetina().isTrue() && (n2 != n4 || n3 != n5)) {
            n2 = n4;
            n3 = n5;
            db.minecraft.aQ(n2, n3);
            e.MinecraftHandleDisplayResize(n2, n3);
        }
        super.I(db.minecraft.UH(), db.minecraft.UI());
        this.startTime = System.nanoTime();
    }

    @Override
    public void render() {
        if (this.cancelled) {
            return;
        }
        if (!this.Fi && this.Fh && this.Fc != null) {
            this.Fc.update(true);
            this.Fi = true;
            LOGGER.info("[LOADING-SCREEN] Started loading screen!");
        }
        if (this.Fj) {
            long l2 = System.nanoTime();
            if (this.Fd.isDone()) {
                long l3 = l2 - this.Fl;
                float f2 = (float)l3 / 1.0E9f;
                float f3 = Math.max(0.0f, 1.0f - f2);
                this.Fd.setAlpha(f3);
                try {
                    Jm jm2 = this.Fe.om() == null ? this.Fe.nv().om().Jm() : this.Fe.om().Jm();
                    jm2.p(jm2.getTextColor().dL(f3));
                    this.Fe.a(jm2);
                    this.Fe.nx();
                }
                catch (CloneNotSupportedException cloneNotSupportedException) {
                    LOGGER.error((Object)cloneNotSupportedException);
                }
                this.Fd.a(this.TW);
                this.Fe.a(this.TW);
                if (f3 == 0.0f) {
                    this.finish();
                }
            } else {
                super.render();
                this.Fl = l2;
            }
            return;
        }
        super.render();
        if (this.EZ != null && this.Ff != null) {
            this.Ff.aG(this.EZ.get().floatValue());
        }
        if (this.Fa != null && this.Fa.get().booleanValue()) {
            if (this.Ff != null) {
                this.Ff.aG(1.0f);
            }
            if (this.Fb != null) {
                this.Fb.update(true);
            }
            if (!this.Fn) {
                this.finish();
                return;
            }
            this.rw();
        }
        this.Fh = true;
    }

    public void rw() {
        int n2 = db.minecraft.UH();
        int n3 = db.minecraft.UI();
        e.MinecraftHandleDisplayResize(n2, n3);
        this.Fd.aF(n2);
        this.Fj = true;
        LOGGER.info("[LOADING-SCREEN] Started finishing sequence!");
    }

    public void finish() {
        long l2 = System.nanoTime();
        this.Fk = true;
        this.close();
        LOGGER.info("[LOADING-SCREEN] Loading screen took " + (int)((double)(l2 - this.startTime) / 1.0E9) + " seconds!");
    }

    @Override
    public void close(boolean bl2) {
        if (this.Fk) {
            dE dE2;
            super.close(bl2);
            if (db.minecraft.kA() != null && (dE2 = db.getInstance().fu()).hX().isTrue()) {
                db.getInstance().fI().k(ri.class);
                dE2.hX().setValue(false);
            }
        }
    }

    public void a(co<Float> co2) {
        this.EZ = co2;
    }

    public void b(co<Boolean> co2) {
        this.Fa = co2;
    }

    public void a(cx<Boolean> cx2) {
        this.Fb = cx2;
    }

    public void b(cx<Boolean> cx2) {
        this.Fc = cx2;
    }

    public void aP(String string) {
        this.Fg.ca(string);
    }

    public boolean rx() {
        return this.Fm;
    }

    public void ad(float f2) {
        this.Ff.aG(f2);
    }

    public boolean ry() {
        return this.Fo;
    }

    public void setCancelled(boolean bl2) {
        this.cancelled = bl2;
        this.Fk = true;
        this.close();
    }

    public boolean rz() {
        return this.Fj;
    }

    public boolean rA() {
        return this.Fd.getAlpha() <= 0.8f;
    }

    @Override
    public boolean rB() {
        return false;
    }
}

