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
      super(snowman);
      this.b_ = 10;
      this.a(0.85F, 0.85F);
      this.i.a(4, new vt.a(this));
      rp snowman;
      this.i.a(5, snowman = new rp(this, 1.0));
      this.i.a(7, this.br = new rz(this, 1.0, 80));
      this.i.a(8, new ri(this, wn.class, 8.0F));
      this.i.a(8, new ri(this, vt.class, 12.0F, 0.01F));
      this.i.a(9, new ry(this));
      this.br.a(3);
      snowman.a(3);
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
      super.a(snowman);
      this.a(snowman.n("Elder"));
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Elder", this.cn());
   }

   @Override
   protected sw b(adm var1) {
      return new sy(this, snowman);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Integer.valueOf(0));
      this.ac.a(17, Integer.valueOf(0));
   }

   private boolean a(int var1) {
      return (this.ac.c(16) & snowman) != 0;
   }

   private void a(int var1, boolean var2) {
      int snowman = this.ac.c(16);
      if (snowman) {
         this.ac.b(16, snowman | snowman);
      } else {
         this.ac.b(16, snowman & ~snowman);
      }
   }

   public boolean n() {
      return this.a(2);
   }

   private void l(boolean var1) {
      this.a(2, snowman);
   }

   public int cm() {
      return this.cn() ? 60 : 80;
   }

   public boolean cn() {
      return this.a(4);
   }

   public void a(boolean var1) {
      this.a(4, snowman);
      if (snowman) {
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
      this.ac.b(17, snowman);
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
            pk snowman = this.o.a(this.ac.c(17));
            if (snowman instanceof pr) {
               this.bo = (pr)snowman;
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
      super.i(snowman);
      if (snowman == 16) {
         if (this.cn() && this.J < 1.0F) {
            this.a(1.9975F, 1.9975F);
         }
      } else if (snowman == 17) {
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
      return this.o.p(snowman).c().t() == arm.h ? 10.0F + this.o.o(snowman) - 0.5F : super.a(snowman);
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
            aui snowman = this.d(0.0F);

            for (int snowmanx = 0; snowmanx < 2; snowmanx++) {
               this.o
                  .a(
                     cy.e,
                     this.s + (this.V.nextDouble() - 0.5) * this.J - snowman.a * 1.5,
                     this.t + this.V.nextDouble() * this.K - snowman.b * 1.5,
                     this.u + (this.V.nextDouble() - 0.5) * this.J - snowman.c * 1.5,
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

            pr snowman = this.cq();
            if (snowman != null) {
               this.p().a(snowman, 90.0F, 90.0F);
               this.p().a();
               double snowmanx = this.q(0.0F);
               double snowmanxx = snowman.s - this.s;
               double snowmanxxx = snowman.t + snowman.K * 0.5F - (this.t + this.aS());
               double snowmanxxxx = snowman.u - this.u;
               double snowmanxxxxx = Math.sqrt(snowmanxx * snowmanxx + snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx);
               snowmanxx /= snowmanxxxxx;
               snowmanxxx /= snowmanxxxxx;
               snowmanxxxx /= snowmanxxxxx;
               double snowmanxxxxxx = this.V.nextDouble();

               while (snowmanxxxxxx < snowmanxxxxx) {
                  snowmanxxxxxx += 1.8 - snowmanx + this.V.nextDouble() * (1.7 - snowmanx);
                  this.o.a(cy.e, this.s + snowmanxx * snowmanxxxxxx, this.t + snowmanxxx * snowmanxxxxxx + this.aS(), this.u + snowmanxxxx * snowmanxxxxxx, 0.0, 0.0, 0.0);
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
      return this.b + (this.a - this.b) * snowman;
   }

   public float p(float var1) {
      return this.bn + (this.bm - this.bn) * snowman;
   }

   public float q(float var1) {
      return (this.bp + snowman) / this.cm();
   }

   @Override
   protected void E() {
      super.E();
      if (this.cn()) {
         int snowman = 1200;
         int snowmanx = 1200;
         int snowmanxx = 6000;
         int snowmanxxx = 2;
         if ((this.W + this.F()) % 1200 == 0) {
            pe snowmanxxxx = pe.f;

            for (lf snowmanxxxxx : this.o.b(lf.class, new Predicate<lf>() {
               public boolean a(lf var1) {
                  return vt.this.h(snowman) < 2500.0 && snowman.c.c();
               }
            })) {
               if (!snowmanxxxxx.a(snowmanxxxx) || snowmanxxxxx.b(snowmanxxxx).c() < 2 || snowmanxxxxx.b(snowmanxxxx).b() < 1200) {
                  snowmanxxxxx.a.a(new gm(10, 0.0F));
                  snowmanxxxxx.c(new pf(snowmanxxxx.H, 6000, 2));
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
      int snowman = this.V.nextInt(3) + this.V.nextInt(snowman + 1);
      if (snowman > 0) {
         this.a(new zx(zy.cC, snowman, 0), 1.0F);
      }

      if (this.V.nextInt(3 + snowman) > 1) {
         this.a(new zx(zy.aU, 1, zp.a.a.a()), 1.0F);
      } else if (this.V.nextInt(3 + snowman) > 1) {
         this.a(new zx(zy.cD, 1, 0), 1.0F);
      }

      if (snowman && this.cn()) {
         this.a(new zx(afi.v, 1, 1), 1.0F);
      }
   }

   @Override
   protected void bq() {
      zx snowman = oa.a(this.V, ur.j()).a(this.V);
      this.a(snowman, 1.0F);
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
      if (!this.n() && !snowman.s() && snowman.i() instanceof pr) {
         pr snowman = (pr)snowman.i();
         if (!snowman.c()) {
            snowman.a(ow.a((pk)this), 2.0F);
            snowman.a("damage.thorns", 0.5F, 1.0F);
         }
      }

      this.br.f();
      return super.a(snowman, snowman);
   }

   @Override
   public int bQ() {
      return 180;
   }

   @Override
   public void g(float var1, float var2) {
      if (this.bM()) {
         if (this.V()) {
            this.a(snowman, snowman, 0.1F);
            this.d(this.v, this.w, this.x);
            this.v *= 0.9F;
            this.w *= 0.9F;
            this.x *= 0.9F;
            if (!this.n() && this.u() == null) {
               this.w -= 0.005;
            }
         } else {
            super.g(snowman, snowman);
         }
      } else {
         super.g(snowman, snowman);
      }
   }

   static class a extends rd {
      private vt a;
      private int b;

      public a(vt var1) {
         this.a = snowman;
         this.a(3);
      }

      @Override
      public boolean a() {
         pr snowman = this.a.u();
         return snowman != null && snowman.ai();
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
         pr snowman = this.a.u();
         this.a.s().n();
         this.a.p().a(snowman, 90.0F, 90.0F);
         if (!this.a.t(snowman)) {
            this.a.d(null);
         } else {
            this.b++;
            if (this.b == 0) {
               this.a.b(this.a.u().F());
               this.a.o.a(this.a, (byte)21);
            } else if (this.b >= this.a.cm()) {
               float snowmanx = 1.0F;
               if (this.a.o.aa() == oj.d) {
                  snowmanx += 2.0F;
               }

               if (this.a.cn()) {
                  snowmanx += 2.0F;
               }

               snowman.a(ow.b(this.a, this.a), snowmanx);
               snowman.a(ow.a((pr)this.a), (float)this.a.a(vy.e).e());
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
         this.a = snowman;
      }

      public boolean a(pr var1) {
         return (snowman instanceof wn || snowman instanceof tx) && snowman.h(this.a) > 9.0;
      }
   }

   static class c extends qq {
      private vt g;

      public c(vt var1) {
         super(snowman);
         this.g = snowman;
      }

      @Override
      public void c() {
         if (this.f && !this.g.s().m()) {
            double snowman = this.b - this.g.s;
            double snowmanx = this.c - this.g.t;
            double snowmanxx = this.d - this.g.u;
            double snowmanxxx = snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
            snowmanxxx = ns.a(snowmanxxx);
            snowmanx /= snowmanxxx;
            float snowmanxxxx = (float)(ns.b(snowmanxx, snowman) * 180.0 / (float) Math.PI) - 90.0F;
            this.g.y = this.a(this.g.y, snowmanxxxx, 30.0F);
            this.g.aI = this.g.y;
            float snowmanxxxxx = (float)(this.e * this.g.a(vy.d).e());
            this.g.k(this.g.bI() + (snowmanxxxxx - this.g.bI()) * 0.125F);
            double snowmanxxxxxx = Math.sin((this.g.W + this.g.F()) * 0.5) * 0.05;
            double snowmanxxxxxxx = Math.cos(this.g.y * (float) Math.PI / 180.0F);
            double snowmanxxxxxxxx = Math.sin(this.g.y * (float) Math.PI / 180.0F);
            this.g.v += snowmanxxxxxx * snowmanxxxxxxx;
            this.g.x += snowmanxxxxxx * snowmanxxxxxxxx;
            snowmanxxxxxx = Math.sin((this.g.W + this.g.F()) * 0.75) * 0.05;
            this.g.w += snowmanxxxxxx * (snowmanxxxxxxxx + snowmanxxxxxxx) * 0.25;
            this.g.w = this.g.w + this.g.bI() * snowmanx * 0.1;
            qp snowmanxxxxxxxxx = this.g.p();
            double snowmanxxxxxxxxxx = this.g.s + snowman / snowmanxxx * 2.0;
            double snowmanxxxxxxxxxxx = this.g.aS() + this.g.t + snowmanx / snowmanxxx * 1.0;
            double snowmanxxxxxxxxxxxx = this.g.u + snowmanxx / snowmanxxx * 2.0;
            double snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxx.e();
            double snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxx.f();
            double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxx.g();
            if (!snowmanxxxxxxxxx.b()) {
               snowmanxxxxxxxxxxxxx = snowmanxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxx = snowmanxxxxxxxxxxx;
               snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxx;
            }

            this.g
               .p()
               .a(
                  snowmanxxxxxxxxxxxxx + (snowmanxxxxxxxxxx - snowmanxxxxxxxxxxxxx) * 0.125,
                  snowmanxxxxxxxxxxxxxx + (snowmanxxxxxxxxxxx - snowmanxxxxxxxxxxxxxx) * 0.125,
                  snowmanxxxxxxxxxxxxxxx + (snowmanxxxxxxxxxxxx - snowmanxxxxxxxxxxxxxxx) * 0.125,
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
