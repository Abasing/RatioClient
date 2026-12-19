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
import net.badlion.a.OS;
import net.badlion.a.OX;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.axc;
import net.badlion.a.axd;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBX(bpW="3.6")
public class axb
extends Ys {
    @aBP
    private final MutableBoolean shadowMapping = new MutableBoolean(false);
    @aBP
    private final MutableBoolean entityShadows = new MutableBoolean(false);
    @aBP
    private final MutableDouble shadowMapResolution = new MutableDouble(2.0);
    @aBP
    private final MutableDouble shadowMapRenderDistance = new MutableDouble(10.0);
    @aBP
    private final MutableBoolean wavingPlants = new MutableBoolean(true);
    @aBP
    private final MutableDouble plantSpeed = new MutableDouble(1.0);
    @Deprecated
    @aBP
    private final MutableDouble waveStrength = new MutableDouble(1.0);
    @aBP
    private final MutableBoolean fancyWater = new MutableBoolean(true);

    public axb() {
        super(LC.cW("Shaders"), LC.cW("BLC Shaders"), false, Yv.VISUAL);
        this.setSection(ayT.cou);
    }

    @Override
    public void init() {
        super.init();
        if (db.jA != null) {
            int n2 = (int)(1024.0 * this.shadowMapResolution.getValue());
            db.jA.cq(n2);
            db.jA.m(this.shadowMapRenderDistance.getValue() * 16.0);
        }
        axb.bkV();
    }

    @Override
    public void reset() {
        this.shadowMapping.setValue(false);
        this.shadowMapResolution.setValue(2.0);
        this.shadowMapRenderDistance.setValue(10.0);
        this.wavingPlants.setValue(true);
        this.plantSpeed.setValue(1.0);
        this.fancyWater.setValue(true);
        if (db.jw != null) {
            db.jw.reload();
            OX.RW();
        }
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Shadows", new Object[0]), this.shadowMapping), new Zh(LC.b("Entity Shadows", new Object[0]), this.entityShadows), new Zl(LC.b("Shadow Resolution", new Object[0]), this.shadowMapResolution, 0.5f, 8.0f, 0.1f).K(new axc(this)), new Zl(LC.b("Shadow Render Distance", new Object[0]), this.shadowMapRenderDistance, 1.0f, 16.0f, 0.1f).K(new axd(this)), new Zh(LC.b("Waving Plants", new Object[0]), LC.b("Graphics Setting must be on Fancy or Fabulous for leaves", new Object[0]), this.wavingPlants), new Zl(LC.b("Plant Wave Speed", new Object[0]), this.plantSpeed, 1.0f, 10.0f, 0.01f), new Zh(LC.b("Water Shading", new Object[0]), this.fancyWater)});
        return yO2.r(this);
    }

    @Override
    public void setEnabled(boolean bl2) {
        if (bl2 && db.getInstance().fu().hE()) {
            db.getInstance().fI().a((yM)new qk(LC.b("BLC Shaders", new Object[0]), LC.b("BLC Shaders is currently a beta feature and is actively being worked on. New features will be added regularly.", new Object[0]), LC.b("Ok", new Object[0]), null, null), true);
            db.getInstance().fu().z(false);
        }
        if (bl2) {
            axb.bkV();
        }
        super.setEnabled(bl2);
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && OS.aEB != null;
    }

    public boolean bkQ() {
        return this.shadowMapping.getValue();
    }

    public double bkR() {
        return this.shadowMapRenderDistance.getValue();
    }

    public boolean ahO() {
        return this.entityShadows.booleanValue();
    }

    public boolean bkS() {
        return this.wavingPlants.booleanValue();
    }

    public boolean bkT() {
        return this.fancyWater.booleanValue();
    }

    public float bkU() {
        return this.plantSpeed.floatValue();
    }

    private static void bkV() {
        az az2 = db.getInstance().getActiveModProfile().getBetterframesConfig().getExperimentalWorldOptimizations();
        if (az2.isTrue()) {
            az2.setFalse();
            db.jr.onSettingsChanged();
            db.minecraft.Vg();
        }
    }
}

