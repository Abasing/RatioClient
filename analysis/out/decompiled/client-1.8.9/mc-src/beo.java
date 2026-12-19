public class beo extends beb {
   private alz a;
   private cj az;

   protected beo(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, alz var14) {
      super(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.a = ☃;
      this.a(ave.A().ae().a().a(☃));
      this.i = ☃.c().I;
      this.ar = this.as = this.at = 0.6F;
      this.h /= 2.0F;
   }

   public beo a(cj var1) {
      this.az = ☃;
      if (this.a.c() == afi.c) {
         return this;
      } else {
         int ☃ = this.a.c().d((adq)this.o, ☃);
         this.ar *= (☃ >> 16 & 0xFF) / 255.0F;
         this.as *= (☃ >> 8 & 0xFF) / 255.0F;
         this.at *= (☃ & 0xFF) / 255.0F;
         return this;
      }
   }

   public beo l() {
      this.az = new cj(this.s, this.t, this.u);
      afh ☃ = this.a.c();
      if (☃ == afi.c) {
         return this;
      } else {
         int ☃x = ☃.h(this.a);
         this.ar *= (☃x >> 16 & 0xFF) / 255.0F;
         this.as *= (☃x >> 8 & 0xFF) / 255.0F;
         this.at *= (☃x & 0xFF) / 255.0F;
         return this;
      }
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

   @Override
   public int b(float var1) {
      int ☃ = super.b(☃);
      int ☃x = 0;
      if (this.o.e(this.az)) {
         ☃x = this.o.b(this.az, 0);
      }

      return ☃ == 0 ? ☃x : ☃;
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new beo(☃, ☃, ☃, ☃, ☃, ☃, ☃, afh.d(☃[0])).l();
      }
   }
}
