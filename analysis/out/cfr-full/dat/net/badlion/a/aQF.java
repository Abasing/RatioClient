/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.Va;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.Yj;
import net.badlion.a.aqb;
import net.badlion.a.db;

public class aqf
extends aqb {
    private static boolean bNz = false;
    private static long bNA = 0L;
    private long aes = 0L;
    private long bNB = 0L;

    public static void aqQ() {
        bNz = true;
        bNA = System.currentTimeMillis() + 1000L;
        db.minecraft.UP().dP("/warp");
    }

    public static boolean aWb() {
        if (!bNz) {
            return false;
        }
        if (System.currentTimeMillis() - bNA > 500L) {
            bNz = false;
        }
        return bNz;
    }

    @Override
    public boolean p(Wr wr2) {
        if (!aqf.aWb()) {
            return false;
        }
        String string = this.aWc();
        return "Hub Warps".equals(string) || "Fast Travel".equals(string);
    }

    private String aWc() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return null;
        }
        Va va2 = uP2.Zb();
        if (!(va2 instanceof UZ)) {
            return null;
        }
        UZ uZ2 = (UZ)va2;
        return WY.getTextWithoutFormattingCodes(uZ2.ZQ());
    }

    @Override
    public void a(Wr wr2, int n2, int n3, float f2) {
        bNA = System.currentTimeMillis();
        db.iW.aes();
        db.iW.s(0.0f, 0.0f, 500.0f);
        db.jP.a("diana-warp-helper-overlay", wr2, n2, n3);
        double d2 = db.minecraft.UJ();
        double d3 = db.minecraft.UK();
        db.jP.z((int)(d2 / 2.0 - 100.0), (int)(d3 / 2.0 - 50.0), 200, 100);
        long l2 = System.currentTimeMillis();
        String string = "Wait...";
        String string2 = "";
        String string3 = this.aWc();
        if ("Fast Travel".equals(string3) && l2 - this.aes > 700L) {
            string = "CLICK!";
            this.bNB = 0L;
        } else if ("Hub Warps".equals(string3)) {
            if (this.bNB == 0L) {
                this.bNB = l2;
            }
            if (l2 - this.bNB > 1000L) {
                string = "DONE!";
                string2 = "You can close the menu now!";
            }
        }
        db.jP.a(string, (int)(d2 / 2.0), (int)(d3 / 2.0 - 16.0), true, 3.0f);
        db.jP.a(string2, (int)(d2 / 2.0), (int)(d3 / 2.0 + 16.0), true, 1.0f);
        db.jP.end("diana-warp-helper-overlay");
        db.iW.aet();
    }

    @Override
    public void a(Wr wr2, int n2, int n3, int n4) {
        String string = this.aWc();
        if ("Fast Travel".equals(string)) {
            wr2.L(11, 0, Yj.PICKUP.ordinal());
            this.aes = System.currentTimeMillis();
        }
    }

    @Override
    public boolean C(Class<?> clazz) {
        return false;
    }

    @Override
    public boolean aVP() {
        return false;
    }

    @Override
    public boolean aVQ() {
        return false;
    }

    @Override
    public boolean aVR() {
        return true;
    }
}

