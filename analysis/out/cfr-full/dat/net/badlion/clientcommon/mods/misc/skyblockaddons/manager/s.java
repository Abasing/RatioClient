/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UW;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aIW;
import net.badlion.a.aIX;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bZ;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class s
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(s.class);
    private static final HashSet<String> blv = new HashSet();
    private static Pattern blw = Pattern.compile("^\u00a7r\u00a7r(?<name>[\\w \u00a7]+) (?<level>[IVX]+)\u00a7r\u00a7r\u00a7r(?: \u00a7r\u00a7f(?<time>\\d+ ?\\w+)\u00a7r)?$");
    private static ArrayList<a> blx = new ArrayList();
    private static HashMap<String, Integer> bly = new HashMap();
    private static HashMap<String, String> blz = new HashMap();
    private static ArrayList<a> blA = new ArrayList();
    private HashMap<String, ArrayList<a>> blB = new HashMap();
    private HashMap<String, ArrayList<a>> blC = new HashMap();
    private HashMap<String, HashSet<String>> blD = new HashMap();
    private boolean blE = false;
    private boolean blF = false;
    private boolean blG = false;
    private boolean blH = false;
    private boolean blI = false;
    private String blJ;
    @aiG
    private final ajZ.a blK = new ajZ.a().aHW().b(Pattern.compile("BUFF! You have gained (?<potion>[\\w ]+) (?<level>[IVX]+)! Press TAB or type \\/effects to view your active effects!")).a((aka aka2, Matcher matcher) -> {
        List<Xl> list = aka2.qE.ajr();
        if (list.size() == 2) {
            Xl xl2 = list.get(0);
            UW uW2 = xl2.ajw().ajL();
            String string = uW2.ZP().ajr().get(0).ajo().trim();
            String string2 = matcher.group("level");
            String string3 = uW2.ZP().ajw().ajO() + matcher.group("potion");
            int n2 = bZ.mF(string2);
            this.a(string3, this.gN(string.replace("(", "").replace(")", "")), n2, false);
        }
    });
    @aiG
    private final ajZ.a blL = new ajZ.a().aHW().b(Pattern.compile("SLURP! The God Potion grants you powers for (?<time>[\\d.]+) hours!")).a((aka aka2, Matcher matcher) -> {
        String string = matcher.group("time");
        double d2 = Double.parseDouble(string);
        blx.forEach(a2 -> this.a(a2.blR, (long)(d2 * 60.0 * 60.0 * 20.0), a2.blQ, false));
    });
    @aiG
    private final ajZ.a blM = new ajZ.a().aHW().a(ake.STARTS_WITH, "[NPC] King Yolkar: Well done, ").a((aka aka2, Matcher matcher) -> this.a("\u00a76King's Scent", 24000L, 1, true));
    @aiG
    private final ajZ.a blN = new ajZ.a().aHW().hq("The Goblin King's foul stench has dissipated!").a((aka aka2, Matcher matcher) -> this.a("\u00a76King's Scent", -1L, 1, true));

    public void aFi() {
        this.c(this.aFq());
        this.b(new ArrayList<a>());
    }

    public void aFj() {
        this.b(this.aFr());
        this.c(new ArrayList<a>());
    }

    private void aFk() {
        db.jp.l(() -> {
            try {
                String string = db.iR.toJson((Object)new aIW(db.minecraft.lT().getPlayerUUID()));
                LOGGER.info("Checking potion request: '" + string + "'");
                String string2 = db.getInstance().getWrapper().getHypixelData(string);
                LOGGER.info("Checking potion response: '" + string2 + "'");
                aIX aIX2 = (aIX)db.iR.fromJson(string2, aIX.class);
                if (!aIX2.success) {
                    LOGGER.warn("Error loading skyblock potions data");
                } else {
                    this.a(aIX2);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        });
    }

    public void a(aIX aIX2) {
        db.jp.b(() -> {
            this.blB.clear();
            for (aIX.d d2 : aIX2.data.profiles) {
                a a2;
                if (d2.selected && ais.bhA.getProfileName() == null) {
                    ais.bhA.iz(d2.cuteName);
                }
                String string = d2.cuteName;
                for (aIX.b b2 : d2.self.activePotionEffects) {
                    a2 = new a(b2);
                    if (a2.blR == null) continue;
                    this.gO(string).add(a2);
                }
                for (aIX.b b2 : d2.self.pausedPotionEffects) {
                    a2 = new a(b2);
                    if (a2.blR == null) continue;
                    this.gP(string).add(a2);
                }
                for (aIX.b b2 : d2.self.disabledPotionEffects) {
                    a2 = new a(b2);
                    if (a2.blR == null) continue;
                    this.gQ(string).add(a2.blR);
                }
            }
        }, 0L);
    }

    public void gM(String string) {
        if (string.equals("fell into the void") && asw.getCurrentLocation() == asw.ISLAND) {
            return;
        }
        if (this.aFo()) {
            return;
        }
        for (a a2 : this.aFq()) {
            a2.blO = -1L;
        }
    }

    public long gN(String string) {
        long l2 = 0L;
        try {
            String[] stringArray = string.split(":");
            int n2 = 20;
            for (int i2 = stringArray.length - 1; i2 >= 0; --i2) {
                l2 += (long)(Integer.parseInt(stringArray[i2]) * n2);
                n2 *= 60;
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return l2;
    }

    public long l(String string, boolean bl2) {
        string = string.toLowerCase(Locale.ROOT);
        try {
            if (string.endsWith(" seconds")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" seconds", ""))) * 20;
            }
            if (string.endsWith(" second")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" second", ""))) * 20;
            }
            if (string.endsWith(" minutes")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" minutes", ""))) * 20 * 60;
            }
            if (string.endsWith(" minute")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" minute", ""))) * 20 * 60;
            }
            if (string.endsWith(" hours")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" hours", ""))) * 20 * 60 * 60;
            }
            if (string.endsWith(" hour")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" hour", ""))) * 20 * 60 * 60;
            }
            if (string.endsWith(" days")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" days", ""))) * 20 * 60 * 60 * 24;
            }
            if (string.endsWith(" day")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace(" day", ""))) * 20 * 60 * 60 * 24;
            }
            if (string.endsWith("s")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace("s", ""))) * 20;
            }
            if (string.endsWith("m")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace("m", ""))) * 20 * 60;
            }
            if (string.endsWith("h")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace("h", ""))) * 20 * 60 * 60;
            }
            if (string.endsWith("d")) {
                return ((bl2 ? 1 : 0) + Integer.parseInt(string.replace("d", ""))) * 20 * 60 * 60 * 24;
            }
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return 0L;
    }

    private void a(String string, long l2, int n2, boolean bl2) {
        boolean bl3 = false;
        for (a a2 : this.aFq()) {
            if (!a2.gS(string)) continue;
            if (bl2 || n2 > a2.blQ || a2.blQ == n2 && a2.blO < l2) {
                a2.G(l2);
                a2.setLevel(n2);
            }
            bl3 = true;
        }
        if (!bl3) {
            a a3 = new a(l2, false, n2, string);
            this.aFq().add(a3);
        }
    }

    @aiG
    private void e(fT fT2) {
        if (!this.blI) {
            this.aFk();
            this.blI = true;
        }
        boolean bl2 = asw.isInDungeon();
        boolean bl3 = asw.isInTheRift();
        if (bl2 != this.blE || bl3 != this.blF) {
            this.blE = bl2;
            this.blF = bl3;
            if (bl2 || bl3) {
                this.aFi();
            } else {
                this.aFj();
            }
        }
        if (ais.aCv()) {
            this.aFn();
            this.aFm();
            this.aFl();
        }
        Iterator<a> iterator = this.aFq().iterator();
        while (iterator.hasNext()) {
            a a2 = iterator.next();
            a2.tick();
            if (!a2.aFw()) continue;
            iterator.remove();
        }
    }

    private void aFl() {
        Xl xl2 = db.minecraft.UT().afv().afB();
        if (xl2 == null) {
            return;
        }
        String[] stringArray = xl2.ajq().split("\n");
        boolean bl2 = false;
        for (String string : stringArray) {
            Matcher matcher;
            String string2 = WY.getTextWithoutFormattingCodes(string);
            if (string2.trim().equals("\u00a7s")) {
                bl2 = false;
            }
            if (bl2 && (matcher = blw.matcher(string)).matches()) {
                String string3 = matcher.group("level");
                int n2 = bZ.mF(string3);
                String string4 = matcher.group("name");
                if (string4.charAt(2) == '\u00a7' && string4.charAt(3) == 'm') {
                    string4 = string4.replace("\u00a7m", "");
                    this.aFs().add(string4);
                } else {
                    this.aFs().remove(string4);
                }
                String string5 = matcher.group("time");
                long l2 = 1L;
                long l3 = 1L;
                boolean bl3 = false;
                if (string5 == null) {
                    bl3 = true;
                } else {
                    l2 = this.l(string5, false) + 1L;
                    l3 = this.l(string5, true) + 1L;
                }
                boolean bl4 = false;
                for (a a2 : this.aFq()) {
                    if (!a2.gS(string4) || a2.blP != bl3 || a2.blQ != n2 || a2.blO < l2 || a2.blO > l3) continue;
                    bl4 = true;
                }
                if (bl4) {
                    return;
                }
                this.a(string4, l2, n2, true);
                if (bl3) {
                    for (a a2 : this.aFq()) {
                        if (!a2.gS(string4)) continue;
                        a2.blP = true;
                    }
                }
            }
            if (!string2.equals("\"/effects\" to see them!")) continue;
            bl2 = true;
        }
    }

    private void aFm() {
        String string;
        UZ uZ2;
        if (db.minecraft.US() != null && db.minecraft.US().afN() && (uZ2 = (UZ)db.minecraft.UP().Zb()).ZQ() != null && (string = WY.getTextWithoutFormattingCodes(uZ2.ZQ())).startsWith("Toggle Potion Effects")) {
            for (int i2 = 1; i2 <= 7; ++i2) {
                for (int i3 = 1; i3 <= 4; ++i3) {
                    Vg vg2 = uZ2.cJ(i2 + i3 * 9);
                    if (vg2.isEmpty()) continue;
                    String string2 = vg2.getDisplayName();
                    List<String> list = vg2.dB(false);
                    for (String string3 : list) {
                        String string4 = WY.getTextWithoutFormattingCodes(string3);
                        if (string4.equals("Currently: ENABLED")) {
                            this.aFs().remove(string2);
                        }
                        if (!string4.equals("Currently: DISABLED")) continue;
                        this.aFs().add(string2);
                    }
                }
            }
        }
    }

    private void aFn() {
        String string;
        UZ uZ2;
        if (db.minecraft.US() != null && db.minecraft.US().afN() && (uZ2 = (UZ)db.minecraft.UP().Zb()).ZQ() != null && (string = WY.getTextWithoutFormattingCodes(uZ2.ZQ())).endsWith("Active Effects")) {
            for (int i2 = 1; i2 <= 7; ++i2) {
                for (int i3 = 1; i3 <= 4; ++i3) {
                    int n2;
                    String string2;
                    String[] stringArray;
                    Vg vg2 = uZ2.cJ(i2 + i3 * 9);
                    if (vg2.isEmpty() || (stringArray = (string2 = vg2.getDisplayName()).split(" ")).length <= 1) continue;
                    String string3 = stringArray[stringArray.length - 1];
                    int n3 = string2.length();
                    String string4 = string2.substring(0, n3 - (n2 = string3.length()) - 1).trim();
                    if (string4.charAt(2) == '\u00a7' && string4.charAt(3) == 'm') {
                        string4 = string4.replace("\u00a7m", "");
                        this.aFs().add(string4);
                    } else {
                        this.aFs().remove(string4);
                    }
                    int n4 = bZ.mF(string3);
                    List<String> list = vg2.dB(false);
                    long l2 = 1L;
                    boolean bl2 = false;
                    for (String string5 : list) {
                        String string6 = WY.getTextWithoutFormattingCodes(string5);
                        if (string6.startsWith("Remaining: ")) {
                            String string7 = string6.replace("Remaining: ", "");
                            l2 = this.gN(string7);
                        }
                        if (!string6.trim().equals("Infinite")) continue;
                        bl2 = true;
                    }
                    this.a(string4, l2, n4, true);
                    if (!bl2) continue;
                    for (a a2 : this.aFq()) {
                        if (!a2.gS(string4)) continue;
                        a2.blP = true;
                    }
                }
            }
        }
    }

    public List<String> fh(boolean bl2) {
        boolean bl3;
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl4 = bl3 = this.aFp() || bl2;
        if (bl3) {
            arrayList.add((Object)((Object)WY.RED) + "God Potion (?? effects)");
        }
        long l2 = 0L;
        int n2 = 0;
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        ArrayList<a> arrayList2 = this.aFq();
        if (bl2) {
            arrayList2 = blA;
        }
        for (a a2 : arrayList2) {
            if (a2.aFx() && bl3) {
                l2 = Math.max(l2, a2.blO);
                ++n2;
                continue;
            }
            if (Objects.equals(a2.blR, "\u00a75Night Vision") && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInNether() || this.aFs().contains(a2.blR) && ais2.potionOverlayShowDisabled.isFalse()) continue;
            arrayList.add(a2.b(this));
        }
        if (n2 > 0) {
            arrayList.set(0, (Object)((Object)WY.RED) + "God Potion " + (Object)((Object)WY.GRAY) + "(" + (Object)((Object)WY.WHITE) + n2 + (Object)((Object)WY.GRAY) + " effects) " + (Object)((Object)WY.WHITE) + asA.an(l2 * 1000L / 20L));
        }
        if (arrayList.size() == 0) {
            arrayList.add((Object)((Object)WY.RED) + "No Active Potion Effects!");
        }
        return arrayList;
    }

    private boolean aFo() {
        if (ais.aCv()) {
            Xl xl2 = db.minecraft.UT().afv().afB();
            this.blH = xl2 != null && !xl2.ajo().contains("Cookie Buff\nNot active");
        }
        return this.blH;
    }

    private boolean aFp() {
        if (asw.isInDungeon()) {
            return false;
        }
        if (ais.aCv()) {
            Xl xl2 = db.minecraft.UT().afv().afB();
            this.blG = xl2 != null && xl2.ajo().contains("You have a God Potion active!");
        }
        return this.blG;
    }

    private ArrayList<a> aFq() {
        return this.gO(this.blJ);
    }

    private ArrayList<a> gO(String string) {
        ArrayList<a> arrayList = this.blB.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.blB.put(string, arrayList);
        }
        return arrayList;
    }

    private void b(ArrayList<a> arrayList) {
        this.blB.put(this.blJ, arrayList);
    }

    private ArrayList<a> aFr() {
        return this.gP(this.blJ);
    }

    private ArrayList<a> gP(String string) {
        ArrayList<a> arrayList = this.blC.get(string);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.blC.put(string, arrayList);
        }
        return arrayList;
    }

    private void c(ArrayList<a> arrayList) {
        this.blC.put(this.blJ, arrayList);
    }

    private HashSet<String> aFs() {
        if (!this.aFo()) {
            blv.clear();
            return blv;
        }
        return this.gQ(this.blJ);
    }

    private HashSet<String> gQ(String string) {
        HashSet<String> hashSet = this.blD.get(string);
        if (hashSet == null) {
            hashSet = new HashSet();
            this.blD.put(string, hashSet);
        }
        return hashSet;
    }

    public void gR(String string) {
        this.blJ = string;
    }

    static {
        blx.add(new a(0L, false, 8, "\u00a76Absorption"));
        blx.add(new a(0L, false, 8, "\u00a7cAdrenaline"));
        blx.add(new a(0L, false, 4, "\u00a75Agility"));
        blx.add(new a(0L, false, 3, "\u00a7aAlchemy XP Boost"));
        blx.add(new a(0L, false, 4, "\u00a7bArchery"));
        blx.add(new a(0L, false, 4, "\u00a76Burning"));
        blx.add(new a(0L, false, 3, "\u00a7aCombat XP Boost"));
        blx.add(new a(0L, false, 4, "\u00a74Critical"));
        blx.add(new a(0L, false, 4, "\u00a79Dodge"));
        blx.add(new a(0L, false, 4, "\u00a7eHaste"));
        blx.add(new a(0L, false, 4, "\u00a7bPet Luck"));
        blx.add(new a(0L, false, 3, "\u00a7aEnchanting XP Boost"));
        blx.add(new a(0L, false, 1, "\u00a7aJerry Candy"));
        blx.add(new a(0L, false, 6, "\u00a7aRabbit"));
        blx.add(new a(0L, false, 4, "\u00a79Experience"));
        blx.add(new a(0L, false, 4, "\u00a7bJump Boost"));
        blx.add(new a(0L, false, 9, "\u00a74Regeneration"));
        blx.add(new a(0L, false, 3, "\u00a7aFarming XP Boost"));
        blx.add(new a(0L, false, 4, "\u00a7bMagic Find"));
        blx.add(new a(0L, false, 1, "\u00a7cFire Resistance"));
        blx.add(new a(0L, false, 8, "\u00a79Mana"));
        blx.add(new a(0L, false, 3, "\u00a7aFishing XP Boost"));
        blx.add(new a(0L, false, 3, "\u00a7aMining XP Boost"));
        blx.add(new a(0L, false, 1, "\u00a75Night Vision"));
        blx.add(new a(0L, false, 3, "\u00a7aForaging XP Boost"));
        blx.add(new a(0L, false, 8, "\u00a7aResistance"));
        blx.add(new a(0L, false, 8, "\u00a79Speed"));
        blx.add(new a(0L, false, 5, "\u00a7bSpelunker"));
        blx.add(new a(0L, false, 4, "\u00a7bSpirit"));
        blx.add(new a(0L, false, 8, "\u00a74Strength"));
        blx.add(new a(0L, false, 4, "\u00a78Stun"));
        blx.add(new a(0L, false, 4, "\u00a7fTrue Resistance"));
        blx.add(new a(0L, false, 6, "\u00a79Water Breathing"));
        for (a a2 : blx) {
            bly.put(a2.blR, a2.blQ);
        }
        blz.put("cug", null);
        blz.put("mana", "\u00a79Mana");
        blz.put("stun", "\u00a78Stun");
        blz.put("dodge", "\u00a79Dodge");
        blz.put("haste", "\u00a7eHaste");
        blz.put("speed", "\u00a79Speed");
        blz.put("poison", "\u00a72Poison");
        blz.put("rabbit", "\u00a7aRabbit");
        blz.put("spirit", "\u00a7bSpirit");
        blz.put("wither", null);
        blz.put("agility", "\u00a75Agility");
        blz.put("archery", "\u00a7bArchery");
        blz.put("burning", "\u00a76Burning");
        blz.put("wounded", "\u00a74Wounded");
        blz.put("GABAGOEY", null);
        blz.put("WOLF_FUR", null);
        blz.put("critical", "\u00a74Critical");
        blz.put("pet_luck", "\u00a7bPet Luck");
        blz.put("strength", "\u00a74Strength");
        blz.put("weakness", "\u00a7xWeakness");
        blz.put("wisp_ice", "\u00a7bWisp's Ice-Flavored Water");
        blz.put("new_venom", null);
        blz.put("spelunker", "\u00a7bSpelunker");
        blz.put("DEEPTERROR", null);
        blz.put("SPIDER_EGG", null);
        blz.put("absorption", "\u00a76Absorption");
        blz.put("adrenaline", "\u00a7cAdrenaline");
        blz.put("coldfusion", null);
        blz.put("experience", "\u00a79Experience");
        blz.put("jump_boost", "\u00a7bJump Boost");
        blz.put("magic_find", "\u00a7bMagic Find");
        blz.put("resistance", "\u00a7aResistance");
        blz.put("jerry_candy", "\u00a7aJerry Candy");
        blz.put("ZOMBIE_BRAIN", null);
        blz.put("invisibility", "\u00a77Invisibility");
        blz.put("night_vision", "\u00a75Night Vision");
        blz.put("regeneration", "\u00a74Regeneration");
        blz.put("true_defense", "\u00a7fTrue Resistance");
        blz.put("combat_xp_boost", "\u00a7aCombat XP Boost");
        blz.put("fire_resistance", "\u00a7cFire Resistance");
        blz.put("mining_xp_boost", "\u00a7aMining XP Boost");
        blz.put("water_breathing", "\u00a79Water Breathing");
        blz.put("END_PORTAL_FUMES", null);
        blz.put("alchemy_xp_boost", "\u00a7aAlchemy XP Boost");
        blz.put("farming_xp_boost", "\u00a7aFarming XP Boost");
        blz.put("fishing_xp_boost", "\u00a7aFishing XP Boost");
        blz.put("foraging_xp_boost", "\u00a7aForaging XP Boost");
        blz.put("goblin_king_scent", "\u00a76King's Scent");
        blz.put("mushed_glowy_tonic", "\u00a7aMushed Glowy Tonic");
        blz.put("enchanting_xp_boost", "\u00a7aEnchanting XP Boost");
        blz.put("smoldering_polarization", "\u00a7aSmoldering Polarization");
        blA.add(new a(213123L, false, 3, "\u00a7eHaste"));
        blA.add(new a(213123L, true, 1, "\u00a77Invisibility"));
        blA.add(new a(12312312L, false, 8, "\u00a76Absorption"));
        blA.add(new a(12312312L, false, 8, "\u00a7cAdrenaline"));
        blA.add(new a(12312312L, false, 4, "\u00a75Agility"));
        blA.add(new a(12312312L, false, 3, "\u00a7aAlchemy XP Boost"));
        blA.add(new a(12312312L, false, 4, "\u00a7bArchery"));
        blA.add(new a(12312312L, false, 4, "\u00a76Burning"));
    }

    private static class a {
        public long blO;
        public boolean blP;
        public int blQ;
        public String blR = null;

        public a(long l2, boolean bl2, int n2, String string) {
            this.blO = l2;
            this.blP = bl2;
            this.blQ = n2;
            this.blR = string;
        }

        public a(aIX.b b2) {
            this.blO = b2.ticksRemaining == null ? 0L : (long)b2.ticksRemaining.intValue();
            this.blP = b2.infinite == null ? false : b2.infinite;
            this.blQ = b2.level == null ? 1 : b2.level;
            String string = (String)blz.get(b2.effect);
            if (string != null) {
                this.blR = string;
            }
        }

        public void tick() {
            if (this.aFw()) {
                return;
            }
            if (!this.blP) {
                Xl xl2;
                String string;
                ais ais2;
                --this.blO;
                if (this.blO == 1L) {
                    ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                    if (ais2.warningWhenPotionsEnding.isTrue()) {
                        ais.bha.a(u.b.POTION_RAN_OUT, System.currentTimeMillis());
                        string = this.blR + (Object)((Object)WY.GOLD) + " has run out!";
                        ais.bha.gV(string);
                        xl2 = ab.a(LC.b((Object)((Object)WY.AQUA) + "[BLC] " + string, new Object[0]), WY.WHITE);
                        db.minecraft.UP().f(xl2);
                    }
                }
                if (this.blO == 1200L) {
                    ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                    if (ais2.warningWhenPotionsEnding.isTrue()) {
                        ais.bha.a(u.b.POTION_RAN_OUT, System.currentTimeMillis());
                        string = this.blR + (Object)((Object)WY.GOLD) + " ends in 60s!";
                        ais.bha.gV(string);
                        xl2 = ab.a(LC.b((Object)((Object)WY.AQUA) + "[BLC] " + string, new Object[0]), WY.WHITE);
                        db.minecraft.UP().f(xl2);
                    }
                }
            }
        }

        public String b(s s2) {
            String string;
            Object object;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "";
            if (s2.aFs().contains(this.blR)) {
                object = WY.getTextWithoutFormattingCodes(this.blR);
                string = this.blR.replace((CharSequence)object, "");
                stringBuilder.append(string).append((Object)WY.STRIKETHROUGH).append((String)object);
                string2 = WY.STRIKETHROUGH.toString();
            } else {
                stringBuilder.append(this.blR);
            }
            object = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (((ais)object).potionOverlayRomanNumerals.isTrue()) {
                string = bZ.iD(this.blQ);
                stringBuilder.append(" ").append(string);
            } else {
                stringBuilder.append(" ").append(this.blQ);
            }
            stringBuilder.append((Object)WY.WHITE);
            stringBuilder.append(string2);
            if (!this.blP) {
                stringBuilder.append(" ").append(asA.an(this.blO * 1000L / 20L));
            } else {
                stringBuilder.append(" (Infinite!)");
            }
            return stringBuilder.toString();
        }

        public void G(long l2) {
            this.blO = l2;
        }

        public boolean aFw() {
            return this.blO < 0L;
        }

        public boolean gS(String string) {
            return WY.getTextWithoutFormattingCodes(this.blR).equals(WY.getTextWithoutFormattingCodes(string));
        }

        public void setLevel(int n2) {
            this.blQ = n2;
        }

        public boolean aFx() {
            Integer n2 = (Integer)bly.get(this.blR);
            return n2 != null && n2 == this.blQ;
        }
    }
}

