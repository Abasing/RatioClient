public class wz extends wy {
   public wz(adm var1) {
      super(☃);
   }

   public wz(adm var1, pr var2) {
      super(☃, ☃);
   }

   public wz(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃);
   }

   @Override
   protected void a(auh var1) {
      if (☃.d != null) {
         ☃.d.a(ow.a(this, this.n()), 0.0F);
      }

      if (!this.o.D && this.V.nextInt(8) == 0) {
         int ☃ = 1;
         if (this.V.nextInt(32) == 0) {
            ☃ = 4;
         }

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            tn ☃xx = new tn(this.o);
            ☃xx.b(-24000);
            ☃xx.b(this.s, this.t, this.u, this.y, 0.0F);
            this.o.d(☃xx);
         }
      }

      double ☃ = 0.08;

      for (int ☃x = 0; ☃x < 8; ☃x++) {
         this.o
            .a(
               cy.K,
               this.s,
               this.t,
               this.u,
               (this.V.nextFloat() - 0.5) * 0.08,
               (this.V.nextFloat() - 0.5) * 0.08,
               (this.V.nextFloat() - 0.5) * 0.08,
               zw.b(zy.aP)
            );
      }

      if (!this.o.D) {
         this.J();
      }
   }
}
