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
      this.a = ☃;
   }

   public void a(adp.a var1) {
      this.c = ☃;
      ☃.a(this.b.bA);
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
         this.c = ☃;
      }

      this.a(this.c);
   }

   public void a() {
      this.g++;
      if (this.h) {
         int ☃ = this.g - this.j;
         afh ☃x = this.a.p(this.i).c();
         if (☃x.t() == arm.a) {
            this.h = false;
         } else {
            float ☃xx = ☃x.a(this.b, this.b.o, this.i) * (☃ + 1);
            int ☃xxx = (int)(☃xx * 10.0F);
            if (☃xxx != this.k) {
               this.a.c(this.b.F(), this.i, ☃xxx);
               this.k = ☃xxx;
            }

            if (☃xx >= 1.0F) {
               this.h = false;
               this.b(this.i);
            }
         }
      } else if (this.d) {
         afh ☃ = this.a.p(this.f).c();
         if (☃.t() == arm.a) {
            this.a.c(this.b.F(), this.f, -1);
            this.k = -1;
            this.d = false;
         } else {
            int ☃x = this.g - this.e;
            float ☃xxxx = ☃.a(this.b, this.b.o, this.i) * (☃x + 1);
            int ☃xxxxx = (int)(☃xxxx * 10.0F);
            if (☃xxxxx != this.k) {
               this.a.c(this.b.F(), this.f, ☃xxxxx);
               this.k = ☃xxxxx;
            }
         }
      }
   }

   public void a(cj var1, cq var2) {
      if (this.d()) {
         if (!this.a.a(null, ☃, ☃)) {
            this.b(☃);
         }
      } else {
         afh ☃ = this.a.p(☃).c();
         if (this.c.c()) {
            if (this.c == adp.a.e) {
               return;
            }

            if (!this.b.cn()) {
               zx ☃x = this.b.bZ();
               if (☃x == null) {
                  return;
               }

               if (!☃x.c(☃)) {
                  return;
               }
            }
         }

         this.a.a(null, ☃, ☃);
         this.e = this.g;
         float ☃xx = 1.0F;
         if (☃.t() != arm.a) {
            ☃.a(this.a, ☃, (wn)this.b);
            ☃xx = ☃.a(this.b, this.b.o, ☃);
         }

         if (☃.t() != arm.a && ☃xx >= 1.0F) {
            this.b(☃);
         } else {
            this.d = true;
            this.f = ☃;
            int ☃xxx = (int)(☃xx * 10.0F);
            this.a.c(this.b.F(), ☃, ☃xxx);
            this.k = ☃xxx;
         }
      }
   }

   public void a(cj var1) {
      if (☃.equals(this.f)) {
         int ☃ = this.g - this.e;
         afh ☃x = this.a.p(☃).c();
         if (☃x.t() != arm.a) {
            float ☃xx = ☃x.a(this.b, this.b.o, ☃) * (☃ + 1);
            if (☃xx >= 0.7F) {
               this.d = false;
               this.a.c(this.b.F(), ☃, -1);
               this.b(☃);
            } else if (!this.h) {
               this.d = false;
               this.h = true;
               this.i = ☃;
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
      alz ☃ = this.a.p(☃);
      ☃.c().a(this.a, ☃, ☃, (wn)this.b);
      boolean ☃x = this.a.g(☃);
      if (☃x) {
         ☃.c().d(this.a, ☃, ☃);
      }

      return ☃x;
   }

   public boolean b(cj var1) {
      if (this.c.d() && this.b.bA() != null && this.b.bA().b() instanceof aay) {
         return false;
      } else {
         alz ☃ = this.a.p(☃);
         akw ☃x = this.a.s(☃);
         if (this.c.c()) {
            if (this.c == adp.a.e) {
               return false;
            }

            if (!this.b.cn()) {
               zx ☃xx = this.b.bZ();
               if (☃xx == null) {
                  return false;
               }

               if (!☃xx.c(☃.c())) {
                  return false;
               }
            }
         }

         this.a.a(this.b, 2001, ☃, afh.f(☃));
         boolean ☃xxx = this.c(☃);
         if (this.d()) {
            this.b.a.a(new fv(this.a, ☃));
         } else {
            zx ☃xxxx = this.b.bZ();
            boolean ☃xxxxx = this.b.b(☃.c());
            if (☃xxxx != null) {
               ☃xxxx.a(this.a, ☃.c(), ☃, this.b);
               if (☃xxxx.b == 0) {
                  this.b.ca();
               }
            }

            if (☃xxx && ☃xxxxx) {
               ☃.c().a(this.a, this.b, ☃, ☃, ☃x);
            }
         }

         return ☃xxx;
      }
   }

   public boolean a(wn var1, adm var2, zx var3) {
      if (this.c == adp.a.e) {
         return false;
      } else {
         int ☃ = ☃.b;
         int ☃x = ☃.i();
         zx ☃xx = ☃.a(☃, ☃);
         if (☃xx != ☃ || ☃xx != null && (☃xx.b != ☃ || ☃xx.l() > 0 || ☃xx.i() != ☃x)) {
            ☃.bi.a[☃.bi.c] = ☃xx;
            if (this.d()) {
               ☃xx.b = ☃;
               if (☃xx.e()) {
                  ☃xx.b(☃x);
               }
            }

            if (☃xx.b == 0) {
               ☃.bi.a[☃.bi.c] = null;
            }

            if (!☃.bS()) {
               ((lf)☃).a(☃.bj);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public boolean a(wn var1, adm var2, zx var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (this.c == adp.a.e) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof oo) {
            afh ☃x = ☃.p(☃).c();
            oo ☃xx = (oo)☃;
            if (☃xx instanceof aky && ☃x instanceof afs) {
               ☃xx = ((afs)☃x).f(☃, ☃);
            }

            if (☃xx != null) {
               ☃.a((og)☃xx);
               return true;
            }
         } else if (☃ instanceof og) {
            ☃.a((og)☃);
            return true;
         }

         return false;
      } else {
         if (!☃.av() || ☃.bA() == null) {
            alz ☃ = ☃.p(☃);
            if (☃.c().a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃)) {
               return true;
            }
         }

         if (☃ == null) {
            return false;
         } else if (this.d()) {
            int ☃ = ☃.i();
            int ☃xxx = ☃.b;
            boolean ☃xxxx = ☃.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
            ☃.b(☃);
            ☃.b = ☃xxx;
            return ☃xxxx;
         } else {
            return ☃.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         }
      }
   }

   public void a(le var1) {
      this.a = ☃;
   }
}
