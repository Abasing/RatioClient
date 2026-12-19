public class bck extends bci {
   public boolean g;
   private bct h = new bct(this).b(64, 128);
   private bct i;

   public bck(float var1) {
      super(☃, 0.0F, 64, 128);
      this.h.a(0.0F, -2.0F, 0.0F);
      this.h.a(0, 0).a(0.0F, 3.0F, -6.75F, 1, 1, 1, -0.25F);
      this.f.a(this.h);
      this.i = new bct(this).b(64, 128);
      this.i.a(-5.0F, -10.03125F, -5.0F);
      this.i.a(0, 64).a(0.0F, 0.0F, 0.0F, 10, 2, 10);
      this.a.a(this.i);
      bct ☃ = new bct(this).b(64, 128);
      ☃.a(1.75F, -4.0F, 2.0F);
      ☃.a(0, 76).a(0.0F, 0.0F, 0.0F, 7, 4, 7);
      ☃.f = -0.05235988F;
      ☃.h = 0.02617994F;
      this.i.a(☃);
      bct ☃x = new bct(this).b(64, 128);
      ☃x.a(1.75F, -4.0F, 2.0F);
      ☃x.a(0, 87).a(0.0F, 0.0F, 0.0F, 4, 4, 4);
      ☃x.f = -0.10471976F;
      ☃x.h = 0.05235988F;
      ☃.a(☃x);
      bct ☃xx = new bct(this).b(64, 128);
      ☃xx.a(1.75F, -2.0F, 2.0F);
      ☃xx.a(0, 95).a(0.0F, 0.0F, 0.0F, 1, 2, 1, 0.25F);
      ☃xx.f = (float) (-Math.PI / 15);
      ☃xx.h = 0.10471976F;
      ☃x.a(☃xx);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.f.o = this.f.p = this.f.q = 0.0F;
      float ☃ = 0.01F * (☃.F() % 10);
      this.f.f = ns.a(☃.W * ☃) * 4.5F * (float) Math.PI / 180.0F;
      this.f.g = 0.0F;
      this.f.h = ns.b(☃.W * ☃) * 2.5F * (float) Math.PI / 180.0F;
      if (this.g) {
         this.f.f = -0.9F;
         this.f.q = -0.09375F;
         this.f.p = 0.1875F;
      }
   }
}
