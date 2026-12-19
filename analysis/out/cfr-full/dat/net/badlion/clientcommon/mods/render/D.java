/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.AO;
import net.badlion.a.AY;
import net.badlion.a.Ah;
import net.badlion.a.FC;
import net.badlion.a.FH;
import net.badlion.a.IR;
import net.badlion.a.Iw;
import net.badlion.a.LC;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yu;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.awv;
import net.badlion.a.aww;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fY;
import net.badlion.a.fx;
import net.badlion.a.mE;
import net.badlion.a.nc;
import net.badlion.a.nd;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class d
extends Ys {
    @aBP
    protected MutableBoolean sharpnessParticles = new MutableBoolean(false);
    @aBP
    protected MutableDouble particleMulti = new MutableDouble(1.0);
    @aBP
    protected MutableBoolean showCrits = new MutableBoolean(true);
    @aBP
    protected MutableBoolean affectCrits = new MutableBoolean(true);
    @aBP
    protected MutableBoolean affectSharpness = new MutableBoolean(true);
    @aBP
    protected MutableBoolean removeDefaultColorFilter = new MutableBoolean(false);
    @aBP
    protected MutableBoolean glowPotionParticles = new MutableBoolean(false);
    @aBP
    protected MutableBoolean glowSharpnessParticles = new MutableBoolean(false);
    @aBP
    protected MutableBoolean glowCloakParticles = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.16")
    protected MutableDouble blurRadius = new MutableDouble(2.0);
    @aBP
    protected MutableDouble glowIntensity = new MutableDouble(1.5);
    @aBP
    @aBX(bpW="3.5")
    protected MutableBoolean showBloodParticles = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    protected MutableBoolean onlyShowSelfBloodParticles = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    protected MutableBoolean onlyShowPlayersBloodParticles = new MutableBoolean(false);
    @aBP
    @aBX(bpW="3.5")
    protected MutableBoolean bloodParticlesSound = new MutableBoolean(true);
    @aBP
    @aBX(bpW="3.5")
    protected MutableDouble bloodParticlesMultiplier = new MutableDouble(1.0);
    @aBP
    @aBX(bpW="3.5")
    protected aCN bloodParticlesColor = new aCN(-5365492);
    @aBP
    @aBX(bpW="3.5")
    protected MutableBoolean bloodParticlesOnHead = new MutableBoolean(true);
    @aBP
    protected final Map<aww, awv> particleAppearanceSettings = new HashMap<aww, awv>();
    @aBX(bpW="3.8")
    @aBP
    protected final MutableBoolean ownParticles = new MutableBoolean(true);
    protected final transient Map<Class<?>, aww> particleClassTypes = new HashMap();
    private transient long lastBloodParticles = 0L;

    public d() {
        super(LC.cW("Particles"), LC.cW("Customize nearly all particles to your liking"), false, false, Yv.PVP, Yv.VISUAL);
        this.iconDimension = new aU(78, 78);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991199-Particle-Mods");
        this.addModCredits(new Yu(LC.cW("Particle Customiser created by powns")).a(Yu.a.YOUTUBE, "https://www.youtube.com/pownsdev").a(Yu.a.TWITTER, "https://twitter.com/P0WNS"));
        this.forceAddMod = true;
    }

    public abstract void createParticles(fx var1);

    @Override
    public void init() {
        for (aww aww2 : aww.values()) {
            awv awv2 = this.particleAppearanceSettings.get((Object)aww2);
            if (awv2 == null) {
                this.particleAppearanceSettings.put(aww2, new awv(aww2));
                continue;
            }
            if (awv2.bkD() != null) continue;
            awv awv3 = new awv(aww2);
            awv3.setEnabled(awv2.isEnabled());
            this.particleAppearanceSettings.put(aww2, awv3);
        }
        this.initialiseParticleClassTypes();
        this.registerEvent(a.PLAYER_HIT_ENTITY);
        this.registerEvent(a.WORLD_RENDER);
        this.registerEvent(a.TICK_EVENT);
        this.registerEvent(a.RENDER_GAME);
        super.init();
    }

    @Override
    public void reset() {
        this.sharpnessParticles.setValue(false);
        this.particleMulti.setValue(1.0);
        this.showCrits.setValue(true);
        this.affectCrits.setValue(true);
        this.affectSharpness.setValue(true);
        this.glowPotionParticles.setValue(false);
        this.glowSharpnessParticles.setValue(false);
        this.glowCloakParticles.setValue(false);
        this.blurRadius.setValue(2.0);
        this.glowIntensity.setValue(1.0);
        this.showBloodParticles.setValue(false);
        this.onlyShowSelfBloodParticles.setValue(true);
        this.onlyShowPlayersBloodParticles.setValue(false);
        this.bloodParticlesSound.setValue(true);
        this.bloodParticlesMultiplier.setValue(1.0);
        this.bloodParticlesColor.setColor(-5365492);
        this.bloodParticlesOnHead.setValue(true);
        this.removeDefaultColorFilter.setValue(false);
        this.ownParticles.setValue(true);
        for (Map.Entry<aww, awv> entry : this.particleAppearanceSettings.entrySet()) {
            entry.getValue().reset();
        }
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        String string = LC.b("Gives glow to particles. Only works with fast render off and OpenGL 3.2+", new Object[0]);
        List list = this.particleAppearanceSettings.entrySet().stream().filter(entry -> entry.getKey() != null).filter(entry -> ((aww)((Object)((Object)entry.getKey()))).getMinimalVersion().ordinal() <= db.getInstance().fr().ordinal()).map(Map.Entry::getValue).sorted(Comparator.comparing(awv2 -> awv2.bkD().getDisplayName())).collect(Collectors.toList());
        yO2.fg(LC.b("Settings", new Object[0])).a(new alo(LC.b("General", new Object[0]), (MutableBoolean)null, null).b(new Zh(LC.b("Show Critical Hit Particles", new Object[0]), this.showCrits), new Zh(LC.b("Always Sharpness Particles", new Object[0]), this.sharpnessParticles), new alo((YN)new Zl(LC.b("Particle Multiplier", new Object[0]), this.particleMulti, 0.0f, 15.0f, 0.1f), "particles_multi", this::refreshSettingsPage).b(new Zh(LC.b("Affect Sharpness", new Object[0]), this.affectSharpness), new Zh(LC.b("Affect Criticals", new Object[0]), this.affectCrits)), new Zh(LC.b("Remove Vanilla Color Filter", new Object[0]), this.removeDefaultColorFilter), new Zh(LC.b("Render Own Particles", new Object[0]), LC.b("Prevents particles rendering from your player if this is disabled", new Object[0]), this.ownParticles)), new alo(LC.b("Glow", new Object[0]), "particles_glow", this::refreshSettingsPage).b(new Zh(LC.b("Potion Particle Glow", new Object[0]), string, this.glowPotionParticles, this.refreshSettingsPageCallback()), new Zh(LC.b("Sharpness Particle Glow", new Object[0]), string, this.glowSharpnessParticles, this.refreshSettingsPageCallback()), new Zh(LC.b("Cloak Particle Glow", new Object[0]), string, this.glowCloakParticles, this.refreshSettingsPageCallback())).b(this.glowPotionParticles.isTrue() || this.glowSharpnessParticles.isTrue() || this.glowCloakParticles.isTrue(), new Zl(LC.b("Blur Radius", new Object[0]), this.blurRadius, 1.0f, 8.0f, 1.0f), new Zl(LC.b("Glow Intensity", new Object[0]), this.glowIntensity, 0.1f, 10.0f)), new alo((YN)new Zh(LC.b("Blood Particles", new Object[0]), this.showBloodParticles, this.refreshSettingsPageCallback()), "particles_blood", this::refreshSettingsPage).b(this.showBloodParticles.isTrue(), new Zh(LC.b("Show On Self Only", new Object[0]), this.onlyShowSelfBloodParticles), new Zh(LC.b("Show On Players Only", new Object[0]), this.onlyShowPlayersBloodParticles), new Zh(LC.b("Sound", new Object[0]), this.bloodParticlesSound), new Zh(LC.b("Show On Head", new Object[0]), this.bloodParticlesOnHead), new Zl(LC.b("Blood Multiplier", new Object[0]), this.bloodParticlesMultiplier, 0.0f, 5.0f, 1.0f), new Zj(LC.b("Blood Color", new Object[0]), this.bloodParticlesColor).aoK()), new alo(LC.b("Customise Particles", new Object[0]), "particles_customizer", this::refreshSettingsPage).c("", new FC(this, f2 - (float)(db.getInstance().fu().hl() == nd.CENTER ? 8 : 4), list, null, (aHf2, f3) -> {
            String string;
            if (!(aHf2 instanceof awv)) {
                return new ArrayList();
            }
            awv awv2 = (awv)aHf2;
            ArrayList<Object> arrayList = new ArrayList<Object>();
            arrayList.add(new Ah(awv2.bkD().getDescription()).bT(nc.rb() == mE.class ? "mod-list-options-option-description-header-sidebar" : "mod-list-options-option-description-header"));
            if (awv2.bkD().isOverrideColor()) {
                string = LC.b("Particle color", new Object[0]);
                arrayList.add(new FH(f3.floatValue(), string, new AY(awv2.bkC())));
            } else {
                string = LC.b("Particle opacity", new Object[0]);
                arrayList.add(new FH(f3.floatValue(), string, (zu<?>)((Iw)((Iw)new Iw((iq2, f2) -> awv2.bkC().dL(f2)).D(0.05f, 1.0f)).aM(0.01f)).aN(awv2.bkC().getAlpha())));
            }
            string = LC.b("Particle scale", new Object[0]);
            arrayList.add(new FH(f3.floatValue(), string, (zu<?>)((Iw)((Iw)new Iw((iq2, f2) -> awv2.bkB().setValue(f2)).D(0.05f, 0.3f)).aM(0.01f)).aN(awv2.bkB().getValue().floatValue())));
            String string2 = LC.b("Reset Particle Style", new Object[0]);
            arrayList.add(new FH(f3.floatValue(), "", (zu<?>)new AO(string2).f(() -> {
                awv2.reset();
                this.refreshSettingsPage();
            })));
            return arrayList;
        })));
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && event instanceof fx && !db.getInstance().fC().ayv()) {
            this.createParticles((fx)event);
        }
        if (this.hasParticleGlow() && event instanceof fY) {
            db.ju.G(this.blurRadius.floatValue(), this.glowIntensity.floatValue());
        }
        if (event instanceof fC) {
            this.bloodParticlesColor.awq();
        }
        super.onEvent(event);
    }

    public boolean hasParticleGlow() {
        return this.glowCloakParticles.isTrue() || this.glowPotionParticles.isTrue() || this.glowSharpnessParticles.isTrue();
    }

    public int getParticleSpawnLoopAmount(boolean bl2) {
        int n2 = 16;
        if (!this.isEnabled() || bl2 && this.affectSharpness.isFalse() || !bl2 && this.affectCrits.isFalse()) {
            return n2;
        }
        return (int)((double)n2 * this.particleMulti.doubleValue());
    }

    public MutableBoolean getShowCrits() {
        return this.showCrits;
    }

    public MutableBoolean getRemoveDefaultColorFilter() {
        return this.removeDefaultColorFilter;
    }

    public MutableBoolean getGlowCloakParticles() {
        return this.glowCloakParticles;
    }

    public MutableBoolean getGlowPotionParticles() {
        return this.glowPotionParticles;
    }

    public MutableBoolean getGlowSharpnessParticles() {
        return this.glowSharpnessParticles;
    }

    public boolean dontRenderOwnParticles() {
        return this.isEnabled() && this.ownParticles.isFalse();
    }

    private aww getParticleType(awv awv2) {
        for (Map.Entry<aww, awv> entry : this.particleAppearanceSettings.entrySet()) {
            if (!entry.getValue().equals(awv2)) continue;
            return entry.getKey();
        }
        return null;
    }

    public boolean particleTypeOverridesColor(Class<?> clazz) {
        aww aww2 = this.particleClassTypes.get(clazz);
        if (aww2 == null) {
            return true;
        }
        return aww2.isOverrideColor();
    }

    public awv getParticleSettings(aww aww2) {
        return this.particleAppearanceSettings.get((Object)aww2);
    }

    public awv getParticleSettings(Class<?> clazz) {
        aww aww2 = this.particleClassTypes.get(clazz);
        if (aww2 == null) {
            return null;
        }
        return this.particleAppearanceSettings.get((Object)aww2);
    }

    public abstract void initialiseParticleClassTypes();

    protected boolean checkBloodParticlesCooldown() {
        long l2 = System.currentTimeMillis();
        if (l2 < this.lastBloodParticles) {
            return false;
        }
        this.lastBloodParticles = l2 + 500L;
        return true;
    }

    public aCN getBloodParticlesColor() {
        return this.bloodParticlesColor;
    }
}

