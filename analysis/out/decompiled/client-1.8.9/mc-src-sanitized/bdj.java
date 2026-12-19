public class bdj extends beb {
   protected bdj(adm var1, double var2, double var4, double var6, zw var8) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.a(ave.A().ag().a().a(snowman));
      this.ar = this.as = this.at = 1.0F;
      this.v = this.w = this.x = 0.0;
      this.i = 0.0F;
      this.g = 80;
   }

   @Override
   public int a() {
      return 1;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float snowman = this.av.e();
      float snowmanx = this.av.f();
      float snowmanxx = this.av.g();
      float snowmanxxx = this.av.h();
      float snowmanxxxx = 0.5F;
      float snowmanxxxxx = (float)(this.p + (this.s - this.p) * snowman - aw);
      float snowmanxxxxxx = (float)(this.q + (this.t - this.q) * snowman - ax);
      float snowmanxxxxxxx = (float)(this.r + (this.u - this.r) * snowman - ay);
      int snowmanxxxxxxxx = this.b(snowman);
      int snowmanxxxxxxxxx = snowmanxxxxxxxx >> 16 & 65535;
      int snowmanxxxxxxxxxx = snowmanxxxxxxxx & 65535;
      snowman.b((double)(snowmanxxxxx - snowman * 0.5F - snowman * 0.5F), (double)(snowmanxxxxxx - snowman * 0.5F), (double)(snowmanxxxxxxx - snowman * 0.5F - snowman * 0.5F))
         .a((double)snowmanx, (double)snowmanxxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx - snowman * 0.5F + snowman * 0.5F), (double)(snowmanxxxxxx + snowman * 0.5F), (double)(snowmanxxxxxxx - snowman * 0.5F + snowman * 0.5F))
         .a((double)snowmanx, (double)snowmanxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx + snowman * 0.5F + snowman * 0.5F), (double)(snowmanxxxxxx + snowman * 0.5F), (double)(snowmanxxxxxxx + snowman * 0.5F + snowman * 0.5F))
         .a((double)snowman, (double)snowmanxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx + snowman * 0.5F - snowman * 0.5F), (double)(snowmanxxxxxx - snowman * 0.5F), (double)(snowmanxxxxxxx + snowman * 0.5F - snowman * 0.5F))
         .a((double)snowman, (double)snowmanxxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdj(snowman, snowman, snowman, snowman, zw.a(afi.cv));
      }
   }
}
