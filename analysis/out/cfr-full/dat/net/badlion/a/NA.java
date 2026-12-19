/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.KN;
import net.badlion.a.ML;
import net.badlion.a.MN;
import net.badlion.a.MO;
import net.badlion.a.MP;
import net.badlion.a.MW;
import net.badlion.a.Nb;
import net.badlion.a.XG;
import net.badlion.a.Xl;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.ab;

public class Na {
    private final KN customFontManager;
    private Xl qE = ab.bBa();
    private float azy;
    private float azz;
    private float[] azF;
    private float azG;
    private float azH;
    private float azI;
    private float azJ;
    private float azK;
    private int azL = 0;
    private int azM;
    private int aAg;
    private boolean azN;
    private float[] azO;
    private int azP;
    private int azQ;
    private final List<a> azR;

    public Na(KN kN2, MP mP2, float f2, Xl xl2, float f3, float f4, aCN aCN2, boolean bl2) {
        this.customFontManager = kN2;
        this.azR = new ArrayList<a>();
        this.azN = false;
        this.a(mP2, f2, xl2, f3, f4, aCN2, true, bl2);
    }

    private boolean PD() {
        aF.a a2 = aF.cFW.bzy();
        if (a2 == null) {
            return false;
        }
        float f2 = a2.bBy().m00();
        float f3 = a2.bBy().m11();
        float f4 = a2.bBy().m30();
        float f5 = a2.bBy().m31();
        float f6 = a2.bBy().m32();
        boolean bl2 = false;
        if (this.azG != f2) {
            this.azG = f2;
            bl2 = true;
        }
        if (this.azH != f3) {
            this.azH = f3;
            bl2 = true;
        }
        if (this.azI != f4) {
            this.azI = f4;
            bl2 = true;
        }
        if (this.azJ != f5) {
            this.azJ = f5;
            bl2 = true;
        }
        if (this.azK != f6) {
            this.azK = f6;
            bl2 = true;
        }
        return bl2;
    }

