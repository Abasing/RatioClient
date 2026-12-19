public class beo extends beb {
   private alz a;
   private cj az;

   protected beo(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, alz var14) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a = snowman;
      this.a(ave.A().ae().a().a(snowman));
      this.i = snowman.c().I;
      this.ar = this.as = this.at = 0.6F;
      this.h /= 2.0F;
   }

   public beo a(cj var1) {
      this.az = snowman;
      if (this.a.c() == afi.c) {
         return this;
      } else {
         int snowman = this.a.c().d((adq)this.o, snowman);
         this.ar *= (snowman >> 16 & 0xFF) / 255.0F;
         this.as *= (snowman >> 8 & 0xFF) / 255.0F;
         this.at *= (snowman & 0xFF) / 255.0F;
         return this;
      }
   }

   public beo l() {
      this.az = new cj(this.s, this.t, this.u);
      afh snowman = this.a.c();
      if (snowman == afi.c) {
         return this;
      } else {
         int snowmanx = snowman.h(this.a);
         this.ar *= (snowmanx >> 16 & 0xFF) / 255.0F;
         this.as *= (snowmanx >> 8 & 0xFF) / 255.0F;
         this.at *= (snowmanx & 0xFF) / 255.0F;
         return this;
      }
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

   @Override
   public int b(float var1) {
      int snowman = super.b(snowman);
      int snowmanx = 0;
      if (this.o.e(this.az)) {
         snowmanx = this.o.b(this.az, 0);
      }

      return snowman == 0 ? snowmanx : snowman;
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new beo(snowman, snowman, snowman, snowman, snowman, snowman, snowman, afh.d(snowman[0])).l();
      }
   }
}
