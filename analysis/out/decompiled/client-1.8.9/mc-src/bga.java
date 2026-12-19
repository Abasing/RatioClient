public class bga {
   protected final bfr a;
   protected final adm b;
   protected int c;
   protected int d;
   protected int e;
   public bht[] f;

   public bga(adm var1, int var2, bfr var3, bhu var4) {
      this.a = ☃;
      this.b = ☃;
      this.a(☃);
      this.a(☃);
   }

   protected void a(bhu var1) {
      int ☃ = this.d * this.c * this.e;
      this.f = new bht[☃];
      int ☃x = 0;

      for (int ☃xx = 0; ☃xx < this.d; ☃xx++) {
         for (int ☃xxx = 0; ☃xxx < this.c; ☃xxx++) {
            for (int ☃xxxx = 0; ☃xxxx < this.e; ☃xxxx++) {
               int ☃xxxxx = (☃xxxx * this.c + ☃xxx) * this.d + ☃xx;
               cj ☃xxxxxx = new cj(☃xx * 16, ☃xxx * 16, ☃xxxx * 16);
               this.f[☃xxxxx] = ☃.a(this.b, this.a, ☃xxxxxx, ☃x++);
            }
         }
      }
   }

   public void a() {
      for (bht ☃ : this.f) {
         ☃.a();
      }
   }

   protected void a(int var1) {
      int ☃ = ☃ * 2 + 1;
      this.d = ☃;
      this.c = 16;
      this.e = ☃;
   }

   public void a(double var1, double var3) {
      int ☃ = ns.c(☃) - 8;
      int ☃x = ns.c(☃) - 8;
      int ☃xx = this.d * 16;

      for (int ☃xxx = 0; ☃xxx < this.d; ☃xxx++) {
         int ☃xxxx = this.a(☃, ☃xx, ☃xxx);

         for (int ☃xxxxx = 0; ☃xxxxx < this.e; ☃xxxxx++) {
            int ☃xxxxxx = this.a(☃x, ☃xx, ☃xxxxx);

            for (int ☃xxxxxxx = 0; ☃xxxxxxx < this.c; ☃xxxxxxx++) {
               int ☃xxxxxxxx = ☃xxxxxxx * 16;
               bht ☃xxxxxxxxx = this.f[(☃xxxxx * this.c + ☃xxxxxxx) * this.d + ☃xxx];
               cj ☃xxxxxxxxxx = new cj(☃xxxx, ☃xxxxxxxx, ☃xxxxxx);
               if (!☃xxxxxxxxxx.equals(☃xxxxxxxxx.j())) {
                  ☃xxxxxxxxx.a(☃xxxxxxxxxx);
               }
            }
         }
      }
   }

   private int a(int var1, int var2, int var3) {
      int ☃ = ☃ * 16;
      int ☃x = ☃ - ☃ + ☃ / 2;
      if (☃x < 0) {
         ☃x -= ☃ - 1;
      }

      return ☃ - ☃x / ☃ * ☃;
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      int ☃ = ns.a(☃, 16);
      int ☃x = ns.a(☃, 16);
      int ☃xx = ns.a(☃, 16);
      int ☃xxx = ns.a(☃, 16);
      int ☃xxxx = ns.a(☃, 16);
      int ☃xxxxx = ns.a(☃, 16);

      for (int ☃xxxxxx = ☃; ☃xxxxxx <= ☃xxx; ☃xxxxxx++) {
         int ☃xxxxxxx = ☃xxxxxx % this.d;
         if (☃xxxxxxx < 0) {
            ☃xxxxxxx += this.d;
         }

         for (int ☃xxxxxxxx = ☃x; ☃xxxxxxxx <= ☃xxxx; ☃xxxxxxxx++) {
            int ☃xxxxxxxxx = ☃xxxxxxxx % this.c;
            if (☃xxxxxxxxx < 0) {
               ☃xxxxxxxxx += this.c;
            }

            for (int ☃xxxxxxxxxx = ☃xx; ☃xxxxxxxxxx <= ☃xxxxx; ☃xxxxxxxxxx++) {
               int ☃xxxxxxxxxxx = ☃xxxxxxxxxx % this.e;
               if (☃xxxxxxxxxxx < 0) {
                  ☃xxxxxxxxxxx += this.e;
               }

               int ☃xxxxxxxxxxxx = (☃xxxxxxxxxxx * this.c + ☃xxxxxxxxx) * this.d + ☃xxxxxxx;
               bht ☃xxxxxxxxxxxxx = this.f[☃xxxxxxxxxxxx];
               ☃xxxxxxxxxxxxx.a(true);
            }
         }
      }
   }

   protected bht a(cj var1) {
      int ☃ = ns.a(☃.n(), 16);
      int ☃x = ns.a(☃.o(), 16);
      int ☃xx = ns.a(☃.p(), 16);
      if (☃x >= 0 && ☃x < this.c) {
         ☃ %= this.d;
         if (☃ < 0) {
            ☃ += this.d;
         }

         ☃xx %= this.e;
         if (☃xx < 0) {
            ☃xx += this.e;
         }

         int ☃xxx = (☃xx * this.c + ☃x) * this.d + ☃;
         return this.f[☃xxx];
      } else {
         return null;
      }
   }
}
