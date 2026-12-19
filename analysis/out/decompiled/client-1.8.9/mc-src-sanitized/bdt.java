public class bdt extends beb {
   float a;

   protected bdt(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this(snowman, snowman, snowman, snowman, snowman, snowman, snowman, 2.0F);
   }

   protected bdt(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.v *= 0.01F;
      this.w *= 0.01F;
      this.x *= 0.01F;
      this.w += 0.1;
      this.h *= 0.75F;
      this.h *= snowman;
      this.a = this.h;
      this.g = 16;
      this.T = false;
      this.k(80);
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float snowman = (this.f + snowman) / this.g * 32.0F;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      this.h = this.a * snowman;
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.f++ >= this.g) {
         this.J();
      }

      this.d(this.v, this.w, this.x);
      if (this.t == this.q) {
         this.v *= 1.1;
         this.x *= 1.1;
      }

      this.v *= 0.86F;
      this.w *= 0.86F;
      this.x *= 0.86F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         beb snowman = new bdt(snowman, snowman, snowman + 0.5, snowman, snowman, snowman, snowman);
         snowman.k(81);
         snowman.b(1.0F, 1.0F, 1.0F);
         return snowman;
      }
   }

   public static class b implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdt(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
