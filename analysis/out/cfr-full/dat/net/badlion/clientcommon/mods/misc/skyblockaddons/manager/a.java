/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 *  org.joml.Vector3i
 *  org.joml.Vector3ic
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajX;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.apE;
import net.badlion.a.asA;
import net.badlion.a.ash;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fo;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cm;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class a
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(a.class);
    private static final Pattern bjh = Pattern.compile("\\+(?<gained>[0-9,.]+) (?<skillName>[A-Za-z]+) (?<progress>\\((?<current>[0-9.,]+)/(?<total>[0-9.,]+(k|M)?)\\))");
    private static final Pattern bji = Pattern.compile("\\+(?<gained>[0-9,.]+) (?<skillName>[A-Za-z]+) (?<progress>\\((?<currentPercent>[0-9.,%]+))\\)");
    private static final Pattern bjj = Pattern.compile(".*?(-0*[1-9]\\d{0,2}).*");
    private static final Pattern bjk = Pattern.compile(".*?(-0*[1-9]\\d{0,2} Mana \\(Soulcry\\)).*");
    private static final Vector3i[] bjl = new Vector3i[]{new Vector3i(-7, 26, -2), new Vector3i(-15, 26, 31), new Vector3i(-17, 26, 19), new Vector3i(47, 25, 33), new Vector3i(36, 26, 45), new Vector3i(48, 27, 45), new Vector3i(45, 27, -13), new Vector3i(-38, 26, 21), new Vector3i(42, 26, 27), new Vector3i(29, 27, -7), new Vector3i(22, 26, -15), new Vector3i(-7, 27, -26), new Vector3i(-2, 26, -6), new Vector3i(43, 27, -21), new Vector3i(10, 26, -11), new Vector3i(17, 26, 49), new Vector3i(19, 26, -17), new Vector3i(-35, 27, 35), new Vector3i(25, 27, 5), new Vector3i(-37, 24, 46), new Vector3i(-24, 26, 49), new Vector3i(-7, 26, 48), new Vector3i(-14, 27, -24), new Vector3i(-18, 27, 44), new Vector3i(-1, 26, -23), new Vector3i(41, 25, -37), new Vector3i(19, 26, -38), new Vector3i(-7, 27, 27), new Vector3i(42, 26, 19), new Vector3i(42, 26, 19), new Vector3i(-33, 27, 31), new Vector3i(6, 27, 25), new Vector3i(-2, 26, -17), new Vector3i(-15, 27, 5), new Vector3i(-20, 27, -12), new Vector3i(-25, 26, 30), new Vector3i(28, 27, -35), new Vector3i(-19, 27, -22), new Vector3i(4, 26, -15), new Vector3i(36, 26, 17)};
    private transient Vector3i bjm = null;
    private ais skyblockAddons;
    private final Set<Vector3i> bjn = new HashSet<Vector3i>();
    private final Set<Vector3d> bjo = new HashSet<Vector3d>();
    private Vector3d bjp = null;
    private double bjq = 0.0;
    private int bjr = 0;
    private transient long bjs;
    private transient int bjt;
    @aiG
    public final ajZ.a bju = new ajZ.a().aHX().aHU().aHW().a(ake.STARTS_WITH, "You found").a(() -> {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.minesOfDivanMetalDetectorHelper.isTrue();
    }).a((aka aka2, Matcher matcher) -> ais.bht.aEg());
    @aiG
    public final ajZ.a bjv = new ajZ.a().aHX().aHU().aHY().a((aka aka2, Matcher matcher) -> {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        String string = aka2.qE.ajo();
        String string2 = ais.bht.gz(string);
        if (asw.isInDungeon()) {
            ais.bhD.hy(string2);
            if (ais2.showDungeonSecretDisplay.isTrue()) {
                string2 = ais.bhD.hx(string2);
            }
        }
        ais.bhh.jW(string2);
        return ab.mp(string2);
    });

    @aiG
    public void a(fo fo2) {
        if (fo2.kw().lb()) {
            ais.bht.aEg();
        }
    }

    private String gz(String string) {
        this.skyblockAddons = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (this.bjt > 0) {
            --this.bjt;
        }
        String[] stringArray = string.split(" {2,}");
        LinkedList<String> linkedList = new LinkedList<String>();
        ais.bhe.ff(true);
        ais.bhe.fl(-1);
        String string2 = WY.getTextWithoutFormattingCodes(string);
        if (string.contains("\u2764") && !string.contains("\u2748") && !bjj.matcher(string2).matches()) {
            ais.bhe.fk(this.bjr);
        }
        if ((this.skyblockAddons.showVoidgloomInfo.isTrue() || this.skyblockAddons.enableFerocityIndicator.isTrue()) && bjk.matcher(string2).matches()) {
            ais.bho.x("SOUL_CRY", 4);
        }
        for (String string3 : stringArray) {
            try {
                String string4 = this.gA(string3);
                if (string4 == null) continue;
                linkedList.add(string4);
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
                linkedList.add(string3);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string5 : linkedList) {
            stringBuilder.append(string5);
            if (Objects.equals(string5, linkedList.get(linkedList.size() - 1))) continue;
            stringBuilder.append(asA.repeat(" ", 5));
        }
        return stringBuilder.toString();
    }

    private String gA(String string) {
        String string2 = asA.kb(WY.getTextWithoutFormattingCodes(string)).trim();
        String[] stringArray = string2.split("/");
        if (string.contains("\u2764")) {
            return this.a(string, stringArray);
        }
        if (string.contains("\u2748")) {
            return this.E(string, string2);
        }
        if (string.contains("\u270e")) {
            return this.b(string, stringArray);
        }
        if (bjj.matcher(string).matches()) {
            return string;
        }
        if (string.contains("(")) {
            return this.gB(string);
        }
        if (string.contains("\u24c4") || string.contains("\u24e9")) {
            return this.gC(string);
        }
        if (string.contains("TREASURE:")) {
            return this.gD(string);
        }
        if (string.contains("\u0444")) {
            boolean bl2 = this.skyblockAddons.enableRiftTimerBar.isTrue() || this.skyblockAddons.enableRiftTimerText.isTrue();
            return bl2 ? "" : string;
        }
        return string;
    }

    private String a(String string, String[] stringArray) {
        int n2;
        int n3;
        boolean bl2 = this.skyblockAddons.isEnabled() && (this.skyblockAddons.showHealthBar.isTrue() || this.skyblockAddons.showHealthText.isTrue());
        String string2 = string;
        if (string.startsWith("\u00a76")) {
            string = string.substring(2);
        }
        if (string.contains("+")) {
            String[] stringArray2 = string.split("\\+");
            String[] stringArray3 = asA.kb(stringArray2[0]).split("/");
            n3 = Integer.parseInt(stringArray3[0]);
            n2 = Integer.parseInt(stringArray3[1]);
            if (bl2) {
                string2 = "\u00a7c+" + stringArray2[1];
            }
        } else {
            n3 = Integer.parseInt(stringArray[0]);
            n2 = Integer.parseInt(stringArray[1]);
            if (bl2) {
                string2 = null;
            }
        }
        ais.bhe.fj(n3);
        ais.bhe.fi(n2);
        return string2;
    }

    private String b(String string, String[] stringArray) {
        String[] stringArray2 = stringArray[1].split(" ");
        int n2 = Integer.parseInt(stringArray[0]);
        int n3 = Integer.parseInt(stringArray2[0]);
        ais.bhe.fg(n2);
        ais.bhe.fh(n3);
        ais.bhe.ff(false);
        if (this.skyblockAddons.isEnabled() && (this.skyblockAddons.showManaBar.isTrue() || this.skyblockAddons.showManaText.isTrue())) {
            int n4;
            if (stringArray2.length > 1 && (n4 = string.indexOf(stringArray2[1]) - 2) >= 0) {
                return string.substring(n4);
            }
            return null;
        }
        return string;
    }

    private String E(String string, String string2) {
        int n2;
        this.bjr = n2 = Integer.parseInt(string2);
        ais.bhe.fk(n2);
        if (this.skyblockAddons.isEnabled() && (this.skyblockAddons.showDefenceText.isTrue() || this.skyblockAddons.showDefencePercentage.isTrue())) {
            return null;
        }
        return string;
    }

    private String gB(String string) {
        Matcher matcher = bjh.matcher(WY.getTextWithoutFormattingCodes(string));
        Matcher matcher2 = bji.matcher(WY.getTextWithoutFormattingCodes(string));
        apE apE2 = this.skyblockAddons.aDC();
        StringBuilder stringBuilder = new StringBuilder();
        if (matcher.matches()) {
            boolean bl2;
            if (this.skyblockAddons.showSkillXPGained.isTrue()) {
                stringBuilder.append("+").append(matcher.group("gained"));
            }
            String string2 = matcher.group("skillName");
            double d2 = Double.parseDouble(matcher.group("gained").replaceAll(",", ""));
            double d3 = Double.parseDouble(matcher.group("current").replaceAll(",", ""));
            ajX ajX2 = ajX.getFromString(string2);
            if (ajX2 == null) {
                return string;
            }
            apE2.iY(stringBuilder.toString());
            String string3 = matcher.group("total").replaceAll(",", "");
            String string4 = string3.substring(string3.length() - 1).toLowerCase(Locale.ROOT);
            boolean bl3 = false;
            if (string3.contains(".")) {
                bl3 = true;
                string3 = string3.replace(".", "");
            }
            switch (string4) {
                case "k": {
                    string3 = string3.replace(string4, "00" + (bl3 ? "" : "0"));
                    break;
                }
                case "m": {
                    string3 = string3.replace(string4, "00000" + (bl3 ? "" : "0"));
                }
            }
            int n2 = Integer.parseInt(string3);
            int n3 = ash.ao(n2);
            if (n2 == 0) {
                n3 = ais.bhf.g(ajX2).getLevel();
                n3 = Math.max(n3, ajX2.getDefaultLevelCap());
            }
            int n4 = (int)Math.ceil(((double)n2 - d3) / d2);
            boolean bl4 = bl2 = n2 == 0;
            if (this.skyblockAddons.skillPercentageInsteadOfXP.isTrue()) {
                String string5 = bl2 ? "100%" : cm.O(d3 / (double)n2 * 100.0);
                stringBuilder.append(" ").append(string5).append("%");
            } else {
                stringBuilder.append(" ").append(matcher.group("progress"));
            }
            if (this.skyblockAddons.actionsUntilNextLevel.isTrue() && !bl2) {
                stringBuilder.append(" - ").append(LC.b("{0} Left", n4));
            }
            if (this.bjt == 0) {
                ais.bhf.g(ajX2).b(d2, ash.c.ACTIONBAR);
                this.bjt = 3;
            }
            double d4 = ash.gM(n3);
            ais.bhf.g(ajX2).a(d4 + d3, ash.c.ACTIONBAR);
            if (apE2.isEnabled()) {
                return "";
            }
            if (this.skyblockAddons.showExpGlobes.isTrue()) {
                return string;
            }
            if (this.skyblockAddons.enablePetDisplay.isTrue() || this.skyblockAddons.aCZ().showFishingUtilities.isTrue()) {
                return string;
            }
        } else if (matcher2.matches()) {
            String string6;
            ajX ajX3;
            this.skyblockAddons.aDC().iY(stringBuilder.toString());
            if (this.skyblockAddons.showSkillXPGained.isTrue()) {
                stringBuilder.append("+").append(matcher2.group("gained"));
            }
            if ((ajX3 = ajX.getFromString(string6 = matcher2.group("skillName"))) == null) {
                return string;
            }
            double d5 = Double.parseDouble(matcher2.group("gained").replaceAll(",", ""));
            ash.a a2 = ais.bhf.g(ajX3);
            if (this.bjt == 0) {
                a2.b(d5, ash.c.ACTIONBAR);
                this.bjt = 3;
            }
            double d6 = Double.parseDouble(matcher2.group("currentPercent").replaceAll(",", "").replace("%", ""));
            if (a2.isKnown()) {
                double d7 = (double)ash.gM(a2.getLevel()) + a2.baz() * Math.max(0.0, d6 - 0.005) / 100.0;
                double d8 = d7 + a2.baz() * 0.01 / 100.0;
                a2.a(d7, d8, ash.c.ACTIONBAR);
            }
            if (this.skyblockAddons.skillPercentageInsteadOfXP.isTrue()) {
                stringBuilder.append(" ").append(cm.O(d6)).append("%");
            } else {
                stringBuilder.append(" ").append("(").append(String.format("%,.0f", a2.bay())).append("/").append(String.format("%,.0f", a2.baz())).append(")");
            }
            if (this.skyblockAddons.actionsUntilNextLevel.isTrue() && a2.baz() != 0.0) {
                stringBuilder.append(" - ").append(LC.b("{0} Left", (int)Math.ceil((a2.baz() - a2.bay()) / d5)));
            }
            apE2.iY(stringBuilder.toString());
            if (apE2.isEnabled()) {
                return "";
            }
            if (this.skyblockAddons.showExpGlobes.isTrue()) {
                return string;
            }
            if (this.skyblockAddons.enablePetDisplay.isTrue() || this.skyblockAddons.aCZ().showFishingUtilities.isTrue()) {
                return string;
            }
        }
        return string;
    }

    private String gC(String string) {
        ais.bhe.fl(0);
        ais.bhe.fm(0);
        boolean bl2 = false;
        for (char c2 : string.toCharArray()) {
            if (!(bl2 || c2 != '7' && c2 != '2' && c2 != '6')) {
                bl2 = true;
                continue;
            }
            if (c2 != '\u24c4' && c2 != '\u24e9') continue;
            if (!bl2) {
                ais.bhe.fl(ais.bhe.aEC() + 1);
            }
            ais.bhe.fm(ais.bhe.aED() + 1);
        }
        if (this.skyblockAddons.isEnabled() && this.skyblockAddons.showTickerChargesDisplay.isTrue()) {
            return null;
        }
        return string;
    }

    private String gD(String string) {
        UP uP2;
        if (this.skyblockAddons.isEnabled() && this.skyblockAddons.minesOfDivanAllToolsAlert.isTrue()) {
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = false;
            boolean bl5 = false;
            for (Vg vg2 : db.minecraft.UP().YF().getContents()) {
                if (vg2.isEmpty()) continue;
                if (vg2.getDisplayName().contains("Scavenged Lapis")) {
                    bl2 = true;
                }
                if (vg2.getDisplayName().contains("Scavenged Diamond")) {
                    bl3 = true;
                }
                if (vg2.getDisplayName().contains("Scavenged Emerald")) {
                    bl4 = true;
                }
                if (!vg2.getDisplayName().contains("Scavenged Golden")) continue;
                bl5 = true;
            }
            if (bl5 && bl2 && bl3 && bl4) {
                ais.bha.a(u.b.DIVANS_ALL_TOOLS, System.currentTimeMillis());
            }
        }
        if (this.skyblockAddons.isEnabled() && this.skyblockAddons.minesOfDivanMetalDetectorHelper.isTrue() && (uP2 = db.minecraft.UP()) != null) {
            if (this.bjm == null) {
                this.aEc();
            }
            if (this.bjm != null) {
                Vg vg2;
                String string2 = WY.getTextWithoutFormattingCodes(string);
                String string3 = string2.split(" ")[1];
                double d2 = Double.parseDouble(string3.substring(0, string3.length() - 1));
                vg2 = new Vector3d(db.minecraft.UP().lO(), db.minecraft.UP().lP(), db.minecraft.UP().lQ());
                if (Objects.equals(vg2, this.bjp)) {
                    this.bjn.clear();
                    for (Vector3i vector3i : bjl) {
                        Vector3i vector3i2 = this.bjm.sub((Vector3ic)vector3i, new Vector3i());
                        double d3 = vg2.distance(vector3i2.x(), vector3i2.y() + 1, vector3i2.z());
                        if (!(d3 > d2 - 0.05) || !(d3 < d2 + 0.05)) continue;
                        this.bjn.add(vector3i2);
                    }
                }
                this.bjq = d2;
                this.bjp = vg2;
            }
        }
        return string;
    }

    private void aEc() {
        if (System.currentTimeMillis() - this.bjs < 5000L) {
            return;
        }
        this.bjs = System.currentTimeMillis();
        for (int i2 = -50; i2 < 50; ++i2) {
            for (int i3 = -30; i3 < 30; ++i3) {
                for (int i4 = -50; i4 < 50; ++i4) {
                    Xk xk2 = db.minecraft.Vr().T((int)db.minecraft.UP().lO() + i2, (int)db.minecraft.UP().lP() + i3, (int)db.minecraft.UP().lQ() + i4);
                    XX xX2 = db.minecraft.kA().k(xk2);
                    if (!xX2.alW().akY().equals("minecraft:quartz_stairs")) continue;
                    Xk xk3 = db.minecraft.Vr().T((int)db.minecraft.UP().lO() + i2, (int)db.minecraft.UP().lP() + i3 + 13, (int)db.minecraft.UP().lQ() + i4);
                    XX xX3 = db.minecraft.kA().k(xk3);
                    if (!xX3.alW().akY().equals("minecraft:barrier")) continue;
                    Vector3i vector3i = new Vector3i((int)db.minecraft.UP().lO() + i2, (int)db.minecraft.UP().lP() + i3 + 13, (int)db.minecraft.UP().lQ() + i4);
                    while (db.minecraft.kA().k(db.minecraft.Vr().T(vector3i.x() + 1, vector3i.y(), vector3i.z())).alW().akY().equals("minecraft:barrier")) {
                        ++vector3i.x;
                    }
                    while (db.minecraft.kA().k(db.minecraft.Vr().T(vector3i.x(), vector3i.y() - 1, vector3i.z())).alW().akY().equals("minecraft:barrier")) {
                        --vector3i.y;
                    }
                    while (db.minecraft.kA().k(db.minecraft.Vr().T(vector3i.x() - 1, vector3i.y(), vector3i.z() + 1)).alW().akY().equals("minecraft:barrier")) {
                        ++vector3i.z;
                    }
                    this.bjm = vector3i;
                    return;
                }
            }
        }
    }

    public Set<Vector3i> aEd() {
        return this.bjn;
    }

    public Set<Vector3d> aEe() {
        return this.bjo;
    }

    public double aEf() {
        return this.bjq;
    }

    private void aEg() {
        this.bjm = null;
        this.bjn.clear();
        this.bjo.clear();
        this.bjq = 0.0;
    }
}

