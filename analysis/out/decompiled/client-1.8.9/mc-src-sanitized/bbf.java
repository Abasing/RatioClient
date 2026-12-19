import java.util.Random;

public class bbf extends bbo {
   bct a;
   bct[] b = new bct[9];

   public bbf() {
      int snowman = -16;
      this.a = new bct(this, 0, 0);
      this.a.a(-8.0F, -8.0F, -8.0F, 16, 16, 16);
      this.a.d += 24 + snowman;
      Random snowmanx = new Random(1660L);

      for (int snowmanxx = 0; snowmanxx < this.b.length; snowmanxx++) {
         this.b[snowmanxx] = new bct(this, 0, 0);
         float snowmanxxx = ((snowmanxx % 3 - snowmanxx / 3 % 2 * 0.5F + 0.25F) / 2.0F * 2.0F - 1.0F) * 5.0F;
         float snowmanxxxx = (snowmanxx / 3 / 2.0F * 2.0F - 1.0F) * 5.0F;
         int snowmanxxxxx = snowmanx.nextInt(7) + 8;
         this.b[snowmanxx].a(-1.0F, 0.0F, -1.0F, 2, snowmanxxxxx, 2);
         this.b[snowmanxx].c = snowmanxxx;
         this.b[snowmanxx].e = snowmanxxxx;
         this.b[snowmanxx].d = 31 + snowman;
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman].f = 0.2F * ns.a(snowman * 0.3F + snowman) + 0.4F;
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      bfl.E();
      bfl.b(0.0F, 0.6F, 0.0F);
      this.a.a(snowman);

      for (bct snowman : this.b) {
         snowman.a(snowman);
      }

      bfl.F();
   }
}
