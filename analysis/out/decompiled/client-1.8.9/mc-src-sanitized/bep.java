public class bep extends beb {
   private pk a;
   private int az;
   private int aA;
   private cy aB;

   public bep(adm var1, pk var2, cy var3) {
      super(snowman, snowman.s, snowman.aR().b + snowman.K / 2.0F, snowman.u, snowman.v, snowman.w, snowman.x);
      this.a = snowman;
      this.aA = 3;
      this.aB = snowman;
      this.t_();
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void t_() {
      for (int snowman = 0; snowman < 16; snowman++) {
         double snowmanx = this.V.nextFloat() * 2.0F - 1.0F;
         double snowmanxx = this.V.nextFloat() * 2.0F - 1.0F;
         double snowmanxxx = this.V.nextFloat() * 2.0F - 1.0F;
         if (!(snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx > 1.0)) {
            double snowmanxxxx = this.a.s + snowmanx * this.a.J / 4.0;
            double snowmanxxxxx = this.a.aR().b + this.a.K / 2.0F + snowmanxx * this.a.K / 4.0;
            double snowmanxxxxxx = this.a.u + snowmanxxx * this.a.J / 4.0;
            this.o.a(this.aB, false, snowmanxxxx, snowmanxxxxx, snowmanxxxxxx, snowmanx, snowmanxx + 0.2, snowmanxxx);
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
