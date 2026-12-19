/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bmo
 *  bmp
 *  bnz
 *  boa
 *  c
 *  com.google.common.collect.Lists
 *  e
 *  jy
 */
import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.clientcommon.hooks.o;

public class bmi {
    private final String j;
    protected List<int[][]> a = Lists.newArrayList();
    protected int[][] b;
    private boa k;
    protected boolean c;
    protected int d;
    protected int e;
    protected int f;
    protected int g;
    private float l;
    private float m;
    private float n;
    private float o;
    protected int h;
    protected int i;
    private static String p = "builtin/clock";
    private static String q = "builtin/compass";

    public bmi(String string) {
        this.j = string;
    }

    protected static bmi a(jy jy2) {
        String string = jy2.toString();
        return p.equals(string) ? new bmo(string) : (q.equals(string) ? new bmp(string) : new bmi(string));
    }

    public static void a(String string) {
        p = string;
    }

    public static void b(String string) {
        q = string;
    }

    public void a(int n2, int n3, int n4, int n5, boolean bl2) {
        this.d = n4;
        this.e = n5;
        this.c = bl2;
        float f2 = (float)((double)0.01f / (double)n2);
        float f3 = (float)((double)0.01f / (double)n3);
        this.l = (float)n4 / (float)((double)n2) + f2;
        this.m = (float)(n4 + this.f) / (float)((double)n2) - f2;
        this.n = (float)n5 / (float)n3 + f3;
        this.o = (float)(n5 + this.g) / (float)n3 - f3;
    }

    public void a(bmi bmi2) {
        this.d = bmi2.d;
        this.e = bmi2.e;
        this.f = bmi2.f;
        this.g = bmi2.g;
        this.c = bmi2.c;
        this.l = bmi2.l;
        this.m = bmi2.m;
        this.n = bmi2.n;
        this.o = bmi2.o;
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return this.g;
    }

    public float e() {
        return this.l;
    }

    public float f() {
        return this.m;
    }

    public float a(double d2) {
        float f2 = this.m - this.l;
        return this.l + f2 * (float)d2 / 16.0f;
    }

    public float g() {
        return this.n;
    }

    public float h() {
        return this.o;
    }

    public float b(double d2) {
        float f2 = this.o - this.n;
        return this.n + f2 * ((float)d2 / 16.0f);
    }

    public String i() {
        return this.j;
    }

    public void j() {
        ++this.i;
        if (this.i >= this.k.a(this.h)) {
            int n2 = this.k.c(this.h);
            int n3 = this.k.c() == 0 ? this.a.size() : this.k.c();
            this.h = (this.h + 1) % n3;
            this.i = 0;
            int n4 = this.k.c(this.h);
            if (n2 != n4 && n4 >= 0 && n4 < this.a.size()) {
                bml.a(this.a.get(n4), this.f, this.g, this.d, this.e, false, false);
            }
        } else if (this.k.e()) {
            this.n();
        }
    }

