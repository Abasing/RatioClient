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
      this.j = snowman;
   }

   protected static bmi a(jy var0) {
      String snowman = snowman.toString();
      if (p.equals(snowman)) {
         return new bmo(snowman);
      } else {
         return (bmi)(q.equals(snowman) ? new bmp(snowman) : new bmi(snowman));
      }
   }

   public static void a(String var0) {
      p = snowman;
   }

   public static void b(String var0) {
      q = snowman;
   }

   public void a(int var1, int var2, int var3, int var4, boolean var5) {
      this.d = snowman;
      this.e = snowman;
      this.c = snowman;
      float snowman = (float)(0.01F / snowman);
      float snowmanx = (float)(0.01F / snowman);
      this.l = snowman / (float)snowman + snowman;
      this.m = (snowman + this.f) / (float)snowman - snowman;
      this.n = (float)snowman / snowman + snowmanx;
      this.o = (float)(snowman + this.g) / snowman - snowmanx;
   }

   public void a(bmi var1) {
      this.d = snowman.d;
      this.e = snowman.e;
      this.f = snowman.f;
      this.g = snowman.g;
      this.c = snowman.c;
      this.l = snowman.l;
      this.m = snowman.m;
      this.n = snowman.n;
      this.o = snowman.o;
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
      float snowman = this.m - this.l;
      return this.l + snowman * (float)snowman / 16.0F;
   }

   public float g() {
      return this.n;
   }

   public float h() {
      return this.o;
   }

   public float b(double var1) {
      float snowman = this.o - this.n;
      return this.n + snowman * ((float)snowman / 16.0F);
   }

   public String i() {
      return this.j;
   }

   public void j() {
      this.i++;
      if (this.i >= this.k.a(this.h)) {
         int snowman = this.k.c(this.h);
         int snowmanx = this.k.c() == 0 ? this.a.size() : this.k.c();
         this.h = (this.h + 1) % snowmanx;
         this.i = 0;
         int snowmanxx = this.k.c(this.h);
         if (snowman != snowmanxx && snowmanxx >= 0 && snowmanxx < this.a.size()) {
            bml.a(this.a.get(snowmanxx), this.f, this.g, this.d, this.e, false, false);
         }
      } else if (this.k.e()) {
         this.n();
      }
   }

   private void n() {
      double snowman = 1.0 - (double)this.i / this.k.a(this.h);
      int snowmanx = this.k.c(this.h);
      int snowmanxx = this.k.c() == 0 ? this.a.size() : this.k.c();
      int snowmanxxx = this.k.c((this.h + 1) % snowmanxx);
      if (snowmanx != snowmanxxx && snowmanxxx >= 0 && snowmanxxx < this.a.size()) {
         int[][] snowmanxxxx = this.a.get(snowmanx);
         int[][] snowmanxxxxx = this.a.get(snowmanxxx);
         if (this.b == null || this.b.length != snowmanxxxx.length) {
            this.b = new int[snowmanxxxx.length][];
         }

         for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxx.length; snowmanxxxxxx++) {
            if (this.b[snowmanxxxxxx] == null) {
               this.b[snowmanxxxxxx] = new int[snowmanxxxx[snowmanxxxxxx].length];
            }

            if (snowmanxxxxxx < snowmanxxxxx.length && snowmanxxxxx[snowmanxxxxxx].length == snowmanxxxx[snowmanxxxxxx].length) {
               for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxx[snowmanxxxxxx].length; snowmanxxxxxxx++) {
                  int snowmanxxxxxxxx = snowmanxxxx[snowmanxxxxxx][snowmanxxxxxxx];
                  int snowmanxxxxxxxxx = snowmanxxxxx[snowmanxxxxxx][snowmanxxxxxxx];
                  int snowmanxxxxxxxxxx = (int)(((snowmanxxxxxxxx & 0xFF0000) >> 16) * snowman + ((snowmanxxxxxxxxx & 0xFF0000) >> 16) * (1.0 - snowman));
                  int snowmanxxxxxxxxxxx = (int)(((snowmanxxxxxxxx & 0xFF00) >> 8) * snowman + ((snowmanxxxxxxxxx & 0xFF00) >> 8) * (1.0 - snowman));
                  int snowmanxxxxxxxxxxxx = (int)((snowmanxxxxxxxx & 0xFF) * snowman + (snowmanxxxxxxxxx & 0xFF) * (1.0 - snowman));
                  this.b[snowmanxxxxxx][snowmanxxxxxxx] = snowmanxxxxxxxx & 0xFF000000 | snowmanxxxxxxxxxx << 16 | snowmanxxxxxxxxxxx << 8 | snowmanxxxxxxxxxxxx;
               }
            }
         }

         bml.a(this.b, this.f, this.g, this.d, this.e, false, false);
      }
   }

   public int[][] a(int var1) {
      return this.a.get(snowman);
   }

   public int k() {
      return this.a.size();
   }

   public void b(int var1) {
      this.f = snowman;
   }

   public void c(int var1) {
      this.g = snowman;
   }

   public void a(BufferedImage[] var1, boa var2) throws IOException {
      this.o();
      int snowman = snowman[0].getWidth();
      int snowmanx = snowman[0].getHeight();
      this.f = snowman;
      this.g = snowmanx;
      int[][] snowmanxx = new int[snowman.length][];

      for (int snowmanxxx = 0; snowmanxxx < snowman.length; snowmanxxx++) {
         BufferedImage snowmanxxxx = snowman[snowmanxxx];
         if (snowmanxxxx != null) {
            if (snowmanxxx > 0 && (snowmanxxxx.getWidth() != snowman >> snowmanxxx || snowmanxxxx.getHeight() != snowmanx >> snowmanxxx)) {
               throw new RuntimeException(
                  String.format(
                     "Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", snowmanxxx, snowmanxxxx.getWidth(), snowmanxxxx.getHeight(), snowman >> snowmanxxx, snowmanx >> snowmanxxx
                  )
               );
            }

            snowmanxx[snowmanxxx] = new int[snowmanxxxx.getWidth() * snowmanxxxx.getHeight()];
            snowmanxxxx.getRGB(0, 0, snowmanxxxx.getWidth(), snowmanxxxx.getHeight(), snowmanxx[snowmanxxx], 0, snowmanxxxx.getWidth());
         }
      }

      if (snowman == null) {
         if (snowmanx != snowman) {
            throw new RuntimeException("broken aspect ratio and not an animation");
         }

         this.a.add(snowmanxx);
      } else {
         int snowmanxxxx = snowmanx / snowman;
         int snowmanxxxxx = snowman;
         int snowmanxxxxxx = snowman;
         this.g = this.f;
         if (snowman.c() > 0) {
            for (int snowmanxxxxxxx : snowman.f()) {
               if (snowmanxxxxxxx >= snowmanxxxx) {
                  throw new RuntimeException("invalid frameindex " + snowmanxxxxxxx);
               }

               this.e(snowmanxxxxxxx);
               this.a.set(snowmanxxxxxxx, a(snowmanxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx));
            }

            this.k = snowman;
         } else {
            List<bnz> snowmanxxxxxxx = Lists.newArrayList();

            for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxxxx; snowmanxxxxxxxx++) {
               this.a.add(a(snowmanxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxxx));
               snowmanxxxxxxx.add(new bnz(snowmanxxxxxxxx, -1));
            }

            this.k = new boa(snowmanxxxxxxx, this.f, this.g, snowman.d(), snowman.e());
         }
      }
   }

   public void d(int var1) {
      List<int[][]> snowman = Lists.newArrayList();

      for (int snowmanx = 0; snowmanx < this.a.size(); snowmanx++) {
         final int[][] snowmanxx = this.a.get(snowmanx);
         if (snowmanxx != null) {
            try {
               snowman.add(bml.a(snowman, this.f, snowmanxx));
            } catch (Throwable var8) {
               b snowmanxxx = b.a(var8, "Generating mipmaps for frame");
               c snowmanxxxx = snowmanxxx.a("Frame being iterated");
               snowmanxxxx.a("Frame index", snowmanx);
               snowmanxxxx.a("Frame sizes", new Callable<String>() {
                  public String a() throws Exception {
                     StringBuilder snowmanxxxxx = new StringBuilder();

                     for (int[] snowmanx : snowman) {
                        if (snowmanxxxxx.length() > 0) {
                           snowmanxxxxx.append(", ");
                        }

                        snowmanxxxxx.append(snowmanx == null ? "null" : snowmanx.length);
                     }

                     return snowmanxxxxx.toString();
                  }
               });
               throw new e(snowmanxxx);
            }
         }
      }

      this.a(snowman);
   }

   private void e(int var1) {
      if (this.a.size() <= snowman) {
         for (int snowman = this.a.size(); snowman <= snowman; snowman++) {
            this.a.add(null);
         }
      }
   }

   private static int[][] a(int[][] var0, int var1, int var2, int var3) {
      int[][] snowman = new int[snowman.length][];

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         int[] snowmanxx = snowman[snowmanx];
         if (snowmanxx != null) {
            snowman[snowmanx] = new int[(snowman >> snowmanx) * (snowman >> snowmanx)];
            System.arraycopy(snowmanxx, snowman * snowman[snowmanx].length, snowman[snowmanx], 0, snowman[snowmanx].length);
         }
      }

      return snowman;
   }

   public void l() {
      this.a.clear();
   }

   public boolean m() {
      return this.k != null;
   }

   public void a(List<int[][]> var1) {
      this.a = snowman;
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
