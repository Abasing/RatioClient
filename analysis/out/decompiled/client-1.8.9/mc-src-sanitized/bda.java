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
      this.a = snowman;
      this.b = snowman;
   }

   public static void a(ave var0, bda var1, cj var2, cq var3) {
      if (!snowman.f.a(snowman.h, snowman, snowman)) {
         snowman.a(snowman, snowman);
      }
   }

   public void a(wn var1) {
      this.i.a(snowman.bA);
   }

   public boolean a() {
      return this.i == adp.a.e;
   }

   public void a(adp.a var1) {
      this.i = snowman;
      this.i.a(this.a.h.bA);
   }

   public void b(wn var1) {
      snowman.y = -180.0F;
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
            afh snowman = this.a.f.p(snowman).c();
            zx snowmanx = this.a.h.bZ();
            if (snowmanx == null) {
               return false;
            }

            if (!snowmanx.c(snowman)) {
               return false;
            }
         }
      }

      if (this.i.d() && this.a.h.bA() != null && this.a.h.bA().b() instanceof aay) {
         return false;
      } else {
         adm snowmanxx = this.a.f;
         alz snowmanxxx = snowmanxx.p(snowman);
         afh snowmanxxxx = snowmanxxx.c();
         if (snowmanxxxx.t() == arm.a) {
            return false;
         } else {
            snowmanxx.b(2001, snowman, afh.f(snowmanxxx));
            boolean snowmanxxxxx = snowmanxx.g(snowman);
            if (snowmanxxxxx) {
               snowmanxxxx.d(snowmanxx, snowman, snowmanxxx);
            }

            this.c = new cj(this.c.n(), -1, this.c.p());
            if (!this.i.d()) {
               zx snowmanxxxxxx = this.a.h.bZ();
               if (snowmanxxxxxx != null) {
                  snowmanxxxxxx.a(snowmanxx, snowmanxxxx, snowman, this.a.h);
                  if (snowmanxxxxxx.b == 0) {
                     this.a.h.ca();
                  }
               }
            }

            return snowmanxxxxx;
         }
      }
   }

   public boolean b(cj var1, cq var2) {
      if (this.i.c()) {
         if (this.i == adp.a.e) {
            return false;
         }

         if (!this.a.h.cn()) {
            afh snowman = this.a.f.p(snowman).c();
            zx snowmanx = this.a.h.bZ();
            if (snowmanx == null) {
               return false;
            }

            if (!snowmanx.c(snowman)) {
               return false;
            }
         }
      }

      if (!this.a.f.af().a(snowman)) {
         return false;
      } else {
         if (this.i.d()) {
            this.b.a(new ir(ir.a.a, snowman, snowman));
            a(this.a, this, snowman, snowman);
            this.g = 5;
         } else if (!this.h || !this.a(snowman)) {
            if (this.h) {
               this.b.a(new ir(ir.a.b, this.c, snowman));
            }

            this.b.a(new ir(ir.a.a, snowman, snowman));
            afh snowmanxx = this.a.f.p(snowman).c();
            boolean snowmanxxx = snowmanxx.t() != arm.a;
            if (snowmanxxx && this.e == 0.0F) {
               snowmanxx.a(this.a.f, snowman, (wn)this.a.h);
            }

            if (snowmanxxx && snowmanxx.a(this.a.h, this.a.h.o, snowman) >= 1.0F) {
               this.a(snowman, snowman);
            } else {
               this.h = true;
               this.c = snowman;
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
      } else if (this.i.d() && this.a.f.af().a(snowman)) {
         this.g = 5;
         this.b.a(new ir(ir.a.a, snowman, snowman));
         a(this.a, this, snowman, snowman);
         return true;
      } else if (this.a(snowman)) {
         afh snowman = this.a.f.p(snowman).c();
         if (snowman.t() == arm.a) {
            this.h = false;
            return false;
         } else {
            this.e = this.e + snowman.a(this.a.h, this.a.h.o, snowman);
            if (this.f % 4.0F == 0.0F) {
               this.a.W().a(new bpf(new jy(snowman.H.c()), (snowman.H.d() + 1.0F) / 8.0F, snowman.H.e() * 0.5F, snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F));
            }

            this.f++;
            if (this.e >= 1.0F) {
               this.h = false;
               this.b.a(new ir(ir.a.c, snowman, snowman));
               this.a(snowman, snowman);
               this.e = 0.0F;
               this.f = 0.0F;
               this.g = 5;
            }

            this.a.f.c(this.a.h.F(), this.c, (int)(this.e * 10.0F) - 1);
            return true;
         }
      } else {
         return this.b(snowman, snowman);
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
      zx snowman = this.a.h.bA();
      boolean snowmanx = this.d == null && snowman == null;
      if (this.d != null && snowman != null) {
         snowmanx = snowman.b() == this.d.b() && zx.a(snowman, this.d) && (snowman.e() || snowman.i() == this.d.i());
      }

      return snowman.equals(this.c) && snowmanx;
   }

   private void n() {
      int snowman = this.a.h.bi.c;
      if (snowman != this.j) {
         this.j = snowman;
         this.b.a(new iv(this.j));
      }
   }

   public boolean a(bew var1, bdb var2, zx var3, cj var4, cq var5, aui var6) {
      this.n();
      float snowman = (float)(snowman.a - snowman.n());
      float snowmanx = (float)(snowman.b - snowman.o());
      float snowmanxx = (float)(snowman.c - snowman.p());
      boolean snowmanxxx = false;
      if (!this.a.f.af().a(snowman)) {
         return false;
      } else {
         if (this.i != adp.a.e) {
            alz snowmanxxxx = snowman.p(snowman);
            if ((!snowman.av() || snowman.bA() == null) && snowmanxxxx.c().a(snowman, snowman, snowmanxxxx, snowman, snowman, snowman, snowmanx, snowmanxx)) {
               snowmanxxx = true;
            }

            if (!snowmanxxx && snowman != null && snowman.b() instanceof yo) {
               yo snowmanxxxxx = (yo)snowman.b();
               if (!snowmanxxxxx.a(snowman, snowman, snowman, snowman, snowman)) {
                  return false;
               }
            }
         }

         this.b.a(new ja(snowman, snowman.a(), snowman.bi.h(), snowman, snowmanx, snowmanxx));
         if (snowmanxxx || this.i == adp.a.e) {
            return true;
         } else if (snowman == null) {
            return false;
         } else if (this.i.d()) {
            int snowmanxxxxx = snowman.i();
            int snowmanxxxxxx = snowman.b;
            boolean snowmanxxxxxxx = snowman.a(snowman, snowman, snowman, snowman, snowman, snowmanx, snowmanxx);
            snowman.b(snowmanxxxxx);
            snowman.b = snowmanxxxxxx;
            return snowmanxxxxxxx;
         } else {
            return snowman.a(snowman, snowman, snowman, snowman, snowman, snowmanx, snowmanxx);
         }
      }
   }

   public boolean a(wn var1, adm var2, zx var3) {
      if (this.i == adp.a.e) {
         return false;
      } else {
         this.n();
         this.b.a(new ja(snowman.bi.h()));
         int snowman = snowman.b;
         zx snowmanx = snowman.a(snowman, snowman);
         if (snowmanx != snowman || snowmanx != null && snowmanx.b != snowman) {
            snowman.bi.a[snowman.bi.c] = snowmanx;
            if (snowmanx.b == 0) {
               snowman.bi.a[snowman.bi.c] = null;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public bew a(adm var1, nb var2) {
      return new bew(this.a, snowman, this.b, snowman);
   }

   public void a(wn var1, pk var2) {
      this.n();
      this.b.a(new in(snowman, in.a.b));
      if (this.i != adp.a.e) {
         snowman.f(snowman);
      }
   }

   public boolean b(wn var1, pk var2) {
      this.n();
      this.b.a(new in(snowman, in.a.a));
      return this.i != adp.a.e && snowman.u(snowman);
   }

   public boolean a(wn var1, pk var2, auh var3) {
      this.n();
      aui snowman = new aui(snowman.c.a - snowman.s, snowman.c.b - snowman.t, snowman.c.c - snowman.u);
      this.b.a(new in(snowman, snowman));
      return this.i != adp.a.e && snowman.a(snowman, snowman);
   }

   public zx a(int var1, int var2, int var3, int var4, wn var5) {
      short snowman = snowman.bk.a(snowman.bi);
      zx snowmanx = snowman.bk.a(snowman, snowman, snowman, snowman);
      this.b.a(new ik(snowman, snowman, snowman, snowman, snowmanx, snowman));
      return snowmanx;
   }

   public void a(int var1, int var2) {
      this.b.a(new ij(snowman, snowman));
   }

   public void a(zx var1, int var2) {
      if (this.i.d()) {
         this.b.a(new iw(snowman, snowman));
      }
   }

   public void a(zx var1) {
      if (this.i.d() && snowman != null) {
         this.b.a(new iw(-1, snowman));
      }
   }

   public void c(wn var1) {
      this.n();
      this.b.a(new ir(ir.a.f, cj.a, cq.a));
      snowman.bU();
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
