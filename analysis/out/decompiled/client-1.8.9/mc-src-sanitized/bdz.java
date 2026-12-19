public class bdz extends beb {
   private pr a;

   protected bdz(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.ar = this.as = this.at = 1.0F;
      this.v = this.w = this.x = 0.0;
      this.i = 0.0F;
      this.g = 30;
   }

   @Override
   public int a() {
      return 3;
   }

   @Override
   public void t_() {
      super.t_();
      if (this.a == null) {
         vt snowman = new vt(this.o);
         snowman.co();
         this.a = snowman;
      }
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (this.a != null) {
         biu snowman = ave.A().af();
         snowman.a(beb.aw, beb.ax, beb.ay);
         float snowmanx = 0.42553192F;
         float snowmanxx = (this.f + snowman) / this.g;
         bfl.a(true);
         bfl.l();
         bfl.j();
         bfl.b(770, 771);
         float snowmanxxx = 240.0F;
         bqs.a(bqs.r, snowmanxxx, snowmanxxx);
         bfl.E();
         float snowmanxxxx = 0.05F + 0.5F * ns.a(snowmanxx * (float) Math.PI);
         bfl.c(1.0F, 1.0F, 1.0F, snowmanxxxx);
         bfl.b(0.0F, 1.8F, 0.0F);
         bfl.b(180.0F - snowman.y, 0.0F, 1.0F, 0.0F);
         bfl.b(60.0F - 150.0F * snowmanxx - snowman.z, 1.0F, 0.0F, 0.0F);
         bfl.b(0.0F, -0.4F, -1.5F);
         bfl.a(snowmanx, snowmanx, snowmanx);
         this.a.y = this.a.A = 0.0F;
         this.a.aK = this.a.aL = 0.0F;
         snowman.a(this.a, 0.0, 0.0, 0.0, 0.0F, snowman);
         bfl.F();
         bfl.j();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdz(snowman, snowman, snowman, snowman);
      }
   }
}
