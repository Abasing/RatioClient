/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.aqX;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fe;

public class arc
extends aiP {
    private final transient List<Integer> bQV = new ArrayList<Integer>();

    @aiG
    private void l(fT fT2) {
        this.bQV.clear();
        if (!this.aXK()) {
            return;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        char c2 = uZ2.ZQ().charAt("What starts with: '".length());
        for (int i2 = 0; i2 < uZ2.ZR(); ++i2) {
            String string;
            Vg vg2 = uZ2.getContents().get(i2);
            if (vg2 == null || vg2.isEmpty() || vg2.getDisplayName() == null || vg2.getDisplayName().isEmpty() || (string = WY.getTextWithoutFormattingCodes(vg2.getDisplayName().toUpperCase(Locale.ROOT))).charAt(0) != c2 || vg2.aaR()) continue;
            this.bQV.add(i2);
        }
    }

    @aiG
    private void d(fe fe2) {
        if (!this.aXK()) {
            return;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        for (int n2 : this.bQV) {
            aqX.a(uZ2.cK(n2), aiP.getSkyblockAddons().terminalSolverIndicatorColor, 0);
        }
    }

    @Override
    public boolean isEnabled() {
        if (!super.isEnabled() || !this.aXK()) {
            this.bQV.clear();
            return false;
        }
        return true;
    }

    private boolean aXK() {
        return asA.bbb().filter(string -> string.startsWith("What starts with: ")).isPresent();
    }

    public boolean aUK() {
        return this.aXK();
    }
}

