public class sv extends sw {
   protected ata a;
   private boolean f;

   public sv(ps var1, adm var2) {
      super(snowman, snowman);
   }

   @Override
   protected asy a() {
      this.a = new ata();
      this.a.a(true);
      return new asy(this.a);
   }

   @Override
   protected boolean b() {
      return this.b.C || this.h() && this.o() || this.b.au() && this.b instanceof we && this.b.m instanceof tn;
   }

   @Override
   protected aui c() {
      return new aui(this.b.s, this.p(), this.b.u);
   }

   private int p() {
      if (this.b.V() && this.h()) {
         int snowman = (int)this.b.aR().b;
         afh snowmanx = this.c.p(new cj(ns.c(this.b.s), snowman, ns.c(this.b.u))).c();
         int snowmanxx = 0;

         while (snowmanx == afi.i || snowmanx == afi.j) {
            snowmanx = this.c.p(new cj(ns.c(this.b.s), ++snowman, ns.c(this.b.u))).c();
            if (++snowmanxx > 16) {
               return (int)this.b.aR().b;
            }
         }

         return snowman;
      } else {
         return (int)(this.b.aR().b + 0.5);
      }
   }

   @Override
   protected void d() {
      super.d();
      if (this.f) {
         if (this.c.i(new cj(ns.c(this.b.s), (int)(this.b.aR().b + 0.5), ns.c(this.b.u)))) {
            return;
         }

         for (int snowman = 0; snowman < this.d.d(); snowman++) {
            asv snowmanx = this.d.a(snowman);
            if (this.c.i(new cj(snowmanx.a, snowmanx.b, snowmanx.c))) {
               this.d.b(snowman - 1);
               return;
            }
         }
      }
   }

   @Override
   protected boolean a(aui var1, aui var2, int var3, int var4, int var5) {
      int snowman = ns.c(snowman.a);
      int snowmanx = ns.c(snowman.c);
      double snowmanxx = snowman.a - snowman.a;
      double snowmanxxx = snowman.c - snowman.c;
      double snowmanxxxx = snowmanxx * snowmanxx + snowmanxxx * snowmanxxx;
      if (snowmanxxxx < 1.0E-8) {
         return false;
      } else {
         double snowmanxxxxx = 1.0 / Math.sqrt(snowmanxxxx);
         snowmanxx *= snowmanxxxxx;
         snowmanxxx *= snowmanxxxxx;
         snowman += 2;
         snowman += 2;
         if (!this.a(snowman, (int)snowman.b, snowmanx, snowman, snowman, snowman, snowman, snowmanxx, snowmanxxx)) {
            return false;
         } else {
            snowman -= 2;
            snowman -= 2;
            double snowmanxxxxxx = 1.0 / Math.abs(snowmanxx);
            double snowmanxxxxxxx = 1.0 / Math.abs(snowmanxxx);
            double snowmanxxxxxxxx = snowman * 1 - snowman.a;
            double snowmanxxxxxxxxx = snowmanx * 1 - snowman.c;
            if (snowmanxx >= 0.0) {
               snowmanxxxxxxxx++;
            }

            if (snowmanxxx >= 0.0) {
               snowmanxxxxxxxxx++;
            }

            snowmanxxxxxxxx /= snowmanxx;
            snowmanxxxxxxxxx /= snowmanxxx;
            int snowmanxxxxxxxxxx = snowmanxx < 0.0 ? -1 : 1;
            int snowmanxxxxxxxxxxx = snowmanxxx < 0.0 ? -1 : 1;
            int snowmanxxxxxxxxxxxx = ns.c(snowman.a);
            int snowmanxxxxxxxxxxxxx = ns.c(snowman.c);
            int snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx - snowman;
            int snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx - snowmanx;

            while (snowmanxxxxxxxxxxxxxx * snowmanxxxxxxxxxx > 0 || snowmanxxxxxxxxxxxxxxx * snowmanxxxxxxxxxxx > 0) {
               if (snowmanxxxxxxxx < snowmanxxxxxxxxx) {
                  snowmanxxxxxxxx += snowmanxxxxxx;
                  snowman += snowmanxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx - snowman;
               } else {
                  snowmanxxxxxxxxx += snowmanxxxxxxx;
                  snowmanx += snowmanxxxxxxxxxxx;
                  snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx - snowmanx;
               }

               if (!this.a(snowman, (int)snowman.b, snowmanx, snowman, snowman, snowman, snowman, snowmanxx, snowmanxxx)) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private boolean a(int var1, int var2, int var3, int var4, int var5, int var6, aui var7, double var8, double var10) {
      int snowman = snowman - snowman / 2;
      int snowmanx = snowman - snowman / 2;
      if (!this.b(snowman, snowman, snowmanx, snowman, snowman, snowman, snowman, snowman, snowman)) {
         return false;
      } else {
         for (int snowmanxx = snowman; snowmanxx < snowman + snowman; snowmanxx++) {
            for (int snowmanxxx = snowmanx; snowmanxxx < snowmanx + snowman; snowmanxxx++) {
               double snowmanxxxx = snowmanxx + 0.5 - snowman.a;
               double snowmanxxxxx = snowmanxxx + 0.5 - snowman.c;
               if (!(snowmanxxxx * snowman + snowmanxxxxx * snowman < 0.0)) {
                  afh snowmanxxxxxx = this.c.p(new cj(snowmanxx, snowman - 1, snowmanxxx)).c();
                  arm snowmanxxxxxxx = snowmanxxxxxx.t();
                  if (snowmanxxxxxxx == arm.a) {
                     return false;
                  }

                  if (snowmanxxxxxxx == arm.h && !this.b.V()) {
                     return false;
                  }

                  if (snowmanxxxxxxx == arm.i) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private boolean b(int var1, int var2, int var3, int var4, int var5, int var6, aui var7, double var8, double var10) {
      for (cj snowman : cj.a(new cj(snowman, snowman, snowman), new cj(snowman + snowman - 1, snowman + snowman - 1, snowman + snowman - 1))) {
         double snowmanx = snowman.n() + 0.5 - snowman.a;
         double snowmanxx = snowman.p() + 0.5 - snowman.c;
         if (!(snowmanx * snowman + snowmanxx * snowman < 0.0)) {
            afh snowmanxxx = this.c.p(snowman).c();
            if (!snowmanxxx.b((adq)this.c, snowman)) {
               return false;
            }
         }
      }

      return true;
   }

   public void a(boolean var1) {
      this.a.c(snowman);
   }

   public boolean e() {
      return this.a.e();
   }

   public void b(boolean var1) {
      this.a.b(snowman);
   }

   public void c(boolean var1) {
      this.a.a(snowman);
   }

   public boolean g() {
      return this.a.b();
   }

   public void d(boolean var1) {
      this.a.d(snowman);
   }

   public boolean h() {
      return this.a.d();
   }

   public void e(boolean var1) {
      this.f = snowman;
   }
}
