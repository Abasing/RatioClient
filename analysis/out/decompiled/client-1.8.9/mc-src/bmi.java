import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;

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

   protected bmi(String var1) {
      this.j = ☃;
   }

   protected static bmi a(jy var0) {
      String ☃ = ☃.toString();
      if (p.equals(☃)) {
         return new bmo(☃);
      } else {
         return (bmi)(q.equals(☃) ? new bmp(☃) : new bmi(☃));
      }
   }

   public static void a(String var0) {
      p = ☃;
   }

   public static void b(String var0) {
      q = ☃;
   }

   public void a(int var1, int var2, int var3, int var4, boolean var5) {
      this.d = ☃;
      this.e = ☃;
      this.c = ☃;
      float ☃ = (float)(0.01F / ☃);
      float ☃x = (float)(0.01F / ☃);
      this.l = ☃ / (float)☃ + ☃;
      this.m = (☃ + this.f) / (float)☃ - ☃;
      this.n = (float)☃ / ☃ + ☃x;
      this.o = (float)(☃ + this.g) / ☃ - ☃x;
   }

   public void a(bmi var1) {
      this.d = ☃.d;
      this.e = ☃.e;
      this.f = ☃.f;
      this.g = ☃.g;
      this.c = ☃.c;
      this.l = ☃.l;
      this.m = ☃.m;
      this.n = ☃.n;
      this.o = ☃.o;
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

   public float a(double var1) {
      float ☃ = this.m - this.l;
      return this.l + ☃ * (float)☃ / 16.0F;
   }

   public float g() {
      return this.n;
   }

   public float h() {
      return this.o;
   }

   public float b(double var1) {
      float ☃ = this.o - this.n;
      return this.n + ☃ * ((float)☃ / 16.0F);
   }

   public String i() {
      return this.j;
   }

   public void j() {
      this.i++;
      if (this.i >= this.k.a(this.h)) {
         int ☃ = this.k.c(this.h);
         int ☃x = this.k.c() == 0 ? this.a.size() : this.k.c();
         this.h = (this.h + 1) % ☃x;
         this.i = 0;
         int ☃xx = this.k.c(this.h);
         if (☃ != ☃xx && ☃xx >= 0 && ☃xx < this.a.size()) {
            bml.a(this.a.get(☃xx), this.f, this.g, this.d, this.e, false, false);
         }
      } else if (this.k.e()) {
         this.n();
      }
   }

   private void n() {
      double ☃ = 1.0 - (double)this.i / this.k.a(this.h);
      int ☃x = this.k.c(this.h);
      int ☃xx = this.k.c() == 0 ? this.a.size() : this.k.c();
      int ☃xxx = this.k.c((this.h + 1) % ☃xx);
      if (☃x != ☃xxx && ☃xxx >= 0 && ☃xxx < this.a.size()) {
         int[][] ☃xxxx = this.a.get(☃x);
         int[][] ☃xxxxx = this.a.get(☃xxx);
         if (this.b == null || this.b.length != ☃xxxx.length) {
            this.b = new int[☃xxxx.length][];
         }

         for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxx.length; ☃xxxxxx++) {
            if (this.b[☃xxxxxx] == null) {
               this.b[☃xxxxxx] = new int[☃xxxx[☃xxxxxx].length];
            }

            if (☃xxxxxx < ☃xxxxx.length && ☃xxxxx[☃xxxxxx].length == ☃xxxx[☃xxxxxx].length) {
               for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxx[☃xxxxxx].length; ☃xxxxxxx++) {
                  int ☃xxxxxxxx = ☃xxxx[☃xxxxxx][☃xxxxxxx];
                  int ☃xxxxxxxxx = ☃xxxxx[☃xxxxxx][☃xxxxxxx];
                  int ☃xxxxxxxxxx = (int)(((☃xxxxxxxx & 0xFF0000) >> 16) * ☃ + ((☃xxxxxxxxx & 0xFF0000) >> 16) * (1.0 - ☃));
                  int ☃xxxxxxxxxxx = (int)(((☃xxxxxxxx & 0xFF00) >> 8) * ☃ + ((☃xxxxxxxxx & 0xFF00) >> 8) * (1.0 - ☃));
                  int ☃xxxxxxxxxxxx = (int)((☃xxxxxxxx & 0xFF) * ☃ + (☃xxxxxxxxx & 0xFF) * (1.0 - ☃));
                  this.b[☃xxxxxx][☃xxxxxxx] = ☃xxxxxxxx & 0xFF000000 | ☃xxxxxxxxxx << 16 | ☃xxxxxxxxxxx << 8 | ☃xxxxxxxxxxxx;
               }
            }
         }

         bml.a(this.b, this.f, this.g, this.d, this.e, false, false);
      }
   }

   public int[][] a(int var1) {
      return this.a.get(☃);
   }

   public int k() {
      return this.a.size();
   }

   public void b(int var1) {
      this.f = ☃;
   }

   public void c(int var1) {
      this.g = ☃;
   }

   public void a(BufferedImage[] var1, boa var2) throws IOException {
      this.o();
      int ☃ = ☃[0].getWidth();
      int ☃x = ☃[0].getHeight();
      this.f = ☃;
      this.g = ☃x;
      int[][] ☃xx = new int[☃.length][];

      for (int ☃xxx = 0; ☃xxx < ☃.length; ☃xxx++) {
         BufferedImage ☃xxxx = ☃[☃xxx];
         if (☃xxxx != null) {
            if (☃xxx > 0 && (☃xxxx.getWidth() != ☃ >> ☃xxx || ☃xxxx.getHeight() != ☃x >> ☃xxx)) {
               throw new RuntimeException(
                  String.format(
                     "Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", ☃xxx, ☃xxxx.getWidth(), ☃xxxx.getHeight(), ☃ >> ☃xxx, ☃x >> ☃xxx
                  )
               );
            }

            ☃xx[☃xxx] = new int[☃xxxx.getWidth() * ☃xxxx.getHeight()];
            ☃xxxx.getRGB(0, 0, ☃xxxx.getWidth(), ☃xxxx.getHeight(), ☃xx[☃xxx], 0, ☃xxxx.getWidth());
         }
      }

      if (☃ == null) {
         if (☃x != ☃) {
            throw new RuntimeException("broken aspect ratio and not an animation");
         }

         this.a.add(☃xx);
      } else {
         int ☃xxxx = ☃x / ☃;
         int ☃xxxxx = ☃;
         int ☃xxxxxx = ☃;
         this.g = this.f;
         if (☃.c() > 0) {
            for (int ☃xxxxxxx : ☃.f()) {
               if (☃xxxxxxx >= ☃xxxx) {
                  throw new RuntimeException("invalid frameindex " + ☃xxxxxxx);
               }

               this.e(☃xxxxxxx);
               this.a.set(☃xxxxxxx, a(☃xx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx));
            }

            this.k = ☃;
         } else {
            List<bnz> ☃xxxxxxx = Lists.newArrayList();

            for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃xxxx; ☃xxxxxxxx++) {
               this.a.add(a(☃xx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxxx));
               ☃xxxxxxx.add(new bnz(☃xxxxxxxx, -1));
            }

            this.k = new boa(☃xxxxxxx, this.f, this.g, ☃.d(), ☃.e());
         }
      }
   }

   public void d(int var1) {
      List<int[][]> ☃ = Lists.newArrayList();

      for (int ☃x = 0; ☃x < this.a.size(); ☃x++) {
         final int[][] ☃xx = this.a.get(☃x);
         if (☃xx != null) {
            try {
               ☃.add(bml.a(☃, this.f, ☃xx));
            } catch (Throwable var8) {
               b ☃xxx = b.a(var8, "Generating mipmaps for frame");
               c ☃xxxx = ☃xxx.a("Frame being iterated");
               ☃xxxx.a("Frame index", ☃x);
               ☃xxxx.a("Frame sizes", new Callable<String>() {
                  public String a() throws Exception {
                     StringBuilder ☃xxxxx = new StringBuilder();

                     for (int[] ☃x : ☃) {
                        if (☃xxxxx.length() > 0) {
                           ☃xxxxx.append(", ");
                        }

                        ☃xxxxx.append(☃x == null ? "null" : ☃x.length);
                     }

                     return ☃xxxxx.toString();
                  }
               });
               throw new e(☃xxx);
            }
         }
      }

      this.a(☃);
   }

   private void e(int var1) {
      if (this.a.size() <= ☃) {
         for (int ☃ = this.a.size(); ☃ <= ☃; ☃++) {
            this.a.add(null);
         }
      }
   }

   private static int[][] a(int[][] var0, int var1, int var2, int var3) {
      int[][] ☃ = new int[☃.length][];

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         int[] ☃xx = ☃[☃x];
         if (☃xx != null) {
            ☃[☃x] = new int[(☃ >> ☃x) * (☃ >> ☃x)];
            System.arraycopy(☃xx, ☃ * ☃[☃x].length, ☃[☃x], 0, ☃[☃x].length);
         }
      }

      return ☃;
   }

   public void l() {
      this.a.clear();
   }

   public boolean m() {
      return this.k != null;
   }

   public void a(List<int[][]> var1) {
      this.a = ☃;
   }

   private void o() {
      this.k = null;
      this.a(Lists.newArrayList());
      this.h = 0;
      this.i = 0;
   }

   @Override
   public String toString() {
      return "TextureAtlasSprite{name='"
         + this.j
         + '\''
         + ", frameCount="
         + this.a.size()
         + ", rotated="
         + this.c
         + ", x="
         + this.d
         + ", y="
         + this.e
         + ", height="
         + this.g
         + ", width="
         + this.f
         + ", u0="
         + this.l
         + ", u1="
         + this.m
         + ", v0="
         + this.n
         + ", v1="
         + this.o
         + '}';
   }
}
