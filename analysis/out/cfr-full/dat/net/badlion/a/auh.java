/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aF;

public class auh {
    public static final int cgW = 1;
    public static final int cgX = 2;
    public static final int cgY = 4;
    public static final int cgZ = 8;
    public static final int cha = 15;
    public static final int chb = 16;
    private final float[] azF;
    private final bF FQ;
    private float x;
    private float y;
    private float width;
    private float height;
    private int color;
    private int chc;
    private int chd;
    private aCN backgroundColor;
    private int che = 15;
    private boolean chf = false;

    public auh(bF bF2) {
        this.FQ = bF2;
        this.azF = new float[78];
    }

    public boolean b(float f2, float f3, float f4, float f5, aCN aCN2) {
        return this.a(f2, f3, f4, f5, aCN2, 16);
    }

    public boolean a(float f2, float f3, float f4, float f5, aCN aCN2, int n2) {
        this.che = n2 & 0xF;
        this.chf = n2 == 16;
        this.backgroundColor = aCN2;
        int n3 = aCN2.brc();
        aCN aCN3 = this.FQ.bfA();
        int n4 = aCN3.brc();
        boolean bl2 = false;
        float f6 = this.bil();
        float f7 = this.bim();
        float f8 = this.FQ.du(f4 * f6) + f6 * f2;
        float f9 = this.FQ.dv(f5 * f7) + f7 * f3;
        float f10 = f6 * f4;
        float f11 = f7 * f5;
        int n5 = this.jt();
        if (this.bik()) {
            f8 -= (float)n5;
            f9 -= (float)n5;
            f10 += (float)(n5 * 2);
            f11 += (float)(n5 * 2);
        }
        if (f8 != this.x || f9 != this.y || f10 != this.width || f11 != this.height || aCN2.bqV() || n3 != this.color || aCN3.bqV() || n4 != this.chc || n5 != this.chd) {
            bl2 = true;
            this.x = f8;
            this.y = f9;
            this.width = f10;
            this.height = f11;
            this.color = n3;
            this.chc = n4;
            this.chd = n5;
        }
        if (bl2) {
            int n6 = -2000;
            if (db.getInstance().fr().is1_20AndUp()) {
                n6 = -11000;
            }
            float f12 = (float)n6 + aF.cFW.bzy().bBy().m32();
            if (db.getInstance().fr().is1_17AndUp()) {
                f12 -= 410.0f;
            }
            int n7 = 0;
            this.azF[n7++] = this.x;
            this.azF[n7++] = this.y;
            this.azF[n7++] = f12;
            this.azF[n7++] = 0.0f;
            this.azF[n7++] = 0.0f;
            this.a(aCN2, n3, this.azF, (int)this.x, (int)this.y, n7, aCN.b.TOP_LEFT);
            this.a(aCN3, n4, this.azF, (int)this.x, (int)this.y, n7 += 4, aCN.b.TOP_LEFT);
            n7 += 4;
            this.azF[n7++] = this.x;
            this.azF[n7++] = this.y + this.height;
            this.azF[n7++] = f12;
            this.azF[n7++] = 0.0f;
            this.azF[n7++] = 1.0f;
            this.a(aCN2, n3, this.azF, (int)this.x, (int)this.y + (int)this.height, n7, aCN.b.BOTTOM_LEFT);
            this.a(aCN3, n4, this.azF, (int)this.x, (int)this.y + (int)this.height, n7 += 4, aCN.b.BOTTOM_LEFT);
            n7 += 4;
            this.azF[n7++] = this.x + this.width;
            this.azF[n7++] = this.y + this.height;
            this.azF[n7++] = f12;
            this.azF[n7++] = 1.0f;
            this.azF[n7++] = 1.0f;
            this.a(aCN2, n3, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n7, aCN.b.BOTTOM_RIGHT);
            this.a(aCN3, n4, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n7 += 4, aCN.b.BOTTOM_RIGHT);
            n7 += 4;
            this.azF[n7++] = this.x + this.width;
            this.azF[n7++] = this.y + this.height;
            this.azF[n7++] = f12;
            this.azF[n7++] = 1.0f;
            this.azF[n7++] = 1.0f;
            this.a(aCN2, n3, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n7, aCN.b.BOTTOM_RIGHT);
            this.a(aCN3, n4, this.azF, (int)this.x + (int)this.width, (int)this.y + (int)this.height, n7 += 4, aCN.b.BOTTOM_RIGHT);
            n7 += 4;
            this.azF[n7++] = this.x + this.width;
            this.azF[n7++] = this.y;
            this.azF[n7++] = f12;
            this.azF[n7++] = 1.0f;
            this.azF[n7++] = 0.0f;
            this.a(aCN2, n3, this.azF, (int)this.x + (int)this.width, (int)this.y, n7, aCN.b.TOP_RIGHT);
            this.a(aCN3, n4, this.azF, (int)this.x + (int)this.width, (int)this.y, n7 += 4, aCN.b.TOP_RIGHT);
            n7 += 4;
            this.azF[n7++] = this.x;
            this.azF[n7++] = this.y;
            this.azF[n7++] = f12;
            this.azF[n7++] = 0.0f;
            this.azF[n7++] = 0.0f;
            this.a(aCN2, n3, this.azF, (int)this.x, (int)this.y, n7, aCN.b.TOP_LEFT);
            this.a(aCN3, n4, this.azF, (int)this.x, (int)this.y, n7 += 4, aCN.b.TOP_LEFT);
        }
        return bl2;
    }

