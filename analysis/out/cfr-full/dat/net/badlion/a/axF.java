/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aHH;
import net.badlion.a.alo;
import net.badlion.a.axe;
import net.badlion.a.axg;
import net.badlion.a.axh;
import net.badlion.a.axi;
import net.badlion.a.axk;
import net.badlion.a.axl;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fo;
import net.badlion.a.h;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class axf
extends aO<axh> {
    @aBP
    private axe category = axe.ANY;
    @aBP
    private axg seedType = axg.RANDOM_SEED;
    @aBP
    private final MutableBoolean glitchless = new MutableBoolean(true);
    @aBP
    private final axl timer = new axl();
    @aBP
    private final axi info = new axi();
    @aBP
    private final axk milestones = new axk();
    private transient long clx = -1L;
    private transient long cly = -1L;
    private transient String clz = null;

    public axf() {
        super(LC.cW("Speedrun"), LC.cW("Display information about your current run"), false, new Yv[0]);
        this.iconDimension = new aU(200, 200);
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.fg(LC.b("Session", new Object[0]));
        yQ2.a(new YN[]{new Ze<axe>(LC.b("Category", new Object[0]), this.category, axe.values(), axe2 -> {
            this.category = axe2;
        })});
        yQ2.a(new YN[]{new Ze<axg>(LC.b("Seed Type", new Object[0]), this.seedType, axg.values(), axg2 -> {
            this.seedType = axg2;
        }, axg::getName)});
        yQ2.a(new YN[]{new Zh(LC.b("Glitchless", new Object[0]), this.glitchless)});
        if (this.isRunning()) {
            yQ2.a(LC.b("Abort Speedrun", new Object[0]), () -> {
                this.clx = -1L;
                this.bkW();
                this.refreshSettingsPage();
                this.clz = null;
            });
        } else {
            yQ2.a(LC.b("Start New Speedrun", new Object[0]), () -> {
                if (!db.minecraft.Vt()) {
                    db.getInstance().fJ().a(aHH.a.ERROR, LC.b("Speedrun", new Object[0]), LC.b("You can only start a speedrun on singleplayer!", new Object[0]));
                    return;
                }
                this.bkW();
                db.minecraft.k((Wr)null);
                this.clx = System.currentTimeMillis();
                this.clz = db.minecraft.kA().anm().toString();
            });
        }
        this.childMods.forEach(axh2 -> {
            alo alo2 = new alo((YN)new Zh(LC.b("Enable {0}", axh2.aMm()), axh2.aoC(), mutableBoolean -> {
                axh2.aoC().setValue(mutableBoolean.getValue());
                axh2.setEnabled(axh2.isEnabled());
                this.refreshSettingsPage();
            }), axh2.aoC(), this::refreshSettingsPage);
            if (axh2.aoC().isTrue()) {
                axh2.a(alo2);
                alo2.b(new Zj(LC.b("Background", new Object[0]), axh2.getGraphicModeSettings().jg()).eA(true), new Zj(LC.b("Background Border", new Object[0]), axh2.getGraphicModeSettings().jh()).eA(true), new Zh(LC.b("Rounded Corners", new Object[0]), axh2.getGraphicModeSettings().jo()));
            }
            yO2.fg(axh2.aMm()).a((YN<?, ?>)alo2);
        });
        return yO2.r(this);
    }

    private void bkW() {
        this.timer.blk();
        this.milestones.blj();
        this.cly = -1L;
    }

    @Override
    public void init() {
        this.bkX();
        super.init();
        this.childMods.forEach(axh2 -> axh2.setEnabled(this.isEnabled()));
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.WORLD_SWITCH);
    }

    @Override
    public void onEvent(Event event) {
        super.onEvent(event);
        if (event instanceof fT) {
            Wr wr2 = db.minecraft.US();
            if (this.isRunning() && wr2 != null && wr2.afJ() == Wk.WIN_GAME) {
                this.cly = System.currentTimeMillis() - this.clx;
                this.clx = -1L;
                db.minecraft.UP().f(ab.mp("Speedrun completed!").e(WY.GREEN));
                db.minecraft.UP().f(ab.mp("RTA: " + this.timer.formatTime(this.timer.bll())).e(WY.GRAY));
                db.minecraft.UP().f(ab.mp("IGT: " + this.timer.formatTime(this.timer.blm())).e(WY.GRAY));
            }
            if (this.blc() != -1L && db.minecraft.UP() == null) {
                this.bkW();
            }
        } else if (event instanceof fo) {
            fo fo2 = (fo)event;
            String string = fo2.kA().anm().toString();
            if (this.isRunning() && !string.equals(this.clz)) {
                this.clx = -1L;
                this.bkW();
                this.clz = null;
            }
        }
    }

    @Override
    public void reset() {
        this.bkX();
        super.reset();
        this.childMods.forEach(axh2 -> {
            axh2.aoC().setTrue();
            axh2.setEnabled(this.isEnabled());
        });
        this.refreshSettingsPage();
        this.clx = -1L;
        this.bkW();
    }

    @Override
    public h createDefaultBox() {
        return null;
    }

    private void bkX() {
        this.clearChildren();
        this.addChild(this.timer);
        this.addChild(this.info);
        this.addChild(this.milestones);
        this.unlock();
    }

    public axe bkY() {
        return this.category;
    }

    public axg bkZ() {
        return this.seedType;
    }

    public MutableBoolean bla() {
        return this.glitchless;
    }

    public long blb() {
        return this.clx;
    }

    public long blc() {
        return this.cly;
    }

    public boolean isRunning() {
        return this.clx != -1L;
    }

    public axl bld() {
        return this.timer;
    }
}

