public class wx extends wy {
   public wx(adm var1) {
      super(snowman);
   }

   public wx(adm var1, pr var2) {
      super(snowman, snowman);
   }

   public wx(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   protected void a(auh var1) {
      if (snowman.d != null) {
         int snowman = 0;
         if (snowman.d instanceof vl) {
            snowman = 3;
         }

         snowman.d.a(ow.a(this, this.n()), (float)snowman);
      }

      for (int snowman = 0; snowman < 8; snowman++) {
         this.o.a(cy.F, this.s, this.t, this.u, 0.0, 0.0, 0.0);
      }

      if (!this.o.D) {
         this.J();
      }
   }
}
