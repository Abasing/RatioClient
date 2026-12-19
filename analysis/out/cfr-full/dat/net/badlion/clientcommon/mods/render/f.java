/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.joml.Vector3f
 */
package net.badlion.clientcommon.mods.render;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aBX;
import net.badlion.a.axF;
import net.badlion.a.axG;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.h;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.aO;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.joml.Vector3f;

public class f
extends aO<axG> {
    @aBP
    protected az itemHeld = new az(true);
    @aBP
    protected az itemSwitch = new az(true);
    @aBP
    protected az hitBox = new az(true);
    @aBP
    protected az inventory = new az(true);
    @aBP
    protected az blockHit = new az(true);
    @aBP
    protected az heartAnimation = new az(true);
    @aBP
    protected az damageAnimation = new az(true);
    @aBP
    protected az sneakingAnimation = new az(true);
    @aBP
    protected az eatAnimation = new az(true);
    @aBP
    protected az thrownItems = new az(true);
    @aBP
    protected az fishingRod = new az(true);
    @aBP
    protected az swordSwing = new az(true);
    @aBP
    protected az bowAnimation = new az(true);
    @aBP
    protected az alwaysSwing = new az(true);
    @aBP
    protected az removeTitles = new az(false);
    @aBP
    protected az oldEnchantGlint = new az(true);
    @aBP
    @aBX(bpW="3.7")
    protected az leftHanded = new az(false);
    @aBP
    @aBX(bpW="3.7")
    protected az noSmallArms = new az(false);
    @aBP
    @aBX(bpW="3.8")
    private az noShake = new az(false);
    @aBP
    @aBX(bpW="3.10")
    private az fixLiquidPlace = new az(false);
    @aBP
    @aBX(bpW="4.1")
    private az movableTitles = new az(false);
    @aBP
    private final transient az removeHitDelay = new az(false);
    @aBP
    @aBX(bpW="4.0")
    private float shakeIntensity = 100.0f;
    private final transient float bZg = 0.06f;
    private transient float bZh = 1.62f;
    private transient float bZi = 1.62f;
    private transient long mC;
    private transient float afS = 0.0f;
    private final transient MutableFloat bZj = new MutableFloat();
    private final transient MutableFloat bZk = new MutableFloat();
    private final transient MutableFloat bZl = new MutableFloat();
    private final transient MutableFloat bZm = new MutableFloat();
    private final transient MutableFloat bZn = new MutableFloat();
    private final transient MutableFloat bZo = new MutableFloat();
    private transient boolean bZp = false;

    public f() {
        super(LC.cW("Animations"), LC.cW("Change animation properties"), true, Yv.POPULAR, Yv.PVP);
        this.iconDimension = new aU(75, 49);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931340-Animations-Mod");
        this.names.addAll(Arrays.asList("1.7", "Orange"));
        this.forceAddMod = true;
    }

    @Override
    public void init() {
        this.addTitleBoxes();
        this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
        super.init();
        this.childMods.forEach(axG2 -> axG2.setEnabled(this.isMovableTitles()));
        this.setSupportsDisableInF3(false);
    }

    @Override
    public void onEvent(Event event) {
        if (this.isEnabled() && this.sneakingAnimation.isTrue() && event.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME) {
            this.bcF();
        }
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f3) {
        this.inventory.setValue(db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().getValue());
        YO yO2 = new YO(this, f3);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Hitbox", new Object[0]), LC.b("Hitboxes from 1.7", new Object[0]), this.hitBox), new Zh(LC.b("No Shaking", new Object[0]), LC.b("Remove shaking from damage", new Object[0]), this.noShake, mutableBoolean -> this.refreshSettingsPage()), this.noShake.isFalse() && !this.bZp ? new Zl(LC.b("Shaking Intensity %", new Object[0]), LC.b("The percentage of the screen shake effect to apply, 100 being default, 0 being no shake.", new Object[0]), (iq2, f2) -> {
            this.shakeIntensity = f2;
        }, this.shakeIntensity, 0.0f, 200.0f, 1.0f) : null);
        aBS aBS2 = db.getInstance().fr();
        if (!aBS2.is1_19AndUp()) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Inventory", new Object[0]), LC.b("Centered inventories from 1.7", new Object[0]), this.inventory, mutableBoolean -> {
                dF dF2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
                dF2.getCenteredPotionInventory().setValue(mutableBoolean.getValue());
            })});
        }
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Health Animation", new Object[0]), LC.b("Heart blinking animation from 1.7", new Object[0]), this.heartAnimation), new Zh(LC.b("Damage Animation", new Object[0]), LC.b("Hit tint on armor from 1.7", new Object[0]), this.damageAnimation));
        if (!aBS2.is1_16AndUp()) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Sneaking", new Object[0]), LC.b("Smooth sneaking from 1.7", new Object[0]), this.sneakingAnimation)});
        }
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Old Enchant Glint", new Object[0]), LC.b("", new Object[0]), this.oldEnchantGlint), new Zh(LC.b("1.8 Skins", new Object[0]), LC.b("Enables small arm skins for 1.8", new Object[0]), new MutableBoolean(this.noSmallArms.getValue() == false), mutableBoolean -> this.noSmallArms.setValue(mutableBoolean.getValue() == false)));
        if (aBS2.is1_8AndUp()) {
            yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Titles", new Object[0]), LC.b("Enables titles (large text at the center of the screen) that are normally not present on 1.7", new Object[0]), new MutableBoolean(this.removeTitles.getValue() == false), mutableBoolean -> {
                this.removeTitles.setValue(mutableBoolean.getValue() == false);
                this.bdc();
            })});
        }
        yO2.a(YJ.GENERAL).a(new YN[]{new Zh(LC.b("Fix Ghost Liquid Blocks", new Object[0]), LC.b("Fixes water/lava blocks that appear on your client but aren't actually there on the server.\nHaving this option enabled might cause a slight delay between right clicking and the liquid actually being placed", new Object[0]), this.fixLiquidPlace)});
        if (aBS2 == aBS.v1_8 || aBS2.is1_20AndUp()) {
            yO2.fg(LC.b("Items", new Object[0])).a(new Zh(LC.b("Item Hold", new Object[0]), LC.b("Item holding position (bows, swords, rods) from 1.7", new Object[0]), this.itemHeld), new Zh(LC.b("Item Switch", new Object[0]), LC.b("Item switching from 1.7", new Object[0]), this.itemSwitch), new Zh(LC.b("Block Hit", new Object[0]), LC.b("Block hitting animation for bows and swords from 1.7", new Object[0]), this.blockHit), new Zh(LC.b("Eating", new Object[0]), LC.b("Eat/drink animation from 1.7", new Object[0]), this.eatAnimation), new Zh(LC.b("Throwing", new Object[0]), LC.b("Thrown items (grounded/potions) from 1.7", new Object[0]), this.thrownItems), new Zh(LC.b("Fishing Rod", new Object[0]), LC.b("Fishing rod holding position from 1.7", new Object[0]), this.fishingRod), new Zh(LC.b("Sword Swing", new Object[0]), LC.b("", new Object[0]), this.swordSwing), new Zh(LC.b("Bow Animation", new Object[0]), LC.b("", new Object[0]), this.bowAnimation), new Zh(LC.b("Always Swing", new Object[0]), LC.b("", new Object[0]), this.alwaysSwing));
        }
        if (aBS2 == aBS.v1_8) {
            yO2.fg(LC.b("items", new Object[0])).a(new Zh(LC.b("Left Hand", new Object[0]), LC.b("", new Object[0]), this.leftHanded), new Zh(LC.b("Movable 1.8 Titles", new Object[0]), LC.b("Allows you to change the position of the in game titles using the mod edit gui", new Object[0]), this.movableTitles, mutableBoolean -> this.childMods.forEach(axG2 -> axG2.setEnabled(this.isMovableTitles()))));
        }
        return yO2.r(this);
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        this.childMods.forEach(axG2 -> axG2.setEnabled(this.isMovableTitles()));
    }

    @Override
    public void reset() {
        this.itemHeld.setTrue();
        this.itemSwitch.setTrue();
        this.hitBox.setTrue();
        this.inventory.setTrue();
        this.blockHit.setTrue();
        this.heartAnimation.setTrue();
        this.damageAnimation.setTrue();
        this.sneakingAnimation.setTrue();
        this.eatAnimation.setTrue();
        this.thrownItems.setTrue();
        this.fishingRod.setTrue();
        this.swordSwing.setTrue();
        this.bowAnimation.setTrue();
        this.alwaysSwing.setTrue();
        this.removeTitles.setFalse();
        this.oldEnchantGlint.setTrue();
        this.leftHanded.setFalse();
        this.noSmallArms.setFalse();
        this.noShake.setFalse();
        this.fixLiquidPlace.setFalse();
        this.shakeIntensity = 100.0f;
        this.movableTitles.setValue(false);
        this.clearChildren();
        this.addTitleBoxes();
        this.bZj.setValue(0.0f);
        this.bZk.setValue(0.0f);
        this.bZl.setValue(0.0f);
        this.bZm.setValue(0.0f);
        this.bZn.setValue(0.0f);
        this.bZo.setValue(0.0f);
        super.reset();
    }

    @Override
    public h createDefaultBox() {
        return null;
    }

    public void dl(float f2) {
        if (Float.isNaN(f2) || Float.isInfinite(f2)) {
            return;
        }
        this.bZi = f2;
    }

    @Override
    public void handleForce(String string, boolean bl2) {
        super.handleForce(string, bl2);
        if ("shakeIntensity".equals(string)) {
            this.bZp = !bl2;
        }
    }

    public void bcF() {
        long l2 = System.nanoTime();
        float f2 = l2 - this.mC;
        this.mC = l2;
        float f3 = f2 / 1.0E9f * 20.0f;
        float f4 = this.bZi - this.bZh;
        int n2 = (int)(Math.abs(f4) / f4);
        float f5 = f3 * this.bZg;
        this.bZh = Math.abs(f4) < f5 ? this.bZi : (this.bZh += (float)n2 * f5);
    }

    public float Zq() {
        return this.bZh;
    }

    @aBP
    public boolean hasLegacyHeartAnimation() {
        return this.isEnabled() && this.heartAnimation.isTrue();
    }

    public az bcG() {
        return this.blockHit;
    }

    public az bcH() {
        return this.bowAnimation;
    }

    public boolean hasLegacyDamageAnimation() {
        return this.isEnabled() && this.damageAnimation.isTrue();
    }

    public az bcI() {
        return this.damageAnimation;
    }

    public az bcJ() {
        return this.eatAnimation;
    }

    public az bcK() {
        return this.heartAnimation;
    }

    public az bcL() {
        return this.itemHeld;
    }

    public az bcM() {
        return this.sneakingAnimation;
    }

    public az bcN() {
        return this.thrownItems;
    }

    public az bcO() {
        return this.hitBox;
    }

    public az bcP() {
        return this.inventory;
    }

    public az bcQ() {
        return this.itemSwitch;
    }

    public az bcR() {
        return this.fishingRod;
    }

    public az bcS() {
        return this.swordSwing;
    }

    public az bcT() {
        return this.alwaysSwing;
    }

    public az bcU() {
        return this.removeTitles;
    }

    public boolean bcV() {
        return this.isEnabled() && this.oldEnchantGlint.isTrue();
    }

    public az bcW() {
        return this.oldEnchantGlint;
    }

    public az bcX() {
        return this.removeHitDelay;
    }

    public az bcY() {
        return this.fixLiquidPlace;
    }

    public az bcZ() {
        return this.leftHanded;
    }

    public az bda() {
        return this.noSmallArms;
    }

    public float bdb() {
        if (!this.isEnabled() || this.bZp) {
            return 1.0f;
        }
        if (this.noShake.isTrue()) {
            return 0.0f;
        }
        return this.shakeIntensity / 100.0f;
    }

    public boolean isMovableTitles() {
        return db.getInstance().fr().is1_8() && this.isEnabled() && this.movableTitles.isTrue();
    }

    private void addTitleBoxes() {
        if (this.childMods.isEmpty()) {
            this.addChild(new axG(axF.TITLE));
            this.addChild(new axG(axF.SUBTITLE));
            if (this.isMovableTitles()) {
                this.childMods.forEach(axG2 -> axG2.setEnabled(true));
            }
            this.unlock();
        }
    }

    public void setTitle(axF axF2, String string, int n2) {
        if (string != null && string.trim().isEmpty()) {
            string = null;
        }
        for (axG axG2 : this.childMods) {
            if (axG2.type != axF2) continue;
            axG2.setTitle(string);
            axG2.setAlpha(n2);
            break;
        }
    }

    public void clearTitle(axF axF2) {
        this.setTitle(axF2, null, 0);
    }

    public void bdc() {
        for (axG axG2 : this.childMods) {
            axG2.setTitle(null);
            axG2.setAlpha(0);
        }
    }

    public MutableFloat bdd() {
        return this.bZj;
    }

    public MutableFloat bde() {
        return this.bZk;
    }

    public MutableFloat bdf() {
        return this.bZl;
    }

    public MutableFloat bdg() {
        return this.bZm;
    }

    public MutableFloat bdh() {
        return this.bZn;
    }

    public MutableFloat bdi() {
        return this.bZo;
    }

    public static f bdj() {
        return db.getInstance().getActiveModProfile().getAnimations();
    }

    public static enum a {
        ITEM_HOLD(new Vector3f(-0.01f, -0.01f, -0.016f), new Vector3f(0.0f, 5.0f, 0.0f)),
        EATING(new Vector3f(-0.03f, -0.08f, 0.13f), new Vector3f(0.0f, 0.0f, 0.0f)),
        FISHING_ROD(new Vector3f(0.112f, 0.1f, -0.266f), new Vector3f(0.0f, 0.0f, 0.0f)),
        BOW_ANIMATION(new Vector3f(-0.05f, 0.044f, 0.018f), new Vector3f(0.0f, -5.0f, 0.0f));

        private final Vector3f position;
        private final Vector3f rotation;

        private a(Vector3f vector3f, Vector3f vector3f2) {
            this.position = vector3f;
            this.rotation = vector3f2;
        }

        public Vector3f getPosition() {
            return this.position;
        }

        public Vector3f getRotation() {
            return this.rotation;
        }
    }
}

