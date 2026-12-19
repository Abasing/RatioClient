public class bda {
   private final ave a;
   private final bcy b;
   private cj c = new cj(-1, -1, -1);
   private zx d;
   private float e;
   private float f;
   private int g;
   private boolean h;
   private adp.a i = adp.a.b;
   private int j;

   public bda(ave var1, bcy var2) {
      this.a = ☃;
      this.b = ☃;
   }

   public static void a(ave var0, bda var1, cj var2, cq var3) {
      if (!☃.f.a(☃.h, ☃, ☃)) {
         ☃.a(☃, ☃);
      }
   }

   public void a(wn var1) {
      this.i.a(☃.bA);
   }

   public boolean a() {
      return this.i == adp.a.e;
   }

   public void a(adp.a var1) {
      this.i = ☃;
      this.i.a(this.a.h.bA);
   }

   public void b(wn var1) {
      ☃.y = -180.0F;
   }

   public boolean b() {
      return this.i.e();
   }

   public boolean a(cj var1, cq var2) {
      if (this.i.c()) {
         if (this.i == adp.a.e) {
            return false;
         }

         if (!this.a.h.cn()) {
            afh ☃ = this.a.f.p(☃).c();
            zx ☃x = this.a.h.bZ();
            if (☃x == null) {
               return false;
            }

            if (!☃x.c(☃)) {
               return false;
            }
         }
      }

      if (this.i.d() && this.a.h.bA() != null && this.a.h.bA().b() instanceof aay) {
         return false;
      } else {
         adm ☃xx = this.a.f;
         alz ☃xxx = ☃xx.p(☃);
         afh ☃xxxx = ☃xxx.c();
         if (☃xxxx.t() == arm.a) {
            return false;
         } else {
            ☃xx.b(2001, ☃, afh.f(☃xxx));
            boolean ☃xxxxx = ☃xx.g(☃);
            if (☃xxxxx) {
               ☃xxxx.d(☃xx, ☃, ☃xxx);
            }

            this.c = new cj(this.c.n(), -1, this.c.p());
            if (!this.i.d()) {
               zx ☃xxxxxx = this.a.h.bZ();
               if (☃xxxxxx != null) {
                  ☃xxxxxx.a(☃xx, ☃xxxx, ☃, this.a.h);
                  if (☃xxxxxx.b == 0) {
                     this.a.h.ca();
                  }
               }
            }

            return ☃xxxxx;
         }
      }
   }

   public boolean b(cj var1, cq var2) {
      if (this.i.c()) {
         if (this.i == adp.a.e) {
            return false;
         }

         if (!this.a.h.cn()) {
            afh ☃ = this.a.f.p(☃).c();
            zx ☃x = this.a.h.bZ();
            if (☃x == null) {
               return false;
            }

            if (!☃x.c(☃)) {
               return false;
            }
         }
      }

      if (!this.a.f.af().a(☃)) {
         return false;
      } else {
         if (this.i.d()) {
            this.b.a(new ir(ir.a.a, ☃, ☃));
            a(this.a, this, ☃, ☃);
            this.g = 5;
         } else if (!this.h || !this.a(☃)) {
            if (this.h) {
               this.b.a(new ir(ir.a.b, this.c, ☃));
            }

            this.b.a(new ir(ir.a.a, ☃, ☃));
            afh ☃xx = this.a.f.p(☃).c();
            boolean ☃xxx = ☃xx.t() != arm.a;
            if (☃xxx && this.e == 0.0F) {
               ☃xx.a(this.a.f, ☃, (wn)this.a.h);
            }

            if (☃xxx && ☃xx.a(this.a.h, this.a.h.o, ☃) >= 1.0F) {
               this.a(☃, ☃);
            } else {
               this.h = true;
               this.c = ☃;
               this.d = this.a.h.bA();
               this.e = 0.0F;
               this.f = 0.0F;
               this.a.f.c(this.a.h.F(), this.c, (int)(this.e * 10.0F) - 1);
            }
         }

         return true;
      }
   }

   public void c() {
      if (this.h) {
         this.b.a(new ir(ir.a.b, this.c, cq.a));
         this.h = false;
         this.e = 0.0F;
         this.a.f.c(this.a.h.F(), this.c, -1);
      }
   }

   public boolean c(cj var1, cq var2) {
      this.n();
      if (this.g > 0) {
         this.g--;
         return true;
      } else if (this.i.d() && this.a.f.af().a(☃)) {
         this.g = 5;
         this.b.a(new ir(ir.a.a, ☃, ☃));
         a(this.a, this, ☃, ☃);
         return true;
      } else if (this.a(☃)) {
         afh ☃ = this.a.f.p(☃).c();
         if (☃.t() == arm.a) {
            this.h = false;
            return false;
         } else {
            this.e = this.e + ☃.a(this.a.h, this.a.h.o, ☃);
            if (this.f % 4.0F == 0.0F) {
               this.a.W().a(new bpf(new jy(☃.H.c()), (☃.H.d() + 1.0F) / 8.0F, ☃.H.e() * 0.5F, ☃.n() + 0.5F, ☃.o() + 0.5F, ☃.p() + 0.5F));
            }

            this.f++;
            if (this.e >= 1.0F) {
               this.h = false;
               this.b.a(new ir(ir.a.c, ☃, ☃));
               this.a(☃, ☃);
               this.e = 0.0F;
               this.f = 0.0F;
               this.g = 5;
            }

            this.a.f.c(this.a.h.F(), this.c, (int)(this.e * 10.0F) - 1);
            return true;
         }
      } else {
         return this.b(☃, ☃);
      }
   }

   public float d() {
      return this.i.d() ? 5.0F : 4.5F;
   }

   public void e() {
      this.n();
      if (this.b.a().g()) {
         this.b.a().a();
      } else {
         this.b.a().l();
      }
   }

   private boolean a(cj var1) {
      zx ☃ = this.a.h.bA();
      boolean ☃x = this.d == null && ☃ == null;
      if (this.d != null && ☃ != null) {
         ☃x = ☃.b() == this.d.b() && zx.a(☃, this.d) && (☃.e() || ☃.i() == this.d.i());
      }

      return ☃.equals(this.c) && ☃x;
   }

   private void n() {
      int ☃ = this.a.h.bi.c;
      if (☃ != this.j) {
         this.j = ☃;
         this.b.a(new iv(this.j));
      }
   }

   public boolean a(bew var1, bdb var2, zx var3, cj var4, cq var5, aui var6) {
      this.n();
      float ☃ = (float)(☃.a - ☃.n());
      float ☃x = (float)(☃.b - ☃.o());
      float ☃xx = (float)(☃.c - ☃.p());
      boolean ☃xxx = false;
      if (!this.a.f.af().a(☃)) {
         return false;
      } else {
         if (this.i != adp.a.e) {
            alz ☃xxxx = ☃.p(☃);
            if ((!☃.av() || ☃.bA() == null) && ☃xxxx.c().a(☃, ☃, ☃xxxx, ☃, ☃, ☃, ☃x, ☃xx)) {
               ☃xxx = true;
            }

            if (!☃xxx && ☃ != null && ☃.b() instanceof yo) {
               yo ☃xxxxx = (yo)☃.b();
               if (!☃xxxxx.a(☃, ☃, ☃, ☃, ☃)) {
                  return false;
               }
            }
         }

         this.b.a(new ja(☃, ☃.a(), ☃.bi.h(), ☃, ☃x, ☃xx));
         if (☃xxx || this.i == adp.a.e) {
            return true;
         } else if (☃ == null) {
            return false;
         } else if (this.i.d()) {
            int ☃xxxxx = ☃.i();
            int ☃xxxxxx = ☃.b;
            boolean ☃xxxxxxx = ☃.a(☃, ☃, ☃, ☃, ☃, ☃x, ☃xx);
            ☃.b(☃xxxxx);
            ☃.b = ☃xxxxxx;
            return ☃xxxxxxx;
         } else {
            return ☃.a(☃, ☃, ☃, ☃, ☃, ☃x, ☃xx);
         }
      }
   }

   public boolean a(wn var1, adm var2, zx var3) {
      if (this.i == adp.a.e) {
         return false;
      } else {
         this.n();
         this.b.a(new ja(☃.bi.h()));
         int ☃ = ☃.b;
         zx ☃x = ☃.a(☃, ☃);
         if (☃x != ☃ || ☃x != null && ☃x.b != ☃) {
            ☃.bi.a[☃.bi.c] = ☃x;
            if (☃x.b == 0) {
               ☃.bi.a[☃.bi.c] = null;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public bew a(adm var1, nb var2) {
      return new bew(this.a, ☃, this.b, ☃);
   }

   public void a(wn var1, pk var2) {
      this.n();
      this.b.a(new in(☃, in.a.b));
      if (this.i != adp.a.e) {
         ☃.f(☃);
      }
   }

   public boolean b(wn var1, pk var2) {
      this.n();
      this.b.a(new in(☃, in.a.a));
      return this.i != adp.a.e && ☃.u(☃);
   }

   public boolean a(wn var1, pk var2, auh var3) {
      this.n();
      aui ☃ = new aui(☃.c.a - ☃.s, ☃.c.b - ☃.t, ☃.c.c - ☃.u);
      this.b.a(new in(☃, ☃));
      return this.i != adp.a.e && ☃.a(☃, ☃);
   }

   public zx a(int var1, int var2, int var3, int var4, wn var5) {
      short ☃ = ☃.bk.a(☃.bi);
      zx ☃x = ☃.bk.a(☃, ☃, ☃, ☃);
      this.b.a(new ik(☃, ☃, ☃, ☃, ☃x, ☃));
      return ☃x;
   }

   public void a(int var1, int var2) {
      this.b.a(new ij(☃, ☃));
   }

   public void a(zx var1, int var2) {
      if (this.i.d()) {
         this.b.a(new iw(☃, ☃));
      }
   }

   public void a(zx var1) {
      if (this.i.d() && ☃ != null) {
         this.b.a(new iw(-1, ☃));
      }
   }

   public void c(wn var1) {
      this.n();
      this.b.a(new ir(ir.a.f, cj.a, cq.a));
      ☃.bU();
   }

   public boolean f() {
      return this.i.e();
   }

   public boolean g() {
      return !this.i.d();
   }

   public boolean h() {
      return this.i.d();
   }

   public boolean i() {
      return this.i.d();
   }

   public boolean j() {
      return this.a.h.au() && this.a.h.m instanceof tp;
   }

   public boolean k() {
      return this.i == adp.a.e;
   }

   public adp.a l() {
      return this.i;
   }

   public boolean m() {
      return this.h;
   }
}