    public boolean a(MP mP2, float f2, Xl xl2, float f3, float f4, aCN aCN2, boolean bl2, boolean bl3) {
        boolean bl4 = this.PD();
        f3 = Math.round(f3);
        f4 = Math.round(f4);
        int n2 = W.c(aCN2.Ay());
        if (aCN2.bqV() || this.azy != f3 || this.azz != f4 || bl4 || bl2 || this.aAg != n2 || !this.qE.equals(xl2)) {
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            this.aAg = n2;
            this.qE = xl2;
            this.azL = 0;
            this.azM = 0;
            for (Xl.a a2 : xl2) {
                n7 = a2.text.codePointCount(0, a2.text.length());
                for (n5 = 0; n5 < n7; n5 += Character.charCount(n6)) {
                    n6 = a2.text.codePointAt(n5);
                    if (n6 == 167 && n5 < n7 - 1) {
                        n4 = a2.text.codePointAt(n5 + 1);
                        n5 += Character.charCount(n4);
                        continue;
                    }
                    if (n6 == 32) continue;
                    ++this.azL;
                }
            }
            int n8 = this.azL * 36;
            this.azF = new float[n8];
            this.azR.clear();
            this.azy = f3;
            this.azz = f4;
            boolean bl5 = false;
            n7 = 0;
            n5 = n2;
            n6 = 0;
            n4 = 0;
            MW mW2 = MW.azS;
            MW mW3 = MW.azS;
            ArrayList<MW> arrayList = new ArrayList<MW>();
            int n9 = 0;
            int n10 = 0;
            float f5 = Math.max((float)XG.cx(this.azH * 2.0f) / 2.0f, 1.0f);
            float f6 = f5 * (float)MN.ayR;
            float f7 = mP2.a(f6, MO.ASCENT);
            MP.a a3 = mP2.bJ(f6);
            float f8 = f2 /= f5;
            int n11 = 0;
            int n12 = xl2.ajp().length();
            for (Object object : xl2) {
                n3 = ((Xl.a)object).text.codePointCount(0, ((Xl.a)object).text.length());
                String string = ((Xl.a)object).text.toLowerCase(Locale.ROOT);
                int n13 = 0;
                while (n13 < n3) {
                    float f9;
                    float f10;
                    int n14 = ((Xl.a)object).text.codePointAt(n13);
                    if (aCN2.bqU() != aCN.a.GRADIENT && n14 == 167 && n13 < n3 - 1) {
                        int n15 = string.codePointAt(n13 + 1);
                        int n16 = "0123456789abcdefklmnor".indexOf(n15);
                        if (n16 != -1) {
                            if (n16 < 16) {
                                if (mW2 != MW.azS) {
                                    mW2.setColor(n5);
                                    arrayList.add(mW2);
                                    mW2 = MW.azS;
                                }
                                if (mW3 != MW.azS) {
                                    mW3.setColor(n5);
                                    arrayList.add(mW3);
                                    mW3 = MW.azS;
                                }
                                n5 = this.customFontManager.Lv()[n16];
                                n6 = 0;
                                n4 = 0;
                                bl5 = false;
                                n7 = 0;
                            } else if (n16 == 16) {
                                bl5 = true;
                            } else if (n16 == 17) {
                                n7 |= 1;
                            } else if (n16 == 18) {
                                n4 = 1;
                            } else if (n16 == 19) {
                                n6 = 1;
                            } else if (n16 == 20) {
                                n7 |= 2;
                            } else {
                                if (mW2 != MW.azS) {
                                    mW2.setColor(n5);
                                    arrayList.add(mW2);
                                    mW2 = MW.azS;
                                }
                                if (mW3 != MW.azS) {
                                    mW3.setColor(n5);
                                    arrayList.add(mW3);
                                    mW3 = MW.azS;
                                }
                                n6 = 0;
                                n4 = 0;
                                bl5 = false;
                                n7 = 0;
                                n5 = n2;
                            }
                        }
                        n13 += Character.charCount(n15) + Character.charCount(n14);
                        continue;
                    }
                    ML mL2 = mP2.d(n14, n7, f6);
                    float f11 = mL2.Ps().getAdvance();
                    if (bl5) {
                        mL2 = mP2.e(n14, n7, f6);
                        this.azN = true;
                    }
                    if (n14 != 32) {
                        mP2.a(mL2);
                        int n17 = n5;
                        if (aCN2.bqU() == aCN.a.GRADIENT) {
                            n17 = aCN2.Y(n11++, n12 - 1);
                        }
                        if (!mL2.isEmpty()) {
                            int n18 = n9 * 36;
                            int n19 = mL2.Ps().PU();
                            int n20 = mL2.Ps().PV();
                            f10 = (float)(n10 + mL2.Ps().PW()) * f8 - 1.0f;
                            f9 = ((float)(-mL2.Ps().PX()) + f7) * f8 - 2.0f;
                            int n21 = mP2.Px().getSize();
                            float f12 = mL2.Pt() / (float)n21;
                            float f13 = (mL2.Pt() + (float)n19) / (float)n21;
                            float f14 = mL2.Pu() / (float)n21;
                            float f15 = (mL2.Pu() + (float)n20) / (float)n21;
                            float f16 = (float)(n17 >> 16 & 0xFF) / 255.0f;
                            float f17 = (float)(n17 >> 8 & 0xFF) / 255.0f;
                            float f18 = (float)(n17 & 0xFF) / 255.0f;
                            this.azF[n18++] = this.azI + (this.azy + f10) * this.azG;
                            this.azF[n18++] = this.azJ + (this.azz + f9) * this.azH;
                            this.azF[n18++] = this.azK;
                            this.azF[n18++] = f12;
                            this.azF[n18++] = f14;
                            this.azF[n18++] = f16;
                            this.azF[n18++] = f17;
                            this.azF[n18++] = f18;
                            this.azF[n18++] = 1.0f;
                            this.azF[n18++] = this.azI + (this.azy + f10) * this.azG;
                            this.azF[n18++] = this.azJ + (this.azz + f9 + (float)n20 * f8) * this.azH;
                            this.azF[n18++] = this.azK;
                            this.azF[n18++] = f12;
                            this.azF[n18++] = f15;
                            this.azF[n18++] = f16;
                            this.azF[n18++] = f17;
                            this.azF[n18++] = f18;
                            this.azF[n18++] = 1.0f;
                            this.azF[n18++] = this.azI + (this.azy + f10 + (float)n19 * f8) * this.azG;
                            this.azF[n18++] = this.azJ + (this.azz + f9 + (float)n20 * f8) * this.azH;
                            this.azF[n18++] = this.azK;
                            this.azF[n18++] = f13;
                            this.azF[n18++] = f15;
                            this.azF[n18++] = f16;
                            this.azF[n18++] = f17;
                            this.azF[n18++] = f18;
                            this.azF[n18++] = 1.0f;
                            this.azF[n18++] = this.azI + (this.azy + f10 + (float)n19 * f8) * this.azG;
                            this.azF[n18++] = this.azJ + (this.azz + f9) * this.azH;
                            this.azF[n18++] = this.azK;
                            this.azF[n18++] = f13;
                            this.azF[n18++] = f14;
                            this.azF[n18++] = f16;
                            this.azF[n18++] = f17;
                            this.azF[n18++] = f18;
                            this.azF[n18] = 1.0f;
                            ++n9;
                        } else {
                            ++this.azM;
                            char[] cArray = new char[4];
                            int n22 = 0;
                            if (bl5) {
                                cArray[0] = 167;
                                cArray[1] = 107;
                                n22 += 2;
                            }
                            n22 += Character.toChars(n14, cArray, n22);
                            String string2 = new String(cArray, 0, n22);
                            this.azR.add(new a(string2, f3 + (float)n10 * f8, f4, n17, null));
                            f11 = (float)db.minecraft.UO().cq(string2) / f8;
                        }
                    }
                    if (n6 != 0) {
                        if (mW2 != MW.azS) {
                            mW2.bK(f11 * f8);
                        } else {
                            float f19 = a3.PC();
                            float f20 = a3.getUnderlineThickness();
                            if (f20 > 0.0f) {
                                f20 = Math.max(1.0f, f20);
                                float f21 = this.azz + (f7 - f19 - f20 * 0.5f) * f8 - 2.0f;
                                float f22 = f21 + f20 * f8;
                                f10 = this.azy + (float)n10 * f8 - 1.0f;
                                f9 = f10 + f11 * f8;
                                mW2 = new MW(f21, f22, f10, f9);
                            }
                        }
                    }
                    if (n4 != 0) {
                        if (mW3 != MW.azS) {
                            mW3.bK(f11 * f8);
                        } else {
                            float f23 = (float)a3.PA() * 0.5f;
                            float f24 = a3.getUnderlineThickness();
                            if (f24 > 0.0f) {
                                f24 = Math.max(1.0f, f24);
                                float f25 = this.azz + (f7 - f23 - f24 * 0.5f) * f8 - 2.0f;
                                float f26 = f25 + f24 * f8;
                                f10 = this.azy + (float)n10 * f8 - 1.0f;
                                f9 = f10 + f11 * f8;
                                mW3 = new MW(f25, f26, f10, f9);
                            }
                        }
                    }
                    n10 = (int)((float)n10 + f11);
                    n13 += Character.charCount(n14);
                }
                if (mW2 != MW.azS) {
                    mW2.setColor(n5);
                    arrayList.add(mW2);
                }
                if (mW3 == MW.azS) continue;
                mW3.setColor(n5);
                arrayList.add(mW3);
            }
            this.azP = arrayList.size();
            n8 = this.azP * 36;
            this.azO = new float[n8];
            this.azQ = 0;
            int n23 = 0;
            if (!arrayList.isEmpty()) {
                Object object;
                object = mP2.Py();
                n3 = mP2.Px().getSize();
                for (MW mW4 : arrayList) {
                    if (mW4.a(this.customFontManager, (ML)object, null, this.azO, n23, this.azI, this.azJ, this.azK, this.azG, this.azH, n3)) {
                        ++n23;
                        continue;
                    }
                    ++this.azQ;
                }
            }
            return true;
        }
        return false;
    }

