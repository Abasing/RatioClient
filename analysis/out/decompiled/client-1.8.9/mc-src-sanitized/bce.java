public class bce extends bbo {
   public bct a;
   public bct b;
   public bct c;
   public bct d;
   public bct e;
   public bct f;
   public bct g;
   public bct h;
   public bct i;
   public bct j;
   public bct k;

   public bce() {
      float snowman = 0.0F;
      int snowmanx = 15;
      this.a = new bct(this, 32, 4);
      this.a.a(-4.0F, -4.0F, -8.0F, 8, 8, 8, snowman);
      this.a.a(0.0F, snowmanx, -3.0F);
      this.b = new bct(this, 0, 0);
      this.b.a(-3.0F, -3.0F, -3.0F, 6, 6, 6, snowman);
      this.b.a(0.0F, snowmanx, 0.0F);
      this.c = new bct(this, 0, 12);
      this.c.a(-5.0F, -4.0F, -6.0F, 10, 8, 12, snowman);
      this.c.a(0.0F, snowmanx, 9.0F);
      this.d = new bct(this, 18, 0);
      this.d.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.d.a(-4.0F, snowmanx, 2.0F);
      this.e = new bct(this, 18, 0);
      this.e.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.e.a(4.0F, snowmanx, 2.0F);
      this.f = new bct(this, 18, 0);
      this.f.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.f.a(-4.0F, snowmanx, 1.0F);
      this.g = new bct(this, 18, 0);
      this.g.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.g.a(4.0F, snowmanx, 1.0F);
      this.h = new bct(this, 18, 0);
      this.h.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.h.a(-4.0F, snowmanx, 0.0F);
      this.i = new bct(this, 18, 0);
      this.i.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.i.a(4.0F, snowmanx, 0.0F);
      this.j = new bct(this, 18, 0);
      this.j.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.j.a(-4.0F, snowmanx, -1.0F);
      this.k = new bct(this, 18, 0);
      this.k.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, snowman);
      this.k.a(4.0F, snowmanx, -1.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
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
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      this.a.g = snowman / (180.0F / (float)Math.PI);
      this.a.f = snowman / (180.0F / (float)Math.PI);
      float snowman = (float) (Math.PI / 4);
      this.d.h = -snowman;
      this.e.h = snowman;
      this.f.h = -snowman * 0.74F;
      this.g.h = snowman * 0.74F;
      this.h.h = -snowman * 0.74F;
      this.i.h = snowman * 0.74F;
      this.j.h = -snowman;
      this.k.h = snowman;
      float snowmanx = -0.0F;
      float snowmanxx = (float) (Math.PI / 8);
      this.d.g = snowmanxx * 2.0F + snowmanx;
      this.e.g = -snowmanxx * 2.0F - snowmanx;
      this.f.g = snowmanxx * 1.0F + snowmanx;
      this.g.g = -snowmanxx * 1.0F - snowmanx;
      this.h.g = -snowmanxx * 1.0F + snowmanx;
      this.i.g = snowmanxx * 1.0F - snowmanx;
      this.j.g = -snowmanxx * 2.0F + snowmanx;
      this.k.g = snowmanxx * 2.0F - snowmanx;
      float snowmanxxx = -(ns.b(snowman * 0.6662F * 2.0F + 0.0F) * 0.4F) * snowman;
      float snowmanxxxx = -(ns.b(snowman * 0.6662F * 2.0F + (float) Math.PI) * 0.4F) * snowman;
      float snowmanxxxxx = -(ns.b(snowman * 0.6662F * 2.0F + (float) (Math.PI / 2)) * 0.4F) * snowman;
      float snowmanxxxxxx = -(ns.b(snowman * 0.6662F * 2.0F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * snowman;
      float snowmanxxxxxxx = Math.abs(ns.a(snowman * 0.6662F + 0.0F) * 0.4F) * snowman;
      float snowmanxxxxxxxx = Math.abs(ns.a(snowman * 0.6662F + (float) Math.PI) * 0.4F) * snowman;
      float snowmanxxxxxxxxx = Math.abs(ns.a(snowman * 0.6662F + (float) (Math.PI / 2)) * 0.4F) * snowman;
      float snowmanxxxxxxxxxx = Math.abs(ns.a(snowman * 0.6662F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * snowman;
      this.d.g += snowmanxxx;
      this.e.g += -snowmanxxx;
      this.f.g += snowmanxxxx;
      this.g.g += -snowmanxxxx;
      this.h.g += snowmanxxxxx;
      this.i.g += -snowmanxxxxx;
      this.j.g += snowmanxxxxxx;
      this.k.g += -snowmanxxxxxx;
      this.d.h += snowmanxxxxxxx;
      this.e.h += -snowmanxxxxxxx;
      this.f.h += snowmanxxxxxxxx;
      this.g.h += -snowmanxxxxxxxx;
      this.h.h += snowmanxxxxxxxxx;
      this.i.h += -snowmanxxxxxxxxx;
      this.j.h += snowmanxxxxxxxxxx;
      this.k.h += -snowmanxxxxxxxxxx;
   }
}
