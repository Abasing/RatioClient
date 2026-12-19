public class bbz extends bbo {
   public bct a;

   public bbz() {
      this(0, 35, 64, 64);
   }

   public bbz(int var1, int var2, int var3, int var4) {
      this.t = snowman;
      this.u = snowman;
      this.a = new bct(this, snowman, snowman);
      this.a.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F);
      this.a.a(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a.a(snowman);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a.g = snowman / (180.0F / (float)Math.PI);
      this.a.f = snowman / (180.0F / (float)Math.PI);
   }
}
