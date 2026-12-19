/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.mods.render;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.XG;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;

public class aK
extends Ys {
    @aBP
    private aCN color = new aCN(new U(1.0f, 0.0f, 0.0f, 1.0f));
    @aBP
    private az overrideDensity = new az(true);
    @aBP
    private float density = 0.0f;
    @aBP
    @aBX(bpW="4.3.2")
    private MutableBoolean shouldOverrideVanillaFogValues = new MutableBoolean(false);

    public aK() {
        super(LC.cW("Fog Customizer"), LC.cW("Customize fog color & density"), false, Yv.VISUAL);
        this.names.add("Fog Color");
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (yl2 != null && yl2.getBetterframesConfig().getNoFog().isTrue() || db.iV.isPresent() && db.iV.get().Wg().ail() == 3) {
            this.overrideDensity.a(false, LC.b("Enable Fog in your video settings for this to work.", new Object[0]));
        } else if (this.overrideDensity.bBu()) {
            this.overrideDensity.Z(null);
        }
        yQ2.a((YN<?, ?>)new alo((YN)new Zh(LC.b("Override Vanilla Density", new Object[0]), this.overrideDensity.getForceReason(), this.overrideDensity, this.refreshSettingsPageCallback()), "fog_customizer_density", this::refreshSettingsPage).b(this.overrideDensity.isTrue(), new Zl(LC.b("Density", new Object[0]), (iq2, f2) -> {
            this.density = f2 / 100.0f;
        }, this.density * 100.0f, 0.0f, 100.0f, 1.0f)));
        yQ2.a((YN<?, ?>)new Zj(LC.b("Color", new Object[0]), this.color, false).aoK());
        yQ2.a((YN<?, ?>)new Zh(LC.b("Override Vanilla Fog Values", new Object[0]), LC.b("Ignore additional vanilla fog calculations like nightvision", new Object[0]), this.shouldOverrideVanillaFogValues));
        return yO2.r(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(a.TICK_EVENT);
    }

    @Override
    public void reset() {
        this.overrideDensity.setTrue();
        this.density = 0.0f;
        this.color.b(new U(1.0f, 0.0f, 0.0f, 1.0f));
        this.shouldOverrideVanillaFogValues.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fT) {
            this.color.awq();
        }
    }

    public float dq(float f2) {
        if (!this.isEnabled()) {
            return f2;
        }
        return f2 - this.bet() * f2;
    }

    public float dr(float f2) {
        return f2;
    }

    public float ds(float f2) {
        if (!this.isEnabled()) {
            return f2 * 0.05f;
        }
        return (f2 - this.bet() / 2.0f * f2) * 0.05f;
    }

    public float dt(float f2) {
        if (!this.isEnabled()) {
            return f2;
        }
        return f2 - XG.v(this.bet() / 2.0f, 0.0f, 0.98f) * f2;
    }

    private float bet() {
        return this.overrideDensity.isTrue() ? this.density : 0.0f;
    }

    @Nullable
    public aCN beu() {
        if (!this.isEnabled()) {
            return null;
        }
        return this.color;
    }

    public boolean bev() {
        return this.isEnabled() && this.shouldOverrideVanillaFogValues.isTrue();
    }

    public static aK bew() {
        return db.getInstance().getActiveModProfile().getFogCustomizer();
    }
}

