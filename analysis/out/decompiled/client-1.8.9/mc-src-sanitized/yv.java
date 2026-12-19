public class yv extends zw {
   private afh a;

   public yv(afh var1) {
      this.h = 1;
      this.a = snowman;
      this.a(yz.f);
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      boolean snowman = this.a == afi.a;
      auh snowmanx = this.a(snowman, snowman, snowman);
      if (snowmanx == null) {
         return snowman;
      } else {
         if (snowmanx.a == auh.a.b) {
            cj snowmanxx = snowmanx.a();
            if (!snowman.a(snowman, snowmanxx)) {
               return snowman;
            }

            if (snowman) {
               if (!snowman.a(snowmanxx.a(snowmanx.b), snowmanx.b, snowman)) {
                  return snowman;
               }

               alz snowmanxxx = snowman.p(snowmanxx);
               arm snowmanxxxx = snowmanxxx.c().t();
               if (snowmanxxxx == arm.h && snowmanxxx.b(ahv.b) == 0) {
                  snowman.g(snowmanxx);
                  snowman.b(na.ad[zw.b(this)]);
                  return this.a(snowman, snowman, zy.ax);
               }

               if (snowmanxxxx == arm.i && snowmanxxx.b(ahv.b) == 0) {
                  snowman.g(snowmanxx);
                  snowman.b(na.ad[zw.b(this)]);
                  return this.a(snowman, snowman, zy.ay);
               }
            } else {
               if (this.a == afi.a) {
                  return new zx(zy.aw);
               }

               cj snowmanxxxxx = snowmanxx.a(snowmanx.b);
               if (!snowman.a(snowmanxxxxx, snowmanx.b, snowman)) {
                  return snowman;
               }

               if (this.a(snowman, snowmanxxxxx) && !snowman.bA.d) {
                  snowman.b(na.ad[zw.b(this)]);
                  return new zx(zy.aw);
               }
            }
         }

         return snowman;
      }
   }

   private zx a(zx var1, wn var2, zw var3) {
      if (snowman.bA.d) {
         return snowman;
      } else if (--snowman.b <= 0) {
         return new zx(snowman);
      } else {
         if (!snowman.bi.a(new zx(snowman))) {
            snowman.a(new zx(snowman, 1, 0), false);
         }

         return snowman;
      }
   }

   public boolean a(adm var1, cj var2) {
      if (this.a == afi.a) {
         return false;
      } else {
         arm snowman = snowman.p(snowman).c().t();
         boolean snowmanx = !snowman.a();
         if (!snowman.d(snowman) && !snowmanx) {
            return false;
         } else {
            if (snowman.t.n() && this.a == afi.i) {
               int snowmanxx = snowman.n();
               int snowmanxxx = snowman.o();
               int snowmanxxxx = snowman.p();
               snowman.a(snowmanxx + 0.5F, snowmanxxx + 0.5F, snowmanxxxx + 0.5F, "random.fizz", 0.5F, 2.6F + (snowman.s.nextFloat() - snowman.s.nextFloat()) * 0.8F);

               for (int snowmanxxxxx = 0; snowmanxxxxx < 8; snowmanxxxxx++) {
                  snowman.a(cy.m, snowmanxx + Math.random(), snowmanxxx + Math.random(), snowmanxxxx + Math.random(), 0.0, 0.0, 0.0);
               }
            } else {
               if (!snowman.D && snowmanx && !snowman.d()) {
                  snowman.b(snowman, true);
               }

               snowman.a(snowman, this.a.Q(), 3);
            }

            return true;
         }
      }
   }
}
