/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.db;

public class aqt
extends aqh {
    public aqt(aqg aqg2) {
        super(aqg2);
    }

    public void a(String string, int n2, int n3, boolean bl2, float f2) {
        if (this.aWd().bNY) {
            float f3 = (float)this.cq(string) * f2;
            db.iW.aes();
            db.iW.r(f2, f2, 1.0f);
            db.minecraft.UO().c(string, ((float)n2 - f3 / 2.0f + 1.0f) / f2, (float)(n3 - 5) / f2, -1, bl2);
            db.iW.aet();
        }
    }

    public void b(String string, int n2, int n3, boolean bl2, float f2) {
        if (this.aWd().bNY) {
            db.iW.aes();
            db.iW.r(f2, f2, 1.0f);
            db.minecraft.UO().c(string, (float)n2 / f2, (float)n3 / f2, -1, bl2);
            db.iW.aet();
        }
    }

    public int cq(String string) {
        return db.minecraft.UO().cq(string);
    }

    public float f(String string, int n2, int n3) {
        float f2 = (float)n2 / (float)this.cq(string);
        float f3 = (float)n3 / 10.0f;
        return Math.min(f2, f3);
    }
}

