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
import net.badlion.a.UP;
import net.badlion.a.Us;
import net.badlion.a.Vj;
import net.badlion.a.Xy;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yl;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zq;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.db;
import net.badlion.a.zu;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aaV
extends Ys {
    private static final float aUg = 70.0f;
    private static final float aUh = 73.0f;
    private static final float aUi = 67.525f;
    private static final float aUj = 83.95f;
    private static final float aUk = 80.3f;
    private static final float aUl = 80.3f;
    private static final float aUm = 10.0f;
    private static final float aUn = 150.0f;
    public static final float aUo = 1.15f;
    public static final float aUp = 0.925f;
    public static final float aUq = 1.1f;
    public static final float aUr = 1.1f;
    @Deprecated
    @aBP
    private final MutableBoolean newFov = new MutableBoolean(false);
    @Deprecated
    @aBP
    private final MutableBoolean dynamicSwiftness = new MutableBoolean(true);
    @Deprecated
    @aBP
    private final MutableBoolean defaultB = new MutableBoolean(false);
    @Deprecated
    @aBP
    private final MutableBoolean sprintingB = new MutableBoolean(false);
    @Deprecated
    @aBP
    private final MutableBoolean swiftnessB = new MutableBoolean(false);
    @Deprecated
    @aBP
    private final MutableBoolean slownessB = new MutableBoolean(false);
    @Deprecated
    @aBP
    private final MutableBoolean flyingB = new MutableBoolean(false);
    @aBP
    private float defaultFov = 73.0f;
    @aBP
    private float sprinting = 83.95f;
    @aBP
    private float swiftness = 80.3f;
    @aBP
    private float slowness = 67.525f;
    @aBP
    private float flying = 80.3f;
    @aBX(bpW="3.5")
    @aBP
    private final MutableBoolean dynamicSprint = new MutableBoolean(true);
    @aBX(bpW="3.5")
    @aBP
    private final MutableBoolean dynamicStatusEffect = new MutableBoolean(true);
    @aBX(bpW="3.5")
    @aBP
    private final MutableBoolean dynamicBowFOV = new MutableBoolean(true);
    @aBX(bpW="3.5")
    @aBP
    private a fovType = a.VANILLA;
    @aBP
    private boolean migrated = false;
    private transient float aUs;
    private transient float aUt = -1.0f;
    private transient float aUu = -1.0f;
    private transient float aUv = -1.0f;

    public aaV() {
        super(LC.cW("FOV Changer"), LC.cW("Change your field of view"), false, Yv.PVP);
        this.iconDimension = new aU(76, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991719-FOV-Changer-Mod");
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        if (!this.migrated) {
            this.fovType = this.newFov.booleanValue() ? a.SMOOTH : a.VANILLA;
            this.migrated = true;
        }
        if (this.apV()) {
            this.setDefaultValues();
        }
        super.init();
    }

    @Override
    public void reset() {
        this.fovType = a.VANILLA;
        this.dynamicSprint.setValue(true);
        this.dynamicStatusEffect.setValue(true);
        this.dynamicBowFOV.setValue(true);
        this.setDefaultValues();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        YO yO2 = new YO(this, f3);
        yO2.a(YJ.GENERAL).a(new Ze<a>(LC.b("FOV Changer", new Object[0]), this.fovType, a.values(), a2 -> {
            this.fovType = a2;
        }), new Zq(LC.b("Default FOV", new Object[0]), (iq2, f2) -> {
            this.defaultFov = f2;
        }, this.defaultFov, 10.0f, 150.0f, 0.1f).r(() -> {
            this.defaultFov = db.minecraft.getGameSettings().ahm();
            this.refreshSettingsPage();
        }), new Zq(LC.b("Sprinting FOV", new Object[0]), LC.b("FOV x {0}", Float.valueOf(1.15f)), (iq2, f2) -> {
            this.sprinting = f2;
        }, this.sprinting, 10.0f, 150.0f, 0.1f).r(() -> {
            this.sprinting = db.minecraft.getGameSettings().ahm() * 1.15f;
            this.refreshSettingsPage();
        }), new Zq(LC.b("Speed FOV", new Object[0]), LC.b("FOV x {0}", Float.valueOf(1.1f)), (iq2, f2) -> {
            this.swiftness = f2;
        }, this.swiftness, 10.0f, 150.0f, 0.1f).r(() -> {
            this.swiftness = db.minecraft.getGameSettings().ahm() * 1.1f;
            this.refreshSettingsPage();
        }), new Zq(LC.b("Slowness FOV", new Object[0]), LC.b("FOV x {0}", Float.valueOf(0.925f)), (iq2, f2) -> {
            this.slowness = f2;
        }, this.slowness, 10.0f, 150.0f, 0.1f).r(() -> {
            this.slowness = db.minecraft.getGameSettings().ahm() * 0.925f;
            this.refreshSettingsPage();
        }), new Zq(LC.b("Flying FOV", new Object[0]), LC.b("FOV x {0}", Float.valueOf(1.1f)), (iq2, f2) -> {
            this.flying = f2;
        }, this.flying, 10.0f, 150.0f, 0.1f).r(() -> {
            this.flying = db.minecraft.getGameSettings().ahm() * 1.1f;
            this.refreshSettingsPage();
        }), new Zh(LC.b("Dynamic Sprint", new Object[0]), LC.b("Removes FOV Change when sprinting{0}when this option is off", "\n"), this.dynamicSprint), new Zh(LC.b("Dynamic Status Effect", new Object[0]), LC.b("Removes FOV Change when afflicted with speed/slowness when this option is off", new Object[0]), this.dynamicStatusEffect), new Zh(LC.b("Dynamic Bow", new Object[0]), LC.b("Removes FOV Change when using a bow{0}when this option is off", "\n"), this.dynamicBowFOV));
        return yO2.r(this);
    }

    private void setDefaultValues() {
        float f2;
        this.defaultFov = f2 = db.minecraft.getGameSettings().ahm();
        this.flying = f2 * 1.1f;
        this.sprinting = f2 * 1.15f;
        this.slowness = f2 * 0.925f;
        this.swiftness = f2 * 1.1f;
    }

    private boolean apV() {
        return this.defaultFov == 73.0f && this.sprinting == 83.95f && this.swiftness == 80.3f && this.slowness == 67.525f && this.flying == 80.3f;
    }

    public float cF(float f2) {
        return this.flying - f2;
    }

    public float apW() {
        return this.defaultFov;
    }

    public float apX() {
        return this.slowness;
    }

    public float cG(float f2) {
        Us us2 = db.minecraft;
        UP uP2 = us2.UP();
        Vj vj2 = us2.Ve().ack();
        Vj vj3 = us2.Ve().acl();
        int n2 = 0;
        if (this.fovType == a.SMOOTH) {
            boolean bl2 = uP2.a(vj2);
            for (Xy xy2 : uP2.YJ()) {
                if (xy2.ajY() == vj2.getID()) {
                    n2 += xy2.ajZ() + 1;
                    continue;
                }
                if (xy2.ajY() != vj3.getID()) continue;
                n2 -= xy2.ajZ() + 1;
            }
            if (bl2) {
                return (this.swiftness - f2) * (float)n2;
            }
            return (f2 - this.slowness) * (float)n2;
        }
        for (Xy xy3 : uP2.YJ()) {
            if (xy3.ajY() != vj2.getID()) continue;
            n2 = xy3.ajZ() + 1;
            break;
        }
        return f2 + (this.swiftness - f2) * (float)n2;
    }

    public float cH(float f2) {
        return this.sprinting - f2;
    }

    public float d(UP uP2) {
        float f2 = 1.0f;
        int n2 = uP2.YS();
        float f3 = (float)n2 / 20.0f;
        f3 = f3 > 1.0f ? 1.0f : (f3 *= f3);
        return f2 *= 1.0f - f3 * 0.15f;
    }

    @aBP
    public static float getDefaultFOV(float f2) {
        aaV aaV2 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        if (aaV2.isEnabled() && aaV2.fovType == a.VANILLA) {
            return 70.0f;
        }
        return f2;
    }

    @aBP
    public static float getFOVModifier(float f2, boolean bl2) {
        aaV aaV2 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        bl2 &= aaV2.dynamicBowFOV.booleanValue();
        if (!aaV2.isEnabled() || aaV2.fovType != a.VANILLA) {
            return f2;
        }
        if (bl2) {
            float f3 = aaV2.apW();
            float f4 = f3 / 70.0f;
            return f4 * f2;
        }
        float f5 = 1.0f;
        Us us2 = db.minecraft;
        UP uP2 = us2.UP();
        boolean bl3 = true;
        if (uP2.YL()) {
            bl3 = false;
            f5 += aaV2.flying / 70.0f - 1.0f;
        }
        if (uP2.YK() && aaV2.dynamicSprint.booleanValue()) {
            bl3 = false;
            f5 += aaV2.sprinting / 70.0f - 1.0f;
        }
        if (uP2.a(us2.Ve().ack()) && aaV2.dynamicStatusEffect.booleanValue()) {
            bl3 = false;
            f5 += aaV2.swiftness / 70.0f - 1.0f;
        }
        if (uP2.a(us2.Ve().acl()) && aaV2.dynamicStatusEffect.booleanValue()) {
            bl3 = false;
            f5 += aaV2.slowness / 70.0f - 1.0f;
        }
        if (bl3) {
            float f6 = aaV2.apW();
            f5 = f6 / 70.0f;
        }
        return f5;
    }

    @aBP
    public static float getFov(float f2, float f3) {
        aaV aaV2 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        if (!aaV2.isEnabled() || aaV2.fovType == a.VANILLA) {
            return f2;
        }
        Us us2 = db.minecraft;
        UP uP2 = us2.UP();
        float f4 = f2 = aaV2.apW();
        if (aaV2.fovType == a.SMOOTH) {
            if ((uP2.a(us2.Ve().ack()) || uP2.a(us2.Ve().acl())) && aaV2.dynamicStatusEffect.booleanValue()) {
                f4 += aaV2.cG(f2);
            }
            if (uP2.YL()) {
                f4 += aaV2.cF(f2);
            }
            if (uP2.YK() && aaV2.dynamicSprint.booleanValue()) {
                f4 += aaV2.cH(f2);
            }
            if (uP2.YM() && aaV2.dynamicBowFOV.booleanValue()) {
                f4 *= aaV2.d(uP2);
            }
            if (aaV2.aUu == -1.0f) {
                aaV2.aUt = f4;
                aaV2.aUs = f4;
            }
            aaV2.aUu = Math.min(Math.max(f4, 10.0f), 150.0f);
            if (us2.Vs()) {
                aaV.tickFov();
            }
            return aaV2.aUs + (aaV2.aUt - aaV2.aUs) * f3;
        }
        float f5 = f2;
        f2 = aaV2.defaultFov;
        if (uP2.YK() && aaV2.dynamicSprint.booleanValue()) {
            f2 += aaV2.sprinting - f5;
        }
        if (uP2.a(us2.Ve().ack()) && aaV2.dynamicStatusEffect.booleanValue()) {
            f2 += aaV2.cG(f5) - f5;
        }
        if (uP2.a(us2.Ve().acl()) && aaV2.dynamicStatusEffect.booleanValue()) {
            f2 += aaV2.slowness - f5;
        }
        if (uP2.YL()) {
            f2 += aaV2.flying - f5;
        }
        if (uP2.YM() && aaV2.dynamicBowFOV.booleanValue()) {
            f2 = (float)((double)f2 - ((double)f2 - (double)f5 * 0.85));
        }
        f2 = Math.min(Math.max(10.0f, f2), 150.0f);
        if (aaV2.aUt == -1.0f) {
            aaV2.aUt = f2;
        }
        if (aaV2.aUu != f2) {
            aaV2.aUv = -1.0f;
        }
        if (aaV2.aUv == -1.0f) {
            aaV2.aUv = f2 - aaV2.aUt;
            aaV2.aUu = f2;
        }
        aaV2.aUt = (float)((double)aaV2.aUt + (double)(aaV2.aUv / 15.0f) * (60.0 / (double)Math.max(1, db.minecraft.UL())));
        if (aaV2.aUv < 0.0f) {
            if (aaV2.aUt < f2) {
                aaV2.aUt = f2;
            }
        } else {
            if (aaV2.aUt > f2) {
                aaV2.aUt = f2;
            }
            f2 = aaV2.flying;
        }
        if (aaV2.aUt < 10.0f || aaV2.aUt > 150.0f) {
            return f2;
        }
        return aaV2.aUt;
    }

    @aBP
    public static void tickFov() {
        aaV aaV2 = db.getInstance().getWrapper().getActiveModProfile().getFovChanger();
        if (aaV2.fovType == a.SMOOTH) {
            aaV2.aUs = aaV2.aUt;
            aaV2.aUt = (float)((double)aaV2.aUt + (double)(aaV2.aUu - aaV2.aUt) * 0.5);
        }
    }

    public static float apY() {
        aaV aaV2;
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (yl2 != null && (aaV2 = yl2.getFovChanger()) != null && aaV2.isEnabled() && aaV2.fovType == a.VANILLA) {
            return 2.142857f;
        }
        return 1.5f;
    }

    private static enum a {
        VANILLA,
        SMOOTH,
        OLD;

    }
}

