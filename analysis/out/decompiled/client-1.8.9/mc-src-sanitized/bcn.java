public class bcn extends bbj {
   public bcn() {
      this(0.0F, false);
   }

   protected bcn(float var1, float var2, int var3, int var4) {
      super(snowman, snowman, snowman, snowman);
   }

   public bcn(float var1, boolean var2) {
      super(snowman, 0.0F, 64, snowman ? 32 : 64);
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
