/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.gb;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.gp;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.cW;
import net.badlion.clientcommon.mods.render.cX;
import net.badlion.clientcommon.mods.render.cY;
import net.badlion.clientcommon.mods.render.cZ;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cq;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(bpW="3.6")
public class cV
extends bF {
    private final transient gp bYX = new gp(LC.cW("Speed"), true);
    private final transient gp ceD = new gp(LC.cW("AVG"), true);
    private final transient auh aUF = new auh(this);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private final transient MutableInt ceE = new MutableInt(-1);
    @aBP
    private final MutableDouble precision = new MutableDouble(2.0);
    @aBP
    private final MutableBoolean yAxis = new MutableBoolean(false);
    @aBP
    private final MutableDouble frequencyTimer = new MutableDouble(0.0);
    @aBP
    private final MutableBoolean average = new MutableBoolean(false);
    @aBP
    private final gm resetAverage = new gm();
    private transient String ceF = "0 m/s";
    private transient long ceG;
    private transient long mC;
    private transient String ceH = "0 m/s";
    private transient double ceI;
    private transient double ceJ;
    private final transient cx<MutableBoolean> Pk = new cW(this);

    public cV() {
        super(LC.cW("Speedometer"), LC.cW("Display your speed"), false, Yv.PVP);
        this.iconDimension = new aU(96, 96);
        this.h(new b(l.TOP_RIGHT, 0.83138174f, 0.11275964f, 130.0f, 30.0f, 1920, 1080));
        this.bC(180, 1);
        this.a(gb.GRAPHICS, gb.TEXT);
        this.ccY = true;
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        this.a(yO2, f2, new bF[0]);
        this.a(yO2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Y Axis", new Object[0]), LC.b("Include Y Axis in speed calculation", new Object[0]), this.yAxis), new Zh(LC.b("Display Average Speed", new Object[0]), LC.b("Displays average speed for the last 3 seconds", new Object[0]), this.average, this.Pk));
        if (this.average.booleanValue()) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Zp(LC.b("Reset Average Speed", new Object[0]), this.resetAverage)});
        }
        yO2.a(YJ.GENERAL).a(new Zl(LC.b("Precision", new Object[0]), this.precision, 0.0f, 3.0f, 1.0f), new Zl(LC.b("Text Update Frequency", new Object[0]), LC.b("Adjust the text update speed (10 is fastest, 0 is slowest)", new Object[0]), new cX(this), 10.0f - this.frequencyTimer.floatValue(), 0.0f, 10.0f, 1.0f));
        super.a(yO2, f2);
        return yO2.r(this);
    }

    @Override
    public void registerKeybinds(Yr yr2) {
        super.registerKeybinds(yr2);
        yr2.a(new gn(LC.b("Speedometer", new Object[0]), LC.b("Force Update Average Speed", new Object[0]), this.resetAverage, new cY(this)));
    }

    @Override
    public void init() {
        this.bC(180, this.average.booleanValue() ? 2 : 1);
        this.customModText.b(this);
        auf.registerCallback(this, auf.SPEED, new cZ(this));
        super.init();
    }

    @Override
    public void reset() {
        this.yAxis.setValue(false);
        this.precision.setValue(2.0);
        this.frequencyTimer.setValue(0.0);
        this.average.setValue(false);
        this.resetAverage.reset();
        this.customModText.bhU();
        this.bC(180, 1);
        super.reset();
    }

    @Override
    public void aSx() {
        this.Pk.update(null);
    }

    @Override
    protected void eF(boolean bl2) {
        String string = this.bgr();
        bl2 = db.getInstance().fD().isOpen();
        if (this.ccT == gb.TEXT) {
            this.bYX.setValue(string);
            if (this.average.booleanValue()) {
                this.ceD.setValue(this.ceH);
                this.a(bl2, this.bYX, this.ceD);
            } else {
                this.a(bl2, this.bYX);
            }
        } else if (this.ccT == gb.GRAPHICS) {
            boolean bl3;
            boolean bl4 = bl3 = this.graphicModeSettings.iG().getValue() != false || !db.jn.Mm();
            if (this.customModText.bia()) {
                this.customModText.bhR();
                this.c(this.customModText.bhT(), this.customModText.bhS(), bl3);
                this.customModText.a(this.aUF, bl2);
            } else {
                this.fd(bl3);
                this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                if (this.average.booleanValue()) {
                    this.a(new cq(this.renderStringId, ab.mp(string)), new cq(this.ceE, ab.mp(this.ceH)));
                } else {
                    this.a(this.renderStringId, ab.mp(string));
                }
            }
            this.fe(bl3);
        }
    }

    private String bgr() {
        int n2;
        UP uP2 = db.minecraft.UP();
        double d2 = uP2.lO() - uP2.Xu();
        double d3 = uP2.lP() - uP2.Xv();
        double d4 = uP2.lQ() - uP2.Xw();
        double d5 = this.yAxis.booleanValue() ? Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4) : Math.sqrt(d2 * d2 + d4 * d4);
        String string = this.g(d5 * 20.0, this.precision.getValue().intValue());
        this.ceI += d5 * 20.0;
        this.ceJ += 1.0;
        if (System.currentTimeMillis() - this.mC > 3000L) {
            this.ceH = this.g(this.ceI / this.ceJ, this.precision.getValue().intValue());
            this.ceJ = 0.0;
            this.ceI = 0.0;
            this.mC = System.currentTimeMillis();
        }
        if ((n2 = this.frequencyTimer.intValue()) != 0 && this.ceF != null && System.currentTimeMillis() - this.ceG < (long)this.frequencyTimer.intValue() * 50L) {
            return this.ceF;
        }
        this.ceG = System.currentTimeMillis();
        this.ceF = string;
        return this.ceF;
    }

    private String g(double d2, int n2) {
        if (n2 == 0) {
            d2 = Math.ceil(d2);
        }
        String string = String.valueOf(d2);
        String[] stringArray = string.split("\\.");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(stringArray[0]);
        if (n2 != 0 && stringArray[1].length() > n2) {
            String string2 = stringArray[1].substring(0, n2);
            if (string2.equals("0") || string2.equals("00")) {
                return stringBuilder.append(" m/s").toString();
            }
            stringBuilder.append(".").append(string2);
        }
        return stringBuilder.append(" m/s").toString();
    }

    static /* synthetic */ MutableBoolean a(cV cV2) {
        return cV2.average;
    }

    static /* synthetic */ MutableDouble b(cV cV2) {
        return cV2.frequencyTimer;
    }

    static /* synthetic */ double a(cV cV2, double d2) {
        cV2.ceI = d2;
        return cV2.ceI;
    }

    static /* synthetic */ double b(cV cV2, double d2) {
        cV2.ceJ = d2;
        return cV2.ceJ;
    }

    static /* synthetic */ String a(cV cV2, String string) {
        cV2.ceH = string;
        return cV2.ceH;
    }

    static /* synthetic */ String c(cV cV2) {
        return cV2.bgr();
    }
}

