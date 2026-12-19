public class bck extends bci {
   public boolean g;
   private bct h = new bct(this).b(64, 128);
   private bct i;

   public bck(float var1) {
      super(snowman, 0.0F, 64, 128);
      this.h.a(0.0F, -2.0F, 0.0F);
      this.h.a(0, 0).a(0.0F, 3.0F, -6.75F, 1, 1, 1, -0.25F);
      this.f.a(this.h);
      this.i = new bct(this).b(64, 128);
      this.i.a(-5.0F, -10.03125F, -5.0F);
      this.i.a(0, 64).a(0.0F, 0.0F, 0.0F, 10, 2, 10);
      this.a.a(this.i);
      bct snowman = new bct(this).b(64, 128);
      snowman.a(1.75F, -4.0F, 2.0F);
      snowman.a(0, 76).a(0.0F, 0.0F, 0.0F, 7, 4, 7);
      snowman.f = -0.05235988F;
      snowman.h = 0.02617994F;
      this.i.a(snowman);
      bct snowmanx = new bct(this).b(64, 128);
      snowmanx.a(1.75F, -4.0F, 2.0F);
      snowmanx.a(0, 87).a(0.0F, 0.0F, 0.0F, 4, 4, 4);
      snowmanx.f = -0.10471976F;
      snowmanx.h = 0.05235988F;
      snowman.a(snowmanx);
      bct snowmanxx = new bct(this).b(64, 128);
      snowmanxx.a(1.75F, -2.0F, 2.0F);
      snowmanxx.a(0, 95).a(0.0F, 0.0F, 0.0F, 1, 2, 1, 0.25F);
      snowmanxx.f = (float) (-Math.PI / 15);
      snowmanxx.h = 0.10471976F;
      snowmanx.a(snowmanxx);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.f.o = this.f.p = this.f.q = 0.0F;
      float snowman = 0.01F * (snowman.F() % 10);
      this.f.f = ns.a(snowman.W * snowman) * 4.5F * (float) Math.PI / 180.0F;
      this.f.g = 0.0F;
      this.f.h = ns.b(snowman.W * snowman) * 2.5F * (float) Math.PI / 180.0F;
      if (this.g) {
         this.f.f = -0.9F;
         this.f.q = -0.09375F;
         this.f.p = 0.1875F;
      }
   }
}
