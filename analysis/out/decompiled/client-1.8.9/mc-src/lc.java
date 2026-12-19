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
      this.b = ☃;
      this.a(☃.r().ap().s());
   }

   public le a() {
      return this.b;
   }

   public void b() {
      long ☃ = this.b.K();
      if (☃ - this.h > 8000L) {
         this.h = ☃;

         for (int ☃x = 0; ☃x < this.f.size(); ☃x++) {
            lc.a ☃xx = this.f.get(☃x);
            ☃xx.b();
            ☃xx.a();
         }
      } else {
         for (int ☃x = 0; ☃x < this.e.size(); ☃x++) {
            lc.a ☃xx = this.e.get(☃x);
            ☃xx.b();
         }
      }

      this.e.clear();
      if (this.c.isEmpty()) {
         anm ☃x = this.b.t;
         if (!☃x.e()) {
            this.b.b.b();
         }
      }
   }

   public boolean a(int var1, int var2) {
      long ☃ = ☃ + 2147483647L | ☃ + 2147483647L << 32;
      return this.d.a(☃) != null;
   }

   private lc.a a(int var1, int var2, boolean var3) {
      long ☃ = ☃ + 2147483647L | ☃ + 2147483647L << 32;
      lc.a ☃x = this.d.a(☃);
      if (☃x == null && ☃) {
         ☃x = new lc.a(☃, ☃);
         this.d.a(☃, ☃x);
         this.f.add(☃x);
      }

      return ☃x;
   }

   public void a(cj var1) {
      int ☃ = ☃.n() >> 4;
      int ☃x = ☃.p() >> 4;
      lc.a ☃xx = this.a(☃, ☃x, false);
      if (☃xx != null) {
         ☃xx.a(☃.n() & 15, ☃.o(), ☃.p() & 15);
      }
   }

   public void a(lf var1) {
      int ☃ = (int)☃.s >> 4;
      int ☃x = (int)☃.u >> 4;
      ☃.d = ☃.s;
      ☃.e = ☃.u;

      for (int ☃xx = ☃ - this.g; ☃xx <= ☃ + this.g; ☃xx++) {
         for (int ☃xxx = ☃x - this.g; ☃xxx <= ☃x + this.g; ☃xxx++) {
            this.a(☃xx, ☃xxx, true).a(☃);
         }
      }

      this.c.add(☃);
      this.b(☃);
   }

   public void b(lf var1) {
      List<adg> ☃ = Lists.newArrayList(☃.f);
      int ☃x = 0;
      int ☃xx = this.g;
      int ☃xxx = (int)☃.s >> 4;
      int ☃xxxx = (int)☃.u >> 4;
      int ☃xxxxx = 0;
      int ☃xxxxxx = 0;
      adg ☃xxxxxxx = this.a(☃xxx, ☃xxxx, true).c;
      ☃.f.clear();
      if (☃.contains(☃xxxxxxx)) {
         ☃.f.add(☃xxxxxxx);
      }

      for (int ☃xxxxxxxx = 1; ☃xxxxxxxx <= ☃xx * 2; ☃xxxxxxxx++) {
         for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 2; ☃xxxxxxxxx++) {
            int[] ☃xxxxxxxxxx = this.i[☃x++ % 4];

            for (int ☃xxxxxxxxxxx = 0; ☃xxxxxxxxxxx < ☃xxxxxxxx; ☃xxxxxxxxxxx++) {
               ☃xxxxx += ☃xxxxxxxxxx[0];
               ☃xxxxxx += ☃xxxxxxxxxx[1];
               ☃xxxxxxx = this.a(☃xxx + ☃xxxxx, ☃xxxx + ☃xxxxxx, true).c;
               if (☃.contains(☃xxxxxxx)) {
                  ☃.f.add(☃xxxxxxx);
               }
            }
         }
      }

      ☃x %= 4;

      for (int ☃xxxxxxxx = 0; ☃xxxxxxxx < ☃xx * 2; ☃xxxxxxxx++) {
         ☃xxxxx += this.i[☃x][0];
         ☃xxxxxx += this.i[☃x][1];
         ☃xxxxxxx = this.a(☃xxx + ☃xxxxx, ☃xxxx + ☃xxxxxx, true).c;
         if (☃.contains(☃xxxxxxx)) {
            ☃.f.add(☃xxxxxxx);
         }
      }
   }

   public void c(lf var1) {
      int ☃ = (int)☃.d >> 4;
      int ☃x = (int)☃.e >> 4;

      for (int ☃xx = ☃ - this.g; ☃xx <= ☃ + this.g; ☃xx++) {
         for (int ☃xxx = ☃x - this.g; ☃xxx <= ☃x + this.g; ☃xxx++) {
            lc.a ☃xxxx = this.a(☃xx, ☃xxx, false);
            if (☃xxxx != null) {
               ☃xxxx.b(☃);
            }
         }
      }

      this.c.remove(☃);
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5) {
      int ☃ = ☃ - ☃;
      int ☃x = ☃ - ☃;
      return ☃ < -☃ || ☃ > ☃ ? false : ☃x >= -☃ && ☃x <= ☃;
   }

   public void d(lf var1) {
      int ☃ = (int)☃.s >> 4;
      int ☃x = (int)☃.u >> 4;
      double ☃xx = ☃.d - ☃.s;
      double ☃xxx = ☃.e - ☃.u;
      double ☃xxxx = ☃xx * ☃xx + ☃xxx * ☃xxx;
      if (!(☃xxxx < 64.0)) {
         int ☃xxxxx = (int)☃.d >> 4;
         int ☃xxxxxx = (int)☃.e >> 4;
         int ☃xxxxxxx = this.g;
         int ☃xxxxxxxx = ☃ - ☃xxxxx;
         int ☃xxxxxxxxx = ☃x - ☃xxxxxx;
         if (☃xxxxxxxx != 0 || ☃xxxxxxxxx != 0) {
            for (int ☃xxxxxxxxxx = ☃ - ☃xxxxxxx; ☃xxxxxxxxxx <= ☃ + ☃xxxxxxx; ☃xxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxx = ☃x - ☃xxxxxxx; ☃xxxxxxxxxxx <= ☃x + ☃xxxxxxx; ☃xxxxxxxxxxx++) {
                  if (!this.a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx)) {
                     this.a(☃xxxxxxxxxx, ☃xxxxxxxxxxx, true).a(☃);
                  }

                  if (!this.a(☃xxxxxxxxxx - ☃xxxxxxxx, ☃xxxxxxxxxxx - ☃xxxxxxxxx, ☃, ☃x, ☃xxxxxxx)) {
                     lc.a ☃xxxxxxxxxxxx = this.a(☃xxxxxxxxxx - ☃xxxxxxxx, ☃xxxxxxxxxxx - ☃xxxxxxxxx, false);
                     if (☃xxxxxxxxxxxx != null) {
                        ☃xxxxxxxxxxxx.b(☃);
                     }
                  }
               }
            }

            this.b(☃);
            ☃.d = ☃.s;
            ☃.e = ☃.u;
         }
      }
   }

   public boolean a(lf var1, int var2, int var3) {
      lc.a ☃ = this.a(☃, ☃, false);
      return ☃ != null && ☃.b.contains(☃) && !☃.f.contains(☃.c);
   }

   public void a(int var1) {
      ☃ = ns.a(☃, 3, 32);
      if (☃ != this.g) {
         int ☃ = ☃ - this.g;

         for (lf ☃x : Lists.newArrayList(this.c)) {
            int ☃xx = (int)☃x.s >> 4;
            int ☃xxx = (int)☃x.u >> 4;
            if (☃ > 0) {
               for (int ☃xxxx = ☃xx - ☃; ☃xxxx <= ☃xx + ☃; ☃xxxx++) {
                  for (int ☃xxxxx = ☃xxx - ☃; ☃xxxxx <= ☃xxx + ☃; ☃xxxxx++) {
                     lc.a ☃xxxxxx = this.a(☃xxxx, ☃xxxxx, true);
                     if (!☃xxxxxx.b.contains(☃x)) {
                        ☃xxxxxx.a(☃x);
                     }
                  }
               }
            } else {
               for (int ☃xxxx = ☃xx - this.g; ☃xxxx <= ☃xx + this.g; ☃xxxx++) {
                  for (int ☃xxxxxx = ☃xxx - this.g; ☃xxxxxx <= ☃xxx + this.g; ☃xxxxxx++) {
                     if (!this.a(☃xxxx, ☃xxxxxx, ☃xx, ☃xxx, ☃)) {
                        this.a(☃xxxx, ☃xxxxxx, true).b(☃x);
                     }
                  }
               }
            }
         }

         this.g = ☃;
      }
   }

   public static int b(int var0) {
      return ☃ * 16 - 16;
   }

   class a {
      private final List<lf> b = Lists.newArrayList();
      private final adg c;
      private short[] d = new short[64];
      private int e;
      private int f;
      private long g;

      public a(int var2, int var3) {
         this.c = new adg(☃, ☃);
         lc.this.a().b.c(☃, ☃);
      }

      public void a(lf var1) {
         if (this.b.contains(☃)) {
            lc.a.debug("Failed to add player. {} already is in chunk {}, {}", new Object[]{☃, this.c.a, this.c.b});
         } else {
            if (this.b.isEmpty()) {
               this.g = lc.this.b.K();
            }

            this.b.add(☃);
            ☃.f.add(this.c);
         }
      }

      public void b(lf var1) {
         if (this.b.contains(☃)) {
            amy ☃ = lc.this.b.a(this.c.a, this.c.b);
            if (☃.i()) {
               ☃.a.a(new go(☃, true, 0));
            }

            this.b.remove(☃);
            ☃.f.remove(this.c);
            if (this.b.isEmpty()) {
               long ☃x = this.c.a + 2147483647L | this.c.b + 2147483647L << 32;
               this.a(☃);
               lc.this.d.d(☃x);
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
         ☃.c(☃.w() + lc.this.b.K() - this.g);
         this.g = lc.this.b.K();
      }

      public void a(int var1, int var2, int var3) {
         if (this.e == 0) {
            lc.this.e.add(this);
         }

         this.f |= 1 << (☃ >> 4);
         if (this.e < 64) {
            short ☃ = (short)(☃ << 12 | ☃ << 8 | ☃);

            for (int ☃x = 0; ☃x < this.e; ☃x++) {
               if (this.d[☃x] == ☃) {
                  return;
               }
            }

            this.d[this.e++] = ☃;
         }
      }

      public void a(ff var1) {
         for (int ☃ = 0; ☃ < this.b.size(); ☃++) {
            lf ☃x = this.b.get(☃);
            if (!☃x.f.contains(this.c)) {
               ☃x.a.a(☃);
            }
         }
      }

      public void b() {
         if (this.e != 0) {
            if (this.e == 1) {
               int ☃ = (this.d[0] >> 12 & 15) + this.c.a * 16;
               int ☃x = this.d[0] & 255;
               int ☃xx = (this.d[0] >> 8 & 15) + this.c.b * 16;
               cj ☃xxx = new cj(☃, ☃x, ☃xx);
               this.a(new fv(lc.this.b, ☃xxx));
               if (lc.this.b.p(☃xxx).c().z()) {
                  this.a(lc.this.b.s(☃xxx));
               }
            } else if (this.e == 64) {
               int ☃ = this.c.a * 16;
               int ☃x = this.c.b * 16;
               this.a(new go(lc.this.b.a(this.c.a, this.c.b), false, this.f));

               for (int ☃xx = 0; ☃xx < 16; ☃xx++) {
                  if ((this.f & 1 << ☃xx) != 0) {
                     int ☃xxx = ☃xx << 4;
                     List<akw> ☃xxxx = lc.this.b.a(☃, ☃xxx, ☃x, ☃ + 16, ☃xxx + 16, ☃x + 16);

                     for (int ☃xxxxx = 0; ☃xxxxx < ☃xxxx.size(); ☃xxxxx++) {
                        this.a(☃xxxx.get(☃xxxxx));
                     }
                  }
               }
            } else {
               this.a(new fz(this.e, this.d, lc.this.b.a(this.c.a, this.c.b)));

               for (int ☃ = 0; ☃ < this.e; ☃++) {
                  int ☃x = (this.d[☃] >> 12 & 15) + this.c.a * 16;
                  int ☃xxx = this.d[☃] & 255;
                  int ☃xxxx = (this.d[☃] >> 8 & 15) + this.c.b * 16;
                  cj ☃xxxxx = new cj(☃x, ☃xxx, ☃xxxx);
                  if (lc.this.b.p(☃xxxxx).c().z()) {
                     this.a(lc.this.b.s(☃xxxxx));
                  }
               }
            }

            this.e = 0;
            this.f = 0;
         }
      }

      private void a(akw var1) {
         if (☃ != null) {
            ff ☃ = ☃.y_();
            if (☃ != null) {
               this.a(☃);
            }
         }
      }
   }
}
