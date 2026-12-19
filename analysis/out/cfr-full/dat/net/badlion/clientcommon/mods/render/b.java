/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.Vw;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zk;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.event.a;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class b
extends Ys {
    @aBP
    private final az animalHitBoxesEnabled = new az(true);
    @aBP
    private final az itemDropHitboxesEnabled = new az(true);
    @aBP
    private final az monsterHitboxesEnabled = new az(true);
    @aBP
    private final az playerHitboxesEnabled = new az(true);
    @aBP
    private final az projectileHitboxesEnabled = new az(true);
    @aBP
    private final az itemFrameHitboxesEnabled = new az(true);
    @aBP
    private final az hideStuckArrows = new az(false);
    @aBP
    private final az fireballHitboxesEnabled = new az(true);
    @aBP
    private final az witherskullHitboxesEnabled = new az(true);
    @aBP
    private final az arrowHitboxesEnabled = new az(true);
    @aBP
    private final az fireworkrocketHitboxesEnabled = new az(true);
    @aBP
    private final az snowballHitboxesEnabled = new az(true);
    @aBP
    private final az xporbHitboxesEnabled = new az(true);
    @aBX(bpW="3.5")
    @aBP
    private final az player1_7HitboxesEnabled = new az(false);
    @aBP
    private aCN mainHitboxColor = new aCN(-1);
    @aBP
    private aCN animalHitboxColor = new aCN(-1);
    @aBP
    private aCN itemDropHitboxColor = new aCN(-1);
    @aBP
    private aCN itemFrameHitboxColor = new aCN(-1);
    @aBP
    private aCN monsterHitboxColor = new aCN(-1);
    @aBP
    private aCN playerHitboxColor = new aCN(-1);
    @aBP
    private aCN projectileHitboxColor = new aCN(-1);
    @aBP
    private aCN fireballHitboxColor = new aCN(-1);
    @aBP
    private aCN snowballHitboxColor = new aCN(-1);
    @aBP
    private aCN witherskullHitboxColor = new aCN(-1);
    @aBP
    private aCN arrowHitboxColor = new aCN(-1);
    @aBP
    private aCN fireworkrocketHitboxColor = new aCN(-1);
    @aBP
    private aCN xporbHitboxColor = new aCN(-1);
    @aBP
    private MutableFloat mainHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat projectileHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat fireballHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat snowballHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat witherSkullHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat arrowHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat animalHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat itemDropHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat monsterHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat playerHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat fireworkHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat xpOrbHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableFloat itemFrameHitboxSize = new MutableFloat(2.0f);
    @aBP
    private MutableBoolean requireMaxDistanceForRendering = new MutableBoolean(false);
    @aBP
    private MutableFloat maxDistanceForRendering = new MutableFloat(50.0f);
    protected static Set<Double> arrows = new HashSet<Double>();

    public b() {
        super(LC.cW("Hitboxes"), LC.cW("Display hitboxes on various entities in-game"), false, Yv.PVP);
        this.iconDimension = new aU(111, 78);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013896380-Hitboxes-Mod");
        this.names.add("Lines");
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.registerEvent(a.RENDER_GAME);
        this.offsetX = -2;
        super.init();
    }

    @Override
    public void reset() {
        this.animalHitBoxesEnabled.setValue(true);
        this.itemDropHitboxesEnabled.setValue(true);
        this.monsterHitboxesEnabled.setValue(true);
        this.playerHitboxesEnabled.setValue(true);
        this.player1_7HitboxesEnabled.setValue(false);
        this.projectileHitboxesEnabled.setValue(true);
        this.itemFrameHitboxesEnabled.setValue(true);
        this.hideStuckArrows.setValue(false);
        this.fireballHitboxesEnabled.setValue(true);
        this.witherskullHitboxesEnabled.setValue(true);
        this.arrowHitboxesEnabled.setValue(true);
        this.fireworkrocketHitboxesEnabled.setValue(true);
        this.snowballHitboxesEnabled.setValue(true);
        this.xporbHitboxesEnabled.setValue(true);
        this.fireballHitboxColor = new aCN(-1);
        this.snowballHitboxColor = new aCN(-1);
        this.witherskullHitboxColor = new aCN(-1);
        this.arrowHitboxColor = new aCN(-1);
        this.fireworkrocketHitboxColor = new aCN(-1);
        this.xporbHitboxColor = new aCN(-1);
        this.mainHitboxColor = new aCN(-1);
        this.animalHitboxColor = new aCN(-1);
        this.itemDropHitboxColor = new aCN(-1);
        this.itemFrameHitboxColor = new aCN(-1);
        this.monsterHitboxColor = new aCN(-1);
        this.playerHitboxColor = new aCN(-1);
        this.projectileHitboxColor = new aCN(-1);
        this.xporbHitboxColor = new aCN(-1);
        this.mainHitboxSize = new MutableFloat(2.0f);
        this.projectileHitboxSize = new MutableFloat(2.0f);
        this.fireballHitboxSize = new MutableFloat(2.0f);
        this.snowballHitboxSize = new MutableFloat(2.0f);
        this.witherSkullHitboxSize = new MutableFloat(2.0f);
        this.arrowHitboxSize = new MutableFloat(2.0f);
        this.animalHitboxSize = new MutableFloat(2.0f);
        this.itemDropHitboxSize = new MutableFloat(2.0f);
        this.monsterHitboxSize = new MutableFloat(2.0f);
        this.playerHitboxSize = new MutableFloat(2.0f);
        this.fireworkHitboxSize = new MutableFloat(2.0f);
        this.xpOrbHitboxSize = new MutableFloat(2.0f);
        this.itemFrameHitboxSize = new MutableFloat(2.0f);
        this.requireMaxDistanceForRendering.setValue(false);
        this.maxDistanceForRendering = new MutableFloat(50.0f);
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        if (db.getInstance().fr() == aBS.v1_7 && this.isPlayerHitboxesEnabled()) {
            yO2.a(YJ.GENERAL).a((YN<?, ?>)new Zh(LC.b("Vanilla F5 Hitbox", new Object[0]), this.player1_7HitboxesEnabled));
        }
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Hide Stuck Arrows", new Object[0]), this.hideStuckArrows), new Zj(LC.b("Main Hitbox Color", new Object[0]), this.mainHitboxColor).aoK(), new Zl(LC.b("Main Hitbox Size", new Object[0]), this.mainHitboxSize, 1.0f, 10.0f, 0.1f), new Zh(LC.b("Require Max Showable Distance", new Object[0]), this.requireMaxDistanceForRendering, this.refreshSettingsPageCallback()));
        if (this.requireMaxDistanceForRendering.booleanValue()) {
            yO2.a(YJ.GENERAL).a((YN<?, ?>)new Zl(LC.b("Max Showable Hitbox Distance", new Object[0]), this.maxDistanceForRendering, 1.0f, 300.0f, 1.0f));
        }
        YQ yQ2 = yO2.fg(LC.b("Entities", new Object[0]));
        String string = LC.b("Use slider for hitbox thickness", new Object[0]);
        this.addEntry(yQ2, LC.b("Projectile Hitbox", new Object[0]), string, this.projectileHitboxesEnabled, this.projectileHitboxColor, this.projectileHitboxSize);
        this.addEntry(yQ2, LC.b("Arrow Hitbox", new Object[0]), string, this.arrowHitboxesEnabled, this.arrowHitboxColor, this.arrowHitboxSize);
        this.addEntry(yQ2, LC.b("Players Hitbox", new Object[0]), string, this.playerHitboxesEnabled, this.playerHitboxColor, this.playerHitboxSize);
        this.addEntry(yQ2, LC.b("Passive Hitbox", new Object[0]), string, this.animalHitBoxesEnabled, this.animalHitboxColor, this.animalHitboxSize);
        this.addEntry(yQ2, LC.b("Monsters Hitbox", new Object[0]), string, this.monsterHitboxesEnabled, this.monsterHitboxColor, this.monsterHitboxSize);
        this.addEntry(yQ2, LC.b("Fireballs Hitbox", new Object[0]), string, this.fireballHitboxesEnabled, this.fireballHitboxColor, this.fireballHitboxSize);
        this.addEntry(yQ2, LC.b("Snowballs Hitbox", new Object[0]), string, this.snowballHitboxesEnabled, this.snowballHitboxColor, this.snowballHitboxSize);
        this.addEntry(yQ2, LC.b("Wither Skulls Hitbox", new Object[0]), string, this.witherskullHitboxesEnabled, this.witherskullHitboxColor, this.witherSkullHitboxSize);
        this.addEntry(yQ2, LC.b("Item Drops Hitbox", new Object[0]), string, this.itemDropHitboxesEnabled, this.itemDropHitboxColor, this.itemDropHitboxSize);
        this.addEntry(yQ2, LC.b("Fireworks Hitbox", new Object[0]), string, this.fireworkrocketHitboxesEnabled, this.fireworkrocketHitboxColor, this.fireworkHitboxSize);
        this.addEntry(yQ2, LC.b("XP Orbs Hitbox", new Object[0]), string, this.xporbHitboxesEnabled, this.xporbHitboxColor, this.xpOrbHitboxSize);
        this.addEntry(yQ2, LC.b("Item Frames Hitbox", new Object[0]), string, this.itemFrameHitboxesEnabled, this.itemFrameHitboxColor, this.itemFrameHitboxSize);
        this.mainHitboxColor.init();
        this.animalHitboxColor.init();
        this.itemDropHitboxColor.init();
        this.itemFrameHitboxColor.init();
        this.monsterHitboxColor.init();
        this.playerHitboxColor.init();
        this.projectileHitboxColor.init();
        this.fireballHitboxColor.init();
        this.snowballHitboxColor.init();
        this.witherskullHitboxColor.init();
        this.arrowHitboxColor.init();
        this.fireworkrocketHitboxColor.init();
        this.xporbHitboxColor.init();
        return yO2.r(this);
    }

    private YQ addEntry(YQ yQ2, String string, String string2, az az2, aCN aCN2, MutableFloat mutableFloat) {
        yQ2.a((YN<?, ?>)new Zk(string, string2, mutableFloat, 1.0f, 10.0f, 0.1f).C(aCN2).P(az2));
        return yQ2;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.mainHitboxColor.awq();
            this.animalHitboxColor.awq();
            this.itemDropHitboxColor.awq();
            this.itemFrameHitboxColor.awq();
            this.monsterHitboxColor.awq();
            this.playerHitboxColor.awq();
            this.projectileHitboxColor.awq();
            this.fireballHitboxColor.awq();
            this.snowballHitboxColor.awq();
            this.witherskullHitboxColor.awq();
            this.arrowHitboxColor.awq();
            this.fireworkrocketHitboxColor.awq();
            this.xporbHitboxColor.awq();
        }
        super.onEvent(event);
    }

    public static double getDistanceToEntity(UI uI2) {
        Vw vw2 = db.minecraft.getRenderManager();
        double d2 = uI2.lO() - vw2.acs();
        double d3 = uI2.lP() - vw2.act();
        double d4 = uI2.lQ() - vw2.acu();
        return Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
    }

    public boolean isAnimalHitBoxesEnabled() {
        return this.animalHitBoxesEnabled.booleanValue();
    }

    public boolean isItemDropHitboxesEnabled() {
        return this.itemDropHitboxesEnabled.booleanValue();
    }

    public boolean isMonsterHitboxesEnabled() {
        return this.monsterHitboxesEnabled.booleanValue();
    }

    public boolean isPlayerHitboxesEnabled() {
        return this.playerHitboxesEnabled.booleanValue();
    }

    public boolean isPlayer1_7HitboxesEnabled() {
        return this.player1_7HitboxesEnabled.booleanValue();
    }

    public boolean isProjectileHitboxesEnabled() {
        return this.projectileHitboxesEnabled.booleanValue();
    }

    public boolean isItemFrameHitboxesEnabled() {
        return this.itemFrameHitboxesEnabled.booleanValue();
    }

    public boolean isHideStuckArrows() {
        return this.hideStuckArrows.booleanValue();
    }

    public boolean isFireballHitboxesEnabled() {
        return this.fireballHitboxesEnabled.booleanValue();
    }

    public boolean isWitherskullHitboxesEnabled() {
        return this.witherskullHitboxesEnabled.booleanValue();
    }

    public boolean isArrowHitboxesEnabled() {
        return this.arrowHitboxesEnabled.booleanValue();
    }

    public boolean isFireworkrocketHitboxesEnabled() {
        return this.fireworkrocketHitboxesEnabled.booleanValue();
    }

    public boolean isSnowballHitboxesEnabled() {
        return this.snowballHitboxesEnabled.booleanValue();
    }

    public boolean isXporbHitboxesEnabled() {
        return this.xporbHitboxesEnabled.booleanValue();
    }

    public aCN getMainHitboxColor() {
        return this.mainHitboxColor;
    }

    public aCN getAnimalHitboxColor() {
        return this.animalHitboxColor;
    }

    public aCN getItemDropHitboxColor() {
        return this.itemDropHitboxColor;
    }

    public aCN getItemFrameHitboxColor() {
        return this.itemFrameHitboxColor;
    }

    public aCN getMonsterHitboxColor() {
        return this.monsterHitboxColor;
    }

    public aCN getPlayerHitboxColor() {
        return this.playerHitboxColor;
    }

    public aCN getProjectileHitboxColor() {
        return this.projectileHitboxColor;
    }

    public aCN getFireballHitboxColor() {
        return this.fireballHitboxColor;
    }

    public aCN getSnowballHitboxColor() {
        return this.snowballHitboxColor;
    }

    public aCN getWitherskullHitboxColor() {
        return this.witherskullHitboxColor;
    }

    public aCN getArrowHitboxColor() {
        return this.arrowHitboxColor;
    }

    public aCN getFireworkrocketHitboxColor() {
        return this.fireworkrocketHitboxColor;
    }

    public aCN getXporbHitboxColor() {
        return this.xporbHitboxColor;
    }

    public MutableFloat getMainHitboxSize() {
        return this.mainHitboxSize;
    }

    public MutableFloat getProjectileHitboxSize() {
        return this.projectileHitboxSize;
    }

    public MutableFloat getFireballHitboxSize() {
        return this.fireballHitboxSize;
    }

    public MutableFloat getSnowballHitboxSize() {
        return this.snowballHitboxSize;
    }

    public MutableFloat getWitherSkullHitboxSize() {
        return this.witherSkullHitboxSize;
    }

    public MutableFloat getArrowHitboxSize() {
        return this.arrowHitboxSize;
    }

    public MutableFloat getAnimalHitboxSize() {
        return this.animalHitboxSize;
    }

    public MutableFloat getItemDropHitboxSize() {
        return this.itemDropHitboxSize;
    }

    public MutableFloat getMonsterHitboxSize() {
        return this.monsterHitboxSize;
    }

    public MutableFloat getPlayerHitboxSize() {
        return this.playerHitboxSize;
    }

    public MutableFloat getFireworkHitboxSize() {
        return this.fireworkHitboxSize;
    }

    public MutableFloat getXpOrbHitboxSize() {
        return this.xpOrbHitboxSize;
    }

    public MutableFloat getItemFrameHitboxSize() {
        return this.itemFrameHitboxSize;
    }

    public MutableBoolean getRequireMaxDistanceForRendering() {
        return this.requireMaxDistanceForRendering;
    }

    public MutableFloat getMaxDistanceForRendering() {
        return this.maxDistanceForRendering;
    }
}

