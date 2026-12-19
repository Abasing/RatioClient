/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WY;
import net.badlion.a.akj;
import net.badlion.a.db;

public class aki {
    public static boolean bqW = false;
    private static final int sH = 16;
    private final float scale;
    private final int x;
    private final int y;
    private final String text;
    private final int bqX;
    private final int size;
    private boolean value;
    private a bqY;

    aki(int n2, int n3, int n4, String string, boolean bl2) {
        this.x = n2;
        this.y = n3;
        this.scale = (float)n4 / 16.0f;
        this.text = string;
        this.bqX = db.minecraft.UO().cq(string);
        this.size = n4;
        this.value = bl2;
    }

    public void RH() {
        int n2 = Math.round((float)this.x / this.scale);
        int n3 = Math.round((float)this.y / this.scale);
        db.iW.aes();
        db.iW.r(this.scale, this.scale, 1.0f);
        WY wY2 = this.value ? WY.WHITE : WY.GRAY;
        db.minecraft.UO().c((Object)((Object)wY2) + this.text, n2 + Math.round((float)this.size * 1.5f / this.scale), n3 + this.size / 2, -1, false);
        db.iW.adX();
        db.iW.adZ();
        db.minecraft.UM().q(akj.ICONS);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.value) {
            db.iY.b(n2, n3, 49.0f, 34.0f, 16, 16, 256.0f, 256.0f);
        } else {
            db.iY.b(n2, n3, 33.0f, 34.0f, 16, 16, 256.0f, 256.0f);
        }
        db.iW.adY();
        db.iW.aet();
    }

    void ad(int n2, int n3, int n4) {
        if (n4 == 0 && n2 > this.x && n2 < this.x + this.size + this.bqX && n3 > this.y && n3 < this.y + this.size) {
            this.value = !this.value;
            db.minecraft.UP().b("gui.button.press", 1.0f, 1.0f);
            if (this.bqY != null) {
                this.bqY.fl(this.value);
            }
            bqW = true;
        }
    }

    void setValue(boolean bl2) {
        this.value = bl2;
    }

    boolean getValue() {
        return this.value;
    }

    void a(a a2) {
        this.bqY = a2;
    }

    public static interface a {
        public void fl(boolean var1);
    }
}

