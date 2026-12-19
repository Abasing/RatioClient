/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.util;

import com.google.common.base.Predicate;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.badlion.a.WI;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.bO;
import net.badlion.clientcommon.util.cb;
import net.badlion.clientcommon.util.x;

public abstract class h {
    private static final WJ cCm = db.jd.dY("blc/font/badlion-font-0.png");
    private static final WJ cCn = db.jd.dY("blc/font/badlion-font-1.png");
    private static final WJ cCo = db.jd.dY("blc/font/badlion-font-2.png");
    private static final WJ cCp = db.jd.dY("blc/font/badlion-font-data-0.json");
    private static final WJ cCq = db.jd.dY("blc/font/badlion-font-data-1.json");
    private static final WJ cCr = db.jd.dY("blc/font/badlion-font-data-2.json");
    private static final aCN cCs = new aCN(-1);
    private static final aCN cCt = new aCN(0);
    private static final Set<Integer> cCu = new HashSet<Integer>();
    public static final String cCv = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000";
    private static final float[] cCw = new float[]{6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 4.0f, 6.0f, 7.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 4.0f, 2.0f, 5.0f, 6.0f, 6.0f, 6.0f, 6.0f, 3.0f, 5.0f, 5.0f, 5.0f, 6.0f, 2.0f, 6.0f, 2.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 2.0f, 2.0f, 5.0f, 6.0f, 5.0f, 6.0f, 7.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 4.0f, 6.0f, 6.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 5.0f, 6.0f, 6.0f, 2.0f, 6.0f, 5.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 5.0f, 2.0f, 5.0f, 7.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 4.0f, 6.0f, 6.0f, 3.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 7.0f, 6.0f, 6.0f, 6.0f, 2.0f, 6.0f, 6.0f, 8.0f, 9.0f, 9.0f, 6.0f, 6.0f, 6.0f, 8.0f, 8.0f, 6.0f, 8.0f, 8.0f, 8.0f, 8.0f, 8.0f, 6.0f, 6.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 9.0f, 6.0f, 9.0f, 9.0f, 9.0f, 5.0f, 9.0f, 9.0f, 8.0f, 7.0f, 7.0f, 8.0f, 7.0f, 8.0f, 8.0f, 8.0f, 7.0f, 8.0f, 8.0f, 7.0f, 9.0f, 9.0f, 6.0f, 7.0f, 7.0f, 7.0f, 7.0f, 7.0f, 9.0f, 6.0f, 7.0f, 8.0f, 7.0f, 6.0f, 6.0f, 9.0f, 7.0f, 6.0f, 7.0f, 1.0f};
    public static boolean cCx;
    protected final int fontSize = 128;
    private Map<Integer, Integer> cCy;
    private Map<Integer, Integer> cCz;
    private Map<Integer, Integer> cCA;
    private final int[] cCB = new int[32];
    public Random aBD = new Random();