    public void aF(List<auh> list) {
        if (!this.bin()) {
            return;
        }
        if (!this.chf) {
            return;
        }
        int n2 = 15;
        int n3 = (int)this.x;
        int n4 = (int)this.width;
        int n5 = (int)this.y;
        int n6 = (int)(this.y + this.height);
        int n7 = (int)this.height;
        int n8 = n3 + n4;
        for (auh auh2 : list) {
            if (auh2 == this) continue;
            int n9 = (int)auh2.getX();
            int n10 = (int)auh2.getY();
            int n11 = (int)auh2.getWidth();
            int n12 = (int)(auh2.getY() + auh2.getHeight());
            int n13 = (int)auh2.getHeight();
            int n14 = n9 + n11;
            if (n9 == n3 && n4 == n11) {
                if (n12 == n5) {
                    n2 &= 0xFFFFFFFE;
                    n2 &= 0xFFFFFFFD;
                } else if (n6 == n10) {
                    n2 &= 0xFFFFFFF7;
                    n2 &= 0xFFFFFFFB;
                }
            }
            if (n10 != n5 || n7 != n13) continue;
            if (n9 == n8) {
                n2 &= 0xFFFFFFFD;
                n2 &= 0xFFFFFFFB;
                continue;
            }
            if (n14 != n3) continue;
            n2 &= 0xFFFFFFFE;
            n2 &= 0xFFFFFFF7;
        }
        this.che = n2;
    }

    private void a(aCN aCN2, int n2, float[] fArray, int n3, int n4, int n5, aCN.b b2) {
        if (!aCN2.isEnabled()) {
            n2 = 0;
        } else if (aCN2.bqU() == aCN.a.CHROMA) {
            n2 = aCN2.Z((float)n3 - this.x, (float)n4 - this.y);
        } else if (aCN2.bqU() == aCN.a.GRADIENT) {
            n2 = aCN2.a(b2, 0.0f, 0.0f, 150.0f, 150.0f);
        }
        fArray[n5] = (float)(n2 >> 16 & 0xFF) / 255.0f;
        fArray[n5 + 1] = (float)(n2 >> 8 & 0xFF) / 255.0f;
        fArray[n5 + 2] = (float)(n2 & 0xFF) / 255.0f;
        fArray[n5 + 3] = (float)(n2 >> 24 & 0xFF) / 255.0f;
    }

    public boolean bij() {
        return this.backgroundColor.isEnabled();
    }

    public boolean bik() {
        return this.FQ.bfA().isEnabled();
    }

    private int jt() {
        return this.FQ.jt();
    }

    public float[] PF() {
        return this.azF;
    }

    public void c(float f2, float f3, float f4, float f5, aCN aCN2) {
        db.iY.afs().a(this, f2, f3, f4, f5, aCN2);
    }

    private float bil() {
        return (float)this.FQ.getScaleX();
    }

    private float bim() {
        return (float)this.FQ.getScaleY();
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public boolean bin() {
        return this.FQ.getGraphicModeSettings().jo().booleanValue();
    }

    public int bio() {
        return this.che;
    }

    public float bip() {
        return this.chd;
    }
}

