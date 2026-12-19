public class bdk extends beb {
   protected bdk(adm var1, double var2, double var4, double var6, zw var8) {
      this(☃, ☃, ☃, ☃, ☃, 0);
   }

   protected bdk(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, zw var14, int var15) {
      this(☃, ☃, ☃, ☃, ☃, ☃);
      this.v *= 0.1F;
      this.w *= 0.1F;
      this.x *= 0.1F;
      this.v += ☃;
      this.w += ☃;
      this.x += ☃;
   }

   protected bdk(adm var1, double var2, double var4, double var6, zw var8, int var9) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
      this.a(ave.A().ag().a().a(☃, ☃));
      this.ar = this.as = this.at = 1.0F;
      this.i = afi.aJ.I;
      this.h /= 2.0F;
   }

   @Override
   public int a() {
      return 1;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float ☃ = (this.b + this.d / 4.0F) / 16.0F;
      float ☃x = ☃ + 0.015609375F;
      float ☃xx = (this.c + this.e / 4.0F) / 16.0F;
      float ☃xxx = ☃xx + 0.015609375F;
      float ☃xxxx = 0.1F * this.h;
      if (this.av != null) {
         ☃ = this.av.a((double)(this.d / 4.0F * 16.0F));
         ☃x = this.av.a((double)((this.d + 1.0F) / 4.0F * 16.0F));
         ☃xx = this.av.b((double)(this.e / 4.0F * 16.0F));
         ☃xxx = this.av.b((double)((this.e + 1.0F) / 4.0F * 16.0F));
      }

      float ☃xxxxx = (float)(this.p + (this.s - this.p) * ☃ - aw);
      float ☃xxxxxx = (float)(this.q + (this.t - this.q) * ☃ - ax);
      float ☃xxxxxxx = (float)(this.r + (this.u - this.r) * ☃ - ay);
      int ☃xxxxxxxx = this.b(☃);
      int ☃xxxxxxxxx = ☃xxxxxxxx >> 16 & 65535;
      int ☃xxxxxxxxxx = ☃xxxxxxxx & 65535;
      ☃.b((double)(☃xxxxx - ☃ * ☃xxxx - ☃ * ☃xxxx), (double)(☃xxxxxx - ☃ * ☃xxxx), (double)(☃xxxxxxx - ☃ * ☃xxxx - ☃ * ☃xxxx))
         .a((double)☃, (double)☃xxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx - ☃ * ☃xxxx + ☃ * ☃xxxx), (double)(☃xxxxxx + ☃ * ☃xxxx), (double)(☃xxxxxxx - ☃ * ☃xxxx + ☃ * ☃xxxx))
         .a((double)☃, (double)☃xx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx + ☃ * ☃xxxx + ☃ * ☃xxxx), (double)(☃xxxxxx + ☃ * ☃xxxx), (double)(☃xxxxxxx + ☃ * ☃xxxx + ☃ * ☃xxxx))
         .a((double)☃x, (double)☃xx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
      ☃.b((double)(☃xxxxx + ☃ * ☃xxxx - ☃ * ☃xxxx), (double)(☃xxxxxx - ☃ * ☃xxxx), (double)(☃xxxxxxx + ☃ * ☃xxxx - ☃ * ☃xxxx))
         .a((double)☃x, (double)☃xxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(☃xxxxxxxxx, ☃xxxxxxxxxx)
         .d();
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         int ☃ = ☃.length > 1 ? ☃[1] : 0;
         return new bdk(☃, ☃, ☃, ☃, ☃, ☃, ☃, zw.b(☃[0]), ☃);
      }
   }

   public static class b implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdk(☃, ☃, ☃, ☃, zy.aM);
      }
   }

   public static class c implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdk(☃, ☃, ☃, ☃, zy.aD);
      }
   }
}
