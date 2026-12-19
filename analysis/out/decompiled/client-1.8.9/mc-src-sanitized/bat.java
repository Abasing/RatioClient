public class bat extends bas {
   public bct a;
   public bct b;
   public bct c;
   public bct d;

   public bat() {
      this(0.0F);
   }

   public bat(float var1) {
      super(snowman, 64, 64);
      this.e = new bct(this, 0, 0);
      this.e.a(-1.0F, -7.0F, -1.0F, 2, 7, 2, snowman);
      this.e.a(0.0F, 0.0F, 0.0F);
      this.g = new bct(this, 0, 26);
      this.g.a(-6.0F, 0.0F, -1.5F, 12, 3, 3, snowman);
      this.g.a(0.0F, 0.0F, 0.0F);
      this.h = new bct(this, 24, 0);
      this.h.a(-2.0F, -2.0F, -1.0F, 2, 12, 2, snowman);
      this.h.a(-5.0F, 2.0F, 0.0F);
      this.i = new bct(this, 32, 16);
      this.i.i = true;
      this.i.a(0.0F, -2.0F, -1.0F, 2, 12, 2, snowman);
      this.i.a(5.0F, 2.0F, 0.0F);
      this.j = new bct(this, 8, 0);
      this.j.a(-1.0F, 0.0F, -1.0F, 2, 11, 2, snowman);
      this.j.a(-1.9F, 12.0F, 0.0F);
      this.k = new bct(this, 40, 16);
      this.k.i = true;
      this.k.a(-1.0F, 0.0F, -1.0F, 2, 11, 2, snowman);
      this.k.a(1.9F, 12.0F, 0.0F);
      this.a = new bct(this, 16, 0);
      this.a.a(-3.0F, 3.0F, -1.0F, 2, 7, 2, snowman);
      this.a.a(0.0F, 0.0F, 0.0F);
      this.a.j = true;
      this.b = new bct(this, 48, 16);
      this.b.a(1.0F, 3.0F, -1.0F, 2, 7, 2, snowman);
      this.b.a(0.0F, 0.0F, 0.0F);
      this.c = new bct(this, 0, 48);
      this.c.a(-4.0F, 10.0F, -1.0F, 8, 2, 2, snowman);
      this.c.a(0.0F, 0.0F, 0.0F);
      this.d = new bct(this, 0, 32);
      this.d.a(-6.0F, 11.0F, -6.0F, 12, 1, 12, snowman);
      this.d.a(0.0F, 12.0F, 0.0F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      if (snowman instanceof um) {
         um snowman = (um)snowman;
         this.i.j = snowman.q();
         this.h.j = snowman.q();
         this.d.j = !snowman.r();
         this.k.a(1.9F, 12.0F, 0.0F);
         this.j.a(-1.9F, 12.0F, 0.0F);
         this.a.f = (float) (Math.PI / 180.0) * snowman.u().b();
         this.a.g = (float) (Math.PI / 180.0) * snowman.u().c();
         this.a.h = (float) (Math.PI / 180.0) * snowman.u().d();
         this.b.f = (float) (Math.PI / 180.0) * snowman.u().b();
         this.b.g = (float) (Math.PI / 180.0) * snowman.u().c();
         this.b.h = (float) (Math.PI / 180.0) * snowman.u().d();
         this.c.f = (float) (Math.PI / 180.0) * snowman.u().b();
         this.c.g = (float) (Math.PI / 180.0) * snowman.u().c();
         this.c.h = (float) (Math.PI / 180.0) * snowman.u().d();
         float snowmanx = (snowman.x().b() + snowman.y().b()) / 2.0F;
         float snowmanxx = (snowman.x().c() + snowman.y().c()) / 2.0F;
         float snowmanxxx = (snowman.x().d() + snowman.y().d()) / 2.0F;
         this.d.f = 0.0F;
         this.d.g = (float) (Math.PI / 180.0) * -snowman.y;
         this.d.h = 0.0F;
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      bfl.E();
      if (this.r) {
         float snowman = 2.0F;
         bfl.a(1.0F / snowman, 1.0F / snowman, 1.0F / snowman);
         bfl.b(0.0F, 24.0F * snowman, 0.0F);
         this.a.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
      } else {
         if (snowman.av()) {
            bfl.b(0.0F, 0.2F, 0.0F);
         }

         this.a.a(snowman);
         this.b.a(snowman);
         this.c.a(snowman);
         this.d.a(snowman);
      }

      bfl.F();
   }

   @Override
   public void a(float var1) {
      boolean snowman = this.h.j;
      this.h.j = true;
      super.a(snowman);
      this.h.j = snowman;
   }
}
