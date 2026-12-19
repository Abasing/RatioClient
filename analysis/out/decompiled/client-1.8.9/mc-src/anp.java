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
      int ☃ = 10518688;
      float ☃x = ns.b(☃ * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      ☃x = ns.a(☃x, 0.0F, 1.0F);
      float ☃xx = (☃ >> 16 & 0xFF) / 255.0F;
      float ☃xxx = (☃ >> 8 & 0xFF) / 255.0F;
      float ☃xxxx = (☃ & 0xFF) / 255.0F;
      ☃xx *= ☃x * 0.0F + 0.15F;
      ☃xxx *= ☃x * 0.0F + 0.15F;
      ☃xxxx *= ☃x * 0.0F + 0.15F;
      return new aui(☃xx, ☃xxx, ☃xxxx);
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
      return this.b.c(new cj(☃, 0, ☃)).t().c();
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
