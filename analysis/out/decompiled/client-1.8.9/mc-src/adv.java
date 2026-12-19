public class adv implements adq {
   protected int a;
   protected int b;
   protected amy[][] c;
   protected boolean d;
   protected adm e;

   public adv(adm var1, cj var2, cj var3, int var4) {
      this.e = ☃;
      this.a = ☃.n() - ☃ >> 4;
      this.b = ☃.p() - ☃ >> 4;
      int ☃ = ☃.n() + ☃ >> 4;
      int ☃x = ☃.p() + ☃ >> 4;
      this.c = new amy[☃ - this.a + 1][☃x - this.b + 1];
      this.d = true;

      for (int ☃xx = this.a; ☃xx <= ☃; ☃xx++) {
         for (int ☃xxx = this.b; ☃xxx <= ☃x; ☃xxx++) {
            this.c[☃xx - this.a][☃xxx - this.b] = ☃.a(☃xx, ☃xxx);
         }
      }

      for (int ☃xx = ☃.n() >> 4; ☃xx <= ☃.n() >> 4; ☃xx++) {
         for (int ☃xxx = ☃.p() >> 4; ☃xxx <= ☃.p() >> 4; ☃xxx++) {
            amy ☃xxxx = this.c[☃xx - this.a][☃xxx - this.b];
            if (☃xxxx != null && !☃xxxx.c(☃.o(), ☃.o())) {
               this.d = false;
            }
         }
      }
   }

   @Override
   public boolean W() {
      return this.d;
   }

   @Override
   public akw s(cj var1) {
      int ☃ = (☃.n() >> 4) - this.a;
      int ☃x = (☃.p() >> 4) - this.b;
      return this.c[☃][☃x].a(☃, amy.a.a);
   }

   @Override
   public int b(cj var1, int var2) {
      int ☃ = this.a(ads.a, ☃);
      int ☃x = this.a(ads.b, ☃);
      if (☃x < ☃) {
         ☃x = ☃;
      }

      return ☃ << 20 | ☃x << 4;
   }

   @Override
   public alz p(cj var1) {
      if (☃.o() >= 0 && ☃.o() < 256) {
         int ☃ = (☃.n() >> 4) - this.a;
         int ☃x = (☃.p() >> 4) - this.b;
         if (☃ >= 0 && ☃ < this.c.length && ☃x >= 0 && ☃x < this.c[☃].length) {
            amy ☃xx = this.c[☃][☃x];
            if (☃xx != null) {
               return ☃xx.g(☃);
            }
         }
      }

      return afi.a.Q();
   }

   @Override
   public ady b(cj var1) {
      return this.e.b(☃);
   }

   private int a(ads var1, cj var2) {
      if (☃ == ads.a && this.e.t.o()) {
         return 0;
      } else if (☃.o() >= 0 && ☃.o() < 256) {
         if (this.p(☃).c().s()) {
            int ☃ = 0;

            for (cq ☃x : cq.values()) {
               int ☃xx = this.b(☃, ☃.a(☃x));
               if (☃xx > ☃) {
                  ☃ = ☃xx;
               }

               if (☃ >= 15) {
                  return ☃;
               }
            }

            return ☃;
         } else {
            int ☃ = (☃.n() >> 4) - this.a;
            int ☃x = (☃.p() >> 4) - this.b;
            return this.c[☃][☃x].a(☃, ☃);
         }
      } else {
         return ☃.c;
      }
   }

   @Override
   public boolean d(cj var1) {
      return this.p(☃).c().t() == arm.a;
   }

   public int b(ads var1, cj var2) {
      if (☃.o() >= 0 && ☃.o() < 256) {
         int ☃ = (☃.n() >> 4) - this.a;
         int ☃x = (☃.p() >> 4) - this.b;
         return this.c[☃][☃x].a(☃, ☃);
      } else {
         return ☃.c;
      }
   }

   @Override
   public int a(cj var1, cq var2) {
      alz ☃ = this.p(☃);
      return ☃.c().b(this, ☃, ☃, ☃);
   }

   @Override
   public adr G() {
      return this.e.G();
   }
}
