/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.regex.Pattern;
import net.badlion.a.ais;
import net.badlion.a.anm;
import net.badlion.a.asf;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;

public class y {
    private static final Pattern bmW = Pattern.compile("\\D");

    public static void gW(String string) {
        y.gX(string);
        y.gZ(string);
        y.gY(string);
    }

    private static void gX(String string) {
        if (string.startsWith("GOOD CATCH!")) {
            FishingData.a a2 = asf.aRT().aRP().a(ais.bhK.aOg());
            a2.fF(a2.aNY() + 1);
            if (asf.bas()) {
                FishingData.a a3 = asf.aRT().fK(true).a(ais.bhK.aOg());
                a3.fF(a3.aNY() + 1);
            }
        } else if (string.startsWith("GREAT CATCH!")) {
            FishingData.a a4 = asf.aRT().aRP().a(ais.bhK.aOg());
            a4.fG(a4.aNZ() + 1);
            if (asf.bas()) {
                FishingData.a a5 = asf.aRT().fK(true).a(ais.bhK.aOg());
                a5.fG(a5.aNZ() + 1);
            }
        }
    }

    private static void gY(String string) {
        if (string.startsWith("RARE DROP!")) {
            DwarvenMinesData dwarvenMinesData = asf.aRT().aRR();
            if (string.contains("Sorrow")) {
                dwarvenMinesData.fL(dwarvenMinesData.aOL() + 1);
                if (asf.bas()) {
                    DwarvenMinesData dwarvenMinesData2 = asf.aRT().fM(true);
                    dwarvenMinesData2.fL(dwarvenMinesData2.aOL() + 1);
                }
            } else if (string.contains("Plasma")) {
                dwarvenMinesData.fM(dwarvenMinesData.aOM() + 1);
                if (asf.bas()) {
                    DwarvenMinesData dwarvenMinesData3 = asf.aRT().fM(true);
                    dwarvenMinesData3.fM(dwarvenMinesData3.aOM() + 1);
                }
            } else if (string.contains("Volta")) {
                dwarvenMinesData.fK(dwarvenMinesData.aOK() + 1);
                if (asf.bas()) {
                    DwarvenMinesData dwarvenMinesData4 = asf.aRT().fM(true);
                    dwarvenMinesData4.fK(dwarvenMinesData4.aOK() + 1);
                }
            } else if (string.contains("Bag of Cash")) {
                dwarvenMinesData.fO(dwarvenMinesData.aOO() + 1);
                if (asf.bas()) {
                    DwarvenMinesData dwarvenMinesData5 = asf.aRT().fM(true);
                    dwarvenMinesData5.fO(dwarvenMinesData5.aOO() + 1);
                }
            } else if (string.contains("Ghostly Boots")) {
                dwarvenMinesData.fN(dwarvenMinesData.aON() + 1);
                if (asf.bas()) {
                    DwarvenMinesData dwarvenMinesData6 = asf.aRT().fM(true);
                    dwarvenMinesData6.fN(dwarvenMinesData6.aON() + 1);
                }
            }
        }
    }

    private static void gZ(String string) {
        if (!(string.startsWith("You dug out") || string.startsWith("RARE DROP! You dug out") || string.startsWith("Danger! You dug out") || string.startsWith("Yikes! You dug out") || string.startsWith("Wow! You dug out") || string.startsWith("Uh oh! You dug out") || string.startsWith("Woah! You dug out") || string.startsWith("Oi! You dug out") || string.startsWith("Good Grief! You dug out"))) {
            return;
        }
        anm anm2 = asf.aRT().aRQ();
        anm anm3 = asf.aRT().fL(true);
        if (string.contains("a Griffin Feather!")) {
            anm2.fU(anm2.aPB() + 1);
            if (asf.bas()) {
                anm3.fU(anm3.aPB() + 1);
            }
        } else if (string.contains("a Crown of Greed!")) {
            anm2.fW(anm2.aPC() + 1);
            if (asf.bas()) {
                anm3.fW(anm3.aPC() + 1);
            }
        } else if (string.contains("a Washed-up Souvenir!")) {
            anm2.fX(anm2.aPE() + 1);
            if (asf.bas()) {
                anm3.fX(anm3.aPE() + 1);
            }
        } else if (string.contains("a Minos Hunter!")) {
            anm2.fY(anm2.aPF() + 1);
            if (asf.bas()) {
                anm3.fY(anm3.aPF() + 1);
            }
        } else if (string.contains("Siamese Lynxes!")) {
            anm2.fZ(anm2.aPG() + 1);
            if (asf.bas()) {
                anm3.fZ(anm3.aPG() + 1);
            }
        } else if (string.contains("a Minotaur!")) {
            anm2.ga(anm2.aPH() + 1);
            if (asf.bas()) {
                anm3.ga(anm3.aPH() + 1);
            }
        } else if (string.contains("a Gaia Construct!")) {
            anm2.fV(anm2.aPD() + 1);
            if (asf.bas()) {
                anm3.fV(anm3.aPD() + 1);
            }
        } else if (string.contains("a Minos Champion!")) {
            anm2.gb(anm2.aPI() + 1);
            if (asf.bas()) {
                anm3.gb(anm3.aPI() + 1);
            }
        } else if (string.contains("a Minos Inquisitor!")) {
            anm2.gc(anm2.aPJ() + 1);
            if (asf.bas()) {
                anm3.gc(anm3.aPJ() + 1);
            }
        } else if (string.contains(" coins!")) {
            double d2 = Double.parseDouble(bmW.matcher(string).replaceAll(""));
            anm2.S(anm2.aPA() + d2);
            if (asf.bas()) {
                anm3.S(anm3.aPA() + d2);
            }
        }
    }
}

