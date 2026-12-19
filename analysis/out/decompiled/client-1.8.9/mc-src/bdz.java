public class bdz extends beb {
   private pr a;

   protected bdz(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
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
         vt ☃ = new vt(this.o);
         ☃.co();
         this.a = ☃;
      }
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (this.a != null) {
         biu ☃ = ave.A().af();
         ☃.a(beb.aw, beb.ax, beb.ay);
         float ☃x = 0.42553192F;
         float ☃xx = (this.f + ☃) / this.g;
         bfl.a(true);
         bfl.l();
         bfl.j();
         bfl.b(770, 771);
         float ☃xxx = 240.0F;
         bqs.a(bqs.r, ☃xxx, ☃xxx);
         bfl.E();
         float ☃xxxx = 0.05F + 0.5F * ns.a(☃xx * (float) Math.PI);
         bfl.c(1.0F, 1.0F, 1.0F, ☃xxxx);
         bfl.b(0.0F, 1.8F, 0.0F);
         bfl.b(180.0F - ☃.y, 0.0F, 1.0F, 0.0F);
         bfl.b(60.0F - 150.0F * ☃xx - ☃.z, 1.0F, 0.0F, 0.0F);
         bfl.b(0.0F, -0.4F, -1.5F);
         bfl.a(☃x, ☃x, ☃x);
         this.a.y = this.a.A = 0.0F;
         this.a.aK = this.a.aL = 0.0F;
         ☃.a(this.a, 0.0, 0.0, 0.0, 0.0F, ☃);
         bfl.F();
         bfl.j();
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdz(☃, ☃, ☃, ☃);
      }
   }
}
