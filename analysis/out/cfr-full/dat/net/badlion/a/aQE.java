/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.Va;
import net.badlion.a.WY;
import net.badlion.a.Wq;
import net.badlion.a.Wr;
import net.badlion.a.aqb;
import net.badlion.a.aqd;
import net.badlion.a.db;

public class aqe
extends aqb {
    public static boolean bNv = false;
    private boolean bNw;
    private String bNx;
    private long bNy = -1L;

    @Override
    public boolean p(Wr wr2) {
        if (db.getInstance().getActiveModProfile().getSkyblockAddons().betterBzAhSearch.isFalse()) {
            return false;
        }
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return false;
        }
        Wq wq2 = wr2.afQ();
        if (wq2 == null) {
            bNv = false;
            return false;
        }
        String string = wq2.afH()[3].ajo();
        if (!string.equals("Enter query")) {
            return false;
        }
        Va va2 = uP2.Zb();
        String string2 = !(va2 instanceof UZ) ? this.bNx : WY.getTextWithoutFormattingCodes(((UZ)va2).ZQ());
        if (string2 != null && (string2.startsWith("Auctions") || string2.startsWith("Bazaar"))) {
            this.bNw = string2.startsWith("Auctions");
            return true;
        }
        return false;
    }

    @Override
    public void aVN() {
        Va va2;
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            this.bNx = null;
            return;
        }
        if (db.minecraft.US() != null) {
            this.bNy = System.currentTimeMillis();
        }
        if (System.currentTimeMillis() - this.bNy >= 1000L) {
            this.bNx = null;
        }
        if (!((va2 = uP2.Zb()) instanceof UZ)) {
            return;
        }
        this.bNx = WY.getTextWithoutFormattingCodes(((UZ)va2).ZQ());
    }

    @Override
    public void a(Wr wr2, int n2, int n3, float f2) {
        this.aVS();
    }

    @Override
    public void aVO() {
        db.getInstance().fI().d(new aqd(db.minecraft.US().afQ(), this.bNw));
    }

    @Override
    public void uY() {
        db.getInstance().fI().o(aqd.class);
    }

    @Override
    public boolean a(Wr wr2, int n2, char c2, boolean bl2) {
        return db.getInstance().fI().a(n2, c2, bl2);
    }
}

