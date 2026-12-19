public class bep extends beb {
   private pk a;
   private int az;
   private int aA;
   private cy aB;

   public bep(adm var1, pk var2, cy var3) {
      super(☃, ☃.s, ☃.aR().b + ☃.K / 2.0F, ☃.u, ☃.v, ☃.w, ☃.x);
      this.a = ☃;
      this.aA = 3;
      this.aB = ☃;
      this.t_();
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void t_() {
      for (int ☃ = 0; ☃ < 16; ☃++) {
         double ☃x = this.V.nextFloat() * 2.0F - 1.0F;
         double ☃xx = this.V.nextFloat() * 2.0F - 1.0F;
         double ☃xxx = this.V.nextFloat() * 2.0F - 1.0F;
         if (!(☃x * ☃x + ☃xx * ☃xx + ☃xxx * ☃xxx > 1.0)) {
            double ☃xxxx = this.a.s + ☃x * this.a.J / 4.0;
            double ☃xxxxx = this.a.aR().b + this.a.K / 2.0F + ☃xx * this.a.K / 4.0;
            double ☃xxxxxx = this.a.u + ☃xxx * this.a.J / 4.0;
            this.o.a(this.aB, false, ☃xxxx, ☃xxxxx, ☃xxxxxx, ☃x, ☃xx + 0.2, ☃xxx);
         }
      }

      this.az++;
      if (this.az >= this.aA) {
         this.J();
      }
   }

   @Override
   public int a() {
      return 3;
   }
}
