/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Set;
import net.badlion.a.At;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.gI;

public class aoi
extends aiP {
    private static final char[] bDE = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};
    private final At.a bDF = () -> {
        if (!this.aRf() || !this.aax()) {
            return;
        }
        db.minecraft.UP().dP("/pc BLC 2P SOUL: " + this.aRe());
    };
    private final Set<Integer> bDG = new HashSet<Integer>();
    @aiG
    private final ajZ.a bDH = new ajZ.a().aHU().aHW().a(ake.CONTAINS, "BLC 2P SOUL: ").a((aka2, matcher) -> {
        String[] stringArray;
        this.bDG.clear();
        String string = aka2.bqz.split("BLC 2P SOUL: ")[1];
        for (String string2 : stringArray = string.split("\\|")) {
            if (string2.length() != 2) continue;
            char c2 = string2.charAt(0);
            char c3 = string2.charAt(1);
            int n2 = -1;
            int n3 = -1;
            for (int i2 = 0; i2 < bDE.length; ++i2) {
                if (c2 != bDE[i2]) continue;
                n2 = i2;
            }
            try {
                n3 = Integer.parseInt(String.valueOf(c3));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (n2 == -1 || n3 == -1) continue;
            this.bDG.add(n2 + 1 + n3 * 9);
        }
    });

    @aiG
    private void e(fT fT2) {
        if (!this.aRf()) {
            return;
        }
        if (this.aax()) {
            ais.bia.aVY().d("Send Solution To Party Chat", this.bDF);
        }
    }

    private String aRe() {
        StringBuilder stringBuilder = new StringBuilder();
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        boolean bl2 = true;
        for (int i2 = 0; i2 < 8; ++i2) {
            for (int i3 = 0; i3 < 5; ++i3) {
                Vg vg2 = uZ2.cJ(i2 + 1 + (i3 + 1) * 9);
                if (vg2.isEmpty() || !vg2.aaG() || !WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).startsWith("Button")) continue;
                if (!bl2) {
                    stringBuilder.append("|");
                }
                stringBuilder.append(bDE[i2]).append(i3 + 1);
                bl2 = false;
            }
        }
        return stringBuilder.toString();
    }

    private boolean aRf() {
        if (db.minecraft.UP() == null || db.minecraft.UP().Zb() == null || !(db.minecraft.UP().Zb() instanceof UZ)) {
            return false;
        }
        ais ais2 = aiP.getSkyblockAddons();
        if (ais2.twoPlayerEnigmaPuzzleEnabled.isFalse()) {
            return false;
        }
        String string = asA.bbb().orElse(null);
        return string != null && string.startsWith("2 Players Soul");
    }

    private boolean aax() {
        return asA.bbb().get().endsWith("Beacon");
    }

    public void a(int n2, float f2, float f3, Vg vg2) {
        ais.bij.a(n2, f2, f3, vg2);
        ais.bik.a(n2, f2, f3, vg2);
        ais.bit.a(f2, f3, n2);
        aiP.getSkyblockAddons().aDD().a(n2, f2, f3, vg2);
        aiP.getSkyblockAddons().riftWizardman4InARow.a(n2, f2, f3, vg2);
        if (vg2 == null || vg2.isEmpty() || vg2.kC() == null || !vg2.kC().aad()) {
            return;
        }
        if (!this.bDG.contains(n2)) {
            return;
        }
        if (!this.aRf() || this.aax()) {
            return;
        }
        gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new aCN(1.0f, 0.0f, 0.0f, 1.0f));
    }
}

