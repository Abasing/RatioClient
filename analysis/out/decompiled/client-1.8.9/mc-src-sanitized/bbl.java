public class bbl extends bbo {
   bct[] a = new bct[8];
   bct b;

   public bbl() {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         int snowmanx = 0;
         int snowmanxx = snowman;
         if (snowman == 2) {
            snowmanx = 24;
            snowmanxx = 10;
         } else if (snowman == 3) {
            snowmanx = 24;
            snowmanxx = 19;
         }

         this.a[snowman] = new bct(this, snowmanx, snowmanxx);
         this.a[snowman].a(-4.0F, 16 + snowman, -4.0F, 8, 1, 8);
      }

      this.b = new bct(this, 0, 16);
      this.b.a(-2.0F, 18.0F, -2.0F, 4, 4, 4);
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      vu snowman = (vu)snowman;
      float snowmanx = snowman.c + (snowman.b - snowman.c) * snowman;
      if (snowmanx < 0.0F) {
         snowmanx = 0.0F;
      }

      for (int snowmanxx = 0; snowmanxx < this.a.length; snowmanxx++) {
         this.a[snowmanxx].d = -(4 - snowmanxx) * snowmanx * 1.7F;
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.b.a(snowman);

      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman].a(snowman);
      }
   }
}
