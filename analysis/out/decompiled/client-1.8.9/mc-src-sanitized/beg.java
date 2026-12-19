public class beg extends beb {
   float a;

   protected beg(adm var1, double var2, double var4, double var6, float var8, float var9, float var10) {
      this(snowman, snowman, snowman, snowman, 1.0F, snowman, snowman, snowman);
   }

   protected beg(adm var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.v *= 0.1F;
      this.w *= 0.1F;
      this.x *= 0.1F;
      if (snowman == 0.0F) {
         snowman = 1.0F;
      }

      float snowman = (float)Math.random() * 0.4F + 0.6F;
      this.ar = ((float)(Math.random() * 0.2F) + 0.8F) * snowman * snowman;
      this.as = ((float)(Math.random() * 0.2F) + 0.8F) * snowman * snowman;
      this.at = ((float)(Math.random() * 0.2F) + 0.8F) * snowman * snowman;
      this.h *= 0.75F;
      this.h *= snowman;
      this.a = this.h;
      this.g = (int)(8.0 / (Math.random() * 0.8 + 0.2));
      this.g = (int)(this.g * snowman);
      this.T = false;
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

      this.k(7 - this.f * 8 / this.g);
      this.d(this.v, this.w, this.x);
      if (this.t == this.q) {
         this.v *= 1.1;
         this.x *= 1.1;
      }

      this.v *= 0.96F;
      this.w *= 0.96F;
      this.x *= 0.96F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new beg(snowman, snowman, snowman, snowman, (float)snowman, (float)snowman, (float)snowman);
      }
   }
}
