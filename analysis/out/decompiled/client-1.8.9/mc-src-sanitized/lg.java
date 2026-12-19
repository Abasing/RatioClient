public class lg {
   public adm a;
   public lf b;
   private adp.a c = adp.a.a;
   private boolean d;
   private int e;
   private cj f = cj.a;
   private int g;
   private boolean h;
   private cj i = cj.a;
   private int j;
   private int k = -1;

   public lg(adm var1) {
      this.a = snowman;
   }

   public void a(adp.a var1) {
      this.c = snowman;
      snowman.a(this.b.bA);
      this.b.t();
      this.b.b.ap().a(new gz(gz.a.b, this.b));
   }

   public adp.a b() {
      return this.c;
   }

   public boolean c() {
      return this.c.e();
   }

   public boolean d() {
      return this.c.d();
   }

   public void b(adp.a var1) {
      if (this.c == adp.a.a) {
         this.c = snowman;
      }

      this.a(this.c);
   }

   public void a() {
      this.g++;
      if (this.h) {
         int snowman = this.g - this.j;
         afh snowmanx = this.a.p(this.i).c();
         if (snowmanx.t() == arm.a) {
            this.h = false;
         } else {
            float snowmanxx = snowmanx.a(this.b, this.b.o, this.i) * (snowman + 1);
            int snowmanxxx = (int)(snowmanxx * 10.0F);
            if (snowmanxxx != this.k) {
               this.a.c(this.b.F(), this.i, snowmanxxx);
               this.k = snowmanxxx;
            }

            if (snowmanxx >= 1.0F) {
               this.h = false;
               this.b(this.i);
            }
         }
      } else if (this.d) {
         afh snowman = this.a.p(this.f).c();
         if (snowman.t() == arm.a) {
            this.a.c(this.b.F(), this.f, -1);
            this.k = -1;
            this.d = false;
         } else {
            int snowmanx = this.g - this.e;
            float snowmanxxxx = snowman.a(this.b, this.b.o, this.i) * (snowmanx + 1);
            int snowmanxxxxx = (int)(snowmanxxxx * 10.0F);
            if (snowmanxxxxx != this.k) {
               this.a.c(this.b.F(), this.f, snowmanxxxxx);
               this.k = snowmanxxxxx;
            }
         }
      }
   }

   public void a(cj var1, cq var2) {
      if (this.d()) {
         if (!this.a.a(null, snowman, snowman)) {
            this.b(snowman);
         }
      } else {
         afh snowman = this.a.p(snowman).c();
         if (this.c.c()) {
            if (this.c == adp.a.e) {
               return;
            }

            if (!this.b.cn()) {
               zx snowmanx = this.b.bZ();
               if (snowmanx == null) {
                  return;
               }

               if (!snowmanx.c(snowman)) {
                  return;
               }
            }
         }

         this.a.a(null, snowman, snowman);
         this.e = this.g;
         float snowmanxx = 1.0F;
         if (snowman.t() != arm.a) {
            snowman.a(this.a, snowman, (wn)this.b);
            snowmanxx = snowman.a(this.b, this.b.o, snowman);
         }

         if (snowman.t() != arm.a && snowmanxx >= 1.0F) {
            this.b(snowman);
         } else {
            this.d = true;
            this.f = snowman;
            int snowmanxxx = (int)(snowmanxx * 10.0F);
            this.a.c(this.b.F(), snowman, snowmanxxx);
            this.k = snowmanxxx;
         }
      }
   }

   public void a(cj var1) {
      if (snowman.equals(this.f)) {
         int snowman = this.g - this.e;
         afh snowmanx = this.a.p(snowman).c();
         if (snowmanx.t() != arm.a) {
            float snowmanxx = snowmanx.a(this.b, this.b.o, snowman) * (snowman + 1);
            if (snowmanxx >= 0.7F) {
               this.d = false;
               this.a.c(this.b.F(), snowman, -1);
               this.b(snowman);
            } else if (!this.h) {
               this.d = false;
               this.h = true;
               this.i = snowman;
               this.j = this.e;
            }
         }
      }
   }

   public void e() {
      this.d = false;
      this.a.c(this.b.F(), this.f, -1);
   }

   private boolean c(cj var1) {
      alz snowman = this.a.p(snowman);
      snowman.c().a(this.a, snowman, snowman, (wn)this.b);
      boolean snowmanx = this.a.g(snowman);
      if (snowmanx) {
         snowman.c().d(this.a, snowman, snowman);
      }

      return snowmanx;
   }

   public boolean b(cj var1) {
      if (this.c.d() && this.b.bA() != null && this.b.bA().b() instanceof aay) {
         return false;
      } else {
         alz snowman = this.a.p(snowman);
         akw snowmanx = this.a.s(snowman);
         if (this.c.c()) {
            if (this.c == adp.a.e) {
               return false;
            }

            if (!this.b.cn()) {
               zx snowmanxx = this.b.bZ();
               if (snowmanxx == null) {
                  return false;
               }

               if (!snowmanxx.c(snowman.c())) {
                  return false;
               }
            }
         }

         this.a.a(this.b, 2001, snowman, afh.f(snowman));
         boolean snowmanxxx = this.c(snowman);
         if (this.d()) {
            this.b.a.a(new fv(this.a, snowman));
         } else {
            zx snowmanxxxx = this.b.bZ();
            boolean snowmanxxxxx = this.b.b(snowman.c());
            if (snowmanxxxx != null) {
               snowmanxxxx.a(this.a, snowman.c(), snowman, this.b);
               if (snowmanxxxx.b == 0) {
                  this.b.ca();
               }
            }

            if (snowmanxxx && snowmanxxxxx) {
               snowman.c().a(this.a, this.b, snowman, snowman, snowmanx);
            }
         }

         return snowmanxxx;
      }
   }

   public boolean a(wn var1, adm var2, zx var3) {
      if (this.c == adp.a.e) {
         return false;
      } else {
         int snowman = snowman.b;
         int snowmanx = snowman.i();
         zx snowmanxx = snowman.a(snowman, snowman);
         if (snowmanxx != snowman || snowmanxx != null && (snowmanxx.b != snowman || snowmanxx.l() > 0 || snowmanxx.i() != snowmanx)) {
            snowman.bi.a[snowman.bi.c] = snowmanxx;
            if (this.d()) {
               snowmanxx.b = snowman;
               if (snowmanxx.e()) {
                  snowmanxx.b(snowmanx);
               }
            }

            if (snowmanxx.b == 0) {
               snowman.bi.a[snowman.bi.c] = null;
            }

            if (!snowman.bS()) {
               ((lf)snowman).a(snowman.bj);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public boolean a(wn var1, adm var2, zx var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (this.c == adp.a.e) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof oo) {
            afh snowmanx = snowman.p(snowman).c();
            oo snowmanxx = (oo)snowman;
            if (snowmanxx instanceof aky && snowmanx instanceof afs) {
               snowmanxx = ((afs)snowmanx).f(snowman, snowman);
            }

            if (snowmanxx != null) {
               snowman.a((og)snowmanxx);
               return true;
            }
         } else if (snowman instanceof og) {
            snowman.a((og)snowman);
            return true;
         }

         return false;
      } else {
         if (!snowman.av() || snowman.bA() == null) {
            alz snowman = snowman.p(snowman);
            if (snowman.c().a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman)) {
               return true;
            }
         }

         if (snowman == null) {
            return false;
         } else if (this.d()) {
            int snowman = snowman.i();
            int snowmanxxx = snowman.b;
            boolean snowmanxxxx = snowman.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
            snowman.b(snowman);
            snowman.b = snowmanxxx;
            return snowmanxxxx;
         } else {
            return snowman.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         }
      }
   }

   public void a(le var1) {
      this.a = snowman;
   }
}
