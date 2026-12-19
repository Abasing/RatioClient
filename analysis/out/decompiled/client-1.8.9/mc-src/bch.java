public class bch extends bbo {
   public bct a;
   public bct b;
   public bct c;
   public bct d;
   public bct e;
   public bct f;

   public bch() {
      this(0.0F);
   }

   public bch(float var1) {
      this(☃, -7.0F);
   }

   public bch(float var1, float var2) {
      int ☃ = 128;
      int ☃x = 128;
      this.a = new bct(this).b(☃, ☃x);
      this.a.a(0.0F, 0.0F + ☃, -2.0F);
      this.a.a(0, 0).a(-4.0F, -12.0F, -5.5F, 8, 10, 8, ☃);
      this.a.a(24, 0).a(-1.0F, -5.0F, -7.5F, 2, 4, 2, ☃);
      this.b = new bct(this).b(☃, ☃x);
      this.b.a(0.0F, 0.0F + ☃, 0.0F);
      this.b.a(0, 40).a(-9.0F, -2.0F, -6.0F, 18, 12, 11, ☃);
      this.b.a(0, 70).a(-4.5F, 10.0F, -3.0F, 9, 5, 6, ☃ + 0.5F);
      this.c = new bct(this).b(☃, ☃x);
      this.c.a(0.0F, -7.0F, 0.0F);
      this.c.a(60, 21).a(-13.0F, -2.5F, -3.0F, 4, 30, 6, ☃);
      this.d = new bct(this).b(☃, ☃x);
      this.d.a(0.0F, -7.0F, 0.0F);
      this.d.a(60, 58).a(9.0F, -2.5F, -3.0F, 4, 30, 6, ☃);
      this.e = new bct(this, 0, 22).b(☃, ☃x);
      this.e.a(-4.0F, 18.0F + ☃, 0.0F);
      this.e.a(37, 0).a(-3.5F, -3.0F, -3.0F, 6, 16, 5, ☃);
      this.f = new bct(this, 0, 22).b(☃, ☃x);
      this.f.i = true;
      this.f.a(60, 0).a(5.0F, 18.0F + ☃, 0.0F);
      this.f.a(-3.5F, -3.0F, -3.0F, 6, 16, 5, ☃);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.a.a(☃);
      this.b.a(☃);
      this.e.a(☃);
      this.f.a(☃);
      this.c.a(☃);
      this.d.a(☃);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      this.a.g = ☃ / (180.0F / (float)Math.PI);
      this.a.f = ☃ / (180.0F / (float)Math.PI);
      this.e.f = -1.5F * this.a(☃, 13.0F) * ☃;
      this.f.f = 1.5F * this.a(☃, 13.0F) * ☃;
      this.e.g = 0.0F;
      this.f.g = 0.0F;
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      ty ☃ = (ty)☃;
      int ☃x = ☃.cl();
      if (☃x > 0) {
         this.c.f = -2.0F + 1.5F * this.a(☃x - ☃, 10.0F);
         this.d.f = -2.0F + 1.5F * this.a(☃x - ☃, 10.0F);
      } else {
         int ☃xx = ☃.cm();
         if (☃xx > 0) {
            this.c.f = -0.8F + 0.025F * this.a(☃xx, 70.0F);
            this.d.f = 0.0F;
         } else {
            this.c.f = (-0.2F + 1.5F * this.a(☃, 13.0F)) * ☃;
            this.d.f = (-0.2F - 1.5F * this.a(☃, 13.0F)) * ☃;
         }
      }
   }

   private float a(float var1, float var2) {
      return (Math.abs(☃ % ☃ - ☃ * 0.5F) - ☃ * 0.25F) / (☃ * 0.25F);
   }
}
