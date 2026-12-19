public class bcd extends bbo {
   public bct a;
   public bct b;
   public bct c;
   public bct d;
   public bct e;

   public bcd() {
      float snowman = 4.0F;
      float snowmanx = 0.0F;
      this.c = new bct(this, 0, 0).b(64, 64);
      this.c.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, snowmanx - 0.5F);
      this.c.a(0.0F, 0.0F + snowman, 0.0F);
      this.d = new bct(this, 32, 0).b(64, 64);
      this.d.a(-1.0F, 0.0F, -1.0F, 12, 2, 2, snowmanx - 0.5F);
      this.d.a(0.0F, 0.0F + snowman + 9.0F - 7.0F, 0.0F);
      this.e = new bct(this, 32, 0).b(64, 64);
      this.e.a(-1.0F, 0.0F, -1.0F, 12, 2, 2, snowmanx - 0.5F);
      this.e.a(0.0F, 0.0F + snowman + 9.0F - 7.0F, 0.0F);
      this.a = new bct(this, 0, 16).b(64, 64);
      this.a.a(-5.0F, -10.0F, -5.0F, 10, 10, 10, snowmanx - 0.5F);
      this.a.a(0.0F, 0.0F + snowman + 9.0F, 0.0F);
      this.b = new bct(this, 0, 36).b(64, 64);
      this.b.a(-6.0F, -12.0F, -6.0F, 12, 12, 12, snowmanx - 0.5F);
      this.b.a(0.0F, 0.0F + snowman + 20.0F, 0.0F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.c.g = snowman / (180.0F / (float)Math.PI);
      this.c.f = snowman / (180.0F / (float)Math.PI);
      this.a.g = snowman / (180.0F / (float)Math.PI) * 0.25F;
      float snowman = ns.a(this.a.g);
      float snowmanx = ns.b(this.a.g);
      this.d.h = 1.0F;
      this.e.h = -1.0F;
      this.d.g = 0.0F + this.a.g;
      this.e.g = (float) Math.PI + this.a.g;
      this.d.c = snowmanx * 5.0F;
      this.d.e = -snowman * 5.0F;
      this.e.c = -snowmanx * 5.0F;
      this.e.e = snowman * 5.0F;
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a.a(snowman);
      this.b.a(snowman);
      this.c.a(snowman);
      this.d.a(snowman);
      this.e.a(snowman);
   }
}
