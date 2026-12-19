public class bdj extends beb {
   protected bdj(adm var1, double var2, double var4, double var6, zw var8) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
      this.a(ave.A().ag().a().a(☃));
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
      float ☃ = this.av.e();
      float ☃x = this.av.f();
      float ☃xx = this.av.g();
      float ☃xxx = this.av.h();
      float ☃xxxx = 0.5F;
      float ☃xxxxx = (float)(this.p + (this.s - this.p) * ☃ - aw);
      float ☃xxxxxx = (float)(this.q + (this.t - this.q) * ☃ - ax);
      float ☃xxxxxxx = (float)(this.r + (this.u - this.r) * ☃ - ay);
      int ☃xxxxxxxx = this.b(☃);
      int ☃xxxxxxxxx = ☃xxxxxxxx >> 16 & 65535;
      int ☃xxxxxxxxxx = ☃xxxxxxxx & 65535;
      ☃.b((double)(☃xxxxx - ☃ * 0.5F - ☃ * 0.5F), (double)(☃xxxxxx - ☃ * 0.5F), (double)(☃xxxxxxx - ☃ * 0.5F - ☃ * 0.5F))
         .a((double)☃x, (double)☃xxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx - ☃ * 0.5F + ☃ * 0.5F), (double)(☃xxxxxx + ☃ * 0.5F), (double)(☃xxxxxxx - ☃ * 0.5F + ☃ * 0.5F))
         .a((double)☃x, (double)☃xx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx + ☃ * 0.5F + ☃ * 0.5F), (double)(☃xxxxxx + ☃ * 0.5F), (double)(☃xxxxxxx + ☃ * 0.5F + ☃ * 0.5F))
         .a((double)☃, (double)☃xx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx + ☃ * 0.5F - ☃ * 0.5F), (double)(☃xxxxxx - ☃ * 0.5F), (double)(☃xxxxxxx + ☃ * 0.5F - ☃ * 0.5F))
         .a((double)☃, (double)☃xxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdj(☃, ☃, ☃, ☃, zw.a(afi.cv));
      }
   }
}
