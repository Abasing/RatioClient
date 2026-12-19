public class bdw extends beb {
   private pk a;
   private pk az;
   private int aA;
   private int aB;
   private float aC;
   private biu aD = ave.A().af();

   public bdw(adm var1, pk var2, pk var3, float var4) {
      super(☃, ☃.s, ☃.t, ☃.u, ☃.v, ☃.w, ☃.x);
      this.a = ☃;
      this.az = ☃;
      this.aB = 3;
      this.aC = ☃;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float ☃ = (this.aA + ☃) / this.aB;
      ☃ *= ☃;
      double ☃x = this.a.s;
      double ☃xx = this.a.t;
      double ☃xxx = this.a.u;
      double ☃xxxx = this.az.P + (this.az.s - this.az.P) * ☃;
      double ☃xxxxx = this.az.Q + (this.az.t - this.az.Q) * ☃ + this.aC;
      double ☃xxxxxx = this.az.R + (this.az.u - this.az.R) * ☃;
      double ☃xxxxxxx = ☃x + (☃xxxx - ☃x) * ☃;
      double ☃xxxxxxxx = ☃xx + (☃xxxxx - ☃xx) * ☃;
      double ☃xxxxxxxxx = ☃xxx + (☃xxxxxx - ☃xxx) * ☃;
      int ☃xxxxxxxxxx = this.b(☃);
      int ☃xxxxxxxxxxx = ☃xxxxxxxxxx % 65536;
      int ☃xxxxxxxxxxxx = ☃xxxxxxxxxx / 65536;
      bqs.a(bqs.r, ☃xxxxxxxxxxx / 1.0F, ☃xxxxxxxxxxxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      ☃xxxxxxx -= aw;
      ☃xxxxxxxx -= ax;
      ☃xxxxxxxxx -= ay;
      this.aD.a(this.a, (float)☃xxxxxxx, (float)☃xxxxxxxx, (float)☃xxxxxxxxx, this.a.y, ☃);
   }

   @Override
   public void t_() {
      this.aA++;
      if (this.aA == this.aB) {
         this.J();
      }
   }

   @Override
   public int a() {
      return 3;
   }
}
