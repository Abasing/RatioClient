public abstract class tm extends ph implements pi {
   protected afh bn = afi.c;
   private int bm;
   private wn bo;

   public tm(adm var1) {
      super(snowman);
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
            double snowman = this.V.nextGaussian() * 0.02;
            double snowmanx = this.V.nextGaussian() * 0.02;
            double snowmanxx = this.V.nextGaussian() * 0.02;
            this.o
               .a(
                  cy.I,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                  this.t + 0.5 + this.V.nextFloat() * this.K,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                  snowman,
                  snowmanx,
                  snowmanxx
               );
         }
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         this.bm = 0;
         return super.a(snowman, snowman);
      }
   }

   @Override
   public float a(cj var1) {
      return this.o.p(snowman.b()).c() == afi.c ? 10.0F : this.o.o(snowman) - 0.5F;
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("InLove", this.bm);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.bm = snowman.f("InLove");
   }

   @Override
   public boolean bR() {
      int snowman = ns.c(this.s);
      int snowmanx = ns.c(this.aR().b);
      int snowmanxx = ns.c(this.u);
      cj snowmanxxx = new cj(snowman, snowmanx, snowmanxx);
      return this.o.p(snowmanxxx.b()).c() == this.bn && this.o.k(snowmanxxx) > 8 && super.bR();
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
      return snowman == null ? false : snowman.b() == zy.O;
   }

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman != null) {
         if (this.d(snowman) && this.l() == 0 && this.bm <= 0) {
            this.a(snowman, snowman);
            this.c(snowman);
            return true;
         }

         if (this.j_() && this.d(snowman)) {
            this.a(snowman, snowman);
            this.a((int)(-this.l() / 20 * 0.1F), true);
            return true;
         }
      }

      return super.a(snowman);
   }

   protected void a(wn var1, zx var2) {
      if (!snowman.bA.d) {
         snowman.b--;
         if (snowman.b <= 0) {
            snowman.bi.a(snowman.bi.c, null);
         }
      }
   }

   public void c(wn var1) {
      this.bm = 600;
      this.bo = snowman;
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
      if (snowman == this) {
         return false;
      } else {
         return snowman.getClass() != this.getClass() ? false : this.cr() && snowman.cr();
      }
   }

   @Override
   public void a(byte var1) {
      if (snowman == 18) {
         for (int snowman = 0; snowman < 7; snowman++) {
            double snowmanx = this.V.nextGaussian() * 0.02;
            double snowmanxx = this.V.nextGaussian() * 0.02;
            double snowmanxxx = this.V.nextGaussian() * 0.02;
            this.o
               .a(
                  cy.I,
                  this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
                  this.t + 0.5 + this.V.nextFloat() * this.K,
                  this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
                  snowmanx,
                  snowmanxx,
                  snowmanxxx
               );
         }
      } else {
         super.a(snowman);
      }
   }
}
