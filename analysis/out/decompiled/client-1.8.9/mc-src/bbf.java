import java.util.Random;

public class bbf extends bbo {
   bct a;
   bct[] b = new bct[9];

   public bbf() {
      int ☃ = -16;
      this.a = new bct(this, 0, 0);
      this.a.a(-8.0F, -8.0F, -8.0F, 16, 16, 16);
      this.a.d += 24 + ☃;
      Random ☃x = new Random(1660L);

      for (int ☃xx = 0; ☃xx < this.b.length; ☃xx++) {
         this.b[☃xx] = new bct(this, 0, 0);
         float ☃xxx = ((☃xx % 3 - ☃xx / 3 % 2 * 0.5F + 0.25F) / 2.0F * 2.0F - 1.0F) * 5.0F;
         float ☃xxxx = (☃xx / 3 / 2.0F * 2.0F - 1.0F) * 5.0F;
         int ☃xxxxx = ☃x.nextInt(7) + 8;
         this.b[☃xx].a(-1.0F, 0.0F, -1.0F, 2, ☃xxxxx, 2);
         this.b[☃xx].c = ☃xxx;
         this.b[☃xx].e = ☃xxxx;
         this.b[☃xx].d = 31 + ☃;
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃].f = 0.2F * ns.a(☃ * 0.3F + ☃) + 0.4F;
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      bfl.E();
      bfl.b(0.0F, 0.6F, 0.0F);
      this.a.a(☃);

      for (bct ☃ : this.b) {
         ☃.a(☃);
      }

      bfl.F();
   }
}
