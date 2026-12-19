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
      this.a = ☃;
   }

   public void a() {
      if (this.a.w()) {
         this.c = 0;
      } else if (this.c != 2) {
         if (this.c == 0) {
            float ☃ = this.a.c(0.0F);
            if (☃ < 0.5 || ☃ > 0.501) {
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
      for (wn ☃ : this.a.j) {
         if (!☃.v()) {
            this.f = this.a.ae().a(new cj(☃), 1);
            if (this.f != null && this.f.c() >= 10 && this.f.d() >= 20 && this.f.e() >= 20) {
               cj ☃x = this.f.a();
               float ☃xx = this.f.b();
               boolean ☃xxx = false;

               for (int ☃xxxx = 0; ☃xxxx < 10; ☃xxxx++) {
                  float ☃xxxxx = this.a.s.nextFloat() * (float) Math.PI * 2.0F;
                  this.g = ☃x.n() + (int)(ns.b(☃xxxxx) * ☃xx * 0.9);
                  this.h = ☃x.o();
                  this.i = ☃x.p() + (int)(ns.a(☃xxxxx) * ☃xx * 0.9);
                  ☃xxx = false;

                  for (tf ☃xxxxxx : this.a.ae().b()) {
                     if (☃xxxxxx != this.f && ☃xxxxxx.a(new cj(this.g, this.h, this.i))) {
                        ☃xxx = true;
                        break;
                     }
                  }

                  if (!☃xxx) {
                     break;
                  }
               }

               if (☃xxx) {
                  return false;
               }

               aui ☃xxxx = this.a(new cj(this.g, this.h, this.i));
               if (☃xxxx != null) {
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
      aui ☃ = this.a(new cj(this.g, this.h, this.i));
      if (☃ == null) {
         return false;
      } else {
         we ☃x;
         try {
            ☃x = new we(this.a);
            ☃x.a(this.a.E(new cj(☃x)), null);
            ☃x.m(false);
         } catch (Exception var4) {
            var4.printStackTrace();
            return false;
         }

         ☃x.b(☃.a, ☃.b, ☃.c, this.a.s.nextFloat() * 360.0F, 0.0F);
         this.a.d(☃x);
         cj ☃xx = this.f.a();
         ☃x.a(☃xx, this.f.b());
         return true;
      }
   }

   private aui a(cj var1) {
      for (int ☃ = 0; ☃ < 10; ☃++) {
         cj ☃x = ☃.a(this.a.s.nextInt(16) - 8, this.a.s.nextInt(6) - 3, this.a.s.nextInt(16) - 8);
         if (this.f.a(☃x) && adt.a(ps.a.a, this.a, ☃x)) {
            return new aui(☃x.n(), ☃x.o(), ☃x.p());
         }
      }

      return null;
   }
}