    public boolean PI() {
        return this.azN;
    }

    public int PE() {
        return this.azL - this.azM;
    }

    public float[] PF() {
        return this.azF;
    }

    public int PG() {
        return this.azP - this.azQ;
    }

    public float[] PH() {
        return this.azO;
    }

    public void aq(int n2, int n3) {
        int n4;
        int n5;
        if (this.azF != null) {
            n5 = this.azF.length;
            for (n4 = 0; n4 < n5; ++n4) {
                if (n4 % 9 != 3 && n4 % 9 != 4) continue;
                this.azF[n4] = this.azF[n4] * (float)n2 / (float)n3;
            }
        }
        if (this.azO != null) {
            n5 = this.azO.length;
            for (n4 = 0; n4 < n5; ++n4) {
                if (n4 % 9 != 3 && n4 % 9 != 4) continue;
                this.azO[n4] = this.azO[n4] * (float)n2 / (float)n3;
            }
        }
    }

    public void PJ() {
        if (this.azR.isEmpty()) {
            return;
        }
        db.iW.aes();
        db.iW.s(this.azI, this.azJ, this.azK);
        db.iW.r(this.azG, this.azH, 1.0f);
        for (a a2 : this.azR) {
            a2.render();
        }
        db.iW.aet();
    }

    private static class a {
        private final String string;
        private final float x;
        private final float y;
        private final int color;

        private a(String string, float f2, float f3, int n2) {
            this.string = string;
            this.x = f2;
            this.y = f3;
            this.color = n2;
        }

        private void render() {
            db.iW.aes();
            db.iW.s(this.x, this.y, 0.0f);
            db.minecraft.UO().c(this.string, 0.0f, 0.0f, this.color, false);
            db.iW.aet();
        }

        /* synthetic */ a(String string, float f2, float f3, int n2, Nb nb2) {
            this(string, f2, f3, n2);
        }
    }
}

