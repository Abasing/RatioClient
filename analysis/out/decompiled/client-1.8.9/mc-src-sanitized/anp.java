public class anp extends anm {
   @Override
   public void b() {
      this.c = new aef(ady.y, 0.0F);
      this.g = 1;
      this.e = true;
   }

   @Override
   public amv c() {
      return new aob(this.b, this.b.J());
   }

   @Override
   public float a(long var1, float var3) {
      return 0.0F;
   }

   @Override
   public float[] a(float var1, float var2) {
      return null;
   }

   @Override
   public aui b(float var1, float var2) {
      int snowman = 10518688;
      float snowmanx = ns.b(snowman * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      snowmanx = ns.a(snowmanx, 0.0F, 1.0F);
      float snowmanxx = (snowman >> 16 & 0xFF) / 255.0F;
      float snowmanxxx = (snowman >> 8 & 0xFF) / 255.0F;
      float snowmanxxxx = (snowman & 0xFF) / 255.0F;
      snowmanxx *= snowmanx * 0.0F + 0.15F;
      snowmanxxx *= snowmanx * 0.0F + 0.15F;
      snowmanxxxx *= snowmanx * 0.0F + 0.15F;
      return new aui(snowmanxx, snowmanxxx, snowmanxxxx);
   }

   @Override
   public boolean g() {
      return false;
   }

   @Override
   public boolean e() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public float f() {
      return 8.0F;
   }

   @Override
   public boolean a(int var1, int var2) {
      return this.b.c(new cj(snowman, 0, snowman)).t().c();
   }

   @Override
   public cj h() {
      return new cj(100, 50, 0);
   }

   @Override
   public int i() {
      return 50;
   }

   @Override
   public boolean b(int var1, int var2) {
      return true;
   }

   @Override
   public String k() {
      return "The End";
   }

   @Override
   public String l() {
      return "_end";
   }
}
