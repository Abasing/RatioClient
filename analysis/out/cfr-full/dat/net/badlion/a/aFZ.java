/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.VF;
import net.badlion.a.VH;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.aKv;
import net.badlion.a.afA;
import net.badlion.a.afB;
import net.badlion.a.afC;
import net.badlion.a.afx;
import net.badlion.a.afy;
import net.badlion.a.db;
import net.badlion.a.eO;
import net.badlion.a.eV;
import net.badlion.a.fU;
import net.badlion.a.fx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afz {
    private static final Logger LOGGER = LogManager.getLogger(afz.class);
    private static final Pattern bbI = Pattern.compile("^[a-zA-Z0-9_-]{3,16}$");
    private Yc bbJ;
    private final HashMap<String, afy> bbK = new HashMap();
    private final HashMap<Integer, afA> bbL = new HashMap();

    public void atP() {
        Yc yc2 = db.minecraft.kA();
        if (this.bbJ != yc2) {
            this.bbJ = yc2;
            this.bbK.clear();
            this.bbL.clear();
        }
        if (yc2 != null) {
            for (UP uP2 : yc2.ang()) {
                long l2;
                if (uP2.YR() != 10) continue;
                long l3 = System.currentTimeMillis();
                if (!this.bbK.containsKey(uP2.getName()) || (l2 = l3 - this.bbK.get(uP2.getName()).axB()) < 15000L) continue;
                this.bbK.remove(uP2.getName());
                return;
            }
        }
    }

    public void a(eV eV2) {
        UI uI2 = eV2.kw();
        if (uI2.WB()) {
            List<UP> list = db.minecraft.kA().ang();
            if (list == null) {
                return;
            }
            double d2 = -1.0;
            UP uP2 = null;
            for (UP uP3 : list) {
                double d3 = uI2.f(uP3);
                if (!(d3 <= 30.0) || d2 != -1.0 && !(d3 < d2)) continue;
                d2 = d3;
                uP2 = uP3;
            }
            if (uP2 != null && !this.bbL.containsKey(uI2.Wy())) {
                this.bbL.put(uI2.Wy(), new afA(uI2.lO(), uI2.lP(), uI2.lQ(), uP2));
            }
        }
    }

    public void a(fx fx2) {
        UI uI2 = fx2.lu();
        if (uI2 instanceof UP) {
            UP uP2 = (UP)uI2;
            this.a(db.minecraft.UP(), uP2, afB.MELEE);
        }
    }

    public void p(UI uI2) {
        if (this.bbL.containsKey(uI2.Wy())) {
            UP uP2 = null;
            double d2 = 0.0;
            Object object = db.minecraft.kA().ang().iterator();
            while (object.hasNext()) {
                double d3;
                UP uP3 = object.next();
                if (uP3.getName().equals(db.minecraft.UP().getName()) || !uI2.XC().B(uI2.Xh(), uI2.Xi(), uI2.Xj()).C(1.0, 1.0, 1.0).b(uP3.XC().C(0.3, 0.3, 0.3)) || (d3 = uI2.f(uP3)) >= d2 && d2 != 0.0) continue;
                uP2 = uP3;
                d2 = d3;
            }
            if (uP2 != null && ((afA)(object = this.bbL.get(uI2.Wy()))).axD() != null && ((afA)object).axD().Wy() == db.minecraft.UP().Wy()) {
                this.a(this.bbL.get(uI2.Wy()).axD(), uP2, afB.THROWABLE);
            }
            this.bbL.remove(uI2.Wy());
        }
    }

    public void c(eO eO2) {
        String string;
        Object object;
        Object object2;
        Object object3;
        String string2 = eO2.kE().ajo();
        String string3 = WY.getTextWithoutFormattingCodes(this.axC());
        if (string3.isEmpty() || string2.split(" ").length == 0) {
            return;
        }
        afC afC2 = afx.axz().axx();
        if (afC2.getEnabled().isTrue() && ((Matcher)(object3 = Pattern.compile("(?<!\\S)([a-zA-Z0-9_-]{3,16})(?!\\S).*?killed|slain by.*?(?<!\\S).*?(" + string3 + ").*?(?!\\S)").matcher(string2))).find() && (object2 = ((Matcher)object3).group(1)) != null && (object = this.bbK.remove(object2)) != null) {
            try {
                afx.axz().a(afB.PLAYER_KILL);
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
            }
            return;
        }
        object3 = "(\\w{1,16}).+ (by|of|to|for|with) (" + string3 + ")";
        object2 = Pattern.compile((String)object3).matcher(string2);
        object = bbI.matcher(string2.split(" ")[0]);
        if (((Matcher)object).matches() && ((Matcher)object2).find() && !(string = ((Matcher)object2).group(1)).equals(string3)) {
            try {
                afy afy2 = this.bbK.get(string);
                if (afy2 == null) {
                    return;
                }
                afB afB2 = afy2.axA();
                afx.axz().a(afB2);
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
            }
        }
    }

    public void a(fU fU2) {
        Xl xl2 = fU2.kE();
        if (xl2 == null) {
            return;
        }
        if (afx.axz().axy().getEnabled().isFalse()) {
            return;
        }
        aKv aKv2 = db.getInstance().getActiveModProfile().getHypixelDetector();
        if (!aKv2.atA()) {
            return;
        }
        aKv.b b2 = aKv2.bEb();
        if (b2 == null || !"bedwars".equalsIgnoreCase(b2.bEk()) || b2.beL() == null) {
            return;
        }
        String string = xl2.ajq();
        if (string.contains("\u00a76\u00a7lVICTORY!")) {
            try {
                afx.axz().a(afB.BEDWARS_WIN);
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
            }
        }
    }

    public void a(UP uP2, UP uP3, afB afB2) {
        UP uP4 = db.minecraft.UP();
        String string = WY.getTextWithoutFormattingCodes(uP3.getName());
        if (uP3.Wy() != uP4.Wy()) {
            if (this.bbK.containsKey(uP3.getName())) {
                if (uP2.Wy() != uP4.Wy()) {
                    this.bbK.remove(string);
                } else {
                    this.bbK.put(string, new afy(afB2));
                }
            } else if (uP2.Wy() == uP4.Wy()) {
                this.bbK.put(string, new afy(afB2));
            }
        }
    }

    private String axC() {
        VF vF2 = db.minecraft.UY();
        UP uP2 = db.minecraft.UP();
        if (vF2 == null) {
            if (uP2 == null) {
                return "";
            }
            return uP2.getName();
        }
        List<VH> list = vF2.acT();
        if (list == null) {
            return "";
        }
        for (VH vH2 : list) {
            if (vH2.getId() == null || !db.minecraft.lT().getPlayerUUID().equals(vH2.getId())) continue;
            return vH2.getName();
        }
        return uP2 == null ? "" : uP2.getName();
    }
}

