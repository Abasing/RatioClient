public class tg {
   private adm a;
   private boolean b;
   private int c = -1;
   private int d;
   private int e;
   private tf f;
   private int g;
   private int h;
   private int i;

   public tg(adm var1) {
      this.a = snowman;
   }

   public void a() {
      if (this.a.w()) {
         this.c = 0;
      } else if (this.c != 2) {
         if (this.c == 0) {
            float snowman = this.a.c(0.0F);
            if (snowman < 0.5 || snowman > 0.501) {
               return;
            }

            this.c = this.a.s.nextInt(10) == 0 ? 1 : 2;
            this.b = false;
            if (this.c == 2) {
               return;
            }
         }

         if (this.c != -1) {
            if (!this.b) {
               if (!this.b()) {
                  return;
               }

               this.b = true;
            }

            if (this.e > 0) {
               this.e--;
            } else {
               this.e = 2;
               if (this.d > 0) {
                  this.c();
                  this.d--;
               } else {
                  this.c = 2;
               }
            }
         }
      }
   }

   private boolean b() {
      for (wn snowman : this.a.j) {
         if (!snowman.v()) {
            this.f = this.a.ae().a(new cj(snowman), 1);
            if (this.f != null && this.f.c() >= 10 && this.f.d() >= 20 && this.f.e() >= 20) {
               cj snowmanx = this.f.a();
               float snowmanxx = this.f.b();
               boolean snowmanxxx = false;

               for (int snowmanxxxx = 0; snowmanxxxx < 10; snowmanxxxx++) {
                  float snowmanxxxxx = this.a.s.nextFloat() * (float) Math.PI * 2.0F;
                  this.g = snowmanx.n() + (int)(ns.b(snowmanxxxxx) * snowmanxx * 0.9);
                  this.h = snowmanx.o();
                  this.i = snowmanx.p() + (int)(ns.a(snowmanxxxxx) * snowmanxx * 0.9);
                  snowmanxxx = false;

                  for (tf snowmanxxxxxx : this.a.ae().b()) {
                     if (snowmanxxxxxx != this.f && snowmanxxxxxx.a(new cj(this.g, this.h, this.i))) {
                        snowmanxxx = true;
                        break;
                     }
                  }

                  if (!snowmanxxx) {
                     break;
                  }
               }

               if (snowmanxxx) {
                  return false;
               }

               aui snowmanxxxx = this.a(new cj(this.g, this.h, this.i));
               if (snowmanxxxx != null) {
                  this.e = 0;
                  this.d = 20;
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean c() {
      aui snowman = this.a(new cj(this.g, this.h, this.i));
      if (snowman == null) {
         return false;
      } else {
         we snowmanx;
         try {
            snowmanx = new we(this.a);
            snowmanx.a(this.a.E(new cj(snowmanx)), null);
            snowmanx.m(false);
         } catch (Exception var4) {
            var4.printStackTrace();
            return false;
         }

         snowmanx.b(snowman.a, snowman.b, snowman.c, this.a.s.nextFloat() * 360.0F, 0.0F);
         this.a.d(snowmanx);
         cj snowmanxx = this.f.a();
         snowmanx.a(snowmanxx, this.f.b());
         return true;
      }
   }

   private aui a(cj var1) {
      for (int snowman = 0; snowman < 10; snowman++) {
         cj snowmanx = snowman.a(this.a.s.nextInt(16) - 8, this.a.s.nextInt(6) - 3, this.a.s.nextInt(16) - 8);
         if (this.f.a(snowmanx) && adt.a(ps.a.a, this.a, snowmanx)) {
            return new aui(snowmanx.n(), snowmanx.o(), snowmanx.p());
         }
      }

      return null;
   }
}
