public class bcm extends bbo {
   public bct a;
   public bct b;
   public bct c;
   public bct d;
   public bct e;
   public bct f;
   bct g;
   bct h;

   public bcm() {
      float snowman = 0.0F;
      float snowmanx = 13.5F;
      this.a = new bct(this, 0, 0);
      this.a.a(-3.0F, -3.0F, -2.0F, 6, 6, 4, snowman);
      this.a.a(-1.0F, snowmanx, -7.0F);
      this.b = new bct(this, 18, 14);
      this.b.a(-4.0F, -2.0F, -3.0F, 6, 9, 6, snowman);
      this.b.a(0.0F, 14.0F, 2.0F);
      this.h = new bct(this, 21, 0);
      this.h.a(-4.0F, -3.0F, -3.0F, 8, 6, 7, snowman);
      this.h.a(-1.0F, 14.0F, 2.0F);
      this.c = new bct(this, 0, 18);
      this.c.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, snowman);
      this.c.a(-2.5F, 16.0F, 7.0F);
      this.d = new bct(this, 0, 18);
      this.d.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, snowman);
      this.d.a(0.5F, 16.0F, 7.0F);
      this.e = new bct(this, 0, 18);
      this.e.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, snowman);
      this.e.a(-2.5F, 16.0F, -4.0F);
      this.f = new bct(this, 0, 18);
      this.f.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, snowman);
      this.f.a(0.5F, 16.0F, -4.0F);
      this.g = new bct(this, 9, 18);
      this.g.a(-1.0F, 0.0F, -1.0F, 2, 8, 2, snowman);
      this.g.a(-1.0F, 12.0F, 8.0F);
      this.a.a(16, 14).a(-3.0F, -5.0F, 0.0F, 2, 2, 1, snowman);
      this.a.a(16, 14).a(1.0F, -5.0F, 0.0F, 2, 2, 1, snowman);
      this.a.a(0, 10).a(-1.5F, 0.0F, -5.0F, 3, 3, 4, snowman);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (this.r) {
         float snowman = 2.0F;
         bfl.E();
         bfl.b(0.0F, 5.0F * snowman, 2.0F * snowman);
         this.a.b(snowman);
         bfl.F();
         bfl.E();
         bfl.a(1.0F / snowman, 1.0F / snowman, 1.0F / snowman);
         bfl.b(0.0F, 24.0F * snowman, 0.0F);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         this.g.b(snowman);
         this.h.a(snowman);
         bfl.F();
      } else {
         this.a.b(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         this.g.b(snowman);
         this.h.a(snowman);
      }
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
      ua snowman = (ua)snowman;
      if (snowman.cv()) {
         this.g.g = 0.0F;
      } else {
         this.g.g = ns.b(snowman * 0.6662F) * 1.4F * snowman;
      }

      if (snowman.cn()) {
         this.h.a(-1.0F, 16.0F, -3.0F);
         this.h.f = (float) (Math.PI * 2.0 / 5.0);
         this.h.g = 0.0F;
         this.b.a(0.0F, 18.0F, 0.0F);
         this.b.f = (float) (Math.PI / 4);
         this.g.a(-1.0F, 21.0F, 6.0F);
         this.c.a(-2.5F, 22.0F, 2.0F);
         this.c.f = (float) (Math.PI * 3.0 / 2.0);
         this.d.a(0.5F, 22.0F, 2.0F);
         this.d.f = (float) (Math.PI * 3.0 / 2.0);
         this.e.f = 5.811947F;
         this.e.a(-2.49F, 17.0F, -4.0F);
         this.f.f = 5.811947F;
         this.f.a(0.51F, 17.0F, -4.0F);
      } else {
         this.b.a(0.0F, 14.0F, 2.0F);
         this.b.f = (float) (Math.PI / 2);
         this.h.a(-1.0F, 14.0F, -3.0F);
         this.h.f = this.b.f;
         this.g.a(-1.0F, 12.0F, 8.0F);
         this.c.a(-2.5F, 16.0F, 7.0F);
         this.d.a(0.5F, 16.0F, 7.0F);
         this.e.a(-2.5F, 16.0F, -4.0F);
         this.f.a(0.5F, 16.0F, -4.0F);
         this.c.f = ns.b(snowman * 0.6662F) * 1.4F * snowman;
         this.d.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.4F * snowman;
         this.e.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.4F * snowman;
         this.f.f = ns.b(snowman * 0.6662F) * 1.4F * snowman;
      }

      this.a.h = snowman.q(snowman) + snowman.i(snowman, 0.0F);
      this.h.h = snowman.i(snowman, -0.08F);
      this.b.h = snowman.i(snowman, -0.16F);
      this.g.h = snowman.i(snowman, -0.2F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a.f = snowman / (180.0F / (float)Math.PI);
      this.a.g = snowman / (180.0F / (float)Math.PI);
      this.g.f = snowman;
   }
}
