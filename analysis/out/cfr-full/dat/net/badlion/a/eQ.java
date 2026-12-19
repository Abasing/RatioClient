/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.WJ;
import net.badlion.a.db;

public class eq {
    public WJ texture;
    public WJ po;
    public boolean pp = false;
    public boolean visible = true;
    public boolean smooth = false;
    public int color = 0xFFFFFF;
    public float alpha = 1.0f;
    public boolean pq;
    public float cH;
    public float cI;

    public void ka() {
        if (this.texture != null) {
            db.minecraft.UM().q(this.texture);
        }
    }

    public void kb() {
        if (this.po != null) {
            db.iW.dh(33988);
            db.minecraft.UM().q(this.po);
        }
    }

    public eq kc() {
        eq eq2 = new eq();
        eq2.texture = this.texture;
        eq2.pp = this.pp;
        eq2.smooth = this.smooth;
        eq2.visible = this.visible;
        eq2.color = this.color;
        eq2.alpha = this.alpha;
        return eq2;
    }

    public /* synthetic */ Object clone() {
        return this.kc();
    }
}

