public class adv implements adq {
   protected int a;
   protected int b;
   protected amy[][] c;
   protected boolean d;
   protected adm e;

   public adv(adm var1, cj var2, cj var3, int var4) {
      this.e = snowman;
      this.a = snowman.n() - snowman >> 4;
      this.b = snowman.p() - snowman >> 4;
      int snowman = snowman.n() + snowman >> 4;
      int snowmanx = snowman.p() + snowman >> 4;
      this.c = new amy[snowman - this.a + 1][snowmanx - this.b + 1];
      this.d = true;

      for (int snowmanxx = this.a; snowmanxx <= snowman; snowmanxx++) {
         for (int snowmanxxx = this.b; snowmanxxx <= snowmanx; snowmanxxx++) {
            this.c[snowmanxx - this.a][snowmanxxx - this.b] = snowman.a(snowmanxx, snowmanxxx);
         }
      }

      for (int snowmanxx = snowman.n() >> 4; snowmanxx <= snowman.n() >> 4; snowmanxx++) {
         for (int snowmanxxx = snowman.p() >> 4; snowmanxxx <= snowman.p() >> 4; snowmanxxx++) {
            amy snowmanxxxx = this.c[snowmanxx - this.a][snowmanxxx - this.b];
            if (snowmanxxxx != null && !snowmanxxxx.c(snowman.o(), snowman.o())) {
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
      int snowman = (snowman.n() >> 4) - this.a;
      int snowmanx = (snowman.p() >> 4) - this.b;
      return this.c[snowman][snowmanx].a(snowman, amy.a.a);
   }

   @Override
   public int b(cj var1, int var2) {
      int snowman = this.a(ads.a, snowman);
      int snowmanx = this.a(ads.b, snowman);
      if (snowmanx < snowman) {
         snowmanx = snowman;
      }

      return snowman << 20 | snowmanx << 4;
   }

   @Override
   public alz p(cj var1) {
      if (snowman.o() >= 0 && snowman.o() < 256) {
         int snowman = (snowman.n() >> 4) - this.a;
         int snowmanx = (snowman.p() >> 4) - this.b;
         if (snowman >= 0 && snowman < this.c.length && snowmanx >= 0 && snowmanx < this.c[snowman].length) {
            amy snowmanxx = this.c[snowman][snowmanx];
            if (snowmanxx != null) {
               return snowmanxx.g(snowman);
            }
         }
      }

      return afi.a.Q();
   }

   @Override
   public ady b(cj var1) {
      return this.e.b(snowman);
   }

   private int a(ads var1, cj var2) {
      if (snowman == ads.a && this.e.t.o()) {
         return 0;
      } else if (snowman.o() >= 0 && snowman.o() < 256) {
         if (this.p(snowman).c().s()) {
            int snowman = 0;

            for (cq snowmanx : cq.values()) {
               int snowmanxx = this.b(snowman, snowman.a(snowmanx));
               if (snowmanxx > snowman) {
                  snowman = snowmanxx;
               }

               if (snowman >= 15) {
                  return snowman;
               }
            }

            return snowman;
         } else {
            int snowman = (snowman.n() >> 4) - this.a;
            int snowmanx = (snowman.p() >> 4) - this.b;
            return this.c[snowman][snowmanx].a(snowman, snowman);
         }
      } else {
         return snowman.c;
      }
   }

   @Override
   public boolean d(cj var1) {
      return this.p(snowman).c().t() == arm.a;
   }

   public int b(ads var1, cj var2) {
      if (snowman.o() >= 0 && snowman.o() < 256) {
         int snowman = (snowman.n() >> 4) - this.a;
         int snowmanx = (snowman.p() >> 4) - this.b;
         return this.c[snowman][snowmanx].a(snowman, snowman);
      } else {
         return snowman.c;
      }
   }

   @Override
   public int a(cj var1, cq var2) {
      alz snowman = this.p(snowman);
      return snowman.c().b(this, snowman, snowman, snowman);
   }

   @Override
   public adr G() {
      return this.e.G();
   }
}
