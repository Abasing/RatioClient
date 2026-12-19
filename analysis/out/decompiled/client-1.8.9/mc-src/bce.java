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
      float ☃ = 0.0F;
      int ☃x = 15;
      this.a = new bct(this, 32, 4);
      this.a.a(-4.0F, -4.0F, -8.0F, 8, 8, 8, ☃);
      this.a.a(0.0F, ☃x, -3.0F);
      this.b = new bct(this, 0, 0);
      this.b.a(-3.0F, -3.0F, -3.0F, 6, 6, 6, ☃);
      this.b.a(0.0F, ☃x, 0.0F);
      this.c = new bct(this, 0, 12);
      this.c.a(-5.0F, -4.0F, -6.0F, 10, 8, 12, ☃);
      this.c.a(0.0F, ☃x, 9.0F);
      this.d = new bct(this, 18, 0);
      this.d.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.d.a(-4.0F, ☃x, 2.0F);
      this.e = new bct(this, 18, 0);
      this.e.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.e.a(4.0F, ☃x, 2.0F);
      this.f = new bct(this, 18, 0);
      this.f.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.f.a(-4.0F, ☃x, 1.0F);
      this.g = new bct(this, 18, 0);
      this.g.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.g.a(4.0F, ☃x, 1.0F);
      this.h = new bct(this, 18, 0);
      this.h.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.h.a(-4.0F, ☃x, 0.0F);
      this.i = new bct(this, 18, 0);
      this.i.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.i.a(4.0F, ☃x, 0.0F);
      this.j = new bct(this, 18, 0);
      this.j.a(-15.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.j.a(-4.0F, ☃x, -1.0F);
      this.k = new bct(this, 18, 0);
      this.k.a(-1.0F, -1.0F, -1.0F, 16, 2, 2, ☃);
      this.k.a(4.0F, ☃x, -1.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.a.a(☃);
      this.b.a(☃);
      this.c.a(☃);
      this.d.a(☃);
      this.e.a(☃);
      this.f.a(☃);
      this.g.a(☃);
      this.h.a(☃);
      this.i.a(☃);
      this.j.a(☃);
      this.k.a(☃);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      this.a.g = ☃ / (180.0F / (float)Math.PI);
      this.a.f = ☃ / (180.0F / (float)Math.PI);
      float ☃ = (float) (Math.PI / 4);
      this.d.h = -☃;
      this.e.h = ☃;
      this.f.h = -☃ * 0.74F;
      this.g.h = ☃ * 0.74F;
      this.h.h = -☃ * 0.74F;
      this.i.h = ☃ * 0.74F;
      this.j.h = -☃;
      this.k.h = ☃;
      float ☃x = -0.0F;
      float ☃xx = (float) (Math.PI / 8);
      this.d.g = ☃xx * 2.0F + ☃x;
      this.e.g = -☃xx * 2.0F - ☃x;
      this.f.g = ☃xx * 1.0F + ☃x;
      this.g.g = -☃xx * 1.0F - ☃x;
      this.h.g = -☃xx * 1.0F + ☃x;
      this.i.g = ☃xx * 1.0F - ☃x;
      this.j.g = -☃xx * 2.0F + ☃x;
      this.k.g = ☃xx * 2.0F - ☃x;
      float ☃xxx = -(ns.b(☃ * 0.6662F * 2.0F + 0.0F) * 0.4F) * ☃;
      float ☃xxxx = -(ns.b(☃ * 0.6662F * 2.0F + (float) Math.PI) * 0.4F) * ☃;
      float ☃xxxxx = -(ns.b(☃ * 0.6662F * 2.0F + (float) (Math.PI / 2)) * 0.4F) * ☃;
      float ☃xxxxxx = -(ns.b(☃ * 0.6662F * 2.0F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * ☃;
      float ☃xxxxxxx = Math.abs(ns.a(☃ * 0.6662F + 0.0F) * 0.4F) * ☃;
      float ☃xxxxxxxx = Math.abs(ns.a(☃ * 0.6662F + (float) Math.PI) * 0.4F) * ☃;
      float ☃xxxxxxxxx = Math.abs(ns.a(☃ * 0.6662F + (float) (Math.PI / 2)) * 0.4F) * ☃;
      float ☃xxxxxxxxxx = Math.abs(ns.a(☃ * 0.6662F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * ☃;
      this.d.g += ☃xxx;
      this.e.g += -☃xxx;
      this.f.g += ☃xxxx;
      this.g.g += -☃xxxx;
      this.h.g += ☃xxxxx;
      this.i.g += -☃xxxxx;
      this.j.g += ☃xxxxxx;
      this.k.g += -☃xxxxxx;
      this.d.h += ☃xxxxxxx;
      this.e.h += -☃xxxxxxx;
      this.f.h += ☃xxxxxxxx;
      this.g.h += -☃xxxxxxxx;
      this.h.h += ☃xxxxxxxxx;
      this.i.h += -☃xxxxxxxxx;
      this.j.h += ☃xxxxxxxxxx;
      this.k.h += -☃xxxxxxxxxx;
   }
}
