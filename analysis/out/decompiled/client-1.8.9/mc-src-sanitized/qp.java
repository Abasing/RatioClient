public class qp {
   private ps a;
   private float b;
   private float c;
   private boolean d;
   private double e;
   private double f;
   private double g;

   public qp(ps var1) {
      this.a = snowman;
   }

   public void a(pk var1, float var2, float var3) {
      this.e = snowman.s;
      if (snowman instanceof pr) {
         this.f = snowman.t + snowman.aS();
      } else {
         this.f = (snowman.aR().b + snowman.aR().e) / 2.0;
      }

      this.g = snowman.u;
      this.b = snowman;
      this.c = snowman;
      this.d = true;
   }

   public void a(double var1, double var3, double var5, float var7, float var8) {
      this.e = snowman;
      this.f = snowman;
      this.g = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = true;
   }

   public void a() {
      this.a.z = 0.0F;
      if (this.d) {
         this.d = false;
         double snowman = this.e - this.a.s;
         double snowmanx = this.f - (this.a.t + this.a.aS());
         double snowmanxx = this.g - this.a.u;
         double snowmanxxx = ns.a(snowman * snowman + snowmanxx * snowmanxx);
         float snowmanxxxx = (float)(ns.b(snowmanxx, snowman) * 180.0 / (float) Math.PI) - 90.0F;
         float snowmanxxxxx = (float)(-(ns.b(snowmanx, snowmanxxx) * 180.0 / (float) Math.PI));
         this.a.z = this.a(this.a.z, snowmanxxxxx, this.c);
         this.a.aK = this.a(this.a.aK, snowmanxxxx, this.b);
      } else {
         this.a.aK = this.a(this.a.aK, this.a.aI, 10.0F);
      }

      float snowman = ns.g(this.a.aK - this.a.aI);
      if (!this.a.s().m()) {
         if (snowman < -75.0F) {
            this.a.aK = this.a.aI - 75.0F;
         }

         if (snowman > 75.0F) {
            this.a.aK = this.a.aI + 75.0F;
         }
      }
   }

   private float a(float var1, float var2, float var3) {
      float snowman = ns.g(snowman - snowman);
      if (snowman > snowman) {
         snowman = snowman;
      }

      if (snowman < -snowman) {
         snowman = -snowman;
      }

      return snowman + snowman;
   }

   public boolean b() {
      return this.d;
   }

   public double e() {
      return this.e;
   }

   public double f() {
      return this.f;
   }

   public double g() {
      return this.g;
   }
}
