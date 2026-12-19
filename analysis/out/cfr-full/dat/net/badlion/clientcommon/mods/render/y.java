/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.auh;
import net.badlion.a.ayT;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.fj;
import net.badlion.a.gb;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bZ;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(bpW="3.6.2")
public class y
extends bF {
    private static final ImmutableMap<String, b> bZL = ImmutableMap.builder().put((Object)b.SHARPENED_SWORDS.upgradeName, (Object)b.SHARPENED_SWORDS).put((Object)b.REINFORCED_ARMOR.upgradeName, (Object)b.REINFORCED_ARMOR).put((Object)b.MANIAC_MINER.upgradeName, (Object)b.MANIAC_MINER).put((Object)b.FORGE.upgradeName, (Object)b.FORGE).put((Object)b.HEAL_POOL.upgradeName, (Object)b.HEAL_POOL).put((Object)b.DRAGON_BUFF.upgradeName, (Object)b.DRAGON_BUFF).put((Object)b.DEADSHOT.upgradeName, (Object)b.DEADSHOT).build();
    private static final ImmutableMap<String, int[]> bZM = ImmutableMap.builder().put((Object)b.SHARPENED_SWORDS.upgradeName, (Object)new int[]{4}).put((Object)b.REINFORCED_ARMOR.upgradeName, (Object)new int[]{2, 4, 8, 16}).put((Object)b.MANIAC_MINER.upgradeName, (Object)new int[]{2, 4}).put((Object)b.FORGE.upgradeName, (Object)new int[]{2, 4, 6, 8}).put((Object)b.HEAL_POOL.upgradeName, (Object)new int[]{1}).put((Object)b.DRAGON_BUFF.upgradeName, (Object)new int[]{5}).put((Object)b.DEADSHOT.upgradeName, (Object)new int[]{1, 3, 5, 7}).build();
    private static final ImmutableMap<String, int[]> bZN = ImmutableMap.builder().put((Object)b.SHARPENED_SWORDS.upgradeName, (Object)new int[]{8}).put((Object)b.REINFORCED_ARMOR.upgradeName, (Object)new int[]{5, 10, 20, 30}).put((Object)b.MANIAC_MINER.upgradeName, (Object)new int[]{4, 6}).put((Object)b.FORGE.upgradeName, (Object)new int[]{4, 8, 12, 16}).put((Object)b.HEAL_POOL.upgradeName, (Object)new int[]{3}).put((Object)b.DRAGON_BUFF.upgradeName, (Object)new int[]{5}).put((Object)b.DEADSHOT.upgradeName, (Object)new int[]{3, 5, 7, 10}).build();
    private static final ImmutableList<String> bZO = ImmutableList.builder().add((Object[])new String[]{"Iron", "Gold", "Emerald", "Molten"}).build();
    private static final Pattern bZP = Pattern.compile("(\u00a7r)?\u00a7a\\w{1,16} purchased \u00a7r\u00a76(?<name>\\w+ \\w+)(?<level> \\w{0,3})?\u00a7r");
    private static final Pattern bZQ = Pattern.compile("(\u00a7r)?\u00a7a\\w{1,16} purchased \u00a7r\u00a76(?<name>[\\w \\-'!]+)\u00a7r");
    private final transient auh aUF = new auh(this);
    private final transient MutableInt[] bEJ = new MutableInt[30];
    @aBP
    private final MutableBoolean hideWhenNoUpgrades = new MutableBoolean(true);
    @aBP
    private final MutableBoolean displayUpgradeCost = new MutableBoolean(false);
    @aBP
    private final MutableBoolean showUpgrades = new MutableBoolean(true);
    @aBP
    private final aCN upgradesTitleColor = new aCN(-171);
    @aBP
    private final aCN upgradeTextColor = new aCN();
    @aBP
    private final MutableBoolean showTraps = new MutableBoolean(true);
    @aBP
    private final aCN trapsTitleColor = new aCN(-171);
    @aBP
    private final aCN trapsTextColor = new aCN();
    @aBP
    private final aCN upgradeColor = new aCN(-12211035);
    @aBP
    private final aCN maxUpgradeColor = new aCN(-13447886);
    @aBP
    private final MutableBoolean effectNames = new MutableBoolean(false);
    @aBP
    private final MutableBoolean romanNumerals = new MutableBoolean(false);
    @aBP
    private final Set<b> excludedItems = new HashSet<b>();
    private final transient LinkedHashMap<b, a> bZR = new LinkedHashMap();
    private final transient LinkedList<String> bZS = new LinkedList();
    private transient boolean bZT;
    private transient boolean bZH;

    public y() {
        super(LC.cW("Upgrade Display"), LC.cW("Displays team upgrades for Bedwars"), "Bedwars Upgrade Display", false, Yv.HYPIXEL);
        this.a(gb.GRAPHICS);
        this.h(new net.badlion.a.b(l.TOP_LEFT, 0.83138174f, 0.11275964f, 280.0f, 210.0f, 1920, 1080));
        for (int i2 = 0; i2 < this.bEJ.length; ++i2) {
            this.bEJ[i2] = new MutableInt(-1);
        }
        this.cda = false;
        this.forceNoLiteIcon = true;
        this.setSection(ayT.cos);
    }

    @Override
    public void init() {
        this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
        this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
        super.init();
    }

    @Override
    public void reset() {
        this.hideWhenNoUpgrades.setValue(true);
        this.displayUpgradeCost.setValue(false);
        this.showUpgrades.setValue(true);
        this.upgradesTitleColor.setColor(-171);
        this.upgradesTitleColor.d(aCN.a.STATIC);
        this.upgradeTextColor.setColor(-1);
        this.upgradeTextColor.d(aCN.a.STATIC);
        this.showTraps.setValue(true);
        this.trapsTitleColor.setColor(-171);
        this.trapsTitleColor.d(aCN.a.STATIC);
        this.trapsTextColor.setColor(-1);
        this.trapsTextColor.d(aCN.a.STATIC);
        this.upgradeColor.setColor(-12211035);
        this.upgradeColor.d(aCN.a.STATIC);
        this.maxUpgradeColor.setColor(-13447886);
        this.maxUpgradeColor.d(aCN.a.STATIC);
        this.effectNames.setValue(false);
        this.romanNumerals.setValue(false);
        this.excludedItems.clear();
        super.reset();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        yO2.a(YJ.GENERAL).a(new Zh(LC.b("Hide When No Upgrades", new Object[0]), this.hideWhenNoUpgrades), new Zh(LC.b("Effect Names", new Object[0]), this.effectNames), new Zh(LC.b("Display Cost of Upgrades", new Object[0]), this.displayUpgradeCost), new Zh(LC.b("Display Upgrades", new Object[0]), this.showUpgrades), new Zh(LC.b("Display Traps", new Object[0]), this.showTraps));
        yO2.a(YJ.COLOR).a(new Zj(LC.b("Upgrades Title", new Object[0]), this.upgradesTitleColor), new Zj(LC.b("Upgrades Text", new Object[0]), this.upgradeTextColor), new Zj(LC.b("Traps Title", new Object[0]), this.trapsTitleColor), new Zj(LC.b("Traps Text", new Object[0]), this.trapsTextColor), new Zj(LC.b("Upgrade Cost", new Object[0]), this.upgradeColor), new Zj(LC.b("Max Cost", new Object[0]), this.maxUpgradeColor));
        YQ yQ2 = yO2.a(YJ.ADVANCED);
        yQ2.a(new YN[]{new Zh(LC.b("Roman Numeral Levels", new Object[0]), this.romanNumerals)});
        YQ yQ3 = yQ2.fi(LC.b("Excluded Upgrades", new Object[0]));
        for (b b2 : b.values()) {
            yQ3.a((YN<?, ?>)new Zh(b2.upgradeName, new MutableBoolean(this.excludedItems.contains((Object)b2)), mutableBoolean -> {
                if (mutableBoolean.booleanValue()) {
                    this.excludedItems.add(b2);
                } else {
                    this.excludedItems.remove((Object)b2);
                }
            }));
        }
        super.a(yO2, f2);
        return yO2.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (!db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
            return;
        }
        if (event instanceof eO && this.bZH) {
            String string;
            String string2;
            eO eO2 = (eO)event;
            String string3 = eO2.kE().ajq();
            Matcher matcher = bZP.matcher(string3);
            if (matcher.matches()) {
                boolean bl2 = false;
                String string4 = matcher.group("name");
                if (string4.toLowerCase(Locale.ROOT).contains("forge")) {
                    string4 = "Forge";
                    bl2 = true;
                }
                if (bZL.containsKey((Object)string4)) {
                    b b2 = (b)((Object)bZL.get((Object)string4));
                    String string5 = matcher.group("level");
                    int n2 = 0;
                    if (string5 != null) {
                        string5 = string5.replaceAll("\\s", "");
                        n2 = bZ.mF(string5);
                    } else {
                        string5 = "";
                    }
                    a a2 = this.bZR.get((Object)b2);
                    if (a2 != null) {
                        a2.bZV = string5;
                        a2.level = bl2 ? a2.level + 1 : n2;
                    } else {
                        this.bZR.put(b2, new a(b2, string5, n2));
                    }
                }
            }
            if ((matcher = bZQ.matcher(string3)).matches() && ((string2 = matcher.group("name")).equals("It's a trap!") || string2.equals("Counter-Offensive Trap") || string2.equals("Alarm Trap") || string2.equals("Miner Fatigue Trap"))) {
                this.bZS.add(string2);
            }
            String string6 = string = db.getInstance().fr().is1_12AndUp() ? "" : "\u00a7r";
            if (string3.endsWith(" was set off!\u00a7r") || string3.toLowerCase(Locale.ROOT).startsWith(string + "\u00a7c\u00a7alarm trap set off by ") && !this.bZS.isEmpty()) {
                this.bZS.pop();
            }
        }
        if (event instanceof fj) {
            this.bdn();
            if (!this.bZR.isEmpty() || !this.bZS.isEmpty()) {
                this.bZR.clear();
                this.bZS.clear();
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        boolean bl3;
        this.upgradeColor.awq();
        this.upgradesTitleColor.awq();
        this.upgradeTextColor.awq();
        this.maxUpgradeColor.awq();
        this.trapsTitleColor.awq();
        this.trapsTextColor.awq();
        boolean bl4 = bl3 = this.graphicModeSettings.iG().getValue() != false || !db.jn.Mm();
        if (this.gj(bl3)) {
            return;
        }
        if (!this.bZH || this.hideWhenNoUpgrades.booleanValue() && this.bZR.values().isEmpty() && this.bZS.isEmpty()) {
            return;
        }
        int n2 = 0;
        int n3 = 2;
        int n4 = 2;
        this.c(this.ayg(), this.showTraps.booleanValue() && this.showUpgrades.booleanValue() ? (float)this.ayf() : (float)(this.ayf() - 78), bl3);
        this.aUF.c(0.0f, 0.0f, this.ayg(), this.showTraps.booleanValue() && this.showUpgrades.booleanValue() ? (float)this.ayf() : (float)(this.ayf() - 78), this.graphicModeSettings.jg());
        if (this.showUpgrades.booleanValue()) {
            this.a(this.bEJ[n2++], (float)n4, (float)n3, ab.G(LC.b("Upgrades:", new Object[0]), 2), this.upgradesTitleColor);
            n3 += 9;
            if (!this.bZR.values().isEmpty()) {
                for (a object : this.bZR.values()) {
                    if (this.excludedItems.contains((Object)object.bZU)) continue;
                    this.a(this.bEJ[n2++], (float)n4, (float)n3, object.toString(), this.upgradeTextColor);
                    if (this.displayUpgradeCost.booleanValue()) {
                        int n5 = object.level;
                        if (object.bZU == b.FORGE) {
                            ++n5;
                        }
                        if (n5 < ((a)object).bZU.tiers) {
                            int n6 = this.bZT ? ((int[])bZM.get((Object)((a)object).bZU.upgradeName))[n5] : ((int[])bZN.get((Object)((a)object).bZU.upgradeName))[n5];
                            this.a(this.bEJ[n2++], n6 > 9 ? 115.0f : 120.0f, (float)n3, n6 + " \u2b06", this.upgradeColor);
                        } else {
                            this.a(this.bEJ[n2++], 125.0f, (float)n3, " \u2714", this.maxUpgradeColor);
                        }
                    }
                    n3 += 9;
                }
            } else {
                this.a(this.bEJ[n2++], (float)n4, (float)n3, LC.b("None", new Object[0]), this.upgradeTextColor);
            }
        }
        if (this.showTraps.booleanValue()) {
            n3 = this.showUpgrades.booleanValue() ? 65 : 0;
            this.a(this.bEJ[n2++], (float)n4, (float)n3, ab.G(LC.b("Traps:", new Object[0]), 2), this.trapsTitleColor);
            n3 += 9;
            if (!this.bZS.isEmpty()) {
                for (String string : this.bZS) {
                    this.a(this.bEJ[n2++], (float)n4, (float)n3, string, this.trapsTextColor);
                    n3 += 9;
                }
            } else {
                this.a(this.bEJ[n2], (float)n4, (float)n3, LC.b("None", new Object[0]), this.trapsTextColor);
            }
        }
        this.fe(bl3);
    }

    private boolean gj(boolean bl2) {
        boolean bl3 = db.getInstance().fD().isOpen();
        if (!this.bZH && bl3) {
            this.fd(bl2);
            this.aUF.c(0.0f, 0.0f, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
            this.a(this.bEJ[0], 2.0f, 2.0f, ab.G(LC.b("Upgrades:", new Object[0]), 2), this.upgradesTitleColor);
            this.a(this.bEJ[1], 2.0f, 11.0f, "Reinforced Armor " + (this.romanNumerals.booleanValue() ? "III" : "3"), this.upgradeTextColor);
            if (this.displayUpgradeCost.booleanValue()) {
                this.a(this.bEJ[2], 115.0f, 11.0f, "16 \u2714", this.upgradeColor);
            }
            this.a(this.bEJ[3], 2.0f, 20.0f, "Molten Forge", this.upgradeTextColor);
            this.a(this.bEJ[4], 2.0f, 29.0f, ab.G(LC.b("Traps:", new Object[0]), 2), this.trapsTitleColor);
            this.fe(bl2);
            return true;
        }
        return false;
    }

    private void bdn() {
        aKv aKv2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
        aKv.b b2 = aKv2.bEb();
        if (this.isEnabled() && b2 != null && b2.beL() != null && b2.bEk() != null && b2.bEk().equalsIgnoreCase("bedwars")) {
            if (b2.getMode() != null) {
                String string = b2.getMode().toLowerCase(Locale.ROOT);
                if (string.contains("_eight_one") || string.contains("_eight_two")) {
                    this.bZT = true;
                    this.bZH = true;
                } else if (string.contains("_four_three") || string.contains("_four_four") || string.contains("_two_four")) {
                    this.bZT = false;
                    this.bZH = true;
                }
            }
        } else {
            this.bZH = false;
        }
    }

    @aBN
    private static enum b {
        SHARPENED_SWORDS("Sharpened Swords", "Sharpness", 0),
        REINFORCED_ARMOR("Reinforced Armor", "Protection", 4),
        MANIAC_MINER("Maniac Miner", "Haste", 2),
        FORGE("Forge", "Resources", 4),
        HEAL_POOL("Heal Pool", "Regeneration", 0),
        DRAGON_BUFF("Dragon Buff", "Dragon Buff", 0),
        DEADSHOT("DeadShot", "Damage", 4);

        final String upgradeName;
        final String effect;
        final int tiers;

        private b(String string2, String string3, int n3) {
            this.upgradeName = string2;
            this.effect = string3;
            this.tiers = n3;
        }
    }

    private class a {
        private final b bZU;
        private String bZV;
        private int level;

        a(b b2, String string, int n2) {
            this.bZU = b2;
            this.bZV = string;
            this.level = n2;
        }

        public String toString() {
            boolean bl2;
            String string = y.this.effectNames.booleanValue() ? this.bZU.effect : this.bZU.upgradeName;
            boolean bl3 = bl2 = this.bZU == b.FORGE;
            if (bl2) {
                if (this.level > bZO.size()) {
                    this.level = bZO.size() - 1;
                }
                string = (String)bZO.get(this.level) + " " + string;
            }
            return string + " " + (bl2 ? "" : (y.this.romanNumerals.booleanValue() ? this.bZV : (this.level != 0 ? Integer.valueOf(this.level) : "")));
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            a a2 = (a)object;
            return this.bZU.equals((Object)a2.bZU);
        }

        public int hashCode() {
            return this.bZU.hashCode();
        }
    }
}

