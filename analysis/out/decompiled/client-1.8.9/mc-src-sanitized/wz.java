public class wz extends wy {
   public wz(adm var1) {
      super(snowman);
   }

   public wz(adm var1, pr var2) {
      super(snowman, snowman);
   }

   public wz(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   protected void a(auh var1) {
      if (snowman.d != null) {
         snowman.d.a(ow.a(this, this.n()), 0.0F);
      }

      if (!this.o.D && this.V.nextInt(8) == 0) {
         int snowman = 1;
         if (this.V.nextInt(32) == 0) {
            snowman = 4;
         }

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            tn snowmanxx = new tn(this.o);
            snowmanxx.b(-24000);
            snowmanxx.b(this.s, this.t, this.u, this.y, 0.0F);
            this.o.d(snowmanxx);
         }
      }

      double snowman = 0.08;

      for (int snowmanx = 0; snowmanx < 8; snowmanx++) {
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
