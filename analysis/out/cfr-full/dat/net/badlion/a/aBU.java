/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKC;
import net.badlion.a.abV;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class abU
extends Ys {
    private static final aCN DEFAULT_COLOR = new aCN(-1);
    @aBP
    private final MutableDouble weatherEnum = new MutableDouble(0.0);
    @aBP
    private final MutableDouble strength = new MutableDouble(1.0);
    @aBP
    private final MutableDouble lightningFreq = new MutableDouble(1.0);
    @aBP
    private final MutableDouble radiusXZ = new MutableDouble(128.0);
    @aBP
    private final MutableDouble shiftY = new MutableDouble(0.0);
    @aBP
    private final MutableBoolean thunderStorm = new MutableBoolean(false);
    @aBP
    private final MutableBoolean thunderSound = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.8")
    private final aCN weatherColor = new aCN();
    private transient a aVJ = a.CLEAR;

    public abU() {
        super(LC.cW("Weather Changer"), LC.cW("Change the weather"), false, Yv.VISUAL);
        this.iconDimension = new aU(128, 128);
        this.forceNoLiteIcon = true;
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
        super.init();
    }

    @Override
    public void reset() {
        this.aVJ = a.CLEAR;
        this.weatherEnum.setValue(a.CLEAR.getVal());
        this.weatherColor.setColor(-1);
        this.strength.setValue(1.0);
        this.lightningFreq.setValue(1.0);
        this.radiusXZ.setValue(128.0);
        this.shiftY.setValue(0.0);
        this.thunderStorm.setValue(false);
        this.thunderSound.setValue(true);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Thunderstorm", new Object[0]), this.thunderStorm), new Zh(LC.b("Play Thunder Sound", new Object[0]), this.thunderSound), new Ze<a>(LC.b("Weather", new Object[0]), this.aVJ, a.values(), new abV(this)), new Zl(LC.b("Precipitation Strength", new Object[0]), this.strength, 0.0f, 1.0f, 0.1f), new Zl(LC.b("Lightning Frequency", new Object[0]), this.lightningFreq, 1.0f, 10.0f, 1.0f), new Zl(LC.b("Lighting X/Z Radius", new Object[0]), this.radiusXZ, 0.0f, 512.0f, 1.0f), new Zl(LC.b("Lightning Y Offset", new Object[0]), this.shiftY, -64.0f, 64.0f, 2.0f));
        yO2.a(YJ.COLOR).a(new YN[]{new Zj(LC.b("Snow/Rain Color", new Object[0]), this.weatherColor).aoK()});
        return yO2.r(this);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() || this.asu() && !this.isForceDisabled();
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof fq) {
            for (a a2 : a.values()) {
                if (this.weatherEnum.getValue() != a2.val) continue;
                this.aVJ = a2;
            }
        }
        if (event instanceof fC) {
            this.weatherColor.awq();
        }
        super.onEvent(event);
    }

    public aCN ask() {
        return this.isEnabled() && !this.asu() ? this.weatherColor : DEFAULT_COLOR;
    }

    public boolean asl() {
        return this.asn() || this.aso();
    }

    public boolean asm() {
        return this.isEnabled() && (this.aVJ == a.CLEAR || this.asu());
    }

    public boolean asn() {
        return this.isEnabled() && this.aVJ == a.FORCE_RAIN && !this.asu();
    }

    public boolean aso() {
        return this.isEnabled() && this.aVJ == a.FORCE_SNOW && !this.asu();
    }

    public float asp() {
        if (this.aVJ == a.CLEAR || this.asu()) {
            return 0.0f;
        }
        return this.strength.floatValue();
    }

    public boolean asq() {
        return this.isEnabled() && this.thunderStorm.booleanValue() && !this.asu();
    }

    public boolean asr() {
        return this.thunderSound.booleanValue() && !this.asu();
    }

    public float ass() {
        if (this.thunderStorm.booleanValue() && !this.asu()) {
            return this.ast() / 100.0f;
        }
        return 0.0f;
    }

    public float ast() {
        return this.lightningFreq.floatValue() * this.lightningFreq.floatValue();
    }

    private boolean asu() {
        if (!aKC.bEy()) {
            return false;
        }
        return db.getInstance().fK().q("ofWeather", true) == false;
    }

    public double[] asv() {
        double[] dArray = new double[]{0.0, 0.0, 0.0};
        dArray[0] = (Math.random() - 0.5) * 2.0 * this.radiusXZ.getValue();
        dArray[2] = (Math.random() - 0.5) * 2.0 * this.radiusXZ.getValue();
        dArray[1] = (Math.random() - 0.5) * 2.0 * this.shiftY.getValue();
        return dArray;
    }

    static /* synthetic */ MutableDouble a(abU abU2) {
        return abU2.weatherEnum;
    }

    static /* synthetic */ a a(abU abU2, a a2) {
        abU2.aVJ = a2;
        return abU2.aVJ;
    }

    public static enum a {
        CLEAR(0.0, LC.cW("Clear")),
        NATURAL_PRECIPITATION(1.0, LC.cW("Natural Precipitation")),
        FORCE_RAIN(2.0, LC.cW("Force Rain")),
        FORCE_SNOW(3.0, LC.cW("Force Snow"));

        private final double val;
        private final String niceName;

        private a(double d2, String string2) {
            this.val = d2;
            this.niceName = string2;
        }

        public String toString() {
            return LC.translate(this.niceName, new Object[0]);
        }

        public double getVal() {
            return this.val;
        }
    }
}

