public class bbu extends bbo {
   bct a;
   bct b;
   bct c;
   bct d;
   bct e;
   bct f;
   bct g;
   bct h;
   bct i;
   bct j;
   bct k;
   bct l;
   private float m = 0.0F;
   private float n = 0.0F;

   public bbu() {
      this.a("head.main", 0, 0);
      this.a("head.nose", 0, 24);
      this.a("head.ear1", 0, 10);
      this.a("head.ear2", 6, 10);
      this.a = new bct(this, 26, 24);
      this.a.a(-1.0F, 5.5F, -3.7F, 2, 1, 7);
      this.a.a(3.0F, 17.5F, 3.7F);
      this.a.i = true;
      this.a(this.a, 0.0F, 0.0F, 0.0F);
      this.b = new bct(this, 8, 24);
      this.b.a(-1.0F, 5.5F, -3.7F, 2, 1, 7);
      this.b.a(-3.0F, 17.5F, 3.7F);
      this.b.i = true;
      this.a(this.b, 0.0F, 0.0F, 0.0F);
      this.c = new bct(this, 30, 15);
      this.c.a(-1.0F, 0.0F, 0.0F, 2, 4, 5);
      this.c.a(3.0F, 17.5F, 3.7F);
      this.c.i = true;
      this.a(this.c, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.d = new bct(this, 16, 15);
      this.d.a(-1.0F, 0.0F, 0.0F, 2, 4, 5);
      this.d.a(-3.0F, 17.5F, 3.7F);
      this.d.i = true;
      this.a(this.d, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.e = new bct(this, 0, 0);
      this.e.a(-3.0F, -2.0F, -10.0F, 6, 5, 10);
      this.e.a(0.0F, 19.0F, 8.0F);
      this.e.i = true;
      this.a(this.e, (float) (-Math.PI / 9), 0.0F, 0.0F);
      this.f = new bct(this, 8, 15);
      this.f.a(-1.0F, 0.0F, -1.0F, 2, 7, 2);
      this.f.a(3.0F, 17.0F, -1.0F);
      this.f.i = true;
      this.a(this.f, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.g = new bct(this, 0, 15);
      this.g.a(-1.0F, 0.0F, -1.0F, 2, 7, 2);
      this.g.a(-3.0F, 17.0F, -1.0F);
      this.g.i = true;
      this.a(this.g, (float) (-Math.PI / 18), 0.0F, 0.0F);
      this.h = new bct(this, 32, 0);
      this.h.a(-2.5F, -4.0F, -5.0F, 5, 4, 5);
      this.h.a(0.0F, 16.0F, -1.0F);
      this.h.i = true;
      this.a(this.h, 0.0F, 0.0F, 0.0F);
      this.i = new bct(this, 52, 0);
      this.i.a(-2.5F, -9.0F, -1.0F, 2, 5, 1);
      this.i.a(0.0F, 16.0F, -1.0F);
      this.i.i = true;
      this.a(this.i, 0.0F, (float) (-Math.PI / 12), 0.0F);
      this.j = new bct(this, 58, 0);
      this.j.a(0.5F, -9.0F, -1.0F, 2, 5, 1);
      this.j.a(0.0F, 16.0F, -1.0F);
      this.j.i = true;
      this.a(this.j, 0.0F, (float) (Math.PI / 12), 0.0F);
      this.k = new bct(this, 52, 6);
      this.k.a(-1.5F, -1.5F, 0.0F, 3, 3, 2);
      this.k.a(0.0F, 20.0F, 7.0F);
      this.k.i = true;
      this.a(this.k, -0.3490659F, 0.0F, 0.0F);
      this.l = new bct(this, 32, 9);
      this.l.a(-0.5F, -2.5F, -5.5F, 1, 1, 1);
      this.l.a(0.0F, 16.0F, -1.0F);
      this.l.i = true;
      this.a(this.l, 0.0F, 0.0F, 0.0F);
   }

   private void a(bct var1, float var2, float var3, float var4) {
      snowman.f = snowman;
      snowman.g = snowman;
      snowman.h = snowman;
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (this.r) {
         float snowman = 2.0F;
         bfl.E();
         bfl.b(0.0F, 5.0F * snowman, 2.0F * snowman);
         this.h.a(snowman);
         this.j.a(snowman);
         this.i.a(snowman);
         this.l.a(snowman);
         bfl.F();
         bfl.E();
         bfl.a(1.0F / snowman, 1.0F / snowman, 1.0F / snowman);
         bfl.b(0.0F, 24.0F * snowman, 0.0F);
         this.a.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         this.g.a(snowman);
         this.k.a(snowman);
         bfl.F();
      } else {
         this.a.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
         this.e.a(snowman);
         this.f.a(snowman);
         this.g.a(snowman);
         this.h.a(snowman);
         this.i.a(snowman);
         this.j.a(snowman);
         this.k.a(snowman);
         this.l.a(snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      float snowman = snowman - snowman.W;
      tu snowmanx = (tu)snowman;
      this.l.f = this.h.f = this.i.f = this.j.f = snowman * (float) (Math.PI / 180.0);
      this.l.g = this.h.g = snowman * (float) (Math.PI / 180.0);
      this.i.g = this.l.g - (float) (Math.PI / 12);
      this.j.g = this.l.g + (float) (Math.PI / 12);
      this.m = ns.a(snowmanx.p(snowman) * (float) Math.PI);
      this.c.f = this.d.f = (this.m * 50.0F - 21.0F) * (float) (Math.PI / 180.0);
      this.a.f = this.b.f = this.m * 50.0F * (float) (Math.PI / 180.0);
      this.f.f = this.g.f = (this.m * -40.0F - 11.0F) * (float) (Math.PI / 180.0);
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4) {
   }
}
