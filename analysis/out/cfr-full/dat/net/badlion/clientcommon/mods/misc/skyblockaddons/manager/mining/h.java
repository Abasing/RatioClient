/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.ArrayUtils
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import net.badlion.a.amR;
import net.badlion.a.apo;
import net.badlion.a.app;
import net.badlion.a.asf;
import net.badlion.a.ast;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.i;
import net.badlion.clientcommon.util.t;
import org.apache.commons.lang3.ArrayUtils;

public class h {
    private static final String bzZ = "https://assets.badlion.net/mods/gemstone_stats.json";
    public static final Pattern bAa = Pattern.compile(".*EVENT (?<name>.*) (\u00a7r)?\u00a7e\u00a7lRUNNING FOR (?<time>.*)?\u00a7r");
    public static final Pattern bAb = Pattern.compile(".*EVENT (?<name>.*) (\u00a7r)?\u00a7e\u00a7lACTIVE IN (?<location>.*) (\u00a7r)?\u00a7e\u00a7lfor (?<time>.*)\u00a7r");
    public static final TreeSet<Integer> bAc = new TreeSet<Integer>(Arrays.asList(0, 100, 500, 1500, 5000, 15000, 50000, 150000, 500000, 1000000));
    private static final asw[] bAd = new asw[]{asw.DWARVEN_MINES, asw.THE_LIFT, asw.THE_FORGE, asw.FORGE_BASIN, asw.PALACE_BRIDGE, asw.ROYAL_PALACE, asw.ARISTOCRAT_PASSAGE, asw.HANGING_COURT, asw.DIVANS_GATEWAY, asw.FAR_RESERVE, asw.GOBLIN_BURROWS, asw.MINERS_GUILD, asw.GREAT_ICE_WALL, asw.THE_MIST, asw.C_AND_C_MINECARTS_CO, asw.GRAND_LIBRARY, asw.BARRACKS_OF_HEROES, asw.DWARVEN_VILLAGE, asw.ROYAL_QUARTERS, asw.LAVA_SPRINGS, asw.CLIFFSIDE_VEINS, asw.RAMPARTS_QUARRY, asw.UPPER_MINES, asw.ROYAL_MINES, asw.GATES_TO_MINES};
    private static final asw[] bAe = new asw[]{asw.JUNGLE, asw.JUNGLE_TEMPLE, asw.MITHRIL_DEPOSITS, asw.MINES_OF_DIVAN, asw.GOBLIN_HOLDOUT, asw.GOBLIN_QUEEN_DEN, asw.PRECURSOR_REMNANTS, asw.LOST_PRECURSOR_CITY, asw.CRYSTAL_NUCLEUS, asw.MAGMA_FIELDS, asw.KHAZAD_DUM, asw.FAIRY_GROTTO, asw.DRAGONS_LAIR, asw.CRYSTAL_HOLLOWS};
    private static final String[] bAf = new String[]{"RUBY", "AMBER", "SAPPHIRE", "JADE", "AMETHYST", "TOPAZ", "JASPER", "AQUAMARINE", "CITRINE", "ONYX", "PERIDOT", "AQUAMARINE", "GLACITE", "TUNGSTEN", "UMBER"};
    private final List<amR> bnY = new ArrayList<amR>();
    private Map<apo, Map<app, List<String>>> bAg = new HashMap<apo, Map<app, List<String>>>();

    public h() {
        t.c(bzZ, a2 -> {
            if (!a2.isSuccess()) {
                return;
            }
            this.bAg = (Map)db.iQ.fromJson(a2.getContent(), new i(this).getType());
        });
    }

    public void W(List<amR> list) {
        if (asw.getCurrentLocation() == null || !asw.getCurrentLocation().isCrystalHollows()) {
            return;
        }
        this.bnY.removeIf(amR2 -> amR2.aOz() > 1000L);
        this.bnY.addAll(list);
        for (amR amR3 : this.bnY) {
            if (amR3.aOy() < 1 || amR3.aOx() == null) continue;
            String string = amR3.aOx().getString("id");
            block11: for (ast ast2 : DwarvenMinesData.CRYSTAL_HOLLOW_GEMSTONES) {
                if (!ast2.getSkyblockID().equals(string)) continue;
                if (ast2.getExtraId() != null) {
                    switch (string) {
                        case "RUNE": {
                            Object object = amR3.aOx().en("runes");
                            Set<String> set = object.ady();
                            if (!set.isEmpty() && ast2.getExtraId().equals(set.iterator().next())) break;
                            continue block11;
                        }
                        case "ENCHANTED_BOOK": {
                            Set<String> set;
                            Object object = amR3.aOx().en("enchantments");
                            if (object == null || (set = object.ady()).size() != 1) break;
                            String string2 = set.iterator().next();
                            if ((string2 = string2 + ";" + object.ek(string2)).equals(ast2.getExtraId())) break;
                            continue block11;
                        }
                        case "POTION": {
                            String string2;
                            Set<String> set;
                            Object object = amR3.aOx().n("effects", 10);
                            if (object == null || object.adA() != 1 || (string2 = (set = object.cY(0)).getString("effect") + ";" + set.ek("level")).equals(ast2.getExtraId())) break;
                            continue block11;
                        }
                    }
                }
                Object object = asf.aRT().aRR();
                ((DwarvenMinesData)object).c(ast2);
                if (!asf.bas()) continue;
                DwarvenMinesData dwarvenMinesData = asf.aRT().fM(true);
                dwarvenMinesData.c(ast2);
            }
        }
    }

    public static boolean hT(String string) {
        asw[] aswArray = (asw[])ArrayUtils.addAll((Object[])bAd, (Object[])bAe);
        return Arrays.stream(aswArray).anyMatch(asw2 -> string.startsWith(asw2.getScoreboardName()));
    }

    public static boolean hU(String string) {
        return Arrays.stream(bAf).anyMatch(string2 -> string.toLowerCase(Locale.ROOT).startsWith(string2.toLowerCase(Locale.ROOT)));
    }

    public Map<apo, Map<app, List<String>>> aPg() {
        return this.bAg;
    }
}

