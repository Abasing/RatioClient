import com.google.common.collect.Lists;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lc {
   private static final Logger a = LogManager.getLogger();
   private final le b;
   private final List<lf> c = Lists.newArrayList();
   private final nq<lc.a> d = new nq<>();
   private final List<lc.a> e = Lists.newArrayList();
   private final List<lc.a> f = Lists.newArrayList();
   private int g;
   private long h;
   private final int[][] i = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

   public lc(le var1) {
      this.b = snowman;
      this.a(snowman.r().ap().s());
   }

   public le a() {
      return this.b;
   }

   public void b() {
      long snowman = this.b.K();
      if (snowman - this.h > 8000L) {
         this.h = snowman;

         for (int snowmanx = 0; snowmanx < this.f.size(); snowmanx++) {
            lc.a snowmanxx = this.f.get(snowmanx);
            snowmanxx.b();
            snowmanxx.a();
         }
      } else {
         for (int snowmanx = 0; snowmanx < this.e.size(); snowmanx++) {
            lc.a snowmanxx = this.e.get(snowmanx);
            snowmanxx.b();
         }
      }

      this.e.clear();
      if (this.c.isEmpty()) {
         anm snowmanx = this.b.t;
         if (!snowmanx.e()) {
            this.b.b.b();
         }
      }
   }

   public boolean a(int var1, int var2) {
      long snowman = snowman + 2147483647L | snowman + 2147483647L << 32;
      return this.d.a(snowman) != null;
   }

   private lc.a a(int var1, int var2, boolean var3) {
      long snowman = snowman + 2147483647L | snowman + 2147483647L << 32;
      lc.a snowmanx = this.d.a(snowman);
      if (snowmanx == null && snowman) {
         snowmanx = new lc.a(snowman, snowman);
         this.d.a(snowman, snowmanx);
         this.f.add(snowmanx);
      }

      return snowmanx;
   }

   public void a(cj var1) {
      int snowman = snowman.n() >> 4;
      int snowmanx = snowman.p() >> 4;
      lc.a snowmanxx = this.a(snowman, snowmanx, false);
      if (snowmanxx != null) {
         snowmanxx.a(snowman.n() & 15, snowman.o(), snowman.p() & 15);
      }
   }

   public void a(lf var1) {
      int snowman = (int)snowman.s >> 4;
      int snowmanx = (int)snowman.u >> 4;
      snowman.d = snowman.s;
      snowman.e = snowman.u;

      for (int snowmanxx = snowman - this.g; snowmanxx <= snowman + this.g; snowmanxx++) {
         for (int snowmanxxx = snowmanx - this.g; snowmanxxx <= snowmanx + this.g; snowmanxxx++) {
            this.a(snowmanxx, snowmanxxx, true).a(snowman);
         }
      }

      this.c.add(snowman);
      this.b(snowman);
   }

   public void b(lf var1) {
      List<adg> snowman = Lists.newArrayList(snowman.f);
      int snowmanx = 0;
      int snowmanxx = this.g;
      int snowmanxxx = (int)snowman.s >> 4;
      int snowmanxxxx = (int)snowman.u >> 4;
      int snowmanxxxxx = 0;
      int snowmanxxxxxx = 0;
      adg snowmanxxxxxxx = this.a(snowmanxxx, snowmanxxxx, true).c;
      snowman.f.clear();
      if (snowman.contains(snowmanxxxxxxx)) {
         snowman.f.add(snowmanxxxxxxx);
      }

      for (int snowmanxxxxxxxx = 1; snowmanxxxxxxxx <= snowmanxx * 2; snowmanxxxxxxxx++) {
         for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 2; snowmanxxxxxxxxx++) {
            int[] snowmanxxxxxxxxxx = this.i[snowmanx++ % 4];

            for (int snowmanxxxxxxxxxxx = 0; snowmanxxxxxxxxxxx < snowmanxxxxxxxx; snowmanxxxxxxxxxxx++) {
               snowmanxxxxx += snowmanxxxxxxxxxx[0];
               snowmanxxxxxx += snowmanxxxxxxxxxx[1];
               snowmanxxxxxxx = this.a(snowmanxxx + snowmanxxxxx, snowmanxxxx + snowmanxxxxxx, true).c;
               if (snowman.contains(snowmanxxxxxxx)) {
                  snowman.f.add(snowmanxxxxxxx);
               }
            }
         }
      }

      snowmanx %= 4;

      for (int snowmanxxxxxxxx = 0; snowmanxxxxxxxx < snowmanxx * 2; snowmanxxxxxxxx++) {
         snowmanxxxxx += this.i[snowmanx][0];
         snowmanxxxxxx += this.i[snowmanx][1];
         snowmanxxxxxxx = this.a(snowmanxxx + snowmanxxxxx, snowmanxxxx + snowmanxxxxxx, true).c;
         if (snowman.contains(snowmanxxxxxxx)) {
            snowman.f.add(snowmanxxxxxxx);
         }
      }
   }

   public void c(lf var1) {
      int snowman = (int)snowman.d >> 4;
      int snowmanx = (int)snowman.e >> 4;

      for (int snowmanxx = snowman - this.g; snowmanxx <= snowman + this.g; snowmanxx++) {
         for (int snowmanxxx = snowmanx - this.g; snowmanxxx <= snowmanx + this.g; snowmanxxx++) {
            lc.a snowmanxxxx = this.a(snowmanxx, snowmanxxx, false);
            if (snowmanxxxx != null) {
               snowmanxxxx.b(snowman);
            }
         }
      }

      this.c.remove(snowman);
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5) {
      int snowman = snowman - snowman;
      int snowmanx = snowman - snowman;
      return snowman < -snowman || snowman > snowman ? false : snowmanx >= -snowman && snowmanx <= snowman;
   }

   public void d(lf var1) {
      int snowman = (int)snowman.s >> 4;
      int snowmanx = (int)snowman.u >> 4;
      double snowmanxx = snowman.d - snowman.s;
      double snowmanxxx = snowman.e - snowman.u;
      double snowmanxxxx = snowmanxx * snowmanxx + snowmanxxx * snowmanxxx;
      if (!(snowmanxxxx < 64.0)) {
         int snowmanxxxxx = (int)snowman.d >> 4;
         int snowmanxxxxxx = (int)snowman.e >> 4;
         int snowmanxxxxxxx = this.g;
         int snowmanxxxxxxxx = snowman - snowmanxxxxx;
         int snowmanxxxxxxxxx = snowmanx - snowmanxxxxxx;
         if (snowmanxxxxxxxx != 0 || snowmanxxxxxxxxx != 0) {
            for (int snowmanxxxxxxxxxx = snowman - snowmanxxxxxxx; snowmanxxxxxxxxxx <= snowman + snowmanxxxxxxx; snowmanxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxx = snowmanx - snowmanxxxxxxx; snowmanxxxxxxxxxxx <= snowmanx + snowmanxxxxxxx; snowmanxxxxxxxxxxx++) {
                  if (!this.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx)) {
                     this.a(snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, true).a(snowman);
                  }

                  if (!this.a(snowmanxxxxxxxxxx - snowmanxxxxxxxx, snowmanxxxxxxxxxxx - snowmanxxxxxxxxx, snowman, snowmanx, snowmanxxxxxxx)) {
                     lc.a snowmanxxxxxxxxxxxx = this.a(snowmanxxxxxxxxxx - snowmanxxxxxxxx, snowmanxxxxxxxxxxx - snowmanxxxxxxxxx, false);
                     if (snowmanxxxxxxxxxxxx != null) {
                        snowmanxxxxxxxxxxxx.b(snowman);
                     }
                  }
               }
            }

            this.b(snowman);
            snowman.d = snowman.s;
            snowman.e = snowman.u;
         }
      }
   }

   public boolean a(lf var1, int var2, int var3) {
      lc.a snowman = this.a(snowman, snowman, false);
      return snowman != null && snowman.b.contains(snowman) && !snowman.f.contains(snowman.c);
   }

   public void a(int var1) {
      snowman = ns.a(snowman, 3, 32);
      if (snowman != this.g) {
         int snowman = snowman - this.g;

         for (lf snowmanx : Lists.newArrayList(this.c)) {
            int snowmanxx = (int)snowmanx.s >> 4;
            int snowmanxxx = (int)snowmanx.u >> 4;
            if (snowman > 0) {
               for (int snowmanxxxx = snowmanxx - snowman; snowmanxxxx <= snowmanxx + snowman; snowmanxxxx++) {
                  for (int snowmanxxxxx = snowmanxxx - snowman; snowmanxxxxx <= snowmanxxx + snowman; snowmanxxxxx++) {
                     lc.a snowmanxxxxxx = this.a(snowmanxxxx, snowmanxxxxx, true);
                     if (!snowmanxxxxxx.b.contains(snowmanx)) {
                        snowmanxxxxxx.a(snowmanx);
                     }
                  }
               }
            } else {
               for (int snowmanxxxx = snowmanxx - this.g; snowmanxxxx <= snowmanxx + this.g; snowmanxxxx++) {
                  for (int snowmanxxxxxx = snowmanxxx - this.g; snowmanxxxxxx <= snowmanxxx + this.g; snowmanxxxxxx++) {
                     if (!this.a(snowmanxxxx, snowmanxxxxxx, snowmanxx, snowmanxxx, snowman)) {
                        this.a(snowmanxxxx, snowmanxxxxxx, true).b(snowmanx);
                     }
                  }
               }
            }
         }

         this.g = snowman;
      }
   }

   public static int b(int var0) {
      return snowman * 16 - 16;
   }

   class a {
      private final List<lf> b = Lists.newArrayList();
      private final adg c;
      private short[] d = new short[64];
      private int e;
      private int f;
      private long g;

      public a(int var2, int var3) {
         this.c = new adg(snowman, snowman);
         lc.this.a().b.c(snowman, snowman);
      }

      public void a(lf var1) {
         if (this.b.contains(snowman)) {
            lc.a.debug("Failed to add player. {} already is in chunk {}, {}", new Object[]{snowman, this.c.a, this.c.b});
         } else {
            if (this.b.isEmpty()) {
               this.g = lc.this.b.K();
            }

            this.b.add(snowman);
            snowman.f.add(this.c);
         }
      }

      public void b(lf var1) {
         if (this.b.contains(snowman)) {
            amy snowman = lc.this.b.a(this.c.a, this.c.b);
            if (snowman.i()) {
               snowman.a.a(new go(snowman, true, 0));
            }

            this.b.remove(snowman);
            snowman.f.remove(this.c);
            if (this.b.isEmpty()) {
               long snowmanx = this.c.a + 2147483647L | this.c.b + 2147483647L << 32;
               this.a(snowman);
               lc.this.d.d(snowmanx);
               lc.this.f.remove(this);
               if (this.e > 0) {
                  lc.this.e.remove(this);
               }

               lc.this.a().b.b(this.c.a, this.c.b);
            }
         }
      }

      public void a() {
         this.a(lc.this.b.a(this.c.a, this.c.b));
      }

      private void a(amy var1) {
         snowman.c(snowman.w() + lc.this.b.K() - this.g);
         this.g = lc.this.b.K();
      }

      public void a(int var1, int var2, int var3) {
         if (this.e == 0) {
            lc.this.e.add(this);
         }

         this.f |= 1 << (snowman >> 4);
         if (this.e < 64) {
            short snowman = (short)(snowman << 12 | snowman << 8 | snowman);

            for (int snowmanx = 0; snowmanx < this.e; snowmanx++) {
               if (this.d[snowmanx] == snowman) {
                  return;
               }
            }

            this.d[this.e++] = snowman;
         }
      }

      public void a(ff var1) {
         for (int snowman = 0; snowman < this.b.size(); snowman++) {
            lf snowmanx = this.b.get(snowman);
            if (!snowmanx.f.contains(this.c)) {
               snowmanx.a.a(snowman);
            }
         }
      }

      public void b() {
         if (this.e != 0) {
            if (this.e == 1) {
               int snowman = (this.d[0] >> 12 & 15) + this.c.a * 16;
               int snowmanx = this.d[0] & 255;
               int snowmanxx = (this.d[0] >> 8 & 15) + this.c.b * 16;
               cj snowmanxxx = new cj(snowman, snowmanx, snowmanxx);
               this.a(new fv(lc.this.b, snowmanxxx));
               if (lc.this.b.p(snowmanxxx).c().z()) {
                  this.a(lc.this.b.s(snowmanxxx));
               }
            } else if (this.e == 64) {
               int snowman = this.c.a * 16;
               int snowmanx = this.c.b * 16;
               this.a(new go(lc.this.b.a(this.c.a, this.c.b), false, this.f));

               for (int snowmanxx = 0; snowmanxx < 16; snowmanxx++) {
                  if ((this.f & 1 << snowmanxx) != 0) {
                     int snowmanxxx = snowmanxx << 4;
                     List<akw> snowmanxxxx = lc.this.b.a(snowman, snowmanxxx, snowmanx, snowman + 16, snowmanxxx + 16, snowmanx + 16);

                     for (int snowmanxxxxx = 0; snowmanxxxxx < snowmanxxxx.size(); snowmanxxxxx++) {
                        this.a(snowmanxxxx.get(snowmanxxxxx));
                     }
                  }
               }
            } else {
               this.a(new fz(this.e, this.d, lc.this.b.a(this.c.a, this.c.b)));

               for (int snowman = 0; snowman < this.e; snowman++) {
                  int snowmanx = (this.d[snowman] >> 12 & 15) + this.c.a * 16;
                  int snowmanxxx = this.d[snowman] & 255;
                  int snowmanxxxx = (this.d[snowman] >> 8 & 15) + this.c.b * 16;
                  cj snowmanxxxxx = new cj(snowmanx, snowmanxxx, snowmanxxxx);
                  if (lc.this.b.p(snowmanxxxxx).c().z()) {
                     this.a(lc.this.b.s(snowmanxxxxx));
                  }
               }
            }

            this.e = 0;
            this.f = 0;
         }
      }

      private void a(akw var1) {
         if (snowman != null) {
            ff snowman = snowman.y_();
            if (snowman != null) {
               this.a(snowman);
            }
         }
      }
   }
}
