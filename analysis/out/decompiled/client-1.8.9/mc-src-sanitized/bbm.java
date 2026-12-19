public class bbm extends bbo {
   public bct a;

   public bbm() {
      this(0, 0, 32, 32);
   }

   public bbm(int var1, int var2, int var3, int var4) {
      this.t = snowman;
      this.u = snowman;
      this.a = new bct(this, snowman, snowman);
      this.a.a(-3.0F, -6.0F, -3.0F, 6, 8, 6, 0.0F);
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
