/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.aki;
import net.badlion.a.akj;
import net.badlion.a.akm;
import net.badlion.a.db;

public class akl {
    public static final int sH = 32;
    private static final int MARGIN = 2;
    public static akj brd = akj.FREE;
    public static boolean bre = true;
    private final int x;
    private final int y;
    private final aki brf;

    public akl(int n2, int n3) {
        this.x = n2;
        this.y = n3;
        int n4 = n3 - 2 - 8;
        this.brf = new aki(n2, n4, 8, LC.b("Block crafting incomplete patterns (recommended)", new Object[0]), bre);
        this.brf.a(new akm(this));
    }

    public void aIn() {
        bre = true;
    }

    public void RH() {
        db.iW.adX();
        db.iW.adZ();
        db.minecraft.UM().q(akj.ICONS);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        for (akj akj2 : akj.values()) {
            int n2 = this.ft(akj2.getIndex());
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iY.b(this.x, this.y + n2, 0.0f, n2, 32, 32, 256.0f, 256.0f);
            if (akj2 == brd) continue;
            db.iW.color(1.0f, 1.0f, 1.0f, 0.5f);
            db.iY.b(this.x, this.y + n2, 33.0f, 0.0f, 32, 32, 256.0f, 256.0f);
        }
        db.iW.aea();
        db.iW.adY();
        this.brf.RH();
    }

    public void mouseClicked(int n2, int n3, int n4) {
        this.brf.ad(n2, n3, n4);
        if (n4 != 0 || n2 < this.x || n2 > this.x + 32 || n3 < this.y || n3 > this.y + akj.values().length * 34) {
            return;
        }
        for (akj akj2 : akj.values()) {
            int n5 = this.ft(akj2.getIndex());
            if (n3 <= this.y + n5 || n3 >= this.y + n5 + 32 || brd == akj2) continue;
            db.minecraft.UP().b("gui.button.press", 1.0f, 1.0f);
            brd = akj2;
        }
        aki.bqW = true;
    }

    private int ft(int n2) {
        return n2 * 34;
    }
}

