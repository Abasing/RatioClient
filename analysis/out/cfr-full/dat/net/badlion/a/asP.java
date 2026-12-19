/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Optional;
import net.badlion.a.UI;
import net.badlion.a.UX;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.asB;
import net.badlion.a.db;
import org.jetbrains.annotations.NotNull;

public class asp {
    @NotNull
    public static Vg a(Vl vl2, int n2, String string, boolean bl2) {
        Vg vg2 = db.minecraft.UW().a(vl2, 1, n2);
        if (string != null) {
            vg2.dR(string);
        }
        if (bl2) {
            vg2.k("protection", 1);
        }
        return vg2;
    }

    @NotNull
    public static Vg a(UX uX2, int n2, String string, boolean bl2) {
        if (uX2 == UX.TRAPDOOR && db.getInstance().fr().is1_14AndUp()) {
            uX2 = UX.OAK_TRAPDOOR;
        }
        Vg vg2 = db.minecraft.UW().a(uX2, 1, n2);
        if (string != null) {
            vg2.dR(string);
        }
        if (bl2) {
            vg2.k("protection", 1);
        }
        return vg2;
    }

    @NotNull
    public static Vg i(String string, String string2, String string3) {
        Vg vg2 = db.getInstance().fr().is1_14AndUp() ? db.minecraft.UW().b(UX.PLAYER_HEAD) : db.minecraft.UW().a(Vl.SKULL, 1, 3);
        VN vN2 = db.minecraft.Vp().adw();
        VN vN3 = db.minecraft.Vp().adw();
        VN vN4 = db.minecraft.Vp().adw();
        VO vO2 = db.minecraft.Vp().adx();
        VN vN5 = db.minecraft.Vp().adw();
        if (db.getInstance().fr().is1_20_6AndUp()) {
            vg2.l(string2, asB.ke(string3));
        } else {
            vN5.setString("Value", asB.ke(string3));
            vO2.g(vN5);
            vN4.a("textures", vO2);
            vN3.a("Properties", vN4);
            if (db.getInstance().fr().is1_16AndUp()) {
                vN3.b("Id", asp.ka(string2));
            } else {
                vN3.setString("Id", string2);
            }
            vN2.a("SkullOwner", vN3);
            vg2.e(vN2);
        }
        if (string != null) {
            vg2.dR(string);
        }
        return vg2;
    }

    public static String X(UI uI2) {
        Vg vg2 = uI2.XB();
        if (vg2 == null || !vg2.kC().aad()) {
            return null;
        }
        VN vN2 = vg2.aaN();
        if (vN2 == null) {
            return null;
        }
        VN vN3 = vN2.en("SkullOwner");
        if (vN3 == null) {
            return null;
        }
        VN vN4 = vN3.en("Properties");
        if (vN4 == null) {
            return null;
        }
        VO vO2 = vN4.n("textures", 10);
        if (vO2 == null) {
            return null;
        }
        return vO2.cY(0).getString("Value");
    }

    public static int[] ka(String string) {
        String string2 = string.replace("-", "");
        int[] nArray = new int[4];
        for (int i2 = 0; i2 < 4; ++i2) {
            int n2;
            String string3 = string2.substring(i2 * 8, i2 * 8 + 8);
            nArray[i2] = n2 = (int)Long.parseLong(string3, 16);
        }
        return nArray;
    }

    @NotNull
    public static Vg c(String string, String string2, int n2) {
        Vg vg2 = asp.a(Vl.ENCHANTED_BOOK, 0, string, false);
        VN vN2 = db.minecraft.Vp().adw();
        VN vN3 = db.minecraft.Vp().adw();
        VN vN4 = db.minecraft.Vp().adw();
        vN4.setString(string2, Integer.toString(n2));
        vN3.a("enchantments", vN4);
        vg2.e(vN2);
        return vg2;
    }

    @NotNull
    public static Vg a(String string, int n2, String string2) {
        Vg vg2;
        if (db.getInstance().fr().is1_14AndUp()) {
            vg2 = asp.a(Vl.SPLASH_POTION, 0, string, false);
            VN vN2 = null;
            if (vg2.aaM()) {
                vN2 = vg2.aaN();
            }
            if (vN2 == null) {
                vN2 = db.jd.abO();
            }
            vN2.setString("Potion", string2);
            vg2.e(vN2);
        } else {
            vg2 = asp.a(Vl.POTION, n2, string, false);
        }
        return vg2;
    }

    public static String ad(@NotNull Vg vg2) {
        Optional<VN> optional;
        if (vg2.isEmpty()) {
            return null;
        }
        if (vg2.aaM() && (optional = vg2.aaO()).isPresent()) {
            return optional.get().getString("id");
        }
        return null;
    }

    public static boolean ae(Vg vg2) {
        String string = asp.ad(vg2);
        if (string == null) {
            return false;
        }
        return string.equals("POWER_TALISMAN") || string.equals("POWER_RING") || string.equals("POWER_ARTIFACT");
    }
}

