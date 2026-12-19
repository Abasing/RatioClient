/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.Vm;
import net.badlion.a.Vt;
import net.badlion.a.WJ;
import net.badlion.a.WP;
import net.badlion.a.WY;
import net.badlion.a.Wd;
import net.badlion.a.aBS;
import net.badlion.a.aIR;
import net.badlion.a.aKz;
import net.badlion.a.ais;
import net.badlion.a.ajS;
import net.badlion.a.ajT;
import net.badlion.a.amB;
import net.badlion.a.amQ;
import net.badlion.a.aoH;
import net.badlion.a.aqF;
import net.badlion.a.aqc;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.cb;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class d {
    private static final Logger LOGGER = LogManager.getLogger(d.class);
    private static final WJ aMD = db.jd.dY("textures/gui/container/generic_54.png");
    private static final Pattern bjE = Pattern.compile("([A-Z]+)_BACKPACK");
    private static final Pattern bjF = Pattern.compile("(\u00a7r)*\u00a7[0-9a-f]Ender Chest Page (?<pageNum>[0-9]+)(\u00a7r)?");
    private static final Vg bjG = db.minecraft.UW().a(db.getInstance().fr().is1_14AndUp() ? UX.BLACK_STAINED_GLASS_PANE : UX.STAINED_GLASS_PANE, 1, 15);
    private static final Vg bjH = db.minecraft.UW().a(db.getInstance().fr().is1_14AndUp() ? UX.GREEN_STAINED_GLASS_PANE : UX.STAINED_GLASS_PANE, 1, 5);
    private static final int bjI = 45;
    private ajS bjJ = null;
    private ajS bjK = null;

    public boolean b(Vg vg2, int n2, int n3) {
        ais ais2;
        Ve ve2 = vg2.kC();
        if (ve2 != null && (ve2.aad() || ve2.aas() || ve2.aat() || vg2.aaG() && bjF.matcher(vg2.getDisplayName()).matches()) && asw.isOnSkyblock() && (ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons()).isEnabled()) {
            Object object;
            Vg[] vgArray;
            if (ais2.showBackpackPreview.isTrue()) {
                if (ais2.showBackpackPreviewShift.isTrue() && !aP.bBF()) {
                    return false;
                }
                vgArray = db.minecraft.UP().Zb();
                if (vgArray instanceof UZ && (object = ((UZ)vgArray).ZQ()) != null && (((String)object).equals("Auction") || ((String)object).equals("Your Bids"))) {
                    return false;
                }
                object = this.c(vg2, n2 + 5, n3 - 10);
                if (object != null) {
                    if (d.A(vg2)) {
                        return false;
                    }
                    this.bjJ = object;
                    return true;
                }
            }
            if (ais2.showPersonalCompactorPreview.isTrue()) {
                if (d.A(vg2)) {
                    return false;
                }
                vgArray = this.y(vg2);
                if (vgArray != null) {
                    object = WP.ey(vg2.getDisplayName());
                    if (ais.bhj.G(vg2) != null) {
                        int n4 = ((String)object).indexOf(32);
                        if (((String)object).length() > n4 + 1) {
                            object = ((String)object).substring(n4 + 1);
                        }
                    }
                    this.bjJ = new ajS(vgArray, (String)object, n2 + 5, n3 - 10, ajT.WHITE);
                    return true;
                }
            }
        }
        return false;
    }

    private ajS c(@NotNull Vg vg2, int n2, int n3) {
        if (!vg2.isEmpty() && vg2.aaM()) {
            Matcher matcher;
            Optional<VN> optional = vg2.aaO();
            if (optional.isPresent()) {
                if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().cakeBagPreview.isTrue() && optional.get().ej("new_year_cake_bag_data") && amB.getCurrentInventoryType() != amB.BAKER) {
                    Vg[] vgArray = this.a(54, optional.get().getByteArray("new_year_cake_bag_data"));
                    if (vgArray == null) {
                        return null;
                    }
                    return new ajS(vgArray, WY.getTextWithoutFormattingCodes(vg2.getDisplayName()), n2, n3, ajT.WHITE);
                }
                ajT ajT2 = ajT.WHITE;
                if (optional.get().ej("backpack_color")) {
                    try {
                        ajT2 = ajT.valueOf(optional.get().getString("backpack_color"));
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        // empty catch block
                    }
                }
                amQ amQ2 = amQ.CANDY_BAG;
                int n4 = -1;
                int n5 = -1;
                String string = asp.ad(vg2);
                if (string == null || !string.equals("TRICK_OR_TREAT_BAG")) {
                    List<String> list = vg2.dB(false);
                    if (list.isEmpty()) {
                        return null;
                    }
                    if (!list.get(0).contains("Backpack") && !list.get(0).contains("Ender Chest Page")) {
                        return null;
                    }
                    String[] stringArray = WY.getTextWithoutFormattingCodes(list.get(0)).split(" ");
                    try {
                        UP uP2;
                        n4 = Integer.parseInt(stringArray[stringArray.length - 1]);
                        if (list.get(0).contains("Backpack")) {
                            n4 += 7;
                        }
                        if ((uP2 = db.minecraft.UP()) == null) {
                            return null;
                        }
                        List<aqF> list2 = ais.bhq.aFe().storageGuiInventories.get(uP2.WI() + " - " + aqc.bNj.blJ);
                        if (list2.size() < n4) {
                            return null;
                        }
                        aqF aqF2 = list2.get(n4 + 1);
                        if (aqF2 == null || !aqF2.aWQ()) {
                            return null;
                        }
                        Vg[] vgArray = aqF2.aWH().toArray(new Vg[0]);
                        return new ajS(vgArray, WY.getTextWithoutFormattingCodes(vg2.getDisplayName()), n2, n3, ajT2);
                    }
                    catch (Exception exception) {
                        return null;
                    }
                }
                n5 = 27;
                try {
                    Map<amQ, aIR.t> map = ais.bhb.a(amQ2);
                    if (map == null) {
                        return null;
                    }
                    aIR.t t2 = map.get((Object)amQ2);
                    if (t2 == null) {
                        return null;
                    }
                    aIR.l l2 = n4 > 0 ? t2.inventories.get(n4 - 1) : t2.inventories.get(0);
                    Vg[] vgArray = this.a(n5, Base64.decodeBase64((String)l2.data));
                    if (vgArray == null) {
                        return null;
                    }
                    return new ajS(vgArray, WY.getTextWithoutFormattingCodes(vg2.getDisplayName()), n2, n3, ajT2);
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to parse bag: " + exception.getMessage(), (Throwable)exception);
                }
            } else if (vg2.aaG() && (matcher = bjF.matcher(vg2.getDisplayName())).matches()) {
                try {
                    int n6 = Integer.parseInt(matcher.group("pageNum"));
                    UP uP3 = db.minecraft.UP();
                    if (uP3 == null) {
                        return null;
                    }
                    List<aqF> list = ais.bhq.aFe().storageGuiInventories.get(uP3.WI() + " - " + aqc.bNj.blJ);
                    if (list.size() < n6) {
                        return null;
                    }
                    aqF aqF3 = list.get(n6 - 1);
                    if (aqF3 == null || !aqF3.aWQ()) {
                        return null;
                    }
                    Vg[] vgArray = aqF3.aWH().toArray(new Vg[0]);
                    return new ajS(vgArray, WY.getTextWithoutFormattingCodes(vg2.getDisplayName()), n2, n3, ajT.WHITE);
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to parse bag: " + exception.getMessage(), (Throwable)exception);
                }
            }
        }
        return null;
    }

    private Vg[] a(int n2, byte[] byArray) {
        try {
            VN vN2 = db.minecraft.Vp().f(new ByteArrayInputStream(byArray));
            VO vO2 = vN2.n("i", 10);
            Vg[] vgArray = Vm.cT(n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                Object object;
                VN vN3 = vO2.cY(i2);
                short s2 = vN3.getShort("id");
                if (s2 == 142 && vN3.ej("tag") && (vN2 = vN3.en("tag")).ej("ExtraAttributes") && ((String)(object = vN2.en("ExtraAttributes").getString("id"))).equals("ENCHANTED_POTATO")) {
                    vN3.setShort("id", (short)392);
                }
                aKz.x(vN3);
                object = db.minecraft.UW().a(vN3);
                if (db.getInstance().fr().is1_14AndUp() && "player_head".equals(object.aaF())) {
                    aKz.ay((Vg)object);
                }
                if (object.isEmpty()) continue;
                vgArray[i2] = object;
            }
            return vgArray;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    private Vg[] y(Vg vg2) {
        Optional<VN> optional;
        if (vg2 != null && vg2.aaM() && (optional = vg2.aaO()).isPresent()) {
            a a2;
            VN vN2 = optional.get();
            String string = vN2.getString("id");
            if (string == null || !string.startsWith("PERSONAL_COMPACTOR") && !string.startsWith("PERSONAL_DELETOR")) {
                return null;
            }
            boolean bl2 = false;
            Ve ve2 = vg2.kC();
            if (ve2 != null && ve2.aat()) {
                bl2 = true;
            }
            if ((a2 = a.getCompactorFromID(string)) == null) {
                return null;
            }
            int n2 = (a2.size / 9 + 1) * 9;
            Vg[] vgArray = Vm.cT(n2);
            int n3 = a2.shift;
            for (int i2 = 0; i2 < vgArray.length; ++i2) {
                String string2;
                if (i2 > 0 && i2 % 7 == 0) {
                    n3 += 3;
                }
                if (!a2.slotNumbers.contains(i2)) {
                    vgArray[i2] = bjG;
                }
                if (!vN2.ej("personal_compact_" + i2) && !vN2.ej("personal_deletor_" + i2)) {
                    if (i2 + n3 >= vgArray.length || !vgArray[i2 + n3].isEmpty()) continue;
                    vgArray[i2 + n3] = bjH;
                    continue;
                }
                String string3 = string2 = bl2 ? vN2.getString("personal_deletor_" + i2) : vN2.getString("personal_compact_" + i2);
                if (bl2) {
                    string2 = string2.replace(":", "-");
                }
                aoH aoH2 = ais.bhx.aFK().get(string2);
                boolean bl3 = string2.contains("ENCHANTED");
                string2 = string2.replaceFirst("ENCHANTED_", "").replaceFirst("RAW_", "").toLowerCase(Locale.ROOT);
                Vg vg3 = Vm.aLl;
                if (string2.contains("log")) {
                    if (db.getInstance().fr().is1_14AndUp()) {
                        switch (string2) {
                            case "oak_log": {
                                vg3 = db.minecraft.UW().b(UX.OAK_LOG);
                                break;
                            }
                            case "birch_log": {
                                vg3 = db.minecraft.UW().b(UX.BIRCH_LOG);
                                break;
                            }
                            case "spruce_log": {
                                vg3 = db.minecraft.UW().b(UX.SPRUCE_LOG);
                                break;
                            }
                            case "jungle_log": {
                                vg3 = db.minecraft.UW().b(UX.JUNGLE_LOG);
                                break;
                            }
                            case "acacia_log": {
                                vg3 = db.minecraft.UW().b(UX.ACACIA_LOG);
                                break;
                            }
                            case "dark_oak_log": {
                                vg3 = db.minecraft.UW().b(UX.DARK_OAK_LOG);
                            }
                        }
                    } else {
                        switch (string2) {
                            case "oak_log": {
                                vg3 = db.minecraft.UW().b(UX.LOG);
                                break;
                            }
                            case "birch_log": {
                                vg3 = db.minecraft.UW().a(UX.LOG, 1, 2);
                                break;
                            }
                            case "spruce_log": {
                                vg3 = db.minecraft.UW().a(UX.LOG, 1, 1);
                                break;
                            }
                            case "jungle_log": {
                                vg3 = db.minecraft.UW().a(UX.LOG, 1, 3);
                                break;
                            }
                            case "acacia_log": {
                                vg3 = db.minecraft.UW().b(UX.LOG2);
                                break;
                            }
                            case "dark_oak_log": {
                                vg3 = db.minecraft.UW().a(UX.LOG2, 1, 1);
                            }
                        }
                    }
                }
                if (vg3.isEmpty()) {
                    switch (string2) {
                        case "pork": {
                            vg3 = db.minecraft.UW().b(Vl.PORKCHOP);
                            break;
                        }
                        case "seeds": {
                            vg3 = db.minecraft.UW().b(Vl.WHEAT_SEEDS);
                            break;
                        }
                        case "dandelion": {
                            if (db.getInstance().fr().ordinal() > aBS.v1_12.ordinal()) break;
                            vg3 = db.minecraft.UW().b(UX.YELLOW_FLOWER);
                        }
                    }
                }
                if (vg3.isEmpty() && aoH2 != null) {
                    vg3 = aoH2.BB().aaL();
                }
                if (vg3.isEmpty() && (vg3 = db.minecraft.UW().j(string2, false)).isEmpty()) {
                    vg3 = db.minecraft.UW().j(string2, true);
                }
                if (!vg3.isEmpty() && bl3) {
                    vg3.k("protection", 1);
                }
                vgArray[i2 + n3] = !vg3.isEmpty() ? vg3 : Vm.aLl;
            }
            return vgArray;
        }
        return null;
    }

    public void gE(String string) {
        if (asw.isOnSkyblock() && string.contains("Backpack")) {
            ajS ajS2;
            ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (ais2.showBackpackPreview.isTrue() && ais2.makeBackpackInventoriesColored.isTrue() && (ajS2 = this.c(db.minecraft.UP().YD(), 0, 0)) != null) {
                ajT ajT2 = ajS2.aHG();
                db.iW.adZ();
                db.iW.color(ajT2.getR(), ajT2.getG(), ajT2.getB(), db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arg());
                this.bjK = ajS2;
                return;
            }
        }
        db.iW.adZ();
        db.iW.color(1.0f, 1.0f, 1.0f, db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arg());
        this.bjK = null;
    }

    public int ff(int n2) {
        ajS ajS2 = this.bjK;
        if (ajS2 == null) {
            return n2;
        }
        return ajS2.aHG().getTextColor();
    }

    public void aEl() {
        ajS ajS2 = this.bjJ;
        if (ajS2 == null) {
            return;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        int n2 = 0;
        int n3 = 0;
        if (ais2.makeBackpackInventoriesColored.isTrue()) {
            n3 = ajS2.aHG().getHexColor();
            n2 = ajS2.aHG().getTextColor();
        }
        d.a(ajS2.aHF(), ajS2.aHE(), ajS2.getX(), ajS2.getY(), n3, n2);
        this.bjJ = null;
    }

    public static void a(String string, Vg[] vgArray, int n2, int n3, int n4, int n5) {
        int n6;
        int n7;
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.minecraft.UM().q(aMD);
        int n8 = vgArray.length;
        int n9 = n8 / 9;
        db.iW.aes();
        db.iW.s(0.0f, 0.0f, 500.0f);
        if (n4 != 0) {
            W.bindHexColorRGBA(n4);
        }
        if (n5 == 0) {
            n5 = 0x404040;
        }
        if (n2 + (n7 = 290) > cb.bCU()) {
            n2 -= n7 - 256 + 5;
        }
        if (n3 + (n6 = n9 * 18 + 17 + 7) > cb.bCW()) {
            n3 = cb.bCW() - n6;
        }
        db.iY.b(n2, n3, 0.0f, 0.0f, 176, n9 * 18 + 17, 256.0f, 256.0f);
        db.minecraft.UM().q(aMD);
        db.iY.b(n2, n3 + n9 * 18 + 17, 0.0f, 215.0f, 176, 7, 256.0f, 256.0f);
        db.minecraft.UO().c(string, n2 + 8, n3 + 6, n5, false);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        Wd wd2 = db.minecraft.UV();
        Vt vt2 = db.minecraft.UO();
        db.iW.s(0.0f, 0.0f, 30.0f);
        for (int i2 = 0; i2 < n8; ++i2) {
            Vg vg2 = vgArray[i2];
            if (vg2.kC() == null || vg2.isEmpty()) continue;
            int n10 = n2 + 8 + i2 % 9 * 18;
            int n11 = n3 + 18 + i2 / 9 * 18;
            wd2.a(vg2, n10, n11);
            aF.glTranslatef(0.0f, 0.0f, 1.0f, false);
            wd2.a(vt2, vg2, n10, n11, null);
            aF.glTranslatef(0.0f, 0.0f, -1.0f, false);
        }
        db.iW.aet();
    }

    public static boolean z(@NotNull Vg vg2) {
        if (vg2.isEmpty()) {
            return false;
        }
        String string = asp.ad(vg2);
        if (string == null) {
            return false;
        }
        return bjE.matcher(string).matches();
    }

    public static boolean A(@NotNull Vg vg2) {
        if (!d.z(vg2)) {
            return false;
        }
        Optional<VN> optional = vg2.aaO();
        return optional.filter(vN2 -> !vN2.ej("uuid")).isPresent();
    }

    public static enum a {
        COMPACTOR_4000("4000", 1, 4, Collections.singletonList(4)),
        COMPACTOR_5000("5000", 3, 3, Arrays.asList(3, 4, 5)),
        COMPACTOR_6000("6000", 7, 1, Arrays.asList(1, 2, 3, 4, 5, 6, 7)),
        COMPACTOR_7000("7000", 12, 1, Arrays.asList(1, 2, 3, 4, 5, 6, 7, 11, 12, 13, 14, 15));

        private final String type;
        private final int size;
        private final int shift;
        private final List<Integer> slotNumbers;

        private a(String string2, int n3, int n4, List<Integer> list) {
            this.type = string2;
            this.size = n3;
            this.shift = n4;
            this.slotNumbers = list;
        }

        public static a getCompactorFromID(String string) {
            for (a a2 : a.values()) {
                if (!string.contains(a2.type)) continue;
                return a2;
            }
            return null;
        }
    }
}

