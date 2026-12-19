public class bbd extends bbj {
   public boolean a;
   public boolean b;

   public bbd(float var1) {
      super(0.0F, -14.0F, 64, 32);
      float ☃ = -14.0F;
      this.f = new bct(this, 0, 16);
      this.f.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, ☃ - 0.5F);
      this.f.a(0.0F, 0.0F + ☃, 0.0F);
      this.g = new bct(this, 32, 16);
      this.g.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, ☃);
      this.g.a(0.0F, 0.0F + ☃, 0.0F);
      this.h = new bct(this, 56, 0);
      this.h.a(-1.0F, -2.0F, -1.0F, 2, 30, 2, ☃);
      this.h.a(-3.0F, 2.0F + ☃, 0.0F);
      this.i = new bct(this, 56, 0);
      this.i.i = true;
      this.i.a(-1.0F, -2.0F, -1.0F, 2, 30, 2, ☃);
      this.i.a(5.0F, 2.0F + ☃, 0.0F);
      this.j = new bct(this, 56, 0);
      this.j.a(-1.0F, 0.0F, -1.0F, 2, 30, 2, ☃);
      this.j.a(-2.0F, 12.0F + ☃, 0.0F);
      this.k = new bct(this, 56, 0);
      this.k.i = true;
      this.k.a(-1.0F, 0.0F, -1.0F, 2, 30, 2, ☃);
      this.k.a(2.0F, 12.0F + ☃, 0.0F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.e.j = true;
      float ☃ = -14.0F;
      this.g.f = 0.0F;
      this.g.d = ☃;
      this.g.e = -0.0F;
      this.j.f -= 0.0F;
      this.k.f -= 0.0F;
      this.h.f = (float)(this.h.f * 0.5);
      this.i.f = (float)(this.i.f * 0.5);
      this.j.f = (float)(this.j.f * 0.5);
      this.k.f = (float)(this.k.f * 0.5);
      float ☃x = 0.4F;
      if (this.h.f > ☃x) {
         this.h.f = ☃x;
      }

      if (this.i.f > ☃x) {
         this.i.f = ☃x;
      }

      if (this.h.f < -☃x) {
         this.h.f = -☃x;
      }

      if (this.i.f < -☃x) {
         this.i.f = -☃x;
      }

      if (this.j.f > ☃x) {
         this.j.f = ☃x;
      }

      if (this.k.f > ☃x) {
         this.k.f = ☃x;
      }

      if (this.j.f < -☃x) {
         this.j.f = -☃x;
      }

      if (this.k.f < -☃x) {
         this.k.f = -☃x;
      }

      if (this.a) {
         this.h.f = -0.5F;
         this.i.f = -0.5F;
         this.h.h = 0.05F;
         this.i.h = -0.05F;
      }

      this.h.e = 0.0F;
      this.i.e = 0.0F;
      this.j.e = 0.0F;
      this.k.e = 0.0F;
      this.j.d = 9.0F + ☃;
      this.k.d = 9.0F + ☃;
      this.e.e = -0.0F;
      this.e.d = ☃ + 1.0F;
      this.f.c = this.e.c;
      this.f.d = this.e.d;
      this.f.e = this.e.e;
      this.f.f = this.e.f;
      this.f.g = this.e.g;
      this.f.h = this.e.h;
      if (this.b) {
         float ☃xx = 1.0F;
         this.e.d -= ☃xx * 5.0F;
      }
   }
}
