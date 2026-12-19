/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.VF;
import net.badlion.a.VH;
import net.badlion.a.Wo;
import net.badlion.a.Xl;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.apd;
import net.badlion.a.ape;
import net.badlion.a.apf;
import net.badlion.a.apg;
import net.badlion.a.apk;
import net.badlion.a.apl;
import net.badlion.a.aqc;
import net.badlion.a.asB;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;

public class aph
extends aiP {
    public static final String bEV = "HYPIXEL.NET";
    private static final Pattern bEW = Pattern.compile("Cookie Buff(?:\u00a7.)*(?:\\n(\u00a7.)*\u00a77.+)*");
    private static final Pattern bEX = Pattern.compile("(?<firstPart>\u00a7e[A-Za-z ]+)(?<secondPart> \u00a7f[0-9dhms ]+)");
    private static final String bEY = "[^\\w ]";
    public static Pattern bEZ = Pattern.compile("^\\[(?<sbLvl>\\d{1,3})\\] (?:\\[(?<rank>YOUTUBE|ADMIN)\\] )?(?<name>\\w{1,16})(?: (?<emblem>[^\u2600\u2672\u24b7\u127e\u2692])?(?<gamemode>[\u2600\u2672\u24b7])?(?<faction>[\u127e\u2692])?)?(?: \\((?<dungeonClass>\\w+)(?: (?<classLevelRoman>[IVXLC]+))?\\))?(?: (?<guest>\\[\u270c\\]))?$");
    private String profileName;
    private List<apf> bFa;
    private Map<String, apl> bFb = new HashMap<String, apl>();
    @aiG
    private final ajZ.a bFc = new ajZ.a().aHW().b(Pattern.compile("Your profile was changed to: (?<name>([A-Za-z ]+)).*")).a((aka2, matcher) -> {
        String string = matcher.group("name").trim();
        if (this.profileName == null || !this.profileName.equals(string)) {
            ais.bhA.iz(string);
        }
    });
    @aiG
    private final ajZ.a bFd = new ajZ.a().aHW().b(Pattern.compile("You are playing on profile: (?<name>([A-Za-z ]+)).*")).a((aka2, matcher) -> {
        String string = matcher.group("name").trim();
        if (this.profileName == null || !this.profileName.equals(string)) {
            ais.bhA.iz(string);
        }
    });

    public List<apf> aSB() {
        return this.bFa;
    }

    @aiK(aDT=5, aDR=true)
    private void parse() {
        boolean bl2 = asw.isOnSkyblock();
        if (!bl2 && this.bFa != null) {
            this.bFa = null;
            return;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        VF vF2 = db.minecraft.UY();
        List<VH> list = vF2 == null ? Collections.emptyList() : vF2.acU();
        aph.ar(list);
        if (!ais2.isEnabled() || !ais2.compactTabList.isTrue()) {
            this.bFa = null;
            return;
        }
        if (!bl2) {
            return;
        }
        if (db.minecraft.UP() == null) {
            this.bFa = null;
            return;
        }
        if (list.size() < 80) {
            this.bFa = null;
            return;
        }
        list = list.subList(0, 80);
        List<apd> list2 = this.ap(list);
        list2.add(this.aSC());
        this.aq(list2);
        this.bFa = new LinkedList<apf>();
        apf apf2 = new apf();
        this.bFa.add(apf2);
        this.a(list2, apf2);
    }

    private apd b(List<apd> list, String string) {
        for (apd apd2 : list) {
            if (!string.equals(apd2.getTitle())) continue;
            return apd2;
        }
        return null;
    }

    public void iz(String string) {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.setProfileName(string);
        ais.bhI.gR(string);
        ais.bhJ.aQi();
        aqc.bNj.gR(string);
        ais2.aCA().aUz();
        FairySoulWaypoints.iP(string);
        ais.bhY.gR(string);
        if (ais2.enableBaitList.isTrue()) {
            ais.bhw.aEo();
        }
        ais2.deadCatWaypoints.aRv();
        ais2.enigmaSoulWaypoints.aRv();
    }

    private List<apd> ap(List<VH> list) {
        Wo wo2 = db.minecraft.UT().afv();
        LinkedList<apd> linkedList = new LinkedList<apd>();
        for (int i2 = 0; i2 < list.size(); i2 += 20) {
            String string = asB.ki(wo2.a(list.get(i2)));
            apd apd2 = this.b(linkedList, string);
            if (apd2 == null) {
                apd2 = new apd(string);
                linkedList.add(apd2);
            }
            for (int i3 = i2 + 1; i3 < list.size() && i3 < i2 + 20; ++i3) {
                apd2.iy(wo2.a(list.get(i3)));
            }
        }
        return linkedList;
    }

    private apd aSC() {
        Wo wo2 = db.minecraft.UT().afv();
        apd apd2 = new apd("\u00a72\u00a7lOther");
        Xl xl2 = wo2.afB();
        String string = xl2 == null ? "" : xl2.ajq();
        Matcher matcher = bEW.matcher(string);
        if (matcher.matches() && matcher.group().contains("Not active!")) {
            string = matcher.replaceAll("Cookie Buff \n\u00a7r\u00a77Not Active");
        }
        for (String string2 : new ArrayList<String>(Arrays.asList(string.split("\n")))) {
            if (string2.contains(bEV)) continue;
            matcher = bEX.matcher(asB.kk(string2));
            if (matcher.matches()) {
                String string3 = asB.ki(matcher.group("firstPart"));
                if (!string3.contains("\u00a7l")) {
                    string3 = " " + string3;
                }
                apd2.iy(string3);
                string2 = matcher.group("secondPart");
            }
            if (!(string2 = asB.ki(string2)).contains("\u00a7l")) {
                string2 = " " + string2;
            }
            apd2.iy(string2);
        }
        return apd2;
    }

    private void aq(List<apd> list) {
        for (apd apd2 : list) {
            ape ape2 = null;
            for (String string : apd2.aSy()) {
                if (asB.ki(string).isEmpty()) {
                    ape2 = null;
                    continue;
                }
                if (ape2 == null) {
                    ape2 = new ape(apd2);
                    apd2.a(ape2);
                }
                ape2.iy(string);
            }
        }
    }

    private void a(List<apd> list, apf apf2) {
        String string = null;
        for (apd apd2 : list) {
            for (ape ape2 : apd2.aMh()) {
                int n2 = ape2.size();
                boolean bl2 = false;
                if (string != ape2.aSz().getTitle()) {
                    bl2 = true;
                    ++n2;
                }
                int n3 = apf2.size();
                if (n2 >= 12) {
                    if (n3 >= 25) {
                        apf2 = new apf();
                        this.bFa.add(apf2);
                        n3 = 1;
                    } else if (apf2.size() > 0) {
                        apf2.a(new apg("", apk.TEXT));
                    }
                    if (bl2) {
                        string = ape2.aSz().getTitle();
                        apf2.a(new apg(string, apk.TITLE));
                        ++n3;
                    }
                    for (String string2 : ape2.aSy()) {
                        if (n3 >= 25) {
                            apf2 = new apf();
                            this.bFa.add(apf2);
                            n3 = 1;
                        }
                        apf2.a(new apg(string2, apk.fromLine(string2)));
                        ++n3;
                    }
                    continue;
                }
                if (n3 + n2 > 25) {
                    apf2 = new apf();
                    this.bFa.add(apf2);
                } else if (apf2.size() > 0) {
                    apf2.a(new apg("", apk.TEXT));
                }
                if (bl2) {
                    string = ape2.aSz().getTitle();
                    apf2.a(new apg(string, apk.TITLE));
                }
                for (String string2 : ape2.aSy()) {
                    apf2.a(new apg(string2, apk.fromLine(string2)));
                }
            }
        }
    }

    public static void ar(List<VH> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean bl2 = false;
        ArrayList<apl> arrayList3 = new ArrayList<apl>();
        apl apl2 = null;
        boolean bl3 = true;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string;
            String string2;
            Xl xl2;
            VH vH2 = list.get(i2);
            if (vH2 == null || (xl2 = vH2.YU()) == null || xl2.ajt() == null || (string2 = xl2.ajo()) == null) continue;
            if (string2.startsWith("     ")) {
                string = string2.trim();
                if ("Info".equals(string)) {
                    bl2 = true;
                }
            } else if (bl2) {
                if (string2.startsWith(" ")) {
                    bl3 = true;
                    if (apl2 != null) {
                        apl2.M(string2, xl2.ajq());
                    }
                } else if (string2.trim().isEmpty()) {
                    bl3 = true;
                } else {
                    if (bl3) {
                        apl2 = new apl();
                        apl2.iE(string2);
                        arrayList3.add(apl2);
                    } else {
                        apl2.iE(string2);
                    }
                    bl3 = false;
                }
            }
            string2 = string2.trim();
            if (!string2.startsWith("Profile: ") || asw.isInTheRift()) continue;
            string = string2.replace("Profile: ", "").replaceAll(bEY, "").trim();
            if (string.startsWith("Not Allowed")) {
                string = "Not Allowed To Quit Skyblock Ever Again";
            } else if (string.startsWith("Complain")) {
                string = "Complain Everyday";
            }
            if (string.equals(asw.getProfileName())) continue;
            ais.bhA.iz(string);
        }
        ais.bhA.as(arrayList3);
    }

    private void as(List<apl> list) {
        HashMap<String, apl> hashMap = new HashMap<String, apl>();
        for (apl apl2 : list) {
            hashMap.put(apl2.getName(), apl2);
        }
        this.bFb = hashMap;
    }

    public Optional<apl> iA(String string) {
        return Optional.ofNullable(this.bFb.get(string));
    }

    public static a iB(String string) {
        int n2;
        Matcher matcher = bEZ.matcher(string);
        if (!matcher.matches()) {
            return null;
        }
        try {
            n2 = Integer.parseInt(matcher.group("sbLvl"));
        }
        catch (Exception exception) {
            return null;
        }
        String string2 = matcher.group("rank");
        String string3 = matcher.group("name");
        String string4 = matcher.group("emblem");
        String string5 = matcher.group("gamemode");
        String string6 = matcher.group("faction");
        String string7 = matcher.group("dungeonClass");
        String string8 = matcher.group("classLevelRoman");
        return new a(n2, string2, string3, string4, string5, string6, string7, string8);
    }

    private void setProfileName(String string) {
        this.profileName = string;
        asw.setProfileName(string);
    }

    public String getProfileName() {
        return this.profileName;
    }

    public static class a {
        private final int level;
        private final String bFe;
        private final String playerName;
        private final String bFf;
        private final String bFg;
        private final String bFh;
        private final String bFi;
        private final String bFj;

        public a(int n2, String string, String string2, String string3, String string4, String string5, String string6, String string7) {
            this.level = n2;
            this.bFe = string;
            this.playerName = string2;
            this.bFf = string3;
            this.bFg = string4;
            this.bFh = string5;
            this.bFi = string6;
            this.bFj = string7;
        }

        public int getLevel() {
            return this.level;
        }

        public String aSD() {
            return this.bFe;
        }

        public String getPlayerName() {
            return this.playerName;
        }

        public String aSE() {
            return this.bFf;
        }

        public String aSF() {
            return this.bFg;
        }

        public String aSG() {
            return this.bFh;
        }

        public String aSH() {
            return this.bFi;
        }

        public String aSI() {
            return this.bFj;
        }
    }
}

