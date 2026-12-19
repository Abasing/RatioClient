public class bcl extends bbo {
   private bct[] a;
   private bct[] b;

   public bcl(float var1) {
      this.t = 64;
      this.u = 64;
      this.a = new bct[3];
      this.a[0] = new bct(this, 0, 16);
      this.a[0].a(-10.0F, 3.9F, -0.5F, 20, 3, 3, ☃);
      this.a[1] = new bct(this).b(this.t, this.u);
      this.a[1].a(-2.0F, 6.9F, -0.5F);
      this.a[1].a(0, 22).a(0.0F, 0.0F, 0.0F, 3, 10, 3, ☃);
      this.a[1].a(24, 22).a(-4.0F, 1.5F, 0.5F, 11, 2, 2, ☃);
      this.a[1].a(24, 22).a(-4.0F, 4.0F, 0.5F, 11, 2, 2, ☃);
      this.a[1].a(24, 22).a(-4.0F, 6.5F, 0.5F, 11, 2, 2, ☃);
      this.a[2] = new bct(this, 12, 22);
      this.a[2].a(0.0F, 0.0F, 0.0F, 3, 6, 3, ☃);
      this.b = new bct[3];
      this.b[0] = new bct(this, 0, 0);
      this.b[0].a(-4.0F, -4.0F, -4.0F, 8, 8, 8, ☃);
      this.b[1] = new bct(this, 32, 0);
      this.b[1].a(-4.0F, -4.0F, -4.0F, 6, 6, 6, ☃);
      this.b[1].c = -8.0F;
      this.b[1].d = 4.0F;
      this.b[2] = new bct(this, 32, 0);
      this.b[2].a(-4.0F, -4.0F, -4.0F, 6, 6, 6, ☃);
      this.b[2].c = 10.0F;
      this.b[2].d = 4.0F;
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);

      for (bct ☃ : this.b) {
         ☃.a(☃);
      }

      for (bct ☃ : this.a) {
         ☃.a(☃);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      float ☃ = ns.b(☃ * 0.1F);
      this.a[1].f = (0.065F + 0.05F * ☃) * (float) Math.PI;
      this.a[2].a(-2.0F, 6.9F + ns.b(this.a[1].f) * 10.0F, -0.5F + ns.a(this.a[1].f) * 10.0F);
      this.a[2].f = (0.265F + 0.1F * ☃) * (float) Math.PI;
      this.b[0].g = ☃ / (180.0F / (float)Math.PI);
      this.b[0].f = ☃ / (180.0F / (float)Math.PI);
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      uk ☃ = (uk)☃;

      for (int ☃x = 1; ☃x < 3; ☃x++) {
         this.b[☃x].g = (☃.a(☃x - 1) - ☃.aI) / (180.0F / (float)Math.PI);
         this.b[☃x].f = ☃.b(☃x - 1) / (180.0F / (float)Math.PI);
      }
   }
}
