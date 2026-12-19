public class bdk extends beb {
   protected bdk(adm var1, double var2, double var4, double var6, zw var8) {
      this(snowman, snowman, snowman, snowman, snowman, 0);
   }

   protected bdk(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, zw var14, int var15) {
      this(snowman, snowman, snowman, snowman, snowman, snowman);
      this.v *= 0.1F;
      this.w *= 0.1F;
      this.x *= 0.1F;
      this.v += snowman;
      this.w += snowman;
      this.x += snowman;
   }

   protected bdk(adm var1, double var2, double var4, double var6, zw var8, int var9) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.a(ave.A().ag().a().a(snowman, snowman));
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
      float snowman = (this.b + this.d / 4.0F) / 16.0F;
      float snowmanx = snowman + 0.015609375F;
      float snowmanxx = (this.c + this.e / 4.0F) / 16.0F;
      float snowmanxxx = snowmanxx + 0.015609375F;
      float snowmanxxxx = 0.1F * this.h;
      if (this.av != null) {
         snowman = this.av.a((double)(this.d / 4.0F * 16.0F));
         snowmanx = this.av.a((double)((this.d + 1.0F) / 4.0F * 16.0F));
         snowmanxx = this.av.b((double)(this.e / 4.0F * 16.0F));
         snowmanxxx = this.av.b((double)((this.e + 1.0F) / 4.0F * 16.0F));
      }

      float snowmanxxxxx = (float)(this.p + (this.s - this.p) * snowman - aw);
      float snowmanxxxxxx = (float)(this.q + (this.t - this.q) * snowman - ax);
      float snowmanxxxxxxx = (float)(this.r + (this.u - this.r) * snowman - ay);
      int snowmanxxxxxxxx = this.b(snowman);
      int snowmanxxxxxxxxx = snowmanxxxxxxxx >> 16 & 65535;
      int snowmanxxxxxxxxxx = snowmanxxxxxxxx & 65535;
      snowman.b((double)(snowmanxxxxx - snowman * snowmanxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxx - snowman * snowmanxxxx))
         .a((double)snowman, (double)snowmanxxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx - snowman * snowmanxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxx + snowman * snowmanxxxx))
         .a((double)snowman, (double)snowmanxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx + snowman * snowmanxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxx + snowman * snowmanxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxx + snowman * snowmanxxxx))
         .a((double)snowmanx, (double)snowmanxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
      snowman.b((double)(snowmanxxxxx + snowman * snowmanxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxx - snowman * snowmanxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxx - snowman * snowmanxxxx))
         .a((double)snowmanx, (double)snowmanxxx)
         .a(this.ar, this.as, this.at, 1.0F)
         .a(snowmanxxxxxxxxx, snowmanxxxxxxxxxx)
         .d();
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         int snowman = snowman.length > 1 ? snowman[1] : 0;
         return new bdk(snowman, snowman, snowman, snowman, snowman, snowman, snowman, zw.b(snowman[0]), snowman);
      }
   }

   public static class b implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdk(snowman, snowman, snowman, snowman, zy.aM);
      }
   }

   public static class c implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdk(snowman, snowman, snowman, snowman, zy.aD);
      }
   }
}