    public h() {
        Throwable throwable;
        BufferedReader bufferedReader;
        ParameterizedType parameterizedType = bO.a(HashMap.class, new Type[]{Integer.class, Integer.class});
        try {
            bufferedReader = x.j(db.minecraft.UN().o(cCp).getInputStream());
            throwable = null;
            try {
                this.cCy = (Map)db.iQ.fromJson((Reader)bufferedReader, (Type)parameterizedType);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        try {
            bufferedReader = x.j(db.minecraft.UN().o(cCq).getInputStream());
            throwable = null;
            try {
                this.cCz = (Map)db.iQ.fromJson((Reader)bufferedReader, (Type)parameterizedType);
            }
            catch (Throwable throwable4) {
                throwable = throwable4;
                throw throwable4;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable5) {
                            throwable.addSuppressed(throwable5);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        try {
            bufferedReader = x.j(db.minecraft.UN().o(cCr).getInputStream());
            throwable = null;
            try {
                this.cCA = (Map)db.iQ.fromJson((Reader)bufferedReader, (Type)parameterizedType);
            }
            catch (Throwable throwable6) {
                throwable = throwable6;
                throw throwable6;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable7) {
                            throwable.addSuppressed(throwable7);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        for (int i2 = 0; i2 < 32; ++i2) {
            int n2 = (i2 >> 3 & 1) * 85;
            int n3 = (i2 >> 2 & 1) * 170 + n2;
            int n4 = (i2 >> 1 & 1) * 170 + n2;
            int n5 = (i2 & 1) * 170 + n2;
            if (i2 == 6) {
                n3 += 85;
            }
            if (i2 >= 16) {
                n3 /= 4;
                n4 /= 4;
                n5 /= 4;
            }
            this.cCB[i2] = (n3 & 0xFF) << 16 | (n4 & 0xFF) << 8 | n5 & 0xFF;
        }
    }

    public static int ib(int n2) {
        int n3 = cCv.indexOf(n2);
        if (db.getInstance().fr().is1_14AndUp() && (n2 > 127 && db.getInstance().fr().is1_16AndUp() || n2 < 33 || n2 > 126 && n2 < 156 || n2 > 156 && n2 < 159 || n2 > 159 && n2 < 166 || n2 > 167 && n2 < 170 || n2 > 170 && n2 < 174 || n2 > 223 && n2 < 237 || n2 == 239 || n2 == 250)) {
            return -1;
        }
        return n3;
    }

    private Map<Integer, Integer> a(a a2, boolean bl2) {
        switch (a2) {
            case HEADER: {
                if (bl2) {
                    db.jl.a(cCm);
                } else {
                    db.minecraft.UM().q(cCm);
                }
                return this.cCy;
            }
            case TITLE: {
                if (bl2) {
                    db.jl.a(cCn);
                } else {
                    db.minecraft.UM().q(cCn);
                }
                return this.cCz;
            }
            case TEXT: {
                if (bl2) {
                    db.jl.a(cCo);
                } else {
                    db.minecraft.UM().q(cCo);
                }
                return this.cCA;
            }
        }
        return null;
    }

    private void b(a a2, boolean bl2) {
        switch (a2) {
            case HEADER: {
                if (bl2) {
                    db.jl.a(cCm);
                    break;
                }
                db.minecraft.UM().q(cCm);
                break;
            }
            case TITLE: {
                if (bl2) {
                    db.jl.a(cCn);
                    break;
                }
                db.minecraft.UM().q(cCn);
                break;
            }
            case TEXT: {
                if (bl2) {
                    db.jl.a(cCo);
                    break;
                }
                db.minecraft.UM().q(cCo);
            }
        }
        if (db.getInstance().fr().is1_15AndUp()) {
            db.iW.adT();
            db.iW.adZ();
        }
    }

    private void a(float f2, float f3, String string, float f4, a a2, boolean bl2, boolean bl3, boolean bl4) {
        if (bl4) {
            this.a(f2 + 0.7f, f3 + 0.7f, string, f4, a2, bl2, 0, false, bl3 ? cCt : cCs, false, false, false, false, false, true);
        }
        this.a(f2, f3, string, f4, a2, bl2, 0, false, bl3 ? cCt : cCs, false, false, false, false, false, false);
    }

    private void a(float f2, float f3, String string, float f4, a a2, boolean bl2, int n2, boolean bl3, aCN aCN2) {
        this.a(f2, f3, string, f4, a2, bl2, n2, bl3, aCN2, false, false, false, false, false, false);
    }

    protected float a(float f2, float f3, Xl xl2, float f4, a a2, boolean bl2, int n2, boolean bl3, boolean bl4, aCN aCN2) {
        if (aCN2 == null) {
            aCN2 = new aCN(-1);
        }
        aCN aCN3 = aCN2;
        for (Xl.a a3 : xl2) {
            float f5;
            Xu xu2 = a3.aNY;
            aCN aCN4 = xu2 == null || xu2.getColor() == -1 ? aCN3 : new aCN(xu2.getColor() | 0xFF000000);
            if (xu2 == null) {
                if (bl4) {
                    this.a(f2, f3, a3.text, f4, a2, bl2, n2, bl3, aCN4, false, false, false, false, false, true);
                }
                f5 = this.a(f2, f3, a3.text, f4, a2, bl2, n2, bl3, aCN4, false, false, false, false, false, false);
            } else {
                if (bl4) {
                    this.a(f2 + 0.7f, f3 + 0.7f, a3.text, f4, a2, bl2, n2, bl3, aCN4, xu2.isBold(), xu2.isItalic(), xu2.ajP(), xu2.ajQ(), xu2.ajR(), true);
                }
                f5 = this.a(f2, f3, a3.text, f4, a2, bl2, n2, bl3, aCN4, xu2.isBold(), xu2.isItalic(), xu2.ajP(), xu2.ajQ(), xu2.ajR(), false);
            }
            f2 = f5;
        }
        return f2;
    }

    protected float a(float f2, float f3, String string, float f4, a a2, boolean bl2, int n2, boolean bl3, aCN aCN2, boolean bl4, boolean bl5, boolean bl6, boolean bl7, boolean bl8, boolean bl9) {
        db.iW.aem();
        Map<Integer, Integer> map = this.a(a2, bl2);
        if (map == null) {
            return f2;
        }
        int n3 = 0;
        float f5 = aCN2.getAlpha();
        db.iW.adT();
        db.iW.adZ();
        if (aCN2 != cCs && aCN2 != cCt) {
            U u2 = aCN2.Ay();
            if (bl9) {
                n3 = u2.getAlpha() << 24 | u2.getRed() / 4 << 16 | u2.getGreen() / 4 << 8 | u2.getBlue() / 4;
                db.iW.color((float)u2.getRed() / 1023.0f, (float)u2.getGreen() / 1023.0f, (float)u2.getBlue() / 1023.0f, f5);
            } else {
                n3 = u2.getAlpha() << 24 | u2.getRed() << 16 | u2.getGreen() << 8 | u2.getBlue();
                db.iW.color((float)u2.getRed() / 255.0f, (float)u2.getGreen() / 255.0f, (float)u2.getBlue() / 255.0f, f5);
            }
        }
        boolean bl10 = false;
        boolean bl11 = false;
        if (db.minecraft.UO().acf()) {
            string = db.minecraft.UO().dZ(string);
        }
        float f6 = f2;
        int n4 = string.length();
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5;
            double d2;
            Integer n6;
            int n7;
            int n8;
            char c2 = string.charAt(i2);
            if (c2 == '\u00a7' && i2 + 1 < string.length()) {
                n8 = "0123456789abcdefklmnor".indexOf(string.toLowerCase(Locale.ROOT).charAt(i2 + 1));
                if (n8 < 16) {
                    bl8 = false;
                    bl4 = false;
                    bl7 = false;
                    bl6 = false;
                    bl5 = false;
                    if (n8 < 0) continue;
                    int n9 = n8;
                    bl11 = true;
                    n3 = this.cCB[n9];
                    if (bl9) {
                        db.iW.color((float)(n3 >> 16) / 1023.0f, (float)(n3 >> 8 & 0xFF) / 1023.0f, (float)(n3 & 0xFF) / 1023.0f, f5);
                        continue;
                    }
                    db.iW.color((float)(n3 >> 16) / 255.0f, (float)(n3 >> 8 & 0xFF) / 255.0f, (float)(n3 & 0xFF) / 255.0f, f5);
                    continue;
                }
                if (n8 == 16) {
                    bl8 = true;
                    continue;
                }
                if (n8 == 17) {
                    bl4 = true;
                    continue;
                }
                if (n8 == 18) {
                    bl7 = true;
                    continue;
                }
                if (n8 == 19) {
                    bl6 = true;
                    continue;
                }
                if (n8 == 20) {
                    bl5 = true;
                    continue;
                }
                bl8 = false;
                bl4 = false;
                bl7 = false;
                bl6 = false;
                bl5 = false;
                bl11 = false;
                U u3 = aCN2.Ay();
                if (bl9) {
                    db.iW.color((float)u3.getRed() / 1023.0f, (float)u3.getGreen() / 1023.0f, (float)u3.getBlue() / 1023.0f, f5);
                    continue;
                }
                db.iW.color((float)u3.getRed() / 255.0f, (float)u3.getGreen() / 255.0f, (float)u3.getBlue() / 255.0f, f5);
                continue;
            }
            if (!bl11 && aCN2.bqU() == aCN.a.CHROMA) {
                W.bindHexColorRGBA(W.getChromaColor(aCN2.brd(), (int)f6, (int)f3));
            }
            n8 = cCv.indexOf(c2);
            if (bl8 && n8 != -1) {
                char c3;
                int n10 = this.a(c2, a2);
                while (n10 < (n7 = this.a(c3 = cCv.charAt(n8 = this.aBD.nextInt(cCv.length())), a2)) - 2 || n10 > n7 + 2) {
                }
                c2 = c3;
            }
            if (!bl11 && aCN2.bqU() == aCN.a.CHROMA) {
                W.aeq();
            }
            if ((n6 = map.get(c2)) == null && c2 != ' ') {
                if (bl3) {
                    int n11 = cb.bCT();
                    float f7 = (f4 - 4.0f) / ((float)n11 * 8.0f);
                    db.iW.aes();
                    db.iW.r(n11, n11, 1.0f);
                    db.iW.r(f7, f7, 1.0f);
                    db.iW.s(f6 / f7 / (float)n11, f3 / f7 / (float)n11, 0.0f);
                    f6 += this.a(c2, false, 0.0f, 1.0f, n3) * f7 * (float)n11;
                    db.iW.aet();
                } else {
                    f6 += this.a(c2, false, f6, f3 + 2.0f, n3);
                }
                bl10 = true;
                if (bl9) {
                    db.iW.color((float)(n3 >> 16) / 1023.0f, (float)(n3 >> 8 & 0xFF) / 1023.0f, (float)(n3 & 0xFF) / 1023.0f, f5);
                    continue;
                }
                db.iW.color((float)(n3 >> 16) / 255.0f, (float)(n3 >> 8 & 0xFF) / 255.0f, (float)(n3 & 0xFF) / 255.0f, f5);
                continue;
            }
            double d3 = d2 = n6 == null ? 0.0 : (double)n6.intValue();
            if (bl10) {
                this.b(a2, bl2);
                bl10 = false;
            }
            n7 = (c2 - 32) * 128 % 2048;
            int n12 = (c2 - 32 >> 4) * 128;
            double d4 = d2 * (double)f4 / (double)this.fontSize;
            float f8 = 4.8828125E-4f;
            float f9 = 4.8828125E-4f;
            int n13 = n5 = bl5 ? 4 : 0;
            if (n2 > 0) {
                n5 = n2;
            }
            Wf wf2 = db.ja;
            wf2.a(7, Wf.a.POSITION_TEX);
            wf2.A(f6, f3 + f4, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
            wf2.A((double)f6 + d4, f3 + f4, 0.0).b(((double)n7 + d2) * (double)f8, (float)(n12 + 128) * f9).endVertex();
            wf2.A((double)f6 + d4 + (double)n5, f3, 0.0).b(((double)n7 + d2) * (double)f8, (float)n12 * f9).endVertex();
            wf2.A(f6 + (float)n5, f3, 0.0).b((float)n7 * f8, (float)n12 * f9).endVertex();
            wf2.RH();
            if (bl4) {
                wf2.a(7, Wf.a.POSITION_TEX);
                wf2.A(f6 + 0.5f, f3 + f4, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A((double)f6 + d4 + 0.5, f3 + f4, 0.0).b(((double)n7 + d2) * (double)f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A((double)f6 + d4 + 0.5 + (double)n5, f3, 0.0).b(((double)n7 + d2) * (double)f8, (float)n12 * f9).endVertex();
                wf2.A(f6 + (float)n5 + 0.5f, f3, 0.0).b((float)n7 * f8, (float)n12 * f9).endVertex();
                wf2.RH();
            }
            if (bl7) {
                db.iW.aen();
                wf2.a(7, Wf.a.POSITION_TEX);
                wf2.A(f6, f3 + f4 / 2.0f + 1.0f, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A((double)f6 + d4, f3 + f4 / 2.0f + 1.0f, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A((double)f6 + d4, f3 + f4 / 2.0f, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A(f6, f3 + f4 / 2.0f, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.RH();
                db.iW.aem();
            }
            if (bl6) {
                db.iW.aen();
                wf2.a(7, Wf.a.POSITION_TEX);
                int n14 = -1;
                wf2.A(f6 + (float)n14, (double)(f3 + f4) - 1.0, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A((double)f6 + d4, (double)(f3 + f4) - 1.0, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A((double)f6 + d4, f3 + f4 - 2.0f, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.A(f6 + (float)n14, f3 + f4 - 2.0f, 0.0).b((float)n7 * f8, (float)(n12 + 128) * f9).endVertex();
                wf2.RH();
                db.iW.aem();
            }
            f6 = (float)((double)f6 + d4);
        }
        db.iW.aea();
        return f6;
    }

    public void a(float f2, float f3, String string, float f4, a a2) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, a2, true, false, false);
    }

    public void a(float f2, float f3, Xl xl2, float f4, a a2, boolean bl2, aCN aCN2) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, xl2, f4, a2, true, 0, false, bl2, aCN2);
    }

    public void a(float f2, float f3, String string, float f4, a a2, boolean bl2, boolean bl3) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, a2, bl2, false, bl3);
    }

    public void b(float f2, float f3, String string, float f4, a a2, boolean bl2, boolean bl3, boolean bl4) {
        if (f4 == 0.0f) {
            return;
        }
        if (bl4) {
            this.a(f2 + 0.7f, f3 + 0.7f, string, f4, a2, bl2, 0, bl3, cCs, false, false, false, false, false, true);
        }
        this.a(f2, f3, string, f4, a2, bl2, 0, bl3, cCs, false, false, false, false, false, false);
    }

    public void a(float f2, float f3, String string, float f4, a a2, aCN aCN2) {
        this.a(f2, f3, string, f4, a2, aCN2, true);
    }

    public void a(float f2, float f3, String string, float f4, a a2, aCN aCN2, boolean bl2) {
        this.a(f2, f3, string, f4, a2, aCN2, bl2, false);
    }

    public void a(float f2, float f3, String string, float f4, a a2, aCN aCN2, boolean bl2, boolean bl3) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, a2, bl2, 0, bl3, aCN2);
    }

    public void b(float f2, float f3, String string, float f4, a a2, aCN aCN2) {
        this.b(f2, f3, string, f4, a2, aCN2, true, false);
    }

    public void b(float f2, float f3, String string, float f4, a a2, aCN aCN2, boolean bl2, boolean bl3) {
        if (f4 == 0.0f) {
            return;
        }
        db.iW.color(0.0f, 0.0f, 0.0f, aCN2.getAlpha());
        this.a(f2 + 1.0f, f3 + 1.0f, string, f4, a2, bl2, 0, bl3, cCs);
        this.a(f2, f3, string, f4, a2, bl2, 0, bl3, aCN2);
    }

    public void a(float f2, float f3, String string, float f4, a a2, boolean bl2) {
        this.b(f2, f3, string, f4, a2, bl2, false);
    }

    public void b(float f2, float f3, String string, float f4, a a2, boolean bl2, boolean bl3) {
        if (f4 == 0.0f) {
            return;
        }
        this.a(f2, f3, string, f4, a2, bl2, 4, false, bl3 ? cCt : cCs);
    }

    public int a(String string, a a2) {
        Map<Integer, Integer> map = this.a(a2);
        if (map != null) {
            int n2 = 0;
            int n3 = string.length();
            for (int i2 = 0; i2 < n3; ++i2) {
                char c2 = string.charAt(i2);
                Integer n4 = map.get(c2);
                if (n4 != null) {
                    n2 += n4.intValue();
                    continue;
                }
                int n5 = cCv.indexOf(c2);
                if (n5 != -1) continue;
                n2 += this.a(c2, 12.0f);
            }
            return n2;
        }
        return 0;
    }

    public int a(char c2, a a2) {
        Integer n2;
        Map<Integer, Integer> map = this.a(a2);
        if (map == null || (n2 = map.get(c2)) == null) {
            int n3 = cCv.indexOf(c2);
            if (n3 == -1) {
                return this.a(c2, 12.0f);
            }
            return 0;
        }
        return n2;
    }

    public int a(String string, float f2, a a2) {
        return (int)this.a(string, f2, a2, false);
    }

    public double a(String string, float f2, a a2, boolean bl2) {
        if (string == null || f2 == 0.0f) {
            return 0.0;
        }
        Map<Integer, Integer> map = this.a(a2);
        double d2 = 0.0;
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            Integer n3;
            char c2 = string.charAt(i2);
            if (c2 == '\u00a7' && i2 + 1 < string.length()) {
                ++i2;
                continue;
            }
            if (map != null && (n3 = map.get(c2)) != null) {
                double d3 = (double)((float)n3.intValue() * f2) / (double)this.fontSize;
                d2 += d3;
                continue;
            }
            int n4 = cCv.indexOf(c2);
            if (n4 != -1) continue;
            if (db.getInstance().fr().is1_14AndUp()) {
                d2 += (double)((float)this.a(c2, f2) * 3.52f * f2 / 30.0f);
                continue;
            }
            d2 += (double)this.a(c2, f2) * 0.975 + (double)1.1f;
        }
        return d2;
    }

    public double a(char c2, float f2, a a2) {
        Integer n2;
        Map<Integer, Integer> map = this.a(a2);
        if (map != null && (n2 = map.get(c2)) != null) {
            return (double)((float)n2.intValue() * f2) / (double)this.fontSize;
        }
        int n3 = cCv.indexOf(c2);
        if (n3 == -1) {
            if (db.getInstance().fr().is1_14AndUp()) {
                return (float)this.a(c2, f2) * 3.52f * f2 / 30.0f;
            }
            return (double)this.a(c2, f2) * 0.975 + (double)1.1f;
        }
        return 0.0;
    }

    private Map<Integer, Integer> a(a a2) {
        switch (a2) {
            case HEADER: {
                return this.cCy;
            }
            case TITLE: {
                return this.cCz;
            }
            case TEXT: {
                return this.cCA;
            }
        }
        return null;
    }

    public int a(int n2, String string, a a2) {
        return this.a(n2, string, a2, 6, 20);
    }

    public int a(int n2, String string, a a2, int n3, int n4) {
        for (int i2 = n4; i2 >= n3; --i2) {
            int n5 = this.a(string, (float)i2, a2);
            if (n5 > n2) continue;
            return XG.O(i2, 1, 128);
        }
        return n3;
    }

    public Pair<String, Integer> a(int n2, String string, int n3, a a2) {
        for (int i2 = string.length(); i2 >= 0; --i2) {
            String string2 = string.substring(0, i2);
            int n4 = this.a(string2, (float)n3, a2);
            if (n4 > n2) continue;
            return new Pair<String, Integer>(string2, n4);
        }
        return new Pair<String, Integer>("", 0);
    }

    protected abstract int a(char var1, float var2);

    protected abstract float a(char var1, boolean var2, float var3, float var4, int var5);

    @aBP
    public float renderUnicodeCharDefaultFontRenderer(char c2, boolean bl2) {
        return -1.0f;
    }

    @aBP
    public int getCharWidthDefaultFontRendererInt(char c2) {
        return -1;
    }

    @aBP
    public float getCharWidthDefaultFontRendererFloat(char c2) {
        return -1.0f;
    }

    public static int k(char c2) {
        if (db.getInstance().fr().is1_14AndUp()) {
            return db.minecraft.UO().h(c2);
        }
        if (c2 > '~' && c2 != ' ') {
            return db.minecraft.UO().h(c2);
        }
        return (int)cCw[c2];
    }

    public static boolean ic(int n2) {
        return cCu.contains(n2);
    }

    public static void KN() {
        cCu.clear();
        Predicate predicate = string -> string != null && string.toLowerCase(Locale.ROOT).endsWith(".json");
        for (WJ wJ2 : db.minecraft.UN().a("font", (Predicate<String>)predicate)) {
            WI wI2 = db.minecraft.UN().o(wJ2);
            if (wI2 == null || "Default".equals(wI2.air()) || "vanilla".equals(wI2.air())) continue;
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(wI2.getInputStream(), StandardCharsets.UTF_8);
                Throwable throwable = null;
                try {
                    JsonObject jsonObject;
                    JsonElement jsonElement = (JsonElement)db.iR.fromJson((Reader)inputStreamReader, JsonElement.class);
                    if (!jsonElement.isJsonObject() || !(jsonObject = jsonElement.getAsJsonObject()).has("providers")) continue;
                    JsonArray jsonArray = jsonObject.get("providers").getAsJsonArray();
                    for (JsonElement jsonElement2 : jsonArray) {
                        JsonObject jsonObject2 = jsonElement2.getAsJsonObject();
                        if (!jsonObject2.has("chars")) continue;
                        for (JsonElement jsonElement3 : jsonObject2.get("chars").getAsJsonArray()) {
                            String string2 = jsonElement3.getAsString();
                            int n2 = string2.codePointCount(0, string2.length());
                            for (int i2 = 0; i2 < n2; ++i2) {
                                int n3 = string2.codePointAt(i2);
                                cCu.add(n3);
                            }
                        }
                    }
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStreamReader == null) continue;
                    if (throwable != null) {
                        try {
                            inputStreamReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStreamReader.close();
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    public abstract float x(int var1);

    static {
        cCt.d(aCN.a.CHROMA);
        cCx = false;
    }

    public static enum a {
        HEADER,
        TITLE,
        TEXT;

    }
}

