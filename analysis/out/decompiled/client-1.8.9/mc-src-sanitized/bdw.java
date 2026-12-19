public class bdw extends beb {
   private pk a;
   private pk az;
   private int aA;
   private int aB;
   private float aC;
   private biu aD = ave.A().af();

   public bdw(adm var1, pk var2, pk var3, float var4) {
      super(snowman, snowman.s, snowman.t, snowman.u, snowman.v, snowman.w, snowman.x);
      this.a = snowman;
      this.az = snowman;
      this.aB = 3;
      this.aC = snowman;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float snowman = (this.aA + snowman) / this.aB;
      snowman *= snowman;
      double snowmanx = this.a.s;
      double snowmanxx = this.a.t;
      double snowmanxxx = this.a.u;
      double snowmanxxxx = this.az.P + (this.az.s - this.az.P) * snowman;
      double snowmanxxxxx = this.az.Q + (this.az.t - this.az.Q) * snowman + this.aC;
      double snowmanxxxxxx = this.az.R + (this.az.u - this.az.R) * snowman;
      double snowmanxxxxxxx = snowmanx + (snowmanxxxx - snowmanx) * snowman;
      double snowmanxxxxxxxx = snowmanxx + (snowmanxxxxx - snowmanxx) * snowman;
      double snowmanxxxxxxxxx = snowmanxxx + (snowmanxxxxxx - snowmanxxx) * snowman;
      int snowmanxxxxxxxxxx = this.b(snowman);
      int snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx % 65536;
      int snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx / 65536;
      bqs.a(bqs.r, snowmanxxxxxxxxxxx / 1.0F, snowmanxxxxxxxxxxxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      snowmanxxxxxxx -= aw;
      snowmanxxxxxxxx -= ax;
      snowmanxxxxxxxxx -= ay;
      this.aD.a(this.a, (float)snowmanxxxxxxx, (float)snowmanxxxxxxxx, (float)snowmanxxxxxxxxx, this.a.y, snowman);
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
