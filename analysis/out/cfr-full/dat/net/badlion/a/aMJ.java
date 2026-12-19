/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.db;

public class amJ {
    private final String name;
    private final int count;

    public amJ(String string, int n2) {
        this.name = string;
        this.count = n2;
    }

    public String getName() {
        return this.name;
    }

    public int getCount() {
        return this.count;
    }

    public boolean aNS() {
        switch (this.name) {
            case "Jack o' Lantern": 
            case "Golden Carrot": {
                return false;
            }
        }
        return true;
    }

    public int aNT() {
        UP uP2 = db.minecraft.UP();
        if (uP2 == null) {
            return 0;
        }
        int n2 = 0;
        for (Vg vg2 : uP2.YF().getContents()) {
            if (vg2.isEmpty() || !WY.getTextWithoutFormattingCodes(vg2.getDisplayName()).startsWith(this.getName())) continue;
            n2 += vg2.getStackSize();
        }
        if (n2 > this.getCount()) {
            return 0;
        }
        return this.getCount() - n2;
    }
}