    private void n() {
        int n2;
        int n3;
        double d2 = 1.0 - (double)this.i / (double)this.k.a(this.h);
        int n4 = this.k.c(this.h);
        if (n4 != (n3 = this.k.c((this.h + 1) % (n2 = this.k.c() == 0 ? this.a.size() : this.k.c()))) && n3 >= 0 && n3 < this.a.size()) {
            int[][] nArray = this.a.get(n4);
            int[][] nArray2 = this.a.get(n3);
            if (this.b == null || this.b.length != nArray.length) {
                this.b = new int[nArray.length][];
            }
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (this.b[i2] == null) {
                    this.b[i2] = new int[nArray[i2].length];
                }
                if (i2 >= nArray2.length || nArray2[i2].length != nArray[i2].length) continue;
                for (int i3 = 0; i3 < nArray[i2].length; ++i3) {
                    int n5 = nArray[i2][i3];
                    int n6 = nArray2[i2][i3];
                    int n7 = (int)((double)((n5 & 0xFF0000) >> 16) * d2 + (double)((n6 & 0xFF0000) >> 16) * (1.0 - d2));
                    int n8 = (int)((double)((n5 & 0xFF00) >> 8) * d2 + (double)((n6 & 0xFF00) >> 8) * (1.0 - d2));
                    int n9 = (int)((double)(n5 & 0xFF) * d2 + (double)(n6 & 0xFF) * (1.0 - d2));
                    this.b[i2][i3] = n5 & 0xFF000000 | n7 << 16 | n8 << 8 | n9;
                }
            }
            bml.a(this.b, this.f, this.g, this.d, this.e, false, false);
        }
    }

    public int[][] a(int n2) {
        return this.a.get(n2);
    }

    public int k() {
        return this.a.size();
    }

    public void b(int n2) {
        this.f = n2;
    }

    public void c(int n2) {
        this.g = n2;
    }

    public void a(BufferedImage[] bufferedImageArray, boa boa2) {
        int n2;
        this.o();
        int n3 = bufferedImageArray[0].getWidth();
        int n4 = bufferedImageArray[0].getHeight();
        this.f = n3;
        this.g = n4;
        int[][] nArrayArray = new int[bufferedImageArray.length][];
        for (n2 = 0; n2 < bufferedImageArray.length; ++n2) {
            BufferedImage bufferedImage = bufferedImageArray[n2];
            if (bufferedImage == null) continue;
            if (n2 > 0 && (bufferedImage.getWidth() != n3 >> n2 || bufferedImage.getHeight() != n4 >> n2)) {
                throw new RuntimeException(String.format("Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", n2, bufferedImage.getWidth(), bufferedImage.getHeight(), n3 >> n2, n4 >> n2));
            }
            nArrayArray[n2] = net.badlion.clientcommon.hooks.o.getPixelData(bufferedImage);
        }
        if (boa2 == null) {
            if (n4 != n3) {
                throw new RuntimeException("broken aspect ratio and not an animation");
            }
            this.a.add(nArrayArray);
        } else {
            n2 = n4 / n3;
            int n5 = n3;
            int n6 = n3;
            this.g = this.f;
            if (boa2.c() > 0) {
                Iterator iterator = boa2.f().iterator();
                while (iterator.hasNext()) {
                    int n7 = (Integer)iterator.next();
                    if (n7 >= n2) {
                        throw new RuntimeException("invalid frameindex " + n7);
                    }
                    this.e(n7);
                    this.a.set(n7, bmi.a(nArrayArray, n5, n6, n7));
                }
                this.k = boa2;
            } else {
                if (n2 == 0) {
                    throw new RuntimeException("animation frames must be vertical");
                }
                ArrayList arrayList = Lists.newArrayList();
                for (int i2 = 0; i2 < n2; ++i2) {
                    this.a.add(bmi.a(nArrayArray, n5, n6, i2));
                    arrayList.add(new bnz(i2, -1));
                }
                this.k = new boa((List)arrayList, this.f, this.g, boa2.d(), boa2.e());
            }
        }
    }

    public void d(int n2) {
        ArrayList arrayList = Lists.newArrayList();
        for (int i2 = 0; i2 < this.a.size(); ++i2) {
            final int[][] nArray = this.a.get(i2);
            if (nArray == null) continue;
            try {
                arrayList.add(bml.a(n2, this.f, nArray));
                continue;
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Generating mipmaps for frame");
                c c2 = b2.a("Frame being iterated");
                c2.a("Frame index", (Object)i2);
                c2.a("Frame sizes", (Callable)new Callable<String>(){

                    public String a() {
                        StringBuilder stringBuilder = new StringBuilder();
                        for (int[] nArray2 : nArray) {
                            if (stringBuilder.length() > 0) {
                                stringBuilder.append(", ");
                            }
                            stringBuilder.append(nArray2 == null ? "null" : Integer.valueOf(nArray2.length));
                        }
                        return stringBuilder.toString();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.a();
                    }
                });
                throw new e(b2);
            }
        }
        this.a(arrayList);
    }

    private void e(int n2) {
        if (this.a.size() <= n2) {
            for (int i2 = this.a.size(); i2 <= n2; ++i2) {
                this.a.add(null);
            }
        }
    }

    private static int[][] a(int[][] nArray, int n2, int n3, int n4) {
        int[][] nArrayArray = new int[nArray.length][];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int[] nArray2 = nArray[i2];
            if (nArray2 == null) continue;
            nArrayArray[i2] = new int[(n2 >> i2) * (n3 >> i2)];
            System.arraycopy(nArray2, n4 * nArrayArray[i2].length, nArrayArray[i2], 0, nArrayArray[i2].length);
        }
        return nArrayArray;
    }

    public void l() {
        this.a.clear();
    }

    public boolean m() {
        return this.k != null;
    }

    public void a(List<int[][]> list) {
        this.a = list;
    }

    private void o() {
        this.k = null;
        this.a(Lists.newArrayList());
        this.h = 0;
        this.i = 0;
    }

    public String toString() {
        return "TextureAtlasSprite{name='" + this.j + '\'' + ", frameCount=" + this.a.size() + ", rotated=" + this.c + ", x=" + this.d + ", y=" + this.e + ", height=" + this.g + ", width=" + this.f + ", u0=" + this.l + ", u1=" + this.m + ", v0=" + this.n + ", v1=" + this.o + '}';
    }
}

