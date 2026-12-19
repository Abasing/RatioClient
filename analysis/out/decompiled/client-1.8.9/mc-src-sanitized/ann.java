public class ann extends anm {
   @Override
   public void b() {
      this.c = new aef(ady.x, 0.0F);
      this.d = true;
      this.e = true;
      this.g = -1;
   }

   @Override
   public aui b(float var1, float var2) {
      return new aui(0.2F, 0.03F, 0.03F);
   }

   @Override
   protected void a() {
      float snowman = 0.1F;

      for (int snowmanx = 0; snowmanx <= 15; snowmanx++) {
         float snowmanxx = 1.0F - snowmanx / 15.0F;
         this.f[snowmanx] = (1.0F - snowmanxx) / (snowmanxx * 3.0F + 1.0F) * (1.0F - snowman) + snowman;
      }
   }

   @Override
   public amv c() {
      return new anw(this.b, this.b.P().s(), this.b.J());
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean a(int var1, int var2) {
      return false;
   }

   @Override
   public float a(long var1, float var3) {
      return 0.5F;
   }

   @Override
   public boolean e() {
      return false;
   }

   @Override
   public boolean b(int var1, int var2) {
      return true;
   }

   @Override
   public String k() {
      return "Nether";
   }

   @Override
   public String l() {
      return "_nether";
   }

   @Override
   public ams r() {
      return new ams() {
         @Override
         public double f() {
            return super.f() / 8.0;
         }

         @Override
         public double g() {
            return super.g() / 8.0;
         }
      };
   }
}
