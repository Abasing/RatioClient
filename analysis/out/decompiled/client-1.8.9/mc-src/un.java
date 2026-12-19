import org.apache.commons.lang3.Validate;

public abstract class un extends pk {
   private int c;
   protected cj a;
   public cq b;

   public un(adm var1) {
      super(☃);
      this.a(0.5F, 0.5F);
   }

   public un(adm var1, cj var2) {
      this(☃);
      this.a = ☃;
   }

   @Override
   protected void h() {
   }

   protected void a(cq var1) {
      Validate.notNull(☃);
      Validate.isTrue(☃.k().c());
      this.b = ☃;
      this.A = this.y = this.b.b() * 90;
      this.o();
   }

   private void o() {
      if (this.b != null) {
         double ☃ = this.a.n() + 0.5;
         double ☃x = this.a.o() + 0.5;
         double ☃xx = this.a.p() + 0.5;
         double ☃xxx = 0.46875;
         double ☃xxxx = this.a(this.l());
         double ☃xxxxx = this.a(this.m());
         ☃ -= this.b.g() * 0.46875;
         ☃xx -= this.b.i() * 0.46875;
         ☃x += ☃xxxxx;
         cq ☃xxxxxx = this.b.f();
         ☃ += ☃xxxx * ☃xxxxxx.g();
         ☃xx += ☃xxxx * ☃xxxxxx.i();
         this.s = ☃;
         this.t = ☃x;
         this.u = ☃xx;
         double ☃xxxxxxx = this.l();
         double ☃xxxxxxxx = this.m();
         double ☃xxxxxxxxx = this.l();
         if (this.b.k() == cq.a.c) {
            ☃xxxxxxxxx = 1.0;
         } else {
            ☃xxxxxxx = 1.0;
         }

         ☃xxxxxxx /= 32.0;
         ☃xxxxxxxx /= 32.0;
         ☃xxxxxxxxx /= 32.0;
         this.a(new aug(☃ - ☃xxxxxxx, ☃x - ☃xxxxxxxx, ☃xx - ☃xxxxxxxxx, ☃ + ☃xxxxxxx, ☃x + ☃xxxxxxxx, ☃xx + ☃xxxxxxxxx));
      }
   }

   private double a(int var1) {
      return ☃ % 32 == 0 ? 0.5 : 0.0;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.c++ == 100 && !this.o.D) {
         this.c = 0;
         if (!this.I && !this.j()) {
            this.J();
            this.b(null);
         }
      }
   }

   public boolean j() {
      if (!this.o.a(this, this.aR()).isEmpty()) {
         return false;
      } else {
         int ☃ = Math.max(1, this.l() / 16);
         int ☃x = Math.max(1, this.m() / 16);
         cj ☃xx = this.a.a(this.b.d());
         cq ☃xxx = this.b.f();

         for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
            for (int ☃xxxxx = 0; ☃xxxxx < ☃x; ☃xxxxx++) {
               cj ☃xxxxxx = ☃xx.a(☃xxx, ☃xxxx).b(☃xxxxx);
               afh ☃xxxxxxx = this.o.p(☃xxxxxx).c();
               if (!☃xxxxxxx.t().a() && !agd.d(☃xxxxxxx)) {
                  return false;
               }
            }
         }

         for (pk ☃xxxx : this.o.b(this, this.aR())) {
            if (☃xxxx instanceof un) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public boolean ad() {
      return true;
   }

   @Override
   public boolean l(pk var1) {
      return ☃ instanceof wn ? this.a(ow.a((wn)☃), 0.0F) : false;
   }

   @Override
   public cq aP() {
      return this.b;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         if (!this.I && !this.o.D) {
            this.J();
            this.ac();
            this.b(☃.j());
         }

         return true;
      }
   }

   @Override
   public void d(double var1, double var3, double var5) {
      if (!this.o.D && !this.I && ☃ * ☃ + ☃ * ☃ + ☃ * ☃ > 0.0) {
         this.J();
         this.b(null);
      }
   }

   @Override
   public void g(double var1, double var3, double var5) {
      if (!this.o.D && !this.I && ☃ * ☃ + ☃ * ☃ + ☃ * ☃ > 0.0) {
         this.J();
         this.b(null);
      }
   }

   @Override
   public void b(dn var1) {
      ☃.a("Facing", (byte)this.b.b());
      ☃.a("TileX", this.n().n());
      ☃.a("TileY", this.n().o());
      ☃.a("TileZ", this.n().p());
   }

   @Override
   public void a(dn var1) {
      this.a = new cj(☃.f("TileX"), ☃.f("TileY"), ☃.f("TileZ"));
      cq ☃;
      if (☃.b("Direction", 99)) {
         ☃ = cq.b(☃.d("Direction"));
         this.a = this.a.a(☃);
      } else if (☃.b("Facing", 99)) {
         ☃ = cq.b(☃.d("Facing"));
      } else {
         ☃ = cq.b(☃.d("Dir"));
      }

      this.a(☃);
   }

   public abstract int l();

   public abstract int m();

   public abstract void b(pk var1);

   @Override
   protected boolean af() {
      return false;
   }

   @Override
   public void b(double var1, double var3, double var5) {
      this.s = ☃;
      this.t = ☃;
      this.u = ☃;
      cj ☃ = this.a;
      this.a = new cj(☃, ☃, ☃);
      if (!this.a.equals(☃)) {
         this.o();
         this.ai = true;
      }
   }

   public cj n() {
      return this.a;
   }
}
