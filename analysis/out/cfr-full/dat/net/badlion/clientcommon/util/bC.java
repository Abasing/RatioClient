/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import net.badlion.a.MT;
import net.badlion.a.WY;
import net.badlion.a.db;

public class bc
implements Iterator<String> {
    private final float agb;
    private final float cGz;
    private final String text;
    private final float azA;
    private final MT azx;
    private final boolean cGA;
    private int cGB;
    private String cGC;

    public bc(float f2, MT mT2, String string, float f3, float f4) {
        this(f2, mT2, string, f3, f4, false);
    }

    public bc(float f2, MT mT2, String string, float f3, float f4, boolean bl2) {
        this.agb = f3;
        this.cGz = f4;
        this.text = string;
        this.azA = f2;
        this.azx = mT2;
        this.cGA = bl2;
        this.cGC = "";
    }

    @Override
    public boolean hasNext() {
        return this.cGB < this.text.length();
    }

    @Override
    public String next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.bBM();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    private String bBM() {
        String string;
        boolean bl2;
        int n2;
        int n3;
        block16: {
            float f2 = this.cGz;
            int n4 = n3 = this.cGB;
            n2 = n3;
            int n5 = -1;
            int n6 = -1;
            bl2 = false;
            string = this.cGC;
            while (true) {
                if (this.cGB >= this.text.length()) {
                    n2 = this.text.length();
                    break block16;
                }
                char c2 = this.text.charAt(this.cGB);
                if (n6 != -1) {
                    if (c2 != '\u0378') {
                        ++this.cGB;
                        continue;
                    }
                    n6 = -1;
                    if ((f2 += 30.0f) <= this.agb) {
                        n4 = ++this.cGB;
                        continue;
                    }
                } else {
                    if (c2 == '\u0378') {
                        n4 = this.cGB;
                        n6 = this.cGB++;
                        continue;
                    }
                    if (c2 == '\n') break block16;
                    if (c2 == '\u00a7' && this.text.length() > this.cGB + 1) {
                        this.cGB += 2;
                        continue;
                    }
                    f2 += this.f(c2);
                }
                if (Character.isWhitespace(c2)) {
                    n4 = this.cGB + 1;
                } else if (n5 != -1) {
                    if (f2 > this.agb) {
                        if (n4 == n3) {
                            bl2 = this.d(f2, n5);
                        } else {
                            this.cGB = n4;
                        }
                        n2 = this.cGB;
                        break block16;
                    }
                } else {
                    n5 = this.cGB;
                }
                ++this.cGB;
                if (this.cGB >= this.text.length()) break;
            }
            n2 = this.text.length();
        }
        if (n2 == n3) {
            n2 = this.cGB++;
        }
        String string2 = string + this.text.substring(n3, n2) + (bl2 ? "-" : "");
        this.cGC = WY.getLastColors(string2);
        return string2;
    }

    private boolean d(float f2, int n2) {
        if (this.text.charAt(this.cGB - 1) == '\u0378') {
            return false;
        }
        f2 += this.f('-');
        boolean bl2 = false;
        while (this.cGB > n2) {
            if (this.bBN()) {
                --this.cGB;
            } else {
                if (bl2) break;
                if ((f2 -= this.f(this.text.charAt(this.cGB))) <= this.agb) {
                    bl2 = true;
                }
            }
            --this.cGB;
        }
        ++this.cGB;
        return true;
    }

    private boolean bBN() {
        if (this.cGB == 0) {
            return false;
        }
        return this.text.charAt(this.cGB - 1) == '\u00a7';
    }

    private float f(char c2) {
        if (this.cGA) {
            int n2 = db.minecraft.UO().h(c2);
            float f2 = db.minecraft.UO().abU();
            int n3 = Math.round(this.azA / f2);
            return n2 * n3;
        }
        return db.customFontManager.a(this.azx, this.azA, c2);
    }
}

