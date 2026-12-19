public abstract class tm extends ph implements pi {
   protected afh bn = afi.c;
   private int bm;
   private wn bo;

   public tm(adm var1) {
      super(☃);
   }

   @Override
   protected void E() {
      if (this.l() != 0) {
         this.bm = 0;
      }

      super.E();
   }

   @Override
   public void m() {
      super.m();
      if (this.l() != 0) {
         this.bm = 0;
      }

      if (this.bm > 0) {
         this.bm--;
         if (this.bm % 10 == 0) {
            double ☃ = this.V.nextGaussian() * 0.02;
            double ☃x = this.V.nextGaussian() * 0.02;
            double ☃xx = this.V.nextGaussian() * 0.02;
            this.o
               .a(
                  cy.I,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                  this.t + 0.5 + this.V.nextFloat() * this.K,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                  ☃,
                  ☃x,
                  ☃xx
               );
         }
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         this.bm = 0;
         return super.a(☃, ☃);
      }
   }

   @Override
   public float a(cj var1) {
      return this.o.p(☃.b()).c() == afi.c ? 10.0F : this.o.o(☃) - 0.5F;
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("InLove", this.bm);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.bm = ☃.f("InLove");
   }

   @Override
   public boolean bR() {
      int ☃ = ns.c(this.s);
      int ☃x = ns.c(this.aR().b);
      int ☃xx = ns.c(this.u);
      cj ☃xxx = new cj(☃, ☃x, ☃xx);
      return this.o.p(☃xxx.b()).c() == this.bn && this.o.k(☃xxx) > 8 && super.bR();
   }

   @Override
   public int w() {
      return 120;
   }

   @Override
   protected boolean C() {
      return false;
   }

   @Override
   protected int b(wn var1) {
      return 1 + this.o.s.nextInt(3);
   }

   public boolean d(zx var1) {
      return ☃ == null ? false : ☃.b() == zy.O;
   }

   @Override
   public boolean a(wn var1) {
      zx ☃ = ☃.bi.h();
      if (☃ != null) {
         if (this.d(☃) && this.l() == 0 && this.bm <= 0) {
            this.a(☃, ☃);
            this.c(☃);
            return true;
         }

         if (this.j_() && this.d(☃)) {
            this.a(☃, ☃);
            this.a((int)(-this.l() / 20 * 0.1F), true);
            return true;
         }
      }

      return super.a(☃);
   }

   protected void a(wn var1, zx var2) {
      if (!☃.bA.d) {
         ☃.b--;
         if (☃.b <= 0) {
            ☃.bi.a(☃.bi.c, null);
         }
      }
   }

   public void c(wn var1) {
      this.bm = 600;
      this.bo = ☃;
      this.o.a(this, (byte)18);
   }

   public wn cq() {
      return this.bo;
   }

   public boolean cr() {
      return this.bm > 0;
   }

   public void cs() {
      this.bm = 0;
   }

   public boolean a(tm var1) {
      if (☃ == this) {
         return false;
      } else {
         return ☃.getClass() != this.getClass() ? false : this.cr() && ☃.cr();
      }
   }

   @Override
   public void a(byte var1) {
      if (☃ == 18) {
         for (int ☃ = 0; ☃ < 7; ☃++) {
            double ☃x = this.V.nextGaussian() * 0.02;
            double ☃xx = this.V.nextGaussian() * 0.02;
            double ☃xxx = this.V.nextGaussian() * 0.02;
            this.o
               .a(
                  cy.I,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                  this.t + 0.5 + this.V.nextFloat() * this.K,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                  ☃x,
                  ☃xx,
                  ☃xxx
               );
         }
      } else {
         super.a(☃);
      }
   }
}
