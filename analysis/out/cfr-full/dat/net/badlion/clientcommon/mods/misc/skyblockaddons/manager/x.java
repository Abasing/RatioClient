/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajY;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.alB;
import net.badlion.a.aoE;
import net.badlion.a.apL;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.PersistentValuesManager;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.y;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f;
import net.badlion.clientcommon.util.ab;
import org.joml.Vector3i;

public class x
extends aiP {
    private static final Pattern bmH = Pattern.compile("\\[NPC] Puzzler: ([\u25b2\u25b6\u25bc\u25c0]+)");
    private static final Pattern bmI = Pattern.compile("\\[NPC] Puzzler: \u270c\u2713");
    public static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
    private static final List<Pattern> bmJ = Arrays.asList(Pattern.compile(" \u263a You found a ([a-zA-Z]+) Jerry!"), Pattern.compile(" \u263a Some ([a-zA-Z]+) Jerry was hiding, but you found it!"), Pattern.compile(" \u263a A wild ([a-zA-Z]+) Jerry spawned!"), Pattern.compile(" \u263a A ([a-zA-Z]+) Jerry appeared!"), Pattern.compile(" \u263a You located a hidden ([a-zA-Z]+) Jerry!"), Pattern.compile(" \u263a There is a ([a-zA-Z]+) Jerry!"), Pattern.compile(" \u263a You discovered a ([a-zA-Z]+) Jerry!"));
    private Vector3i bmK;
    @aiG
    private final ajZ.a bmL = new ajZ.a().aHW().a(ake.STARTS_WITH, "PET DROP! Scatha").a((aka2, matcher) -> {
        String string = aka2.qE.ajq().split(" ")[2];
        asF asF2 = asF.getRarityColorFromString(string);
        aiP.getSkyblockAddons().aCP().c(asF2);
    });
    @aiG
    private final ajZ.a bmM = new ajZ.a().aHW().a(ake.STARTS_WITH, "HEART OF THE MOUNTAIN TIER ").a((aka2, matcher) -> aoE.aRT().aRR().fE(false));
    @aiG
    private final ajZ.a bmN = new ajZ.a().aHW().b(Pattern.compile("((\\[(\u270c|[0-9]*)\\] )?([^\\w\\[\\]] )?|Party > |Guild > )*(\\[([a-zA-Z+])*\\] )?(?<name>\\w+)( \\[([a-zA-Z])*\\])?: x: (?<valueX>[\\+\\-0-9.]+), y: (?<valueY>[\\+\\-0-9.]+), z: (?<valueZ>[+\\-0-9.]+)( \\| (?<location>[\u23e3a-zA-Z \\[\\]!]*))?")).a((aka2, matcher) -> {
        String string = matcher.group("location");
        aiP.getSkyblockAddons().aDr().a(matcher.group("name"), Float.parseFloat(matcher.group("valueX")), Float.parseFloat(matcher.group("valueY")), Float.parseFloat(matcher.group("valueZ")), string);
    });
    @aiG
    private final ajZ.a bmO = new ajZ.a().aHW().b(Pattern.compile(" \u2620 (?<username>\\w+) (?<causeOfDeath>.+)\\.")).a((aka2, matcher) -> {
        String string = matcher.group("causeOfDeath");
        if (!string.equals("reconnected")) {
            UP uP2;
            String string2 = matcher.group("username");
            if (string2.equals("You")) {
                Map<String, Set<ajY>> map;
                String string3;
                if (aiP.getSkyblockAddons().preventMovementOnDeath.isTrue()) {
                    db.jI.cK();
                }
                if ((string3 = ais.bhA.getProfileName()) != null && (map = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().profileEnabledChallenges).containsKey(string3)) {
                    String string4;
                    Set<ajY> set = map.get(string3);
                    if (set.contains((Object)ajY.HARDCORE)) {
                        Xl xl2 = ab.a(LC.b("You died while hardcore mode was enabled. Your SkyblockAddons hardcore status has been removed.", new Object[0]), WY.RED);
                        db.minecraft.UP().f(xl2);
                        set.remove((Object)ajY.HARDCORE);
                    } else if (set.contains((Object)ajY.SOFTCORE) && !(string4 = matcher.group(1)).equals("fell into the void.") && !string4.equals("died.")) {
                        Xl xl3 = ab.a(LC.b("You died while softcore mode was enabled. Your SkyblockAddons softcore status has been removed.", new Object[0]), WY.RED);
                        db.minecraft.UP().f(xl3);
                        set.remove((Object)ajY.SOFTCORE);
                    }
                }
                uP2 = db.minecraft.UP();
                ais.bhY.gM(string);
                ais.bhD.aJA().ifPresent(alw2 -> alw2.aKV().aLw());
            } else {
                uP2 = db.minecraft.kA().eU(string2);
                ais.bhD.aJA().flatMap(alw2 -> alw2.hE(string2)).ifPresent(alB::aLw);
            }
            if (uP2 != null) {
                ais.bhD.a(uP2, string);
            }
        }
    });
    @aiG
    private final ajZ.a bmP = new ajZ.a().aHW().b(Pattern.compile("\\[NPC] Wizard: Oh my lovely crystal ball, mi so happy")).a((aka2, matcher) -> aiP.getSkyblockAddons().aCL().aTu());
    @aiG
    private final ajZ.a bmQ = new ajZ.a().aHV().b(Pattern.compile("^(?:\u00a7r)?\u00a7eYou added a minute of rain!")).a((aka2, matcher) -> {
        f f2 = aiP.getSkyblockAddons().aCH();
        if (f2.aSZ() == -1L || f2.aSZ() < System.currentTimeMillis()) {
            f2.ac(System.currentTimeMillis() + 60000L);
        } else {
            f2.ac(f2.aSZ() + 60000L);
        }
    });
    @aiG
    private final ajZ.a bmR = new ajZ.a().aHW().a(ake.STARTS_WITH).ab(Arrays.asList("Warped to ", "Warped from ", "This Teleport Pad does not have a destination set!")).a(() -> aiP.getSkyblockAddons().disableTeleportPadMessages.isTrue()).a((aka2, matcher) -> null);
    @aiG
    private final ajZ.a bmS = new ajZ.a().aHW().ab(Arrays.asList("I feel like I can fly!", "What was in that soup?", "Hmm\u2026 tasty!", "Hmm... tasty!", "You can now fly for 2 minutes.", "Your flight has been extended for 2 extra minutes.", "You can now fly for 200 minutes.", "Your flight has been extended for 200 extra minutes.")).a(() -> aiP.getSkyblockAddons().disableMagicalSoupMessages.isTrue()).a((aka2, matcher) -> null);
    @aiG
    private final ajZ.a bmT = new ajZ.a().aHW().a(ake.STARTS_WITH, "[Bazaar] Cancelled").b(Pattern.compile("\\[Bazaar] Cancelled! Refunded ((?<refund>[0-9.,]+) coins|(?<amount>[0-9,]+)x (?<item>.+)) from cancelling (Buy Order|Sell Offer)!")).a((aka2, matcher) -> {
        String string = aka2.bqz;
        double d2 = 0.0;
        int n2 = 0;
        String string2 = "";
        ais ais2 = aiP.getSkyblockAddons();
        if (string.endsWith("Buy Order!")) {
            d2 = Double.parseDouble(matcher.group("refund").replaceAll(",", ""));
            if (d2 >= 10000.0) {
                d2 = Math.round(d2);
            }
        } else if (string.endsWith("Sell Offer!")) {
            n2 = Integer.parseInt(matcher.group("amount"));
            string2 = matcher.group("item");
        }
        for (int i2 = 0; i2 < ais2.aCz().aVi().size(); ++i2) {
            apL.a a2 = ais2.aCz().aVi().get(i2);
            if (string.endsWith("Buy Order!") && a2.aVo()) {
                if (BigDecimal.valueOf(d2 >= 10000.0 ? (double)Math.round(a2.aVm()) : a2.aVm()).compareTo(BigDecimal.valueOf(d2)) != 0) continue;
                ais2.aCz().aVi().remove(i2);
                break;
            }
            if (!string.endsWith("Sell Offer!") || a2.aVo() || !a2.getProduct().equalsIgnoreCase(string2) || a2.aVn() != n2) continue;
            ais2.aCz().aVi().remove(i2);
            break;
        }
    });
    @aiG
    private final ajZ.a bmU = new ajZ.a().aHV().b(Pattern.compile("(?:\u00a7r)?\u00a76\u00a7lRARE DROP! \u00a7r\u00a75Summoning Eye\u00a7r")).a((aka2, matcher) -> {
        UUID uUID;
        PersistentValuesManager.a a2;
        PersistentValuesManager.b b2;
        if (aiP.getSkyblockAddons().alertSummoningEye.isTrue()) {
            db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
            ais.bha.a(u.a.SUMMONING_EYE_ALERT, System.currentTimeMillis());
        }
        if ((b2 = (a2 = ais.bhq.aFe()).z(uUID = db.getInstance().getActiveModProfile().getModProfileInfo().anH())) == null) {
            if (a2.kills > 0 || a2.totalKills > 0 || a2.summoningEyeCount > 0) {
                b2 = new PersistentValuesManager.b(a2.kills, a2.totalKills, a2.summoningEyeCount);
                a2.kills = 0;
                a2.totalKills = 0;
                a2.summoningEyeCount = 0;
            } else {
                b2 = new PersistentValuesManager.b();
            }
            a2.a(b2);
        }
        ++b2.summoningEyeCount;
        ais.bhq.save();
    });
    @aiG
    private final ajZ.a bmV = new ajZ.a().aHV().b(Pattern.compile("(?:\u00a7r)?\u00a7aA special \u00a7r\u00a75Zealot \u00a7r\u00a7ahas spawned nearby!\u00a7r")).a((aka2, matcher) -> {
        UUID uUID;
        PersistentValuesManager.a a2;
        PersistentValuesManager.b b2;
        ais ais2 = aiP.getSkyblockAddons();
        if (ais2.alertSpecialZealot.isTrue()) {
            db.minecraft.UP().b("random.orb", 1.0f, 0.5f);
            ais.bha.a(u.a.SPECIAL_ZEALOT_ALERT, System.currentTimeMillis());
        }
        if ((b2 = (a2 = ais.bhq.aFe()).z(uUID = db.getInstance().getActiveModProfile().getModProfileInfo().anH())) == null) {
            if (a2.kills > 0 || a2.totalKills > 0 || a2.summoningEyeCount > 0) {
                b2 = new PersistentValuesManager.b(a2.kills, a2.totalKills, a2.summoningEyeCount);
                a2.kills = 0;
                a2.totalKills = 0;
                a2.summoningEyeCount = 0;
            } else {
                b2 = new PersistentValuesManager.b();
            }
            a2.a(b2);
        }
        int n2 = b2.kills;
        b2.totalKills += n2;
        b2.kills = -1;
        ais.bhq.save();
        if (ais2.zealotCounter.isTrue()) {
            Xl xl2 = ab.a(" (" + n2 + ")", WY.GRAY);
            aka2.qE.s(xl2);
            return aka2.qE;
        }
        return null;
    });

    public Xl b(Xl xl2, int n2) {
        String string = xl2.ajq();
        String string2 = xl2.ajo();
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (n2 == 0) {
            String string3 = WY.getTextWithoutFormattingCodes(string);
            y.gW(string2);
            if (ais2.isEnabled()) {
                if (ais2.jerrySpawnAlert.isTrue() || ais2.jerrySpawnTracker.isTrue() || ais2.jerrySpawnCooldown.isTrue()) {
                    block18: for (Pattern object2 : bmJ) {
                        u.a n5;
                        Matcher n3 = object2.matcher(string3);
                        if (!n3.matches()) continue;
                        String n4 = n3.group(1);
                        PersistentValuesManager.a a2 = ais.bhq.aFe();
                        switch (n4.toLowerCase(Locale.ROOT)) {
                            case "green": {
                                if (ais2.jerrySpawnTracker.isTrue()) {
                                    ++a2.greenJerryBoxes;
                                }
                                n5 = u.a.GREEN_JERRY_SPAWN;
                                break;
                            }
                            case "blue": {
                                if (ais2.jerrySpawnTracker.isTrue()) {
                                    ++a2.blueJerryBoxes;
                                }
                                n5 = u.a.BLUE_JERRY_SPAWN;
                                break;
                            }
                            case "purple": {
                                if (ais2.jerrySpawnTracker.isTrue()) {
                                    ++a2.purpleJerryBoxes;
                                }
                                n5 = u.a.PURPLE_JERRY_SPAWN;
                                break;
                            }
                            case "golden": {
                                if (ais2.jerrySpawnTracker.isTrue()) {
                                    ++a2.goldenJerryBoxes;
                                }
                                n5 = u.a.GOLDEN_JERRY_SPAWN;
                                break;
                            }
                            default: {
                                break block18;
                            }
                        }
                        long l2 = System.currentTimeMillis();
                        if (ais2.jerrySpawnAlert.isTrue()) {
                            ais.bha.a(n5, l2);
                        }
                        if (ais2.jerrySpawnCooldown.isTrue()) {
                            a2.lastJerryBoxTime = l2;
                        }
                        if (!ais2.jerrySpawnTracker.isTrue() && !ais2.jerrySpawnCooldown.isTrue()) break;
                        ais.bhq.save();
                        break;
                    }
                }
                if (asw.getCurrentLocation() == asw.DWARVEN_MINES && ais2.puzzlerSolver.isTrue() && string3.startsWith("[NPC] Puzzler:")) {
                    Object object = bmH.matcher(string3);
                    if (((Matcher)object).matches()) {
                        String string4 = ((Matcher)object).group(1);
                        int n3 = 181;
                        int n4 = 195;
                        int n5 = 135;
                        block19: for (Object object2 : (PersistentValuesManager.a)string4.toCharArray()) {
                            switch (object2) {
                                case 9650: {
                                    ++n5;
                                    continue block19;
                                }
                                case 9654: {
                                    --n3;
                                    continue block19;
                                }
                                case 9660: {
                                    --n5;
                                    continue block19;
                                }
                                case 9664: {
                                    ++n3;
                                }
                            }
                        }
                        this.bmK = new Vector3i(n3, n4, n5);
                    } else {
                        object = bmI.matcher(string3);
                        if (((Matcher)object).matches()) {
                            this.bmK = null;
                        }
                    }
                }
            }
        }
        return xl2;
    }

    public Vector3i aFM() {
        return this.bmK;
    }
}

