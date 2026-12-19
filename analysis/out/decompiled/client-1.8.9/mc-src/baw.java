public class baw extends bbo {
   private bct[] a = new bct[12];
   private bct b;

   public baw() {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃] = new bct(this, 0, 16);
         this.a[☃].a(0.0F, 0.0F, 0.0F, 2, 8, 2);
      }

      this.b = new bct(this, 0, 0);
      this.b.a(-4.0F, -4.0F, -4.0F, 8, 8, 8);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.b.a(☃);

      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃].a(☃);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      float ☃ = ☃ * (float) Math.PI * -0.1F;

      for (int ☃x = 0; ☃x < 4; ☃x++) {
         this.a[☃x].d = -2.0F + ns.b((☃x * 2 + ☃) * 0.25F);
         this.a[☃x].c = ns.b(☃) * 9.0F;
         this.a[☃x].e = ns.a(☃) * 9.0F;
         ☃++;
      }

      ☃ = (float) (Math.PI / 4) + ☃ * (float) Math.PI * 0.03F;

      for (int ☃x = 4; ☃x < 8; ☃x++) {
         this.a[☃x].d = 2.0F + ns.b((☃x * 2 + ☃) * 0.25F);
         this.a[☃x].c = ns.b(☃) * 7.0F;
         this.a[☃x].e = ns.a(☃) * 7.0F;
         ☃++;
      }

      ☃ = 0.47123894F + ☃ * (float) Math.PI * -0.05F;

      for (int ☃x = 8; ☃x < 12; ☃x++) {
         this.a[☃x].d = 11.0F + ns.b((☃x * 1.5F + ☃) * 0.5F);
         this.a[☃x].c = ns.b(☃) * 5.0F;
         this.a[☃x].e = ns.a(☃) * 5.0F;
         ☃++;
      }

      this.b.g = ☃ / (180.0F / (float)Math.PI);
      this.b.f = ☃ / (180.0F / (float)Math.PI);
   }
}
