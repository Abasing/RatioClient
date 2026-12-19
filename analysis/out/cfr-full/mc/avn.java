/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.ibm.icu.text.ArabicShaping
 *  com.ibm.icu.text.ArabicShapingException
 *  com.ibm.icu.text.Bidi
 *  org.apache.commons.io.IOUtils
 *  org.lwjgl.opengl.GL11
 */
import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

public class avn
implements bnj {
    private static final jy[] c = new jy[256];
    private int[] d = new int[256];
    public int a = 9;
    public Random b = new Random();
    private byte[] e = new byte[65536];
    private int[] f = new int[32];
    private final jy g;
    private final bmj h;
    private float i;
    private float j;
    private boolean k;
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

    public avn(avh avh2, jy jy2, bmj bmj2, boolean bl2) {
        this.g = jy2;
        this.h = bmj2;
        this.k = bl2;
        bmj2.a(this.g);
        for (int i2 = 0; i2 < 32; ++i2) {
            cfr_renamed_1 = (i2 >> 3 & 1) * 85;
            cfr_renamed_1 = (i2 >> 2 & 1) * 170 + cfr_renamed_1;
            cfr_renamed_1 = (i2 >> 1 & 1) * 170 + cfr_renamed_1;
            cfr_renamed_1 = (i2 >> 0 & 1) * 170 + cfr_renamed_1;
            if (i2 == 6) {
                cfr_renamed_1 += 85;
            }
            if (avh2.e) {
                cfr_renamed_1 = (cfr_renamed_1 * 30 + cfr_renamed_1 * 59 + cfr_renamed_1 * 11) / 100;
                cfr_renamed_1 = (cfr_renamed_1 * 30 + cfr_renamed_1 * 70) / 100;
                cfr_renamed_1 = (cfr_renamed_1 * 30 + cfr_renamed_1 * 70) / 100;
                cfr_renamed_1 = cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_1;
                cfr_renamed_1 = cfr_renamed_1;
            }
            if (i2 >= 16) {
                cfr_renamed_1 /= 4;
                cfr_renamed_1 /= 4;
                cfr_renamed_1 /= 4;
            }
            this.f[i2] = (cfr_renamed_1 & 0xFF) << 16 | (cfr_renamed_1 & 0xFF) << 8 | cfr_renamed_1 & 0xFF;
        }
        this.d();
    }

    @Override
    public void a(bni bni2) {
        this.c();
    }

    private void c() {
        try {
            BufferedImage bufferedImage = bml.a(ave.A().Q().a(this.g).b());
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        int n2 = bufferedImage.getWidth();
        cfr_renamed_1 = bufferedImage.getHeight();
        int[] cfr_renamed_0 = new int[n2 * cfr_renamed_1];
        bufferedImage.getRGB(0, 0, n2, cfr_renamed_1, cfr_renamed_0, 0, n2);
        cfr_renamed_1 = cfr_renamed_1 / 16;
        cfr_renamed_1 = n2 / 16;
        cfr_renamed_1 = 1;
        float cfr_renamed_2 = 8.0f / (float)cfr_renamed_1;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 256; ++cfr_renamed_1) {
            int n3;
            cfr_renamed_1 = cfr_renamed_1 % 16;
            cfr_renamed_1 = cfr_renamed_1 / 16;
            if (cfr_renamed_1 == 32) {
                this.d[cfr_renamed_1] = 3 + cfr_renamed_1;
            }
            for (n3 = cfr_renamed_1 - 1; n3 >= 0; --n3) {
                cfr_renamed_1 = cfr_renamed_1 * cfr_renamed_1 + n3;
                boolean bl2 = true;
                for (int i2 = 0; i2 < cfr_renamed_1 && bl2; ++i2) {
                    cfr_renamed_1 = (cfr_renamed_1 * cfr_renamed_1 + i2) * n2;
                    if ((cfr_renamed_0[cfr_renamed_1 + cfr_renamed_1] >> 24 & 0xFF) == 0) continue;
                    bl2 = false;
                }
                if (!bl2) break;
            }
            this.d[cfr_renamed_1] = (int)(0.5 + (double)((float)(++n3) * cfr_renamed_2)) + cfr_renamed_1;
        }
    }

    private void d() {
        InputStream inputStream = null;
        try {
            inputStream = ave.A().Q().a(new jy("font/glyph_sizes.bin")).b();
            inputStream.read(this.e);
        }
        catch (IOException cfr_renamed_0) {
            try {
                throw new RuntimeException(cfr_renamed_0);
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
        if (n2 != -1 && !this.k) {
            return this.a(n2, bl2);
        }
        return this.b(c2, bl2);
    }

    private float a(int n2, boolean bl2) {
        int n3 = n2 % 16 * 8;
        cfr_renamed_1 = n2 / 16 * 8;
        boolean cfr_renamed_0 = bl2;
        this.h.a(this.g);
        cfr_renamed_1 = this.d[n2];
        float cfr_renamed_2 = (float)cfr_renamed_1 - 0.01f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)((float)n3 / 128.0f), (float)((float)cfr_renamed_1 / 128.0f));
        GL11.glVertex3f((float)(this.i + (float)cfr_renamed_0), (float)this.j, (float)0.0f);
        GL11.glTexCoord2f((float)((float)n3 / 128.0f), (float)(((float)cfr_renamed_1 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(this.i - (float)cfr_renamed_0), (float)(this.j + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)(((float)n3 + cfr_renamed_2 - 1.0f) / 128.0f), (float)((float)cfr_renamed_1 / 128.0f));
        GL11.glVertex3f((float)(this.i + cfr_renamed_2 - 1.0f + (float)cfr_renamed_0), (float)this.j, (float)0.0f);
        GL11.glTexCoord2f((float)(((float)n3 + cfr_renamed_2 - 1.0f) / 128.0f), (float)(((float)cfr_renamed_1 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(this.i + cfr_renamed_2 - 1.0f - (float)cfr_renamed_0), (float)(this.j + 7.99f), (float)0.0f);
        GL11.glEnd();
        return cfr_renamed_1;
    }

    private jy a(int n2) {
        if (c[n2] == null) {
            avn.c[n2] = new jy(String.format("textures/font/unicode_page_%02x.png", n2));
        }
        return c[n2];
    }

    private void b(int n2) {
        this.h.a(this.a(n2));
    }

    private float b(char c2, boolean bl2) {
        if (this.e[c2] == 0) {
            return 0.0f;
        }
        int n2 = c2 / 256;
        this.b(n2);
        cfr_renamed_1 = this.e[c2] >>> 4;
        cfr_renamed_1 = this.e[c2] & 0xF;
        float cfr_renamed_0 = cfr_renamed_1;
        float cfr_renamed_2 = cfr_renamed_1 + 1;
        float cfr_renamed_4 = (float)(c2 % 16 * 16) + cfr_renamed_0;
        float cfr_renamed_5 = (c2 & 0xFF) / 16 * 16;
        float cfr_renamed_6 = cfr_renamed_2 - cfr_renamed_0 - 0.02f;
        float cfr_renamed_7 = bl2 ? 1.0f : 0.0f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)(cfr_renamed_4 / 256.0f), (float)(cfr_renamed_5 / 256.0f));
        GL11.glVertex3f((float)(this.i + cfr_renamed_7), (float)this.j, (float)0.0f);
        GL11.glTexCoord2f((float)(cfr_renamed_4 / 256.0f), (float)((cfr_renamed_5 + 15.98f) / 256.0f));
        GL11.glVertex3f((float)(this.i - cfr_renamed_7), (float)(this.j + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)((cfr_renamed_4 + cfr_renamed_6) / 256.0f), (float)(cfr_renamed_5 / 256.0f));
        GL11.glVertex3f((float)(this.i + cfr_renamed_6 / 2.0f + cfr_renamed_7), (float)this.j, (float)0.0f);
        GL11.glTexCoord2f((float)((cfr_renamed_4 + cfr_renamed_6) / 256.0f), (float)((cfr_renamed_5 + 15.98f) / 256.0f));
        GL11.glVertex3f((float)(this.i + cfr_renamed_6 / 2.0f - cfr_renamed_7), (float)(this.j + 7.99f), (float)0.0f);
        GL11.glEnd();
        return (cfr_renamed_2 - cfr_renamed_0) / 2.0f + 1.0f;
    }

    public int a(String string, float f2, float f3, int n2) {
        return this.a(string, f2, f3, n2, true);
    }

    public int a(String string, int n2, int n3, int n4) {
        return this.a(string, (float)n2, (float)n3, n4, false);
    }

    public int a(String string2, float f2, float f3, int n2, boolean bl2) {
        int cfr_renamed_0;
        bfl.d();
        this.e();
        if (bl2) {
            cfr_renamed_0 = this.b(string2, f2 + 1.0f, f3 + 1.0f, n2, true);
            cfr_renamed_0 = Math.max(cfr_renamed_0, this.b(string2, f2, f3, n2, false));
        } else {
            String string2;
            cfr_renamed_0 = this.b(string2, f2, f3, n2, false);
        }
        return cfr_renamed_0;
    }

    private String c(String string2) {
        try {
            Bidi bidi = new Bidi(new ArabicShaping(8).shape(string2), 127);
            bidi.setReorderingMode(0);
            return bidi.writeReordered(2);
        }
        catch (ArabicShapingException arabicShapingException) {
            String string2;
            return string2;
        }
    }

    private void e() {
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
    }

    private void a(String string, boolean bl2) {
        for (int i2 = 0; i2 < string.length(); ++i2) {
            bfd cfr_renamed_4;
            int cfr_renamed_0;
            char cfr_renamed_2 = string.charAt(i2);
            if (cfr_renamed_2 == '\u00a7' && i2 + 1 < string.length()) {
                cfr_renamed_0 = "0123456789abcdefklmnor".indexOf(string.toLowerCase(Locale.ENGLISH).charAt(i2 + 1));
                if (cfr_renamed_0 < 16) {
                    this.r = false;
                    this.s = false;
                    this.v = false;
                    this.u = false;
                    this.t = false;
                    if (cfr_renamed_0 < 0 || cfr_renamed_0 > 15) {
                        cfr_renamed_0 = 15;
                    }
                    if (bl2) {
                        cfr_renamed_0 += 16;
                    }
                    this.q = n2 = this.f[cfr_renamed_0];
                    bfl.c((float)(n2 >> 16) / 255.0f, (float)(n2 >> 8 & 0xFF) / 255.0f, (float)(n2 & 0xFF) / 255.0f, this.p);
                } else if (cfr_renamed_0 == 16) {
                    this.r = true;
                } else if (cfr_renamed_0 == 17) {
                    this.s = true;
                } else if (cfr_renamed_0 == 18) {
                    this.v = true;
                } else if (cfr_renamed_0 == 19) {
                    this.u = true;
                } else if (cfr_renamed_0 == 20) {
                    this.t = true;
                } else if (cfr_renamed_0 == 21) {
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
            cfr_renamed_0 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(cfr_renamed_2);
            if (this.r && cfr_renamed_0 != -1) {
                int n2 = this.a(cfr_renamed_2);
                while (n2 != this.a(cfr_renamed_1 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".charAt(cfr_renamed_0 = this.b.nextInt("\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".length())))) {
                }
                cfr_renamed_2 = cfr_renamed_1;
            }
            float f2 = this.k ? 0.5f : 1.0f;
            char c2 = cfr_renamed_1 = (cfr_renamed_2 == '\u0000' || cfr_renamed_0 == -1 || this.k) && bl2 ? (char)'\u0001' : '\u0000';
            if (cfr_renamed_1 != '\u0000') {
                this.i -= f2;
                this.j -= f2;
            }
            cfr_renamed_1 = this.a(cfr_renamed_2, this.t);
            if (cfr_renamed_1 != '\u0000') {
                this.i += f2;
                this.j += f2;
            }
            if (this.s) {
                this.i += f2;
                if (cfr_renamed_1 != '\u0000') {
                    this.i -= f2;
                    this.j -= f2;
                }
                this.a(cfr_renamed_2, this.t);
                this.i -= f2;
                if (cfr_renamed_1 != '\u0000') {
                    this.i += f2;
                    this.j += f2;
                }
                cfr_renamed_1 += 1.0f;
            }
            if (this.v) {
                bfx bfx2 = bfx.a();
                cfr_renamed_4 = bfx2.c();
                bfl.x();
                cfr_renamed_4.a(7, bms.e);
                cfr_renamed_4.b((double)this.i, (double)(this.j + (float)(this.a / 2)), 0.0).d();
                cfr_renamed_4.b((double)(this.i + cfr_renamed_1), (double)(this.j + (float)(this.a / 2)), 0.0).d();
                cfr_renamed_4.b((double)(this.i + cfr_renamed_1), (double)(this.j + (float)(this.a / 2) - 1.0f), 0.0).d();
                cfr_renamed_4.b((double)this.i, (double)(this.j + (float)(this.a / 2) - 1.0f), 0.0).d();
                bfx2.b();
                bfl.w();
            }
            if (this.u) {
                bfx2 = bfx.a();
                cfr_renamed_4 = bfx2.c();
                bfl.x();
                cfr_renamed_4.a(7, bms.e);
                int cfr_renamed_5 = this.u ? -1 : 0;
                cfr_renamed_4.b((double)(this.i + (float)cfr_renamed_5), (double)(this.j + (float)this.a), 0.0).d();
                cfr_renamed_4.b((double)(this.i + cfr_renamed_1), (double)(this.j + (float)this.a), 0.0).d();
                cfr_renamed_4.b((double)(this.i + cfr_renamed_1), (double)(this.j + (float)this.a - 1.0f), 0.0).d();
                cfr_renamed_4.b((double)(this.i + (float)cfr_renamed_5), (double)(this.j + (float)this.a - 1.0f), 0.0).d();
                bfx2.b();
                bfl.w();
            }
            this.i += (float)((int)cfr_renamed_1);
        }
    }

    private int a(String string2, int n2, int n3, int n4, int n5, boolean bl2) {
        String string2;
        if (this.l) {
            int n6 = this.a(this.c(string2));
            n2 = n2 + n4 - n6;
        }
        return this.b(string2, n2, n3, n5, bl2);
    }

    private int b(String string2, float f2, float f3, int n22, boolean bl2) {
        int n22;
        if (string2 == null) {
            return 0;
        }
        if (this.l) {
            String string2 = this.c(string2);
        }
        if ((n22 & 0xFC000000) == 0) {
            n22 |= 0xFF000000;
        }
        if (bl2) {
            n22 = (n22 & 0xFCFCFC) >> 2 | n22 & 0xFF000000;
        }
        this.m = (float)(n22 >> 16 & 0xFF) / 255.0f;
        this.n = (float)(n22 >> 8 & 0xFF) / 255.0f;
        this.o = (float)(n22 & 0xFF) / 255.0f;
        this.p = (float)(n22 >> 24 & 0xFF) / 255.0f;
        bfl.c(this.m, this.n, this.o, this.p);
        this.i = f2;
        this.j = f3;
        this.a(string2, bl2);
        return (int)this.i;
    }

    public int a(String string) {
        if (string == null) {
            return 0;
        }
        int n2 = 0;
        boolean cfr_renamed_0 = false;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < string.length(); ++cfr_renamed_1) {
            char c2 = string.charAt(cfr_renamed_1);
            int cfr_renamed_2 = this.a(c2);
            if (cfr_renamed_2 < 0 && cfr_renamed_1 < string.length() - 1) {
                if ((c2 = string.charAt(++cfr_renamed_1)) == 'l' || c2 == 'L') {
                    cfr_renamed_0 = true;
                } else if (c2 == 'r' || c2 == 'R') {
                    cfr_renamed_0 = false;
                }
                cfr_renamed_2 = 0;
            }
            n2 += cfr_renamed_2;
            if (!cfr_renamed_0 || cfr_renamed_2 <= 0) continue;
            ++n2;
        }
        return n2;
    }

    public int a(char c2) {
        if (c2 == '\u00a7') {
            return -1;
        }
        if (c2 == ' ') {
            return 4;
        }
        int n2 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(c2);
        if (c2 > '\u0000' && n2 != -1 && !this.k) {
            return this.d[n2];
        }
        if (this.e[c2] != 0) {
            cfr_renamed_1 = this.e[c2] >>> 4;
            cfr_renamed_1 = this.e[c2] & 0xF;
            if (cfr_renamed_1 > 7) {
                cfr_renamed_1 = 15;
                cfr_renamed_1 = 0;
            }
            return (++cfr_renamed_1 - cfr_renamed_1) / 2 + 1;
        }
        return 0;
    }

    public String a(String string, int n2) {
        return this.a(string, n2, false);
    }

    public String a(String string, int n2, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        int cfr_renamed_0 = 0;
        int cfr_renamed_2 = bl2 ? string.length() - 1 : 0;
        int cfr_renamed_4 = bl2 ? -1 : 1;
        boolean cfr_renamed_5 = false;
        boolean cfr_renamed_6 = false;
        for (int i2 = cfr_renamed_2; i2 >= 0 && i2 < string.length() && cfr_renamed_0 < n2; i2 += cfr_renamed_4) {
            char c2 = string.charAt(i2);
            int cfr_renamed_7 = this.a(c2);
            if (cfr_renamed_5) {
                cfr_renamed_5 = false;
                if (c2 == 'l' || c2 == 'L') {
                    cfr_renamed_6 = true;
                } else if (c2 == 'r' || c2 == 'R') {
                    cfr_renamed_6 = false;
                }
            } else if (cfr_renamed_7 < 0) {
                cfr_renamed_5 = true;
            } else {
                cfr_renamed_0 += cfr_renamed_7;
                if (cfr_renamed_6) {
                    ++cfr_renamed_0;
                }
            }
            if (cfr_renamed_0 > n2) break;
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

    public void a(String string2, int n2, int n3, int n4, int n5) {
        this.e();
        this.q = n5;
        String string2 = this.d(string2);
        this.a(string2, n2, n3, n4, false);
    }

    private void a(String string, int n2, int n3, int n4, boolean bl2) {
        List<String> list = this.c(string, n4);
        for (String string2 : list) {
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
        cfr_renamed_1 = this.e(string, n2);
        if (string.length() <= cfr_renamed_1) {
            return string;
        }
        String string2 = string.substring(0, cfr_renamed_1);
        char cfr_renamed_0 = string.charAt(cfr_renamed_1);
        boolean cfr_renamed_2 = cfr_renamed_0 == ' ' || cfr_renamed_0 == '\n';
        cfr_renamed_1 = avn.b(string2) + string.substring(cfr_renamed_1 + (cfr_renamed_2 ? 1 : 0));
        return string2 + "\n" + this.d(cfr_renamed_1, n2);
    }

    private int e(String string, int n2) {
        int cfr_renamed_2;
        cfr_renamed_1 = string.length();
        cfr_renamed_1 = 0;
        cfr_renamed_2 = -1;
        boolean cfr_renamed_0 = false;
        for (int i2 = 0; i2 < cfr_renamed_1; ++i2) {
            char c2 = string.charAt(i2);
            switch (c2) {
                case '\u00a7': {
                    char c3;
                    if (i2 >= cfr_renamed_1 - 1) break;
                    if ((c3 = string.charAt(++i2)) == 'l' || c3 == 'L') {
                        cfr_renamed_0 = true;
                        break;
                    }
                    if (c3 != 'r' && c3 != 'R' && !avn.c(c3)) break;
                    cfr_renamed_0 = false;
                    break;
                }
                case '\n': {
                    --i2;
                    break;
                }
                case ' ': {
                    cfr_renamed_2 = i2;
                }
                default: {
                    cfr_renamed_1 += this.a(c2);
                    if (!cfr_renamed_0) break;
                    ++cfr_renamed_1;
                }
            }
            if (c2 == '\n') {
                cfr_renamed_2 = ++i2;
                break;
            }
            if (cfr_renamed_1 > n2) break;
        }
        if (i2 != cfr_renamed_1 && cfr_renamed_2 != -1 && cfr_renamed_2 < i2) {
            return cfr_renamed_2;
        }
        return i2;
    }

    private static boolean c(char c2) {
        return c2 >= '0' && c2 <= '9' || c2 >= 'a' && c2 <= 'f' || c2 >= 'A' && c2 <= 'F';
    }

    private static boolean d(char c2) {
        return c2 >= 'k' && c2 <= 'o' || c2 >= 'K' && c2 <= 'O' || c2 == 'r' || c2 == 'R';
    }

    public static String b(String string) {
        String cfr_renamed_0;
        cfr_renamed_0 = "";
        int n2 = -1;
        cfr_renamed_1 = string.length();
        while ((n2 = string.indexOf(167, n2 + 1)) != -1) {
            if (n2 >= cfr_renamed_1 - 1) continue;
            char c2 = string.charAt(n2 + 1);
            if (avn.c(c2)) {
                cfr_renamed_0 = "\u00a7" + c2;
                continue;
            }
            if (!avn.d(c2)) continue;
            cfr_renamed_0 = cfr_renamed_0 + "\u00a7" + c2;
        }
        return cfr_renamed_0;
    }

    public boolean b() {
        return this.l;
    }

    public int b(char c2) {
        return this.f["0123456789abcdef".indexOf(c2)];
    }
}

