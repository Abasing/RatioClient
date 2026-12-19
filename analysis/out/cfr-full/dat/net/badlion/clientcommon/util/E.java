/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Iterator;
import net.badlion.a.WF;
import net.badlion.a.WL;
import net.badlion.a.Yl;
import net.badlion.a.aBS;
import net.badlion.a.awt;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.T;
import net.badlion.clientcommon.mods.render.aZ;

public class E {
    public static final String caM = "blc_blur_v2.0";
    public static final String cDC = "blc_blur_v2.0-new";
    public static final String cDD = "blc_blur_v2.0-1.21.6";

    public static void bAB() {
        boolean bl2 = E.bAC();
        boolean bl3 = E.isRunning();
        if (bl2 && !bl3) {
            E.bAD();
        } else if (!bl2 && bl3) {
            E.bAE();
        }
    }

    public static boolean bAC() {
        if (WF.aic()) {
            return false;
        }
        if (!db.iW.aeu() || !db.minecraft.Vf()) {
            return false;
        }
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        return yl2.getMotionBlur().isEnabled() && yl2.getMotionBlur().bkr() || yl2.getInventoryBlur().beU() || yl2.getColorSaturation().isEnabled() && yl2.getColorSaturation().bdT().isTrue();
    }

    public static boolean a(String string, String string2, float ... fArray) {
        int n2 = 0;
        for (WL wL2 : db.minecraft.Va().adI()) {
            if (!wL2.getProgramFilename().equals(string) || !wL2.ew(string2)) continue;
            if (fArray.length == 3) {
                wL2.a(string2, fArray[0], fArray[1], fArray[2]);
            } else if (fArray.length == 2) {
                wL2.c(string2, fArray[0], fArray[1]);
            } else if (fArray.length == 1) {
                wL2.d(string2, fArray[0]);
            }
            ++n2;
        }
        return n2 > 0;
    }

    public static boolean isRunning() {
        Iterator<WL> iterator = db.minecraft.Va().adI().iterator();
        if (iterator.hasNext()) {
            WL wL2 = iterator.next();
            String string = wL2.getProgramFilename();
            return awt.caM.equals(string) || aZ.cbS.contains(string) || T.caM.equals(string);
        }
        return false;
    }

    public static void bdQ() {
        if (!E.isRunning() && E.bAC()) {
            E.bAD();
        }
    }

    public static void bAD() {
        if (!E.isRunning()) {
            db.iW.aem();
            db.getInstance().getWrapper().setShaderIndex(21);
            if (db.getInstance().fr().is1_21_6AndUp()) {
                db.getInstance().getWrapper().loadShader(db.jd.dY(cDD));
            } else if (db.getInstance().fr().ordinal() >= aBS.v1_21_2.ordinal()) {
                db.getInstance().getWrapper().loadShader(db.jd.dY(cDC));
            } else {
                db.getInstance().getWrapper().loadShader(db.jd.dY("shaders/post/blc_blur_v2.0.json"));
            }
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            if (yl2.getMotionBlur().isEnabled() && !yl2.getInventoryBlur().beU()) {
                yl2.getMotionBlur().gk(true);
            }
            if (yl2.getInventoryBlur().isEnabled()) {
                yl2.getInventoryBlur().gk(true);
            }
            if (yl2.getColorSaturation().isEnabled() && yl2.getColorSaturation().bdT().isTrue()) {
                yl2.getColorSaturation().gk(true);
            }
            db.iW.aen();
        }
    }

    public static void bAE() {
        if (E.isRunning()) {
            db.minecraft.Va().adH();
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            if (!yl2.getMotionBlur().isEnabled()) {
                yl2.getMotionBlur().bdS();
            }
            if (!yl2.getInventoryBlur().isEnabled()) {
                yl2.getInventoryBlur().bdS();
            }
            if (!yl2.getColorSaturation().isEnabled()) {
                yl2.getColorSaturation().bdS();
            }
        }
    }
}

