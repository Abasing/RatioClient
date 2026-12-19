/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ang;
import net.badlion.a.ani;
import net.badlion.a.anl;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fK;
import net.badlion.a.fT;
import net.badlion.a.gI;

public class anf
extends aiP {
    private boolean auz = false;
    private ani bAA;
    private int bAB = -1;

    @aiG
    private void c(fK fK2) {
        this.auz = true;
    }

    @aiG
    private void e(fT fT2) {
        if (!this.auz) {
            return;
        }
        this.auz = false;
        this.bAA = null;
        this.bAB = -1;
        if (db.minecraft.UP() == null || !(db.minecraft.UP().Zb() instanceof UZ)) {
            return;
        }
        if (!asw.isOnSkyblock() || aiP.getSkyblockAddons().fossilExcavatorSolverEnabled.isFalse()) {
            return;
        }
        UZ uZ2 = (UZ)db.minecraft.UP().Zb();
        String string = WY.getTextWithoutFormattingCodes(uZ2.ZQ());
        if (!"Fossil Excavator".equals(string)) {
            return;
        }
        ang ang2 = ang.al(uZ2.getContents());
        List<ani> list = ang2.aPw();
        if (list.isEmpty()) {
            return;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < 9; ++i2) {
            for (int i3 = 0; i3 < 6; ++i3) {
                if (ang2.bt(i2, i3) != anl.UNKNOWN) continue;
                int n3 = i2 + i3 * 9;
                int n4 = 0;
                for (ani ani2 : list) {
                    if (!ani2.matches(i2, i3)) continue;
                    ++n4;
                }
                if (n4 <= n2) continue;
                n2 = n4;
                this.bAB = n3;
            }
        }
        if (list.size() == 1 && ang2.aPx()) {
            this.bAA = list.get(0);
        }
    }

    public void a(int n2, float f2, float f3, Vg vg2) {
        boolean bl2;
        if (aiP.getSkyblockAddons().fossilExcavatorSolverEnabled.isFalse()) {
            return;
        }
        int n3 = n2 % 9;
        int n4 = n2 / 9;
        boolean bl3 = bl2 = this.bAB == n2;
        if (this.bAA != null) {
            bl2 = this.bAA.matches(n3, n4);
        }
        if (!bl2 || anl.from(vg2) != anl.UNKNOWN) {
            return;
        }
        gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, new aCN(this.bAA == null ? 1.0f : 0.0f, 1.0f, 0.0f, 1.0f));
    }
}

