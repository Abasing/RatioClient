/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Ww;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.Wz;
import net.badlion.a.aBS;
import net.badlion.a.db;

public class asr {
    private static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!\u00a7\\[\\]\u2764]");
    private static boolean bWT;
    private static double bWU;

    public static void update() {
        for (a a2 : asr.aSy()) {
            String string;
            if (a2.baN().startsWith("Purse: ")) {
                bWT = false;
                string = a2.baO().replace("Purse: ", "").split(" ")[0];
                try {
                    bWU = Double.parseDouble(string);
                }
                catch (NumberFormatException numberFormatException) {}
                continue;
            }
            if (!a2.baN().startsWith("Piggy: ")) continue;
            bWT = true;
            string = a2.baO().replace("Piggy: ", "").split(" ")[0];
            try {
                bWU = Long.parseLong(string);
            }
            catch (NumberFormatException numberFormatException) {}
        }
    }

    public static double baK() {
        return bWU;
    }

    public static boolean baL() {
        return bWT;
    }

    public static List<a> aSy() {
        Wy wy2;
        Wx wx2;
        ArrayList<a> arrayList = new ArrayList<a>();
        boolean bl2 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
        UP uP2 = db.minecraft.UP();
        if (uP2 != null && (wx2 = (wy2 = uP2.YV()).dr(1)) != null) {
            List<Ww> list = wy2.a(wx2);
            for (Ww ww2 : list) {
                String string = ww2.getPlayerName();
                if (string == null || string.startsWith("#")) continue;
                Wz wz2 = wy2.eq(string);
                arrayList.add(new a(wz2 == null ? string : wz2.bd(bl2 ? "" : ww2.agh()), ww2.getValue()));
            }
        }
        return arrayList;
    }

    public static class a {
        private final String bWV;
        private final String bWW;
        private final String bWX;
        private final int number;

        public a(String string, int n2) {
            this.bWV = string;
            this.bWW = WY.getTextWithoutFormattingCodes(string);
            this.bWX = ALPHA_NUMERIC_PATTERN.matcher(this.bWW).replaceAll("");
            this.number = n2;
        }

        public String baM() {
            return this.bWV;
        }

        public String baN() {
            return this.bWW;
        }

        public String baO() {
            return this.bWX;
        }

        public int getNumber() {
            return this.number;
        }
    }
}

