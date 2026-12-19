public class wb extends ps implements vq {
   public float a;
   public float b;
   public float c;
   private boolean bk;

   public wb(adm var1) {
      super(☃);
      this.f = new wb.d(this);
      this.i.a(1, new wb.b(this));
      this.i.a(2, new wb.a(this));
      this.i.a(3, new wb.e(this));
      this.i.a(5, new wb.c(this));
      this.bi.a(1, new so(this));
      this.bi.a(3, new sn(this, ty.class));
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Byte.valueOf((byte)1));
   }

   protected void a(int var1) {
      this.ac.b(16, (byte)☃);
      this.a(0.51000005F * ☃, 0.51000005F * ☃);
      this.b(this.s, this.t, this.u);
      this.a(vy.a).a((double)(☃ * ☃));
      this.a(vy.d).a((double)(0.2F + 0.1F * ☃));
      this.i(this.bu());
      this.b_ = ☃;
   }

   public int cm() {
      return this.ac.a(16);
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("Size", this.cm() - 1);
      ☃.a("wasOnGround", this.bk);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      int ☃ = ☃.f("Size");
      if (☃ < 0) {
         ☃ = 0;
      }

      this.a(☃ + 1);
      this.bk = ☃.n("wasOnGround");
   }

   protected cy n() {
      return cy.H;
   }

   protected String ck() {
      return "mob.slime." + (this.cm() > 1 ? "big" : "small");
   }

   @Override
   public void t_() {
      if (!this.o.D && this.o.aa() == oj.a && this.cm() > 0) {
         this.I = true;
      }

      this.b = this.b + (this.a - this.b) * 0.5F;
      this.c = this.b;
      super.t_();
      if (this.C && !this.bk) {
         int ☃ = this.cm();

         for (int ☃x = 0; ☃x < ☃ * 8; ☃x++) {
            float ☃xx = this.V.nextFloat() * (float) Math.PI * 2.0F;
            float ☃xxx = this.V.nextFloat() * 0.5F + 0.5F;
            float ☃xxxx = ns.a(☃xx) * ☃ * 0.5F * ☃xxx;
            float ☃xxxxx = ns.b(☃xx) * ☃ * 0.5F * ☃xxx;
            adm var10000 = this.o;
            cy var10001 = this.n();
            double var10002 = this.s + ☃xxxx;
            double var10004 = this.u + ☃xxxxx;
            var10000.a(var10001, var10002, this.aR().b, var10004, 0.0, 0.0, 0.0);
         }

         if (this.cl()) {
            this.a(this.ck(), this.bB(), ((this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F) / 0.8F);
         }

         this.a = -0.5F;
      } else if (!this.C && this.bk) {
         this.a = 1.0F;
      }

      this.bk = this.C;
      this.ch();
   }

   protected void ch() {
      this.a *= 0.6F;
   }

   protected int cg() {
      return this.V.nextInt(20) + 10;
   }

   protected wb cf() {
      return new wb(this.o);
   }

   @Override
   public void i(int var1) {
      if (☃ == 16) {
         int ☃ = this.cm();
         this.a(0.51000005F * ☃, 0.51000005F * ☃);
         this.y = this.aK;
         this.aI = this.aK;
         if (this.V() && this.V.nextInt(20) == 0) {
            this.X();
         }
      }

      super.i(☃);
   }

   @Override
   public void J() {
      int ☃ = this.cm();
      if (!this.o.D && ☃ > 1 && this.bn() <= 0.0F) {
         int ☃x = 2 + this.V.nextInt(3);

         for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
            float ☃xxx = (☃xx % 2 - 0.5F) * ☃ / 4.0F;
            float ☃xxxx = (☃xx / 2 - 0.5F) * ☃ / 4.0F;
            wb ☃xxxxx = this.cf();
            if (this.l_()) {
               ☃xxxxx.a(this.aM());
            }

            if (this.bZ()) {
               ☃xxxxx.bX();
            }

            ☃xxxxx.a(☃ / 2);
            ☃xxxxx.b(this.s + ☃xxx, this.t + 0.5, this.u + ☃xxxx, this.V.nextFloat() * 360.0F, 0.0F);
            this.o.d(☃xxxxx);
         }
      }

      super.J();
   }

   @Override
   public void i(pk var1) {
      super.i(☃);
      if (☃ instanceof ty && this.ci()) {
         this.e((pr)☃);
      }
   }

   @Override
   public void d(wn var1) {
      if (this.ci()) {
         this.e(☃);
      }
   }

   protected void e(pr var1) {
      int ☃ = this.cm();
      if (this.t(☃) && this.h(☃) < 0.6 * ☃ * (0.6 * ☃) && ☃.a(ow.a((pr)this), (float)this.cj())) {
         this.a("mob.attack", 1.0F, (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         this.a(this, ☃);
      }
   }

   @Override
   public float aS() {
      return 0.625F * this.K;
   }

   protected boolean ci() {
      return this.cm() > 1;
   }

   protected int cj() {
      return this.cm();
   }

   @Override
   protected String bo() {
      return "mob.slime." + (this.cm() > 1 ? "big" : "small");
   }

   @Override
   protected String bp() {
      return "mob.slime." + (this.cm() > 1 ? "big" : "small");
   }

   @Override
   protected zw A() {
      return this.cm() == 1 ? zy.aM : null;
   }

   @Override
   public boolean bR() {
      cj ☃ = new cj(ns.c(this.s), 0, ns.c(this.u));
      amy ☃x = this.o.f(☃);
      if (this.o.P().u() == adr.c && this.V.nextInt(4) != 1) {
         return false;
      } else {
         if (this.o.aa() != oj.a) {
            ady ☃xx = this.o.b(☃);
            if (☃xx == ady.v
               && this.t > 50.0
               && this.t < 70.0
               && this.V.nextFloat() < 0.5F
               && this.V.nextFloat() < this.o.y()
               && this.o.l(new cj(this)) <= this.V.nextInt(8)) {
               return super.bR();
            }

            if (this.V.nextInt(10) == 0 && ☃x.a(987234911L).nextInt(10) == 0 && this.t < 40.0) {
               return super.bR();
            }
         }

         return false;
      }
   }

   @Override
   protected float bB() {
      return 0.4F * this.cm();
   }

   @Override
   public int bQ() {
      return 0;
   }

   protected boolean cn() {
      return this.cm() > 0;
   }

   protected boolean cl() {
      return this.cm() > 2;
   }

   @Override
   protected void bF() {
      this.w = 0.42F;
      this.ai = true;
   }

   @Override
   public pu a(ok var1, pu var2) {
      int ☃ = this.V.nextInt(3);
      if (☃ < 2 && this.V.nextFloat() < 0.5F * ☃.c()) {
         ☃++;
      }

      int ☃x = 1 << ☃;
      this.a(☃x);
      return super.a(☃, ☃);
   }

   static class a extends rd {
      private wb a;
      private int b;

      public a(wb var1) {
         this.a = ☃;
         this.a(2);
      }

      @Override
      public boolean a() {
         pr ☃ = this.a.u();
         if (☃ == null) {
            return false;
         } else {
            return !☃.ai() ? false : !(☃ instanceof wn) || !((wn)☃).bA.a;
         }
      }

      @Override
      public void c() {
         this.b = 300;
         super.c();
      }

      @Override
      public boolean b() {
         pr ☃ = this.a.u();
         if (☃ == null) {
            return false;
         } else if (!☃.ai()) {
            return false;
         } else {
            return ☃ instanceof wn && ((wn)☃).bA.a ? false : --this.b > 0;
         }
      }

      @Override
      public void e() {
         this.a.a(this.a.u(), 10.0F, 10.0F);
         ((wb.d)this.a.q()).a(this.a.y, this.a.ci());
      }
   }

   static class b extends rd {
      private wb a;

      public b(wb var1) {
         this.a = ☃;
         this.a(5);
         ((sv)☃.s()).d(true);
      }

      @Override
      public boolean a() {
         return this.a.V() || this.a.ab();
      }

      @Override
      public void e() {
         if (this.a.bc().nextFloat() < 0.8F) {
            this.a.r().a();
         }

         ((wb.d)this.a.q()).a(1.2);
      }
   }

   static class c extends rd {
      private wb a;

      public c(wb var1) {
         this.a = ☃;
         this.a(5);
      }

      @Override
      public boolean a() {
         return true;
      }

      @Override
      public void e() {
         ((wb.d)this.a.q()).a(1.0);
      }
   }

   static class d extends qq {
      private float g;
      private int h;
      private wb i;
      private boolean j;

      public d(wb var1) {
         super(☃);
         this.i = ☃;
      }

      public void a(float var1, boolean var2) {
         this.g = ☃;
         this.j = ☃;
      }

      public void a(double var1) {
         this.e = ☃;
         this.f = true;
      }

      @Override
      public void c() {
         this.a.y = this.a(this.a.y, this.g, 30.0F);
         this.a.aK = this.a.y;
         this.a.aI = this.a.y;
         if (!this.f) {
            this.a.n(0.0F);
         } else {
            this.f = false;
            if (this.a.C) {
               this.a.k((float)(this.e * this.a.a(vy.d).e()));
               if (this.h-- <= 0) {
                  this.h = this.i.cg();
                  if (this.j) {
                     this.h /= 3;
                  }

                  this.i.r().a();
                  if (this.i.cn()) {
                     this.i.a(this.i.ck(), this.i.bB(), ((this.i.bc().nextFloat() - this.i.bc().nextFloat()) * 0.2F + 1.0F) * 0.8F);
                  }
               } else {
                  this.i.aZ = this.i.ba = 0.0F;
                  this.a.k(0.0F);
               }
            } else {
               this.a.k((float)(this.e * this.a.a(vy.d).e()));
            }
         }
      }
   }

   static class e extends rd {
      private wb a;
      private float b;
      private int c;

      public e(wb var1) {
         this.a = ☃;
         this.a(2);
      }

      @Override
      public boolean a() {
         return this.a.u() == null && (this.a.C || this.a.V() || this.a.ab());
      }

      @Override
      public void e() {
         if (--this.c <= 0) {
            this.c = 40 + this.a.bc().nextInt(60);
            this.b = this.a.bc().nextInt(360);
         }

         ((wb.d)this.a.q()).a(this.b, false);
      }
   }
}
