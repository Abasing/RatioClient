import com.google.common.base.Predicate;

public class vt extends vv {
   private float a;
   private float b;
   private float c;
   private float bm;
   private float bn;
   private pr bo;
   private int bp;
   private boolean bq;
   private rz br;

   public vt(adm var1) {
      super(☃);
      this.b_ = 10;
      this.a(0.85F, 0.85F);
      this.i.a(4, new vt.a(this));
      rp ☃;
      this.i.a(5, ☃ = new rp(this, 1.0));
      this.i.a(7, this.br = new rz(this, 1.0, 80));
      this.i.a(8, new ri(this, wn.class, 8.0F));
      this.i.a(8, new ri(this, vt.class, 12.0F, 0.01F));
      this.i.a(9, new ry(this));
      this.br.a(3);
      ☃.a(3);
      this.bi.a(1, new sp<>(this, pr.class, 10, true, false, new vt.b(this)));
      this.f = new vt.c(this);
      this.b = this.a = this.V.nextFloat();
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.e).a(6.0);
      this.a(vy.d).a(0.5);
      this.a(vy.b).a(16.0);
      this.a(vy.a).a(30.0);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.a(☃.n("Elder"));
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("Elder", this.cn());
   }

   @Override
   protected sw b(adm var1) {
      return new sy(this, ☃);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Integer.valueOf(0));
      this.ac.a(17, Integer.valueOf(0));
   }

   private boolean a(int var1) {
      return (this.ac.c(16) & ☃) != 0;
   }

   private void a(int var1, boolean var2) {
      int ☃ = this.ac.c(16);
      if (☃) {
         this.ac.b(16, ☃ | ☃);
      } else {
         this.ac.b(16, ☃ & ~☃);
      }
   }

   public boolean n() {
      return this.a(2);
   }

   private void l(boolean var1) {
      this.a(2, ☃);
   }

   public int cm() {
      return this.cn() ? 60 : 80;
   }

   public boolean cn() {
      return this.a(4);
   }

   public void a(boolean var1) {
      this.a(4, ☃);
      if (☃) {
         this.a(1.9975F, 1.9975F);
         this.a(vy.d).a(0.3F);
         this.a(vy.e).a(8.0);
         this.a(vy.a).a(80.0);
         this.bX();
         this.br.b(400);
      }
   }

   public void co() {
      this.a(true);
      this.bn = this.bm = 1.0F;
   }

   private void b(int var1) {
      this.ac.b(17, ☃);
   }

   public boolean cp() {
      return this.ac.c(17) != 0;
   }

   public pr cq() {
      if (!this.cp()) {
         return null;
      } else if (this.o.D) {
         if (this.bo != null) {
            return this.bo;
         } else {
            pk ☃ = this.o.a(this.ac.c(17));
            if (☃ instanceof pr) {
               this.bo = (pr)☃;
               return this.bo;
            } else {
               return null;
            }
         }
      } else {
         return this.u();
      }
   }

   @Override
   public void i(int var1) {
      super.i(☃);
      if (☃ == 16) {
         if (this.cn() && this.J < 1.0F) {
            this.a(1.9975F, 1.9975F);
         }
      } else if (☃ == 17) {
         this.bp = 0;
         this.bo = null;
      }
   }

   @Override
   public int w() {
      return 160;
   }

   @Override
   protected String z() {
      if (!this.V()) {
         return "mob.guardian.land.idle";
      } else {
         return this.cn() ? "mob.guardian.elder.idle" : "mob.guardian.idle";
      }
   }

   @Override
   protected String bo() {
      if (!this.V()) {
         return "mob.guardian.land.hit";
      } else {
         return this.cn() ? "mob.guardian.elder.hit" : "mob.guardian.hit";
      }
   }

   @Override
   protected String bp() {
      if (!this.V()) {
         return "mob.guardian.land.death";
      } else {
         return this.cn() ? "mob.guardian.elder.death" : "mob.guardian.death";
      }
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   public float aS() {
      return this.K * 0.5F;
   }

   @Override
   public float a(cj var1) {
      return this.o.p(☃).c().t() == arm.h ? 10.0F + this.o.o(☃) - 0.5F : super.a(☃);
   }

   @Override
   public void m() {
      if (this.o.D) {
         this.b = this.a;
         if (!this.V()) {
            this.c = 2.0F;
            if (this.w > 0.0 && this.bq && !this.R()) {
               this.o.a(this.s, this.t, this.u, "mob.guardian.flop", 1.0F, 1.0F, false);
            }

            this.bq = this.w < 0.0 && this.o.d(new cj(this).b(), false);
         } else if (this.n()) {
            if (this.c < 0.5F) {
               this.c = 4.0F;
            } else {
               this.c = this.c + (0.5F - this.c) * 0.1F;
            }
         } else {
            this.c = this.c + (0.125F - this.c) * 0.2F;
         }

         this.a = this.a + this.c;
         this.bn = this.bm;
         if (!this.V()) {
            this.bm = this.V.nextFloat();
         } else if (this.n()) {
            this.bm = this.bm + (0.0F - this.bm) * 0.25F;
         } else {
            this.bm = this.bm + (1.0F - this.bm) * 0.06F;
         }

         if (this.n() && this.V()) {
            aui ☃ = this.d(0.0F);

            for (int ☃x = 0; ☃x < 2; ☃x++) {
               this.o
                  .a(
                     cy.e,
                     this.s + (this.V.nextDouble() - 0.5) * this.J - ☃.a * 1.5,
                     this.t + this.V.nextDouble() * this.K - ☃.b * 1.5,
                     this.u + (this.V.nextDouble() - 0.5) * this.J - ☃.c * 1.5,
                     0.0,
                     0.0,
                     0.0
                  );
            }
         }

         if (this.cp()) {
            if (this.bp < this.cm()) {
               this.bp++;
            }

            pr ☃ = this.cq();
            if (☃ != null) {
               this.p().a(☃, 90.0F, 90.0F);
               this.p().a();
               double ☃x = this.q(0.0F);
               double ☃xx = ☃.s - this.s;
               double ☃xxx = ☃.t + ☃.K * 0.5F - (this.t + this.aS());
               double ☃xxxx = ☃.u - this.u;
               double ☃xxxxx = Math.sqrt(☃xx * ☃xx + ☃xxx * ☃xxx + ☃xxxx * ☃xxxx);
               ☃xx /= ☃xxxxx;
               ☃xxx /= ☃xxxxx;
               ☃xxxx /= ☃xxxxx;
               double ☃xxxxxx = this.V.nextDouble();

               while (☃xxxxxx < ☃xxxxx) {
                  ☃xxxxxx += 1.8 - ☃x + this.V.nextDouble() * (1.7 - ☃x);
                  this.o.a(cy.e, this.s + ☃xx * ☃xxxxxx, this.t + ☃xxx * ☃xxxxxx + this.aS(), this.u + ☃xxxx * ☃xxxxxx, 0.0, 0.0, 0.0);
               }
            }
         }
      }

      if (this.Y) {
         this.h(300);
      } else if (this.C) {
         this.w += 0.5;
         this.v = this.v + (this.V.nextFloat() * 2.0F - 1.0F) * 0.4F;
         this.x = this.x + (this.V.nextFloat() * 2.0F - 1.0F) * 0.4F;
         this.y = this.V.nextFloat() * 360.0F;
         this.C = false;
         this.ai = true;
      }

      if (this.cp()) {
         this.y = this.aK;
      }

      super.m();
   }

   public float a(float var1) {
      return this.b + (this.a - this.b) * ☃;
   }

   public float p(float var1) {
      return this.bn + (this.bm - this.bn) * ☃;
   }

   public float q(float var1) {
      return (this.bp + ☃) / this.cm();
   }

   @Override
   protected void E() {
      super.E();
      if (this.cn()) {
         int ☃ = 1200;
         int ☃x = 1200;
         int ☃xx = 6000;
         int ☃xxx = 2;
         if ((this.W + this.F()) % 1200 == 0) {
            pe ☃xxxx = pe.f;

            for (lf ☃xxxxx : this.o.b(lf.class, new Predicate<lf>() {
               public boolean a(lf var1) {
                  return vt.this.h(☃) < 2500.0 && ☃.c.c();
               }
            })) {
               if (!☃xxxxx.a(☃xxxx) || ☃xxxxx.b(☃xxxx).c() < 2 || ☃xxxxx.b(☃xxxx).b() < 1200) {
                  ☃xxxxx.a.a(new gm(10, 0.0F));
                  ☃xxxxx.c(new pf(☃xxxx.H, 6000, 2));
               }
            }
         }

         if (!this.ck()) {
            this.a(new cj(this), 16);
         }
      }
   }

   @Override
   protected void b(boolean var1, int var2) {
      int ☃ = this.V.nextInt(3) + this.V.nextInt(☃ + 1);
      if (☃ > 0) {
         this.a(new zx(zy.cC, ☃, 0), 1.0F);
      }

      if (this.V.nextInt(3 + ☃) > 1) {
         this.a(new zx(zy.aU, 1, zp.a.a.a()), 1.0F);
      } else if (this.V.nextInt(3 + ☃) > 1) {
         this.a(new zx(zy.cD, 1, 0), 1.0F);
      }

      if (☃ && this.cn()) {
         this.a(new zx(afi.v, 1, 1), 1.0F);
      }
   }

   @Override
   protected void bq() {
      zx ☃ = oa.a(this.V, ur.j()).a(this.V);
      this.a(☃, 1.0F);
   }

   @Override
   protected boolean n_() {
      return true;
   }

   @Override
   public boolean bS() {
      return this.o.a(this.aR(), this) && this.o.a(this, this.aR()).isEmpty();
   }

   @Override
   public boolean bR() {
      return (this.V.nextInt(20) == 0 || !this.o.j(new cj(this))) && super.bR();
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (!this.n() && !☃.s() && ☃.i() instanceof pr) {
         pr ☃ = (pr)☃.i();
         if (!☃.c()) {
            ☃.a(ow.a((pk)this), 2.0F);
            ☃.a("damage.thorns", 0.5F, 1.0F);
         }
      }

      this.br.f();
      return super.a(☃, ☃);
   }

   @Override
   public int bQ() {
      return 180;
   }

   @Override
   public void g(float var1, float var2) {
      if (this.bM()) {
         if (this.V()) {
            this.a(☃, ☃, 0.1F);
            this.d(this.v, this.w, this.x);
            this.v *= 0.9F;
            this.w *= 0.9F;
            this.x *= 0.9F;
            if (!this.n() && this.u() == null) {
               this.w -= 0.005;
            }
         } else {
            super.g(☃, ☃);
         }
      } else {
         super.g(☃, ☃);
      }
   }

   static class a extends rd {
      private vt a;
      private int b;

      public a(vt var1) {
         this.a = ☃;
         this.a(3);
      }

      @Override
      public boolean a() {
         pr ☃ = this.a.u();
         return ☃ != null && ☃.ai();
      }

      @Override
      public boolean b() {
         return super.b() && (this.a.cn() || this.a.h(this.a.u()) > 9.0);
      }

      @Override
      public void c() {
         this.b = -10;
         this.a.s().n();
         this.a.p().a(this.a.u(), 90.0F, 90.0F);
         this.a.ai = true;
      }

      @Override
      public void d() {
         this.a.b(0);
         this.a.d(null);
         this.a.br.f();
      }

      @Override
      public void e() {
         pr ☃ = this.a.u();
         this.a.s().n();
         this.a.p().a(☃, 90.0F, 90.0F);
         if (!this.a.t(☃)) {
            this.a.d(null);
         } else {
            this.b++;
            if (this.b == 0) {
               this.a.b(this.a.u().F());
               this.a.o.a(this.a, (byte)21);
            } else if (this.b >= this.a.cm()) {
               float ☃x = 1.0F;
               if (this.a.o.aa() == oj.d) {
                  ☃x += 2.0F;
               }

               if (this.a.cn()) {
                  ☃x += 2.0F;
               }

               ☃.a(ow.b(this.a, this.a), ☃x);
               ☃.a(ow.a((pr)this.a), (float)this.a.a(vy.e).e());
               this.a.d(null);
            } else if (this.b >= 60 && this.b % 20 == 0) {
            }

            super.e();
         }
      }
   }

   static class b implements Predicate<pr> {
      private vt a;

      public b(vt var1) {
         this.a = ☃;
      }

      public boolean a(pr var1) {
         return (☃ instanceof wn || ☃ instanceof tx) && ☃.h(this.a) > 9.0;
      }
   }

   static class c extends qq {
      private vt g;

      public c(vt var1) {
         super(☃);
         this.g = ☃;
      }

      @Override
      public void c() {
         if (this.f && !this.g.s().m()) {
            double ☃ = this.b - this.g.s;
            double ☃x = this.c - this.g.t;
            double ☃xx = this.d - this.g.u;
            double ☃xxx = ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
            ☃xxx = ns.a(☃xxx);
            ☃x /= ☃xxx;
            float ☃xxxx = (float)(ns.b(☃xx, ☃) * 180.0 / (float) Math.PI) - 90.0F;
            this.g.y = this.a(this.g.y, ☃xxxx, 30.0F);
            this.g.aI = this.g.y;
            float ☃xxxxx = (float)(this.e * this.g.a(vy.d).e());
            this.g.k(this.g.bI() + (☃xxxxx - this.g.bI()) * 0.125F);
            double ☃xxxxxx = Math.sin((this.g.W + this.g.F()) * 0.5) * 0.05;
            double ☃xxxxxxx = Math.cos(this.g.y * (float) Math.PI / 180.0F);
            double ☃xxxxxxxx = Math.sin(this.g.y * (float) Math.PI / 180.0F);
            this.g.v += ☃xxxxxx * ☃xxxxxxx;
            this.g.x += ☃xxxxxx * ☃xxxxxxxx;
            ☃xxxxxx = Math.sin((this.g.W + this.g.F()) * 0.75) * 0.05;
            this.g.w += ☃xxxxxx * (☃xxxxxxxx + ☃xxxxxxx) * 0.25;
            this.g.w = this.g.w + this.g.bI() * ☃x * 0.1;
            qp ☃xxxxxxxxx = this.g.p();
            double ☃xxxxxxxxxx = this.g.s + ☃ / ☃xxx * 2.0;
            double ☃xxxxxxxxxxx = this.g.aS() + this.g.t + ☃x / ☃xxx * 1.0;
            double ☃xxxxxxxxxxxx = this.g.u + ☃xx / ☃xxx * 2.0;
            double ☃xxxxxxxxxxxxx = ☃xxxxxxxxx.e();
            double ☃xxxxxxxxxxxxxx = ☃xxxxxxxxx.f();
            double ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxx.g();
            if (!☃xxxxxxxxx.b()) {
               ☃xxxxxxxxxxxxx = ☃xxxxxxxxxx;
               ☃xxxxxxxxxxxxxx = ☃xxxxxxxxxxx;
               ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxx;
            }

            this.g
               .p()
               .a(
                  ☃xxxxxxxxxxxxx + (☃xxxxxxxxxx - ☃xxxxxxxxxxxxx) * 0.125,
                  ☃xxxxxxxxxxxxxx + (☃xxxxxxxxxxx - ☃xxxxxxxxxxxxxx) * 0.125,
                  ☃xxxxxxxxxxxxxxx + (☃xxxxxxxxxxxx - ☃xxxxxxxxxxxxxxx) * 0.125,
                  10.0F,
                  40.0F
               );
            this.g.l(true);
         } else {
            this.g.k(0.0F);
            this.g.l(false);
         }
      }
   }
}
