/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vw;
import net.badlion.a.WY;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.aCD;
import net.badlion.a.aCH;
import net.badlion.a.aCI;
import net.badlion.a.aCJ;
import net.badlion.a.aCK;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.abS;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fX;
import net.badlion.a.fY;
import net.badlion.a.fj;
import net.badlion.a.gN;
import net.badlion.a.gP;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cB;

public class f
extends aiP {
    private static final List<asw> bRc = Arrays.asList(asw.JUNGLE_TEMPLE, asw.MINES_OF_DIVAN, asw.GOBLIN_QUEEN_DEN, asw.LOST_PRECURSOR_CITY, asw.KHAZAD_DUM, asw.FAIRY_GROTTO);
    private static final List<asw> bRd = Arrays.asList(asw.JUNGLE_TEMPLE, asw.MINES_OF_DIVAN, asw.GOBLIN_QUEEN_DEN, asw.LOST_PRECURSOR_CITY, asw.KHAZAD_DUM);
    private static final List<a> bRe = new ArrayList<a>();
    private static boolean bRf = false;
    private final transient List<a> bRg = new ArrayList<a>();
    private transient boolean bRh;
    private transient Yc qA;
    private transient int adj = 0;
    private transient boolean bRi = false;

    public f() {
        this.bRg.add(new a(514, 106, 515, asw.CRYSTAL_NUCLEUS));
        this.bRg.add(new a(550, 116, 550, asw.PRECURSOR_REMNANTS));
        this.bRg.add(new a(475, 116, 552, asw.GOBLIN_HOLDOUT));
        this.bRg.add(new a(474, 116, 474, asw.JUNGLE));
        this.bRg.add(new a(551, 116, 474, asw.MITHRIL_DEPOSITS));
    }

    @Override
    public boolean isEnabled() {
        asw asw2 = asw.getCurrentLocation();
        return super.isEnabled() && aiP.getSkyblockAddons().showCrystalHollowsWaypoints.isTrue() && asw2 != null && asw2.isCrystalHollows();
    }

    @aiG(aDR=true)
    private void b(fj fj2) {
        aKv.b b2 = fj2.kQ();
        if (b2 == null || !"SKYBLOCK".equals(b2.bEk()) || !"crystal_hollows".equals(b2.getMode())) {
            return;
        }
        this.e(b2.getServer(), abS.asi());
    }

    @aiG
    private void c(fY fY2) {
        Vw vw2 = db.minecraft.getRenderManager();
        for (a a2 : this.bRg) {
            this.a(vw2, a2);
        }
        for (a a2 : bRe) {
            this.a(vw2, a2);
        }
    }

    @aiG
    private void f(fT fT2) {
        ++this.adj;
        if (this.adj > 20) {
            this.adj = 0;
            if (this.bRi) {
                return;
            }
            UP uP2 = db.minecraft.UP();
            if (uP2 == null) {
                return;
            }
            for (UI uI2 : db.minecraft.kA().getEntities()) {
                if (!uI2.WL() || uI2.f(uP2) > 400.0 || !uI2.WM() || !WY.getTextWithoutFormattingCodes(uI2.WN()).equals("King Yolkar")) continue;
                this.bRi = true;
                a a2 = new a("\u00a76King Yolkar\u00a7r", (int)uI2.lO(), (int)uI2.lP() + 2, (int)uI2.lQ(), gP.yc.nz());
                this.a(a2, "KING_YOLKAR");
                db.jp.b(() -> {
                    bRe.add(a2);
                    Xl xl2 = ab.a(ab.b("[Skyblock] ", WY.AQUA, 2), ab.a(LC.b("{0} waypoint was added!", a2.getName()), WY.GREEN));
                    db.minecraft.UP().f(xl2);
                }, 50L);
            }
        }
    }

    private void a(Vw vw2, a a2) {
        double d2;
        double d3;
        ais ais2 = aiP.getSkyblockAddons();
        double d4 = (double)a2.getX() - vw2.acs();
        double d5 = Math.sqrt(d4 * d4 + (d3 = (double)a2.getY() - vw2.act()) * d3 + (d2 = (double)a2.getZ() - vw2.acu()) * d2);
        WY wY2 = d5 > 100.0 ? WY.RED : (d5 > 50.0 ? WY.YELLOW : WY.GREEN);
        String string = (ais2.dwarvenMinesWaypointsDynamicColor.isTrue() ? wY2.toString() : "") + (int)d5 + "m\u00a7r";
        double d6 = (double)db.minecraft.getGameSettings().agq() * 12.0;
        if (d5 > d6) {
            d4 = d4 / d5 * d6;
            d3 = d3 / d5 * d6;
            d2 = d2 / d5 * d6;
            d5 = d6;
        }
        float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0266f;
        boolean bl2 = ais2.dwarvenMinesWaypointsFocusOnAim.isFalse() || ais2.dwarvenMinesWaypointsFocusOnAim.isTrue() && cB.j(a2.getX(), a2.getY(), a2.getZ(), 10.0);
        aCN aCN2 = ais2.dwarvenMinesWaypointText;
        aCN aCN3 = ais2.dwarvenMinesWaypointBackground;
        ArrayList<cB.a> arrayList = new ArrayList<cB.a>();
        if (ais2.dwarvenMinesWaypointsDynamicColor.isTrue()) {
            String string2 = (bl2 ? a2.getName() + " " : "") + "[" + string + "]";
            arrayList.add(new cB.a(string2, aCN2));
        } else {
            String string3 = (bl2 ? a2.getName() + " " : "") + "[";
            arrayList.add(new cB.a(string3, aCN2));
            string3 = WY.getTextWithoutFormattingCodes(string);
            arrayList.add(new cB.a(string3, ais2.dwarvenMinesWaypointsDistanceColor));
            string3 = "]";
            arrayList.add(new cB.a(string3, aCN2));
        }
        cB.a(arrayList, ais2.dwarvenMinesWaypointsBadlionFont.booleanValue(), ais2.dwarvenMinesWaypointsTextShadow.booleanValue(), d4, d3 + 1.5, d2, f2, aCN3);
    }

    public void h(asw asw2) {
        if (!this.isEnabled() || !asw2.isCrystalHollows()) {
            return;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        Yc yc2 = uP2.kA();
        if (yc2 == null) {
            return;
        }
        if (!bRc.contains((Object)asw2)) {
            return;
        }
        boolean bl2 = false;
        for (a a2 : bRe) {
            if (asw2 == asw.FAIRY_GROTTO && this.q(uP2)) {
                bl2 = true;
                break;
            }
            if (a2.aXQ() == null || a2.aXQ() != asw2) continue;
            bl2 = true;
            break;
        }
        if (bl2) {
            return;
        }
        if (!bRf) {
            bRf = true;
            db.jp.l(() -> this.a(yc2, uP2, asw2));
        }
    }

    private void a(Yc yc2, UP uP2, asw asw2) {
        Xk xk2 = this.i(asw2);
        gN gN2 = null;
        switch (asw2) {
            case JUNGLE_TEMPLE: {
                gN2 = gP.yb;
                break;
            }
            case MINES_OF_DIVAN: {
                gN2 = gP.xY;
                break;
            }
            case GOBLIN_QUEEN_DEN: {
                gN2 = gP.xV;
                break;
            }
            case LOST_PRECURSOR_CITY: {
                gN2 = gP.ya;
                break;
            }
            case KHAZAD_DUM: {
                gN2 = gP.xX;
                break;
            }
            case FAIRY_GROTTO: {
                gN2 = gP.xW;
                break;
            }
            case DRAGONS_LAIR: {
                gN2 = gP.xZ;
            }
        }
        String string = gN2 == null ? "" : gN2.nz();
        a a2 = xk2 != null ? new a(yc2, xk2.getX(), xk2.getY(), xk2.getZ(), asw2, string) : new a(yc2, (int)uP2.lO(), (int)uP2.lP(), (int)uP2.lQ(), asw2, string);
        a a3 = a2;
        if (bRd.contains((Object)asw2)) {
            this.a(a3, asw2.name());
        }
        db.jp.b(() -> {
            bRe.add(a3);
            Xl xl2 = ab.a(ab.b("[Skyblock] ", WY.AQUA, 2), ab.a(LC.b("{0} waypoint was added!", a3.getName()), WY.GREEN));
            db.minecraft.UP().f(xl2);
            bRf = false;
        }, 50L);
    }

    private boolean q(UP uP2) {
        for (a a2 : bRe) {
            Xk xk2;
            if (a2.aXQ() != asw.FAIRY_GROTTO || !(uP2.b(xk2 = db.minecraft.Vr().T(a2.getX(), a2.getY(), a2.getZ())) < 40000.0)) continue;
            return true;
        }
        return false;
    }

    public List<a> aXO() {
        return bRe;
    }

    private Xk i(asw asw2) {
        UP uP2 = db.minecraft.UP();
        Yc yc2 = uP2.kA();
        String string = "";
        String string2 = "";
        String string3 = "";
        int n2 = -1;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        boolean bl2 = db.getInstance().fr().is1_14AndUp();
        switch (asw2) {
            case JUNGLE_TEMPLE: {
                string = "minecraft:" + (bl2 ? "polished_granite" : "stone");
                string2 = "minecraft:jungle_fence";
                n2 = 2;
                n5 = -1;
                break;
            }
            case MINES_OF_DIVAN: {
                string = "minecraft:" + (bl2 ? "lime_wool" : "wool");
                string2 = "minecraft:quartz_block";
                string3 = "lime";
                n5 = -1;
                break;
            }
            case GOBLIN_QUEEN_DEN: {
                string = "minecraft:cauldron";
                string2 = "minecraft:" + (bl2 ? "acacia_wood" : "log2");
                n4 = -1;
                break;
            }
            case LOST_PRECURSOR_CITY: {
                string = "minecraft:" + (bl2 ? "gray_terracotta" : "stained_hardened_clay");
                string2 = "minecraft:stone_button";
                string3 = "gray";
                n3 = -1;
                break;
            }
            case KHAZAD_DUM: 
            case FAIRY_GROTTO: 
            case DRAGONS_LAIR: {
                return null;
            }
        }
        if (bl2) {
            string3 = "";
            n2 = -1;
        }
        Iterable<XH> iterable = XH.b(new XH((int)uP2.lO() - 100, (int)uP2.lP() - 100, (int)uP2.lQ() - 100), new XH((int)uP2.lO() + 100, (int)uP2.lP() + 100, (int)uP2.lQ() + 100));
        for (Xk xk2 : iterable) {
            XH xH2;
            XW xW2;
            XX xX2 = yc2.k(xk2);
            if (xX2 == null || (xW2 = xX2.alW()) == null || xW2.akK() || !xX2.alW().akY().equals(string) || !(bl2 || !string3.isEmpty() && xX2.amk() != null && xX2.amk().getName().equals(string3) || n2 != -1 && xX2.amf() == n2) && n2 != -1 || !yc2.k(xH2 = new XH(xk2.getX() + n3, xk2.getY() + n4, xk2.getZ() + n5)).alW().akY().equals(string2)) continue;
            return xk2;
        }
        return null;
    }

    @aiG
    private void c(fX fX2) {
        Yc yc2 = db.minecraft.kA();
        if (this.qA == null) {
            this.qA = yc2;
        } else if (!this.qA.equals(yc2)) {
            bRe.clear();
            this.qA = yc2;
        }
        this.aXP();
    }

    private void a(a a2, String string) {
        aKv.b b2 = db.iS.bEb();
        if (b2 == null) {
            return;
        }
        String string2 = b2.getServer();
        if (string2 == null) {
            return;
        }
        aCD aCD2 = new aCD(string2, string, a2.x, a2.y, a2.z);
        h.g("CH_ADD_WAYPOINT", new aCI(aCD2, abS.asi()));
    }

    private void aXP() {
        if (!this.bRh) {
            return;
        }
        h.g("CH_LEFT_SERVER", new aCH());
        this.bRh = false;
    }

    private void e(String string, long l2) {
        h.g("CH_JOINED_SERVER", new aCK(string, l2));
        this.bRh = true;
    }

    private boolean jH(String string) {
        for (a a2 : bRe) {
            if (!string.equals(a2.name)) continue;
            return true;
        }
        return false;
    }

    private boolean j(asw asw2) {
        for (a a2 : bRe) {
            if (a2.bRj != asw2) continue;
            return true;
        }
        return false;
    }

    public void c(String string, JsonObject jsonObject) {
        aCJ aCJ2 = (aCJ)db.iR.fromJson((JsonElement)jsonObject, aCJ.class);
        db.jp.b(() -> {
            block18: for (aCD aCD2 : aCJ2.bmu()) {
                Object object;
                String string;
                String string2 = aCD2.getName();
                gN gN2 = null;
                switch (string2) {
                    case "JUNGLE_TEMPLE": {
                        gN2 = gP.yb;
                        break;
                    }
                    case "MINES_OF_DIVAN": {
                        gN2 = gP.xY;
                        break;
                    }
                    case "GOBLIN_QUEEN_DEN": {
                        gN2 = gP.xV;
                        break;
                    }
                    case "LOST_PRECURSOR_CITY": {
                        gN2 = gP.ya;
                        break;
                    }
                    case "KHAZAD_DUM": {
                        gN2 = gP.xX;
                        break;
                    }
                    case "KING_YOLKAR": {
                        break;
                    }
                    default: {
                        continue block18;
                    }
                }
                int n2 = (int)aCD2.getX();
                int n3 = (int)aCD2.getY();
                int n4 = (int)aCD2.getZ();
                if (gN2 == null) {
                    string = "\u00a76King Yolkar\u00a7r";
                    if (this.jH(string)) continue;
                    object = new a(string, n2, n3, n4, gP.yc.nz());
                } else {
                    asw asw2;
                    string = gN2.nz();
                    try {
                        asw2 = asw.valueOf(string2);
                        if (this.j(asw2)) {
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {}
                    continue;
                    object = new a(this.qA, n2, n3, n4, asw2, string);
                }
                bRe.add((a)object);
            }
        }, 50L);
    }

    public static class a {
        private Yc qA = null;
        private final int x;
        private final int y;
        private final int z;
        private asw bRj = null;
        private String bRk = null;
        private String name = null;

        public a(int n2, int n3, int n4, asw asw2) {
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.bRj = asw2;
            this.bRk = "";
        }

        public a(Yc yc2, int n2, int n3, int n4, asw asw2, String string) {
            this.qA = yc2;
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.bRj = asw2;
            this.bRk = string;
        }

        public a(String string, int n2, int n3, int n4, String string2) {
            this.name = string;
            this.x = n2;
            this.y = n3;
            this.z = n4;
            this.bRk = string2;
        }

        public asw aXQ() {
            return this.bRj;
        }

        public String getName() {
            if (this.name != null) {
                return this.name;
            }
            return DwarvenMinesScoreboard.jJ(this.bRj.name().toLowerCase().replace("_", " "));
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }

        public Yc kA() {
            return this.qA;
        }

        public String aXR() {
            return this.bRk;
        }
    }
}

