/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.MT;
import net.badlion.a.Yl;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.db;

@aBN
public class Jm
implements Cloneable {
    private aCN textColor;
    private boolean textShadow;
    private int fontSize;
    private MT guiFont;
    private boolean minecraftRendering;

    public Jm() {
        this(new aCN(-1));
    }

    public Jm(int n2) {
        this(n2, (MT)null);
    }

    public Jm(int n2, MT mT2) {
        this(new aCN(-1), mT2, n2);
    }

    public Jm(int n2, aCN aCN2) {
        this(aCN2, null, n2);
    }

    public Jm(aCN aCN2) {
        this(aCN2, null);
    }

    public Jm(aCN aCN2, int n2) {
        this(aCN2, null, n2);
    }

    public Jm(aCN aCN2, int n2, boolean bl2) {
        this(aCN2, bl2, n2, null);
    }

    public Jm(aCN aCN2, MT mT2) {
        this(aCN2, mT2, 18);
    }

    public Jm(aCN aCN2, MT mT2, int n2) {
        this(aCN2, false, n2, mT2);
    }

    public Jm(aCN aCN2, boolean bl2, int n2, MT mT2) {
        this.textColor = aCN2;
        this.textShadow = bl2;
        this.fontSize = n2;
        this.guiFont = mT2;
    }

    public aCN getTextColor() {
        return this.textColor;
    }

    public void p(aCN aCN2) {
        this.textColor = aCN2;
    }

    public boolean Jg() {
        return this.textShadow;
    }

    public float Jh() {
        return this.fontSize;
    }

    public float Ji() {
        return (float)this.fontSize * db.getInstance().fu().hy().getScaleFactor();
    }

    public Jm by(int n2) {
        this.fontSize = n2;
        return this;
    }

    public void b(MT mT2) {
        this.guiFont = mT2;
    }

    public MT Jj() {
        return this.guiFont != null ? this.guiFont : Jm.Jn();
    }

    public void cR(boolean bl2) {
        this.textShadow = bl2;
    }

    public Jm Jk() {
        this.minecraftRendering = true;
        return this;
    }

    public boolean Jl() {
        return this.minecraftRendering;
    }

    public Jm Jm() {
        Jm jm2 = new Jm(this.textColor == null ? null : this.textColor.brk(), this.textShadow, this.fontSize, this.guiFont);
        if (this.minecraftRendering) {
            jm2.Jk();
        }
        return jm2;
    }

    private static MT Jn() {
        Yl yl2 = db.getInstance().getActiveModProfile();
        return yl2 != null ? yl2.getBetterframesConfig().getDefaultFont() : MT.ROBOTO_REGULAR;
    }

    public Jm Jo() {
        try {
            return this.Jm();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new RuntimeException(cloneNotSupportedException);
        }
    }

    public /* synthetic */ Object clone() {
        return this.Jm();
    }
}

