/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.akn;
import net.badlion.a.akp;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ci;

public class akr
extends akn {
    private final List<UI> bru = new ArrayList<UI>();

    public akr() {
        super(akp.DISCIPLINE);
    }

    @Override
    public void aIo() {
    }

    @Override
    public void aIp() {
        this.bru.clear();
    }

    @Override
    public void KO() {
        this.bru.clear();
        a a2 = a.getHeldColor();
        if (a2 == null) {
            return;
        }
        for (UI uI2 : db.minecraft.kA().getEntities()) {
            if (!a2.matchesEntity(uI2)) continue;
            this.bru.add(uI2);
        }
    }

    @Override
    public void cM(float f2) {
        a a2 = a.getHeldColor();
        if (a2 == null) {
            return;
        }
        for (UI uI2 : this.bru) {
            ci.a(uI2, 0.8, -2.0, a2.getColor(), 2.0f, false, true, f2);
        }
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return ais2.dojoDisciplineHelper.isTrue();
    }

    public static enum a {
        WOOD(196, 100, 0),
        IRON(194, 194, 194),
        GOLD(235, 182, 0),
        DIAMOND(0, 198, 229);

        private aCN color;

        private a(int n3, int n4, int n5) {
            this.color = new aCN((float)n3 / 255.0f, (float)n4 / 255.0f, (float)n5 / 255.0f, 1.0f);
        }

        public static a getHeldColor() {
            Vg vg2 = db.minecraft.UP().YD();
            if (vg2.isEmpty() || vg2.kC() == null || !vg2.kC().aaj()) {
                return null;
            }
            String string = vg2.kC().aaw();
            if (string == null) {
                return null;
            }
            if (string.equals("WOOD")) {
                return WOOD;
            }
            if (string.equals("IRON")) {
                return IRON;
            }
            if (string.equals("GOLD")) {
                return GOLD;
            }
            if (string.equals("DIAMOND") || string.equals("EMERALD")) {
                return DIAMOND;
            }
            return null;
        }

        public aCN getColor() {
            return this.color;
        }

        public boolean matchesEntity(UI uI2) {
            if (uI2.isDead()) {
                return false;
            }
            if (!uI2.WL()) {
                return false;
            }
            String string = WY.getTextWithoutFormattingCodes(uI2.getName()).trim();
            switch (this) {
                case WOOD: {
                    return string.equals("Wood");
                }
                case IRON: {
                    return string.equals("Iron");
                }
                case GOLD: {
                    return string.equals("Gold");
                }
                case DIAMOND: {
                    return string.equals("Diamond");
                }
            }
            return false;
        }
    }
}

