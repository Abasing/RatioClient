/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.EnumUtils
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ajZ;
import net.badlion.a.aka;
import net.badlion.a.ake;
import net.badlion.a.asp;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eM;
import org.apache.commons.lang3.EnumUtils;
import org.joml.Vector3dc;

public class g
extends aiP {
    private final List<c> bke = new ArrayList<c>();
    private b bkf = null;
    private a bkg = null;
    @aiG
    private final ajZ.a bkh = new ajZ.a().aHW().a(ake.CONTAINS, "You placed a crystal!").aHU().a((aka aka2, Matcher matcher) -> db.jp.a(this::aEF, 300L));

    public void aEE() {
        int n2;
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return;
        }
        asw asw2 = asw.getCurrentLocation();
        if (asw2 != asw.ISLAND) {
            return;
        }
        ArrayList<c> arrayList = new ArrayList<c>();
        for (c object2 : this.bke) {
            if (object2.getTime() + 3000L <= System.currentTimeMillis()) {
                arrayList.add(object2);
                if (object2.aEG() != b.BEACON_BUFF) continue;
                this.bkg = null;
                continue;
            }
            if (object2.aEG() == b.BEACON_BUFF && this.bkg == null) {
                arrayList.add(object2);
                continue;
            }
            int n3 = object2.aEG() == b.BEACON_BUFF ? this.bkg.getRange() : object2.aEG().getRange();
            this.a(object2.getX(), object2.getY(), object2.lg(), n3);
        }
        for (c c2 : arrayList) {
            this.bke.remove(c2);
        }
        Vg vg2 = uP2.YF().abm();
        if (vg2.isEmpty()) {
            return;
        }
        String string = asp.ad(vg2);
        if (string == null) {
            return;
        }
        b b2 = null;
        a a2 = null;
        String string2 = WY.getTextWithoutFormattingCodes(vg2.getDisplayName());
        if (vg2.kC().aad()) {
            if ("MITHRIL_CRYSTAL".equals(string)) {
                this.bkf = b2 = b.MYTHRIL_CRYSTAL;
            } else if ("FARM_CRYSTAL".equalsIgnoreCase(string)) {
                this.bkf = b2 = b.FARMING_CRYSTAL;
            }
        } else if (string.startsWith("BEACON_") && Character.isDigit(string.charAt(string.length() - 1))) {
            b2 = b.BEACON_BUFF;
            this.bkg = a2 = (a)EnumUtils.getEnum(a.class, (String)string2.split("Beacon ")[1]);
        }
        if (b2 == null) {
            return;
        }
        if (b2 == b.BEACON_BUFF) {
            if (a2 == null) {
                return;
            }
            n2 = a2.getRange();
        } else {
            n2 = b2.getRange();
        }
        this.a(uP2.lO(), uP2.lP(), uP2.lQ(), n2);
    }

    @aiG
    private void a(eM eM2) {
        if (eM2.kC().aax() && this.bkg != null) {
            Xk xk2 = eM2.kB();
            this.bke.add(new c((double)xk2.getX() + 0.5, xk2.getY() + 1, (double)xk2.getZ() + 0.5, b.BEACON_BUFF));
        }
    }

    public void aEF() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null || this.bkf == null) {
            return;
        }
        c c2 = null;
        int n2 = (int)uP2.lO();
        int n3 = (int)uP2.lP();
        int n4 = (int)uP2.lQ();
        for (UI object : db.minecraft.kA().e(n2 - 5, n3 - 5, n4 - 5, n2 + 5, n3 + 5, n4 + 5)) {
            String string;
            if (!object.WL() || object.XB() == null || (string = asp.X(object)) == null || !string.equals(this.bkf.getTexture())) continue;
            c2 = new c(object.lO(), object.lP(), object.lQ(), this.bkf);
            this.bkf = null;
            break;
        }
        if (c2 == null) {
            return;
        }
        for (c c3 : this.bke) {
            if (c3.getX() != c2.getX() || c3.lg() != c2.lg()) continue;
            return;
        }
        this.bke.add(c2);
    }

    private void a(double d2, double d3, double d4, int n2) {
        db.iW.aes();
        db.iW.dM(false);
        db.iW.adY();
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.adT();
        db.iW.aen();
        Wf wf2 = db.ja;
        Vector3dc vector3dc = db.ja.afe();
        ass ass2 = new ass(d2 - (double)n2 - 0.5, d3 + 0.05, d4 - (double)n2 - 0.5, d2 + (double)n2 + 0.5, d3 + 0.05, d4 + (double)n2 + 0.5).W(0.002f, 0.002f, 0.002f).X(-vector3dc.x(), -vector3dc.y(), -vector3dc.z());
        aCN aCN2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().radiusShowcaseColor;
        wf2.a(7, Wf.a.POSITION_COLOR);
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.maxX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.minY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.maxZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.A(ass2.minX, ass2.maxY, ass2.minZ).B(aCN2.bqZ(), aCN2.bra(), aCN2.brb(), aCN2.getAlpha()).endVertex();
        wf2.RH();
        db.iW.aem();
        db.iW.adY();
        db.iW.dM(true);
        db.iW.aea();
        db.iW.aet();
    }

    public static class c {
        private final double x;
        private final double y;
        private final double z;
        private final b bki;
        private final long time;

        public c(double d2, double d3, double d4, b b2) {
            this.x = d2;
            this.y = d3;
            this.z = d4;
            this.bki = b2;
            this.time = System.currentTimeMillis();
        }

        public double getX() {
            return this.x;
        }

        public double getY() {
            return this.y;
        }

        public double lg() {
            return this.z;
        }

        public b aEG() {
            return this.bki;
        }

        public long getTime() {
            return this.time;
        }
    }

    public static enum a {
        I(120),
        II(125),
        III(130),
        IV(135),
        V(140);

        private final int range;

        private a(int n3) {
            this.range = n3;
        }

        public int getRange() {
            return this.range;
        }
    }

    public static enum b {
        MYTHRIL_CRYSTAL(40, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzdjYmEyMzNmZmM0NTdiMzMwNTIyOGIyNWYzNWMwMjMzNTYxMWM5ZWZiNzY2OThiNWU5NGMwZDU0MWI1ZjQifX19"),
        FARMING_CRYSTAL(8, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDY2YTgyYWUxOTEwODNmODE3OGY0MjUwZjVlNzNlNDAwOGFiMDk4ZjBlZGUxYzBhZTVmNmE3ZjI2MTM2MzBjZiJ9fX0="),
        BEACON_BUFF(120, null);

        private final int range;
        private final String texture;

        private b(int n3, String string2) {
            this.range = n3;
            this.texture = string2;
        }

        public int getRange() {
            return this.range;
        }

        public String getTexture() {
            return this.texture;
        }
    }
}

