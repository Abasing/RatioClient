/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WF;
import net.badlion.a.Wr;
import net.badlion.a.Ws;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fZ;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.ba;
import net.badlion.clientcommon.mods.render.bb;
import net.badlion.clientcommon.util.E;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aZ
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(aZ.class);
    public static final List<String> cbS = new ArrayList<String>();
    @aBP
    private final MutableBoolean darkInventoryBackground = new MutableBoolean(false);
    @aBP
    private final MutableDouble blurAmount = new MutableDouble(0.4);
    @aBP
    private final az oldBlur = new az(false);
    private static float cbT;

    public aZ() {
        super(LC.cW("Inventory Blur"), LC.cW("Blurs the background of inventories and overlays"), false, Yv.VISUAL);
        this.iconDimension = new aU(70, 58);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931280-Inventory-Blur");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.WORLD_RENDER_LAST);
        super.init();
        if (db.getInstance().fr().is1_21_5AndUp()) {
            this.oldBlur.a(false, "Old blur broken in 1.21.5");
        }
    }

    @Override
    public void reset() {
        this.blurAmount.setValue(0.4);
        this.oldBlur.setValue(false);
        this.darkInventoryBackground.setValue(false);
        E.bAE();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        if (WF.aic()) {
            yO2.a(YJ.GENERAL).fh(LC.b("The Optifine \"Fast Render\" option must be disabled for this feature to work.", new Object[0]));
        }
        yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Old Blur", new Object[0]), this.oldBlur, new ba(this))});
        yO2.a(YJ.GENERAL).a(new Zl(LC.b("Blur Amount", new Object[0]), new bb(this), this.blurAmount.floatValue(), 0.0f, 2.0f, 0.01f), new Zh(LC.b("Dark Inventory", new Object[0]), this.darkInventoryBackground));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT) {
            if (this.oldBlur.isTrue() && E.isRunning()) {
                this.gk(false);
            }
        } else if (event instanceof fZ && db.minecraft.Vv().isEnabled() && db.js.AD() && this.beV()) {
            db.js.an(4.0f * this.blurAmount.floatValue());
        }
        super.onEvent(event);
    }

    public boolean beU() {
        if (!this.isEnabled()) {
            return false;
        }
        if (this.oldBlur.isFalse()) {
            return false;
        }
        return this.beV();
    }

    public boolean beV() {
        if (db.getInstance().fC().ayv()) {
            return false;
        }
        Wr wr2 = db.minecraft.US();
        if (!this.isEnabled() || wr2 == null) {
            return false;
        }
        if (wr2 instanceof Ws) {
            return false;
        }
        if (wr2.afU()) {
            return false;
        }
        if (wr2.afR()) {
            return true;
        }
        return db.minecraft.kA() != null;
    }

    @Override
    public void setForceDisabled(boolean bl2) {
        boolean bl3 = this.isEnabled();
        super.setForceDisabled(bl2);
        if (bl2 && bl3 && this.oldBlur.isTrue()) {
            E.bAB();
        }
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        E.bAB();
        this.gk(true);
        if (bl2 && !db.minecraft.Vv().isEnabled()) {
            db.getInstance().fI().a((yM)new qk(LC.b("Shader Mod", new Object[0]), LC.b("Fast Render and Anti Aliasing must be disabled for this feature to work.", new Object[0]), LC.b("Ok", new Object[0]), null, null), true);
            super.setEnabled(false);
        }
    }

    public void bdQ() {
        if (this.isEnabled()) {
            this.bdR();
        }
    }

    private void bdR() {
        if (this.oldBlur.isTrue()) {
            E.bdQ();
            this.gk(true);
        }
    }

    public void gk(boolean bl2) {
        if (this.oldBlur.isTrue()) {
            float f2;
            float f3 = f2 = this.beU() ? 1.0f : 0.0f;
            if (bl2 || cbT != f2) {
                cbS.forEach(string -> {
                    if (E.a(string, "Inventory", f2, 0.0f, 0.0f)) {
                        E.a(string, "BlurDir", this.blurAmount.floatValue(), 0.0f);
                        cbT = f2;
                        LOGGER.info("[InventoryBlur] Uniforms updated to : " + f2);
                    }
                });
            }
        }
    }

    public void bdS() {
        cbT = -1.0f;
    }

    public boolean beW() {
        return this.darkInventoryBackground.booleanValue();
    }

    static /* synthetic */ MutableDouble a(aZ aZ2) {
        return aZ2.blurAmount;
    }

    static {
        if (db.getInstance().fr().is1_21_6AndUp()) {
            cbS.add("minecraft:blc_blur_v2.0-1.21.6/1");
            cbS.add("minecraft:blc_blur_v2.0-1.21.6/2");
        } else if (db.getInstance().fr().is1_21_2AndUp()) {
            cbS.add("program/blc_inventoryblur-new");
        } else {
            cbS.add("blc_inventoryblur");
        }
    }
}

