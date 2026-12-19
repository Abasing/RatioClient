/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.text.WordUtils
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.amA;
import net.badlion.a.amB;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aP;
import org.apache.commons.lang3.text.WordUtils;

public class l
extends aiP {
    private static final List<String> bkB = Collections.unmodifiableList(Arrays.asList("smite", "bane of arthropods", "knockback", "fire aspect", "venomous", "thorns", "growth", "protection", "depth strider", "respiration", "aqua affinity", "lure", "caster", "luck of the sea", "blessing", "angler", "frail", "magnet", "spiked hook", "dragon hunter", "power", "snipe", "piercing", "aiming", "infinite quiver", "sharpness", "critical", "first strike", "giant killer", "execute", "lethality", "ender slayer", "cubism", "impaling", "vampirism", "life steal", "looting", "luck", "scavenger", "experience", "cleave", "thunderlord", "punch", "flame", "telekinesis"));
    private static final Pattern bkC = Pattern.compile(" \\* (?<enchantment>[A-Za-z0-9 ]*)");
    private final List<amA> bkD;
    private List<String> bkE = new LinkedList<String>();
    private List<String> bkF = new LinkedList<String>();
    private amA bkG;
    private String bkH;
    private String bkI;
    @aiG
    private final ajZ.a bkJ = new ajZ.a().aHW().b(Pattern.compile("You applied the (?<reforge>\\w+) reforge to (?:\\d+) accessories in your Accessory Bag!")).a(() -> aiP.getSkyblockAddons().showEnchantmentsReforges.isTrue()).a((aka2, matcher) -> {
        this.bkH = matcher.group("reforge");
    });
    @aiG
    private final ajZ.a bkK = new ajZ.a().aHW().b(Pattern.compile("You selected the (?<power>\\w+) power for your Accessory Bag!")).a((aka2, matcher) -> {
        this.bkI = matcher.group("power");
        db.getInstance().getActiveModProfile().getSkyblockAddons().aDv().aUd();
    });

    public l() {
        this.bkD = new LinkedList<amA>();
    }

    public void a(String string, int n2, int n3, int n4, Vg vg2) {
        if (!asw.isOnSkyblock()) {
            return;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.isEnabled() && ais2.showEnchantmentsReforges.isTrue()) {
            Object object;
            List<String> list;
            float f2 = 0.8f;
            if (vg2 != null && vg2.aaG()) {
                int n5;
                if (vg2.getDisplayName().startsWith((Object)((Object)WY.GREEN) + "Enchant Item")) {
                    Matcher matcher;
                    list = vg2.dB(false);
                    if (list.size() > 2 && (matcher = bkC.matcher(WY.getTextWithoutFormattingCodes((String)(object = (String)list.get(2))))).matches()) {
                        String string2 = matcher.group("enchantment");
                        n5 = WY.YELLOW.getColor();
                        if (!this.bkE.isEmpty() && this.gH(string2)) {
                            n5 = WY.RED.getColor();
                        }
                        boolean bl2 = false;
                        boolean bl3 = false;
                        int n6 = db.minecraft.UO().cq(string2);
                        float f3 = 23.0f;
                        if (n4 == 29) {
                            f3 = 38.0f;
                            if (n6 > 50) {
                                bl2 = true;
                            }
                        } else if (n4 == 33) {
                            f3 = 38.0f;
                            if (n6 > 50) {
                                bl3 = true;
                            }
                        }
                        float f4 = ((float)n3 + f3) / f2;
                        float f5 = bl2 ? (float)(n2 + 32 - 2) / f2 - (float)n6 : (bl3 ? (float)(n2 - 16 + 2) / f2 : (float)(n2 + 8) / f2 - (float)n6 / 2.0f);
                        this.bkD.add(new amA(f5, f4, string2, n5));
                    }
                } else if (n4 == 13) {
                    list = null;
                    if (amB.getCurrentInventoryType() == amB.BASIC_REFORGING) {
                        list = this.G(vg2);
                    } else if (amB.getCurrentInventoryType() == amB.BASIC_ACCESSORY_BAG_REFORGING) {
                        list = ais.bhj.aEK();
                    }
                    if (list != null) {
                        int n7 = WY.YELLOW.getColor();
                        if (this.bkE.size() > 0 && this.gH((String)((Object)list))) {
                            n7 = WY.RED.getColor();
                        }
                        int n8 = db.minecraft.UO().cq((String)((Object)list));
                        float f6 = (float)(n2 - 28) - (float)n8 / 2.0f;
                        n5 = n3 + 22;
                        this.bkG = new amA(f6, n5, (String)((Object)list), n7);
                    }
                }
            }
            if (n4 == 53) {
                db.iW.aes();
                db.iW.adW();
                db.iW.adX();
                db.iW.aea();
                if (this.bkG != null) {
                    l.D(this.bkG.getX(), this.bkG.getY(), db.minecraft.UO().cq(this.bkG.aNi()), 8.0f);
                    db.minecraft.UO().c(this.bkG.aNi(), this.bkG.getX(), this.bkG.getY(), this.bkG.getColor(), true);
                    this.bkG = null;
                }
                db.iW.r(f2, f2, 1.0f);
                list = this.bkD.iterator();
                while (list.hasNext()) {
                    object = (amA)list.next();
                    l.D(((amA)object).getX(), ((amA)object).getY(), db.minecraft.UO().cq(((amA)object).aNi()), 8.0f);
                    db.minecraft.UO().c(((amA)object).aNi(), ((amA)object).getX(), ((amA)object).getY(), ((amA)object).getColor(), true);
                    list.remove();
                }
                db.iW.adV();
                db.iW.adY();
                db.iW.aet();
            }
        }
    }

    private static void D(float f2, float f3, float f4, float f5) {
        int n2 = -267386864;
        aP.c(f2 - 3.0f, f3 - 4.0f, f2 + f4 + 3.0f, f3 - 3.0f, n2);
        aP.c(f2 - 3.0f, f3 + f5 + 3.0f, f2 + f4 + 3.0f, f3 + f5 + 4.0f, n2);
        aP.c(f2 - 3.0f, f3 - 3.0f, f2 + f4 + 3.0f, f3 + f5 + 3.0f, n2);
        aP.c(f2 - 4.0f, f3 - 3.0f, f2 - 3.0f, f3 + f5 + 3.0f, n2);
        aP.c(f2 + f4 + 3.0f, f3 - 3.0f, f2 + f4 + 4.0f, f3 + f5 + 3.0f, n2);
        int n3 = 0x505000FF;
        aP.c(f2 - 3.0f, f3 - 3.0f + 1.0f, f2 - 3.0f + 1.0f, f3 + f5 + 3.0f - 1.0f, n3);
        aP.c(f2 + f4 + 2.0f, f3 - 3.0f + 1.0f, f2 + f4 + 3.0f, f3 + f5 + 3.0f - 1.0f, n3);
        aP.c(f2 - 3.0f, f3 - 3.0f, f2 + f4 + 3.0f, f3 - 3.0f + 1.0f, n3);
        aP.c(f2 - 3.0f, f3 + f5 + 2.0f, f2 + f4 + 3.0f, f3 + f5 + 3.0f, n3);
    }

    public boolean gH(String string) {
        string = string.toLowerCase(Locale.ROOT);
        for (String string2 : this.bkE) {
            if ((string2 = string2.trim().toLowerCase(Locale.ROOT)).equals("") || !string.contains(string2)) continue;
            boolean bl2 = false;
            for (String string3 : this.bkF) {
                if ((string3 = string3.trim().toLowerCase(Locale.ROOT)).equals("") || !string.contains(string3)) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            return true;
        }
        return false;
    }

    public String G(Vg vg2) {
        VN vN2;
        Optional<VN> optional;
        if (vg2.aaM() && (optional = vg2.aaO()).isPresent() && (vN2 = optional.get()).ej("modifier")) {
            String string = WordUtils.capitalizeFully((String)vN2.getString("modifier"));
            string = string.replace("_sword", "");
            string = string.replace("_bow", "");
            return string;
        }
        return null;
    }

    void Q(List<String> list) {
        TreeMap<Integer, String> treeMap = new TreeMap<Integer, String>();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            int n2;
            int n3 = list.get(i2).lastIndexOf(32);
            if (n3 < 0) {
                n3 = list.get(i2).length();
            }
            if ((n2 = bkB.indexOf(list.get(i2).substring(0, n3).toLowerCase(Locale.US))) < 0) {
                n2 = 100 + i2;
            }
            treeMap.put(n2, list.get(i2));
        }
        list.clear();
        list.addAll(treeMap.values());
    }

    public List<String> aEI() {
        return this.bkE;
    }

    public void R(List<String> list) {
        this.bkE = list;
    }

    public List<String> aEJ() {
        return this.bkF;
    }

    public void S(List<String> list) {
        this.bkF = list;
    }

    public String aEK() {
        return this.bkH;
    }

    public String aEL() {
        return this.bkI;
    }

    public void gI(String string) {
        this.bkI = string;
    }
}

