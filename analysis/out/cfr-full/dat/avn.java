/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bms
 *  bnj
 *  com.ibm.icu.text.ArabicShaping
 *  com.ibm.icu.text.Bidi
 *  jy
 *  org.apache.commons.io.IOUtils
 *  org.lwjgl.opengl.GL11
 */
import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.badlion.a.aCN;
import net.badlion.a.aOW;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aT;
import net.badlion.clientcommon.util.h;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class avn
implements bnj {
    private static final jy[] c = new jy[256];
    public int[] d;
    public float[] d = new float[0];
    public int a = 9;
    public Random b = new Random();
    public byte[] e = new byte[65536];
    private int[] f = new int[32];
    public final jy g;
    private final bmj h;
    public float i;
    public float j;
    public boolean k;
    private boolean l;
    private float m;
    private float n;
    private float o;
    private float p;
    private int q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private boolean v;
    public float offsetBold = 1.0f;
    public boolean rendering3D = false;
    private boolean cantUseBidi;

    public avn(avh avh2, jy jy2, bmj bmj2, boolean bl2) {
        this.g = jy2;
        this.h = bmj2;
        this.k = bl2;
        for (int i2 = 0; i2 < 32; ++i2) {
            int n2 = (i2 >> 3 & 1) * 85;
            int n3 = (i2 >> 2 & 1) * 170 + n2;
            int n4 = (i2 >> 1 & 1) * 170 + n2;
            int n5 = (i2 >> 0 & 1) * 170 + n2;
            if (i2 == 6) {
                n3 += 85;
            }
            if (avh2.e) {
                int n6 = (n3 * 30 + n4 * 59 + n5 * 11) / 100;
                int n7 = (n3 * 30 + n4 * 70) / 100;
                int n8 = (n3 * 30 + n5 * 70) / 100;
                n3 = n6;
                n4 = n7;
                n5 = n8;
            }
            if (i2 >= 16) {
                n3 /= 4;
                n4 /= 4;
                n5 /= 4;
            }
            this.f[i2] = (n3 & 0xFF) << 16 | (n4 & 0xFF) << 8 | n5 & 0xFF;
        }
        this.d();
    }

    public void a(bni bni2) {
        this.c();
        db.jn.clearCache();
    }

    private void c() {
        aT aT2;
        try {
            aT2 = ave.A().Q().getResourceImage(this.g).readImageData();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        int n2 = aT2.getWidth();
        int n3 = aT2.getHeight();
        int[] nArray = aT2.bBL();
        int n4 = n3 / 16;
        int n5 = n2 / 16;
        int n6 = 1;
        float f2 = 8.0f / (float)n5;
        for (int i2 = 0; i2 < 256; ++i2) {
            int n7;
            int n8 = i2 % 16;
            int n9 = i2 / 16;
            if (i2 == 32) {
                this.d[i2] = 3 + n6;
            }
            for (n7 = n5 - 1; n7 >= 0; --n7) {
                int n10 = n8 * n5 + n7;
                boolean bl2 = true;
                for (int i3 = 0; i3 < n4 && bl2; ++i3) {
                    int n11 = (n9 * n5 + i3) * n2;
                    if ((nArray[n10 + n11] >> 24 & 0xFF) == 0) continue;
                    bl2 = false;
                }
                if (!bl2) break;
            }
            this.d[i2] = (int)(0.5 + (double)((float)(++n7) * f2)) + n6;
        }
    }

    private void d() {
        InputStream inputStream = null;
        try {
            inputStream = ave.A().Q().a(new jy("font/glyph_sizes.bin")).b();
            inputStream.read(this.e);
        }
        catch (IOException iOException) {
            try {
                throw new RuntimeException(iOException);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(inputStream);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((InputStream)inputStream);
    }

    private float a(char c2, boolean bl2) {
        if (c2 == ' ') {
            return 4.0f;
        }
        int n2 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(c2);
        return n2 != -1 && (!this.k || net.badlion.clientcommon.util.h.cCx) ? this.a(n2, bl2) : this.b(c2, bl2);
    }

    private float a(int n2, boolean bl2) {
        boolean bl3;
        int n3 = n2 % 16 * 8;
        int n4 = n2 / 16 * 8;
        boolean bl4 = bl3 = bl2;
        if (db.minecraft.UO().ace()) {
            db.minecraft.UO().abZ();
        } else {
            this.h.a(this.g);
        }
        int n5 = db.minecraft.UO().ace() && n2 <= 126 ? net.badlion.clientcommon.util.h.k((char)n2) : this.d[n2];
        float f2 = (float)n5 - 0.01f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)((float)n3 / 128.0f), (float)((float)n4 / 128.0f));
        GL11.glVertex3f((float)(this.i + (float)bl3), (float)this.j, (float)0.0f);
        GL11.glTexCoord2f((float)((float)n3 / 128.0f), (float)(((float)n4 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(this.i - (float)bl3), (float)(this.j + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)(((float)n3 + f2 - 1.0f) / 128.0f), (float)((float)n4 / 128.0f));
        GL11.glVertex3f((float)(this.i + f2 - 1.0f + (float)bl3), (float)this.j, (float)0.0f);
        GL11.glTexCoord2f((float)(((float)n3 + f2 - 1.0f) / 128.0f), (float)(((float)n4 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(this.i + f2 - 1.0f - (float)bl3), (float)(this.j + 7.99f), (float)0.0f);
        GL11.glEnd();
        return n5;
    }

    private jy a(int n2) {
        if (c[n2] == null) {
            avn.c[n2] = new jy(String.format("textures/font/unicode_page_%02x.png", n2));
        }
        return c[n2];
    }

    public void b(int n2) {
        this.h.a(this.a(n2));
    }

    private float b(char c2, boolean bl2) {
        return db.badlionFontRenderer.renderUnicodeCharDefaultFontRenderer(c2, bl2);
    }

    public int a(String string, float f2, float f3, int n2) {
        return this.a(string, f2, f3, n2, true);
    }

    public int a(String string, int n2, int n3, int n4) {
        return this.a(string, (float)n2, (float)n3, n4, false);
    }

    public int a(String string, float f2, float f3, int n2, boolean bl2) {
        int n3 = db.customFontManager.drawMCString(f2, f3, string, n2);
        if (n3 != -1) {
            return n3;
        }
        bfl.d();
        this.e();
        if (bl2) {
            n3 = this.b(string, f2 + 1.0f, f3 + 1.0f, n2, true);
            this.e();
            n3 = Math.max(n3, this.b(string, f2, f3, n2, false));
        } else {
            n3 = this.b(string, f2, f3, n2, false);
        }
        return n3;
    }

    private String c(String string) {
        if (this.cantUseBidi) {
            return string;
        }
        try {
            Bidi bidi = new Bidi(new ArabicShaping(8).shape(string), 127);
            bidi.setReorderingMode(0);
            return bidi.writeReordered(2);
        }
        catch (Throwable throwable) {
            this.cantUseBidi = true;
            return string;
        }
    }

    private void e() {
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
    }

    public void a(String string, boolean bl2) {
        K k2 = ais.bhm;
        Map<Integer, Pair<aCN, Integer>> map = null;
        boolean bl3 = false;
        if (k2.boY) {
            map = k2.n(string, true);
        }
        db.iW.adZ();
        for (int i2 = 0; i2 < string.length(); ++i2) {
            bfd bfd2;
            bfx bfx2;
            boolean bl4;
            Pair<aCN, Integer> pair;
            U u2;
            int n2;
            char c2;
            if (k2.boY && i2 == k2.bpb) {
                bl3 = false;
                W.a(k2.boZ);
            }
            if ((c2 = string.charAt(i2)) == '\u00a7' && i2 + 1 < string.length()) {
                n2 = "0123456789abcdefklmnor".indexOf(Character.toLowerCase(string.charAt(i2 + 1)));
                if (n2 < 16) {
                    int n3;
                    this.r = false;
                    this.s = false;
                    this.v = false;
                    this.u = false;
                    this.t = false;
                    if (n2 < 0 || n2 > 15) {
                        n2 = 15;
                    }
                    if (bl2) {
                        n2 += 16;
                    }
                    this.q = n3 = this.f[n2];
                    k2.boZ = u2 = new U(n3 >> 16, n3 >> 8 & 0xFF, n3 & 0xFF, (int)(this.p * 255.0f));
                    W.a(u2);
                } else if (n2 == 16) {
                    this.r = true;
                } else if (n2 == 17) {
                    this.s = true;
                } else if (n2 == 18) {
                    this.v = true;
                } else if (n2 == 19) {
                    this.u = true;
                } else if (n2 == 20) {
                    this.t = true;
                } else if (n2 == 21) {
                    this.r = false;
                    this.s = false;
                    this.v = false;
                    this.u = false;
                    this.t = false;
                    bfl.c(this.m, this.n, this.o, this.p);
                }
                ++i2;
                continue;
            }
            if (map != null && (pair = map.get(i2)) != null) {
                aCN aCN2;
                k2.bpa = aCN2 = pair.getA();
                k2.bpb = pair.getB();
                if (aCN2.bqU() == aCN.a.CHROMA) {
                    bl3 = true;
                } else {
                    u2 = new U(aCN2.Ay());
                    if (bl2) {
                        u2.set(u2.getRed() / 4, u2.getGreen() / 4, u2.getBlue() / 4, u2.getAlpha());
                    }
                    W.a(u2);
                }
            }
            if (aOW.cUI != null || bl3) {
                aCN aCN3 = aOW.cUI;
                if (bl3 && aOW.cUI == null && k2.bpa != null) {
                    aOW.cUI = k2.bpa;
                }
                U u3 = new U();
                if (aOW.cUI.bqU() == aCN.a.GRADIENT) {
                    u3.set(aOW.cUI.Y(i2, string.length() - 1));
                } else {
                    u3.set(W.getChromaColor(aOW.cUI.brd(), (int)this.i, (int)this.j));
                }
                if (bl2) {
                    u3.set(u3.getRed() / 4, u3.getGreen() / 4, u3.getBlue() / 4, u3.getAlpha());
                }
                W.a(u3);
                aOW.cUI = aCN3;
            }
            n2 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(c2);
            if (this.r && n2 != -1) {
                char c3;
                int n4 = this.a(c2);
                while (n4 != this.a(c3 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".charAt(n2 = this.b.nextInt("\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".length())))) {
                }
                c2 = c3;
            }
            float f2 = this.k ? 0.5f : 1.0f;
            boolean bl5 = bl4 = (c2 == '\u0000' || n2 == -1 || this.k) && bl2;
            if (bl4) {
                this.i -= f2;
                this.j -= f2;
            }
            float f3 = this.a(c2, this.t);
            if (bl4) {
                this.i += f2;
                this.j += f2;
            }
            if (this.s) {
                this.i += f2;
                if (bl4) {
                    this.i -= f2;
                    this.j -= f2;
                }
                this.a(c2, this.t);
                this.i -= f2;
                if (bl4) {
                    this.i += f2;
                    this.j += f2;
                }
                f3 += 1.0f;
            }
            if (this.v) {
                bfx2 = bfx.a();
                bfd2 = bfx2.c();
                bfl.x();
                bfd2.a(7, bms.e);
                bfd2.b((double)this.i, (double)(this.j + (float)(this.a / 2)), 0.0).d();
                bfd2.b((double)(this.i + f3), (double)(this.j + (float)(this.a / 2)), 0.0).d();
                bfd2.b((double)(this.i + f3), (double)(this.j + (float)(this.a / 2) - 1.0f), 0.0).d();
                bfd2.b((double)this.i, (double)(this.j + (float)(this.a / 2) - 1.0f), 0.0).d();
                bfx2.b();
                bfl.w();
            }
            if (this.u) {
                bfx2 = bfx.a();
                bfd2 = bfx2.c();
                bfl.x();
                bfd2.a(7, bms.e);
                int n5 = this.u ? -1 : 0;
                bfd2.b((double)(this.i + (float)n5), (double)(this.j + (float)this.a), 0.0).d();
                bfd2.b((double)(this.i + f3), (double)(this.j + (float)this.a), 0.0).d();
                bfd2.b((double)(this.i + f3), (double)(this.j + (float)this.a - 1.0f), 0.0).d();
                bfd2.b((double)(this.i + (float)n5), (double)(this.j + (float)this.a - 1.0f), 0.0).d();
                bfx2.b();
                bfl.w();
            }
            this.i += (float)((int)f3);
        }
        db.iW.aea();
    }

    private int a(String string, int n2, int n3, int n4, int n5, boolean bl2) {
        if (this.l) {
            int n6 = this.a(this.c(string));
            n2 = n2 + n4 - n6;
        }
        return this.b(string, n2, n3, n5, bl2);
    }

    private int b(String string, float f2, float f3, int n2, boolean bl2) {
        if (string == null) {
            return 0;
        }
        if (this.l) {
            string = this.c(string);
        }
        if ((n2 & 0xFC000000) == 0) {
            n2 |= 0xFF000000;
        }
        if (bl2) {
            n2 = (n2 & 0xFCFCFC) >> 2 | n2 & 0xFF000000;
        }
        this.m = (float)(n2 >> 16 & 0xFF) / 255.0f;
        this.n = (float)(n2 >> 8 & 0xFF) / 255.0f;
        this.o = (float)(n2 & 0xFF) / 255.0f;
        this.p = (float)(n2 >> 24 & 0xFF) / 255.0f;
        bfl.c(this.m, this.n, this.o, this.p);
        this.i = f2;
        this.j = f3;
        if (bl2 && this.rendering3D) {
            db.iW.s(0.0f, 0.0f, 0.01f);
        }
        this.a(string, bl2);
        if (bl2 && this.rendering3D) {
            db.iW.s(0.0f, 0.0f, -0.01f);
        }
        return (int)this.i;
    }

    public int a(String string) {
        int n2 = db.customFontManager.getMCStringWidth(string);
        if (n2 != -1) {
            return n2;
        }
        if (string == null) {
            return 0;
        }
        n2 = 0;
        boolean bl2 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            int n3 = this.a(c2);
            if (n3 < 0 && i2 < string.length() - 1) {
                if ((c2 = string.charAt(++i2)) != 'l' && c2 != 'L') {
                    if (c2 == 'r' || c2 == 'R') {
                        bl2 = false;
                    }
                } else {
                    bl2 = true;
                }
                n3 = 0;
            }
            n2 += n3;
            if (!bl2 || n3 <= 0) continue;
            ++n2;
        }
        return n2;
    }

    public int a(char c2) {
        return db.badlionFontRenderer.getCharWidthDefaultFontRendererInt(c2);
    }

    public String a(String string, int n2) {
        return this.a(string, n2, false);
    }

    public String a(String string, int n2, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        int n3 = 0;
        int n4 = bl2 ? string.length() - 1 : 0;
        int n5 = bl2 ? -1 : 1;
        boolean bl3 = false;
        boolean bl4 = false;
        for (int i2 = n4; i2 >= 0 && i2 < string.length() && n3 < n2; i2 += n5) {
            char c2 = string.charAt(i2);
            int n6 = this.a(c2);
            if (bl3) {
                bl3 = false;
                if (c2 != 'l' && c2 != 'L') {
                    if (c2 == 'r' || c2 == 'R') {
                        bl4 = false;
                    }
                } else {
                    bl4 = true;
                }
            } else if (n6 < 0) {
                bl3 = true;
            } else {
                n3 += n6;
                if (bl4) {
                    ++n3;
                }
            }
            if (n3 > n2) break;
            if (bl2) {
                stringBuilder.insert(0, c2);
                continue;
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    private String d(String string) {
        while (string != null && string.endsWith("\n")) {
            string = string.substring(0, string.length() - 1);
        }
        return string;
    }

    public void a(String string, int n2, int n3, int n4, int n5) {
        this.e();
        this.q = n5;
        string = this.d(string);
        this.a(string, n2, n3, n4, false);
    }

    private void a(String string, int n2, int n3, int n4, boolean bl2) {
        for (String string2 : this.c(string, n4)) {
            this.a(string2, n2, n3, n4, this.q, bl2);
            n3 += this.a;
        }
    }

    public int b(String string, int n2) {
        return this.a * this.c(string, n2).size();
    }

    public void a(boolean bl2) {
        this.k = bl2;
    }

    public boolean a() {
        return this.k;
    }

    public void b(boolean bl2) {
        this.l = bl2;
    }

    public List<String> c(String string, int n2) {
        return Arrays.asList(this.d(string, n2).split("\n"));
    }

    String d(String string, int n2) {
        int n3 = this.e(string, n2);
        if (string.length() <= n3) {
            return string;
        }
        String string2 = string.substring(0, n3);
        char c2 = string.charAt(n3);
        boolean bl2 = c2 == ' ' || c2 == '\n';
        String string3 = avn.b(string2) + string.substring(n3 + (bl2 ? 1 : 0));
        return string2 + "\n" + this.d(string3, n2);
    }

    private int e(String string, int n2) {
        int n3;
        int n4 = string.length();
        int n5 = 0;
        int n6 = -1;
        boolean bl2 = false;
        for (n3 = 0; n3 < n4; ++n3) {
            char c2 = string.charAt(n3);
            switch (c2) {
                case '\n': {
                    --n3;
                    break;
                }
                case ' ': {
                    n6 = n3;
                }
                default: {
                    n5 += this.a(c2);
                    if (!bl2) break;
                    ++n5;
                    break;
                }
                case '\u00a7': {
                    char c3;
                    if (n3 >= n4 - 1) break;
                    if ((c3 = string.charAt(++n3)) != 'l' && c3 != 'L') {
                        if (c3 != 'r' && c3 != 'R' && !avn.c(c3)) break;
                        bl2 = false;
                        break;
                    }
                    bl2 = true;
                }
            }
            if (c2 == '\n') {
                n6 = ++n3;
                break;
            }
            if (n5 > n2) break;
        }
        return n3 != n4 && n6 != -1 && n6 < n3 ? n6 : n3;
    }

    private static boolean c(char c2) {
        return c2 >= '0' && c2 <= '9' || c2 >= 'a' && c2 <= 'f' || c2 >= 'A' && c2 <= 'F';
    }

    private static boolean d(char c2) {
        return c2 >= 'k' && c2 <= 'o' || c2 >= 'K' && c2 <= 'O' || c2 == 'r' || c2 == 'R';
    }

    public static String b(String string) {
        String string2 = "";
        int n2 = -1;
        int n3 = string.length();
        while ((n2 = string.indexOf(167, n2 + 1)) != -1) {
            if (n2 >= n3 - 1) continue;
            char c2 = string.charAt(n2 + 1);
            if (avn.c(c2)) {
                string2 = "\u00a7" + c2;
                continue;
            }
            if (!avn.d(c2)) continue;
            string2 = string2 + "\u00a7" + c2;
        }
        return string2;
    }

    public boolean b() {
        return this.l;
    }

    public int b(char c2) {
        return this.f["0123456789abcdef".indexOf(c2)];
    }
}

