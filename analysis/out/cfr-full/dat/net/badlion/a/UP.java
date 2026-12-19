/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.Uq;
import net.badlion.a.Ur;
import net.badlion.a.Wr;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.co;

public abstract class Up {
    private final boolean aKY;

    public Up(boolean bl2) {
        this.aKY = bl2;
    }

    public abstract String[] Tx();

    public boolean UB() {
        return this.aKY;
    }

    public static Up t(co<String> co2) {
        return new Uq(true, co2);
    }

    public static Up dF(String string) {
        List<String> list = db.minecraft.UO().l(string, 170);
        String[] stringArray = list.toArray(new String[0]);
        return new Ur(true, stringArray);
    }

    public void a(Wr wr2, int n2, int n3) {
        aF.glPushMatrix();
        aF.glTranslatef(0.0f, 0.0f, 400.0f);
        if (this.aKY) {
            this.b(wr2, n2, n3);
        } else {
            this.c(wr2, n2, n3);
        }
        aF.glPopMatrix();
    }

    private void b(Wr wr2, int n2, int n3) {
        int n4;
        String[] stringArray = this.Tx();
        if (stringArray == null || stringArray.length == 0) {
            return;
        }
        int n5 = 0;
        for (String string : stringArray) {
            n4 = db.minecraft.UO().cq(string);
            if (n4 <= n5) continue;
            n5 = n4;
        }
        int n6 = n2 + 12;
        int n7 = n3 - 12;
        int n8 = 5;
        if (stringArray.length > 1) {
            n8 += 2 + (stringArray.length - 1) * 10;
        }
        if (n6 + n5 > wr2.getWidth()) {
            n6 -= 28 + n5;
        }
        if (n7 + n8 + 6 > wr2.getHeight()) {
            n7 = wr2.getHeight() - n8 - 6;
        }
        int n9 = -267386864;
        db.iY.h(n6 - 3, n7 - 4, n6 + n5 + 3, n7 - 3, n9, n9);
        db.iY.h(n6 - 3, n7 + n8 + 3, n6 + n5 + 3, n7 + n8 + 4, n9, n9);
        db.iY.h(n6 - 3, n7 - 3, n6 + n5 + 3, n7 + n8 + 3, n9, n9);
        db.iY.h(n6 - 4, n7 - 3, n6 - 3, n7 + n8 + 3, n9, n9);
        db.iY.h(n6 + n5 + 3, n7 - 3, n6 + n5 + 4, n7 + n8 + 3, n9, n9);
        n4 = 0x505000FF;
        int n10 = (n4 & 0xFEFEFE) >> 1 | n4 & 0xFF000000;
        db.iY.h(n6 - 3, n7 - 3 + 1, n6 - 3 + 1, n7 + n8 + 3 - 1, n4, n10);
        db.iY.h(n6 + n5 + 2, n7 - 3 + 1, n6 + n5 + 3, n7 + n8 + 3 - 1, n4, n10);
        db.iY.h(n6 - 3, n7 - 3, n6 + n5 + 3, n7 - 3 + 1, n4, n4);
        db.iY.h(n6 - 3, n7 + n8 + 2, n6 + n5 + 3, n7 + n8 + 3, n10, n10);
        for (String string : stringArray) {
            db.minecraft.UO().c(string, n6, n7, -1, true);
            n7 += 10;
        }
    }

    private void c(Wr wr2, int n2, int n3) {
        String[] stringArray = this.Tx();
        if (stringArray == null || stringArray.length == 0) {
            return;
        }
        int n4 = wr2.getWidth() / 2;
        int n5 = wr2.getHeight() / 6 - 5;
        if (n3 <= n5 + 100) {
            n5 += 105;
        }
        if (stringArray.length > 8) {
            stringArray = Arrays.copyOf(stringArray, 8);
            stringArray[stringArray.length - 1] = stringArray[stringArray.length - 1] + "...";
        }
        int n6 = 320;
        db.iY.f(n4 -= 160, n5, n4 + 320, n5 + 100, -301989888);
        int n7 = n5 + 5;
        for (String string : stringArray) {
            int n8 = string.endsWith("!") ? -65536 : -1;
            List<String> list = db.minecraft.UO().l(string, 319);
            for (String string2 : list) {
                db.minecraft.UO().c(string2, n4 + 5, n7, n8, true);
                n7 += 11;
            }
        }
    }
}

