/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.aqy;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cb;
import org.lwjgl.opengl.GL11;

public class aqz
extends aqh {
    private static final aqy bOL = new aqy(-5000, -5000, 0, 0);

    public aqz(aqg aqg2) {
        super(aqg2);
    }

    public void w(int n2, int n3, int n4, int n5) {
        if (this.aWd().bNW == null) {
            this.x(n2, n3, n4, n5);
            return;
        }
        aqy aqy2 = this.aWd().bNW;
        this.aWd().bNW = aqy2.a(new aqy(n2, n3, n4, n5));
        if (this.aWd().bNW.w < 0 || this.aWd().bNW.h < 0) {
            this.aWd().bNW = bOL;
        }
        this.aWF();
    }

    public void x(int n2, int n3, int n4, int n5) {
        this.aWd().bNW = new aqy(n2, n3, n4, n5);
        this.aWF();
    }

    private void aWF() {
        if (this.aWi().aWB() > 0 || this.aWd().bNW == null) {
            GL11.glDisable((int)3089);
            return;
        }
        aqy aqy2 = this.aWd().bNW;
        GL11.glEnable((int)3089);
        GL11.glScissor((int)((int)((double)(aqy2.x * cb.bCT()) * this.aWd().bOa)), (int)((int)(((double)db.minecraft.UI() / ((double)cb.bCT() * this.aWd().bOb) - (double)aqy2.y - (double)aqy2.h) * (double)cb.bCT() * this.aWd().bOb)), (int)((int)((double)(aqy2.w * cb.bCT()) * this.aWd().bOa)), (int)((int)((double)(aqy2.h * cb.bCT()) * this.aWd().bOb)));
    }

    public void update() {
        this.aWF();
    }

    public boolean by(int n2, int n3) {
        if (this.aWd().bNW == null) {
            return true;
        }
        return this.aWd().bNW.contains(n2, n3);
    }

    public boolean G(int n2, int n3, int n4, int n5) {
        if (!this.aWd().bNZ) {
            return false;
        }
        int n6 = 0;
        int n7 = 0;
        int n8 = (int)((double)db.minecraft.UH() / ((double)cb.bCT() * this.aWd().bOa));
        int n9 = (int)((double)db.minecraft.UI() / ((double)cb.bCT() * this.aWd().bOb));
        if (this.aWd().bNW != null) {
            n6 = this.aWd().bNW.x;
            n7 = this.aWd().bNW.y;
            n8 = this.aWd().bNW.w;
            n9 = this.aWd().bNW.h;
        }
        return n2 + n4 < n6 || n3 + n5 < n7 || n2 > n6 + n8 || n3 > n7 + n9;
    }
}

