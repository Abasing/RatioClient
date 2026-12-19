/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vm;
import net.badlion.a.ais;
import net.badlion.a.akj;
import net.badlion.a.akk;
import net.badlion.a.akl;
import net.badlion.a.amB;
import net.badlion.a.asw;
import net.badlion.a.db;

public class j {
    private long bku;

    public void b(String string, int n2, int n3, int n4, boolean bl2) {
        int n5;
        if (!asw.isOnSkyblock()) {
            return;
        }
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (ais2.isEnabled() && ais2.craftingPatterns.isTrue() && string.equals("Craft Item") && akl.brd != akj.FREE && (n5 = akj.slotToCraftingGridIndex(n2)) >= 0) {
            int n6 = n3 + 16;
            int n7 = n4 + 16;
            if (akl.brd.isSlotInPattern(n5)) {
                if (!bl2) {
                    db.iY.f(n3, n4, n6, n7, 0x7F55FF55);
                }
            } else if (bl2) {
                db.iY.f(n3, n4, n6, n7, 0x7FFF5555);
            }
        }
    }

    public boolean a(Va va2, Vg vg2, boolean bl2, int n2, boolean bl3) {
        akj akj2;
        if (amB.getCurrentInventoryType() == amB.CRAFTING_TABLE && (akj2 = akl.brd) != akj.FREE && vg2 != null) {
            Vg[] vgArray = Vm.cT(9);
            for (int i2 = 0; i2 < akj.CRAFTING_GRID_SLOTS.size(); ++i2) {
                int n3 = akj.CRAFTING_GRID_SLOTS.get(i2);
                vgArray[i2] = va2.cJ(n3);
            }
            akk akk2 = akj2.checkAgainstGrid(vgArray);
            if (bl2) {
                if (akk2.aIm() && !akk2.N(vg2) && bl3) {
                    long l2 = System.currentTimeMillis();
                    if (l2 > this.bku + 400L) {
                        db.minecraft.UP().b("note.bass", 1.0f, 0.5f);
                        this.bku = l2;
                    }
                    return true;
                }
            } else if (n2 == 24 && !akk2.isSatisfied() && akl.bre) {
                long l3 = System.currentTimeMillis();
                if (l3 > this.bku + 400L) {
                    db.minecraft.UP().b("note.bass", 1.0f, 0.5f);
                    this.bku = l3;
                }
                return true;
            }
        }
        return false;
    }
}

