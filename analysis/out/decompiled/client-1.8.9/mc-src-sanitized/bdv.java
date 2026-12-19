public class bdv extends beb {
   private int a;
   private int az = 8;

   protected bdv(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void t_() {
      for (int snowman = 0; snowman < 6; snowman++) {
         double snowmanx = this.s + (this.V.nextDouble() - this.V.nextDouble()) * 4.0;
         double snowmanxx = this.t + (this.V.nextDouble() - this.V.nextDouble()) * 4.0;
         double snowmanxxx = this.u + (this.V.nextDouble() - this.V.nextDouble()) * 4.0;
         this.o.a(cy.b, snowmanx, snowmanxx, snowmanxxx, (float)this.a / this.az, 0.0, 0.0);
      }

      this.a++;
      if (this.a == this.az) {
         this.J();
      }
   }

   @Override
   public int a() {
      return 1;
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdv(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
