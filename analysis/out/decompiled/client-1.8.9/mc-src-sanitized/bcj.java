public class bcj extends bbj {
   public bcj() {
      this(0.0F, 0.0F, false);
   }

   public bcj(float var1, float var2, boolean var3) {
      super(snowman, 0.0F, 64, snowman ? 32 : 64);
      if (snowman) {
         this.e = new bct(this, 0, 0);
         this.e.a(-4.0F, -10.0F, -4.0F, 8, 8, 8, snowman);
         this.e.a(0.0F, 0.0F + snowman, 0.0F);
      } else {
         this.e = new bct(this);
         this.e.a(0.0F, 0.0F + snowman, 0.0F);
         this.e.a(0, 32).a(-4.0F, -10.0F, -4.0F, 8, 10, 8, snowman);
         this.e.a(24, 32).a(-1.0F, -3.0F, -6.0F, 2, 4, 2, snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      float snowman = ns.a(this.p * (float) Math.PI);
      float snowmanx = ns.a((1.0F - (1.0F - this.p) * (1.0F - this.p)) * (float) Math.PI);
      this.h.h = 0.0F;
      this.i.h = 0.0F;
      this.h.g = -(0.1F - snowman * 0.6F);
      this.i.g = 0.1F - snowman * 0.6F;
      this.h.f = (float) (-Math.PI / 2);
      this.i.f = (float) (-Math.PI / 2);
      this.h.f -= snowman * 1.2F - snowmanx * 0.4F;
      this.i.f -= snowman * 1.2F - snowmanx * 0.4F;
      this.h.h = this.h.h + (ns.b(snowman * 0.09F) * 0.05F + 0.05F);
      this.i.h = this.i.h - (ns.b(snowman * 0.09F) * 0.05F + 0.05F);
      this.h.f = this.h.f + ns.a(snowman * 0.067F) * 0.05F;
      this.i.f = this.i.f - ns.a(snowman * 0.067F) * 0.05F;
   }
}
