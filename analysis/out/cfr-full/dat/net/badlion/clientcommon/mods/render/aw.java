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

import java.util.Arrays;
import java.util.Map;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.mods.render.aA;
import net.badlion.clientcommon.mods.render.ax;
import net.badlion.clientcommon.mods.render.az;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBX(bpW="3.6")
public class aw
extends Ys {
    private static final Logger LOGGER = LogManager.getLogger(aw.class);
    public static final WJ cbr = db.jd.dY("minecraft:blc/damagetint/vignette.png");
    @Deprecated
    private static Clip cbs = null;
    @aBP
    private final MutableDouble intensity = new MutableDouble(1.0);
    @aBP
    private final MutableDouble threshold = new MutableDouble(30.0);
    @aBP
    private final MutableBoolean heartbeat = new MutableBoolean(false);
    @aBP
    private final MutableDouble volume = new MutableDouble((double)0.8f);
    private transient boolean cbt;

    public aw() {
        super(LC.cW("Damage Tint"), LC.cW("Tints your screen red when you are low on health"), false, Yv.PVP);
        this.iconDimension = new aU(96, 96);
        this.names.addAll(Arrays.asList("Low HP Tint", "Health"));
    }

    @Override
    public void init() {
        this.registerEvent(a.RENDER_GAME_PRE);
        super.init();
    }

    @Override
    public void reset() {
        this.intensity.setValue(1.0);
        this.threshold.setValue(30.0);
        this.heartbeat.setValue(false);
        this.volume.setValue(2.0);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zl(LC.b("Health Threshold %", new Object[0]), this.threshold, 1.0f, 100.0f, 1.0f), new Zl(LC.b("Intensity", new Object[0]), LC.b("Intensity of the vignette", new Object[0]), new az(this), this.intensity.floatValue(), 0.6f, 1.0f, 0.1f));
        yO2.a(YJ.SOUND).a(new Zh(LC.b("Heartbeat", new Object[0]), this.heartbeat), new Zl(LC.b("Volume", new Object[0]), new aA(this), this.volume.floatValue(), 0.0f, 1.0f, 0.1f));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        float f2;
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || uP2.YN() && !this.cbt || uP2.isDead() || uP2.YO()) {
            return;
        }
        float f3 = uP2.Xs();
        if (f3 <= (f2 = this.threshold.floatValue() / 100.0f * uP2.YB()) || this.cbt) {
            double d2 = cb.bCX();
            double d3 = cb.bCV();
            db.iW.adX();
            db.iW.dM(false);
            db.iW.adZ();
            db.iW.n(0, 769, 1, 0);
            db.minecraft.UM().q(cbr);
            db.iW.color(0.1f, this.intensity.floatValue(), this.intensity.floatValue(), 1.0f);
            Wf wf2 = db.ja;
            wf2.a(7, Wf.a.POSITION_TEX);
            wf2.A(0.0, d2, -90.0).b(0.0, 1.0).endVertex();
            wf2.A(d3, d2, -90.0).b(1.0, 1.0).endVertex();
            wf2.A(d3, 0.0, -90.0).b(1.0, 0.0).endVertex();
            wf2.A(0.0, 0.0, -90.0).b(0.0, 0.0).endVertex();
            wf2.RH();
            db.iW.dM(true);
            db.iW.adY();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.n(770, 771, 1, 0);
            if (this.heartbeat.booleanValue() && cbs != null && !cbs.isActive()) {
                FloatControl floatControl = (FloatControl)cbs.getControl(FloatControl.Type.MASTER_GAIN);
                aw.a(this.volume.floatValue(), floatControl);
                cbs.setFramePosition(0);
                cbs.start();
            }
        }
    }

    private static void bep() {
        cbs.stop();
        cbs.setFramePosition(0);
    }

    private static void a(float f2, FloatControl floatControl) {
        float f3 = f2 <= 0.0f ? floatControl.getMinimum() : Math.max(floatControl.getMinimum(), -20.0f);
        float f4 = floatControl.getMaximum();
        float f5 = (float)((double)f3 + (double)(f4 - f3) * Math.log10(1.0f + 9.0f * f2) / XG.aPx);
        f5 = XG.v(f5, f3, f4);
        floatControl.setValue(f5);
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ Clip a(Clip clip) {
        cbs = clip;
        return cbs;
    }

    static /* synthetic */ Clip beq() {
        return cbs;
    }

    static /* synthetic */ void ber() {
        aw.bep();
    }

    static /* synthetic */ boolean a(aw aw2, boolean bl2) {
        aw2.cbt = bl2;
        return aw2.cbt;
    }

    static /* synthetic */ MutableDouble a(aw aw2) {
        return aw2.intensity;
    }

    static /* synthetic */ void b(float f2, FloatControl floatControl) {
        aw.a(f2, floatControl);
    }

    static /* synthetic */ MutableDouble b(aw aw2) {
        return aw2.volume;
    }

    static {
        db.jp.l(new ax());
    }
}

