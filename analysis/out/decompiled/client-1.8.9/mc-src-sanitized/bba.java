public class bba extends bbo {
   public bct a;
   public bct b;
   public bct c;
   public bct d;
   public bct e;
   public bct f;
   public bct g;
   public bct h;

   public bba() {
      int snowman = 16;
      this.a = new bct(this, 0, 0);
      this.a.a(-2.0F, -6.0F, -2.0F, 4, 6, 3, 0.0F);
      this.a.a(0.0F, -1 + snowman, -4.0F);
      this.g = new bct(this, 14, 0);
      this.g.a(-2.0F, -4.0F, -4.0F, 4, 2, 2, 0.0F);
      this.g.a(0.0F, -1 + snowman, -4.0F);
      this.h = new bct(this, 14, 4);
      this.h.a(-1.0F, -2.0F, -3.0F, 2, 2, 2, 0.0F);
      this.h.a(0.0F, -1 + snowman, -4.0F);
      this.b = new bct(this, 0, 9);
      this.b.a(-3.0F, -4.0F, -3.0F, 6, 8, 6, 0.0F);
      this.b.a(0.0F, snowman, 0.0F);
      this.c = new bct(this, 26, 0);
      this.c.a(-1.0F, 0.0F, -3.0F, 3, 5, 3);
      this.c.a(-2.0F, 3 + snowman, 1.0F);
      this.d = new bct(this, 26, 0);
      this.d.a(-1.0F, 0.0F, -3.0F, 3, 5, 3);
      this.d.a(1.0F, 3 + snowman, 1.0F);
      this.e = new bct(this, 24, 13);
      this.e.a(0.0F, 0.0F, -3.0F, 1, 4, 6);
      this.e.a(-4.0F, -3 + snowman, 0.0F);
      this.f = new bct(this, 24, 13);
      this.f.a(-1.0F, 0.0F, -3.0F, 1, 4, 6);
      this.f.a(4.0F, -3 + snowman, 0.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (this.r) {
         float snowman = 2.0F;
         bfl.E();
         bfl.b(0.0F, 5.0F * snowman, 2.0F * snowman);
         this.a.a(snowman);
         this.g.a(snowman);
         this.h.a(snowman);
         bfl.F();
         bfl.E();
         bfl.a(1.0F / snowman, 1.0F / snowman, 1.0F / snowman);
         bfl.b(0.0F, 24.0F * snowman, 0.0F);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         bfl.F();
      } else {
         this.a.a(snowman);
         this.g.a(snowman);
         this.h.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      this.a.f = snowman / (180.0F / (float)Math.PI);
      this.a.g = snowman / (180.0F / (float)Math.PI);
      this.g.f = this.a.f;
      this.g.g = this.a.g;
      this.h.f = this.a.f;
      this.h.g = this.a.g;
      this.b.f = (float) (Math.PI / 2);
      this.c.f = ns.b(snowman * 0.6662F) * 1.4F * snowman;
      this.d.f = ns.b(snowman * 0.6662F + (float) Math.PI) * 1.4F * snowman;
      this.e.h = snowman;
      this.f.h = -snowman;
   }
}
