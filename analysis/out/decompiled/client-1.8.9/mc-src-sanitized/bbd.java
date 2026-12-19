public class bbd extends bbj {
   public boolean a;
   public boolean b;

   public bbd(float var1) {
      super(0.0F, -14.0F, 64, 32);
      float snowman = -14.0F;
      this.f = new bct(this, 0, 16);
      this.f.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, snowman - 0.5F);
      this.f.a(0.0F, 0.0F + snowman, 0.0F);
      this.g = new bct(this, 32, 16);
      this.g.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, snowman);
      this.g.a(0.0F, 0.0F + snowman, 0.0F);
      this.h = new bct(this, 56, 0);
      this.h.a(-1.0F, -2.0F, -1.0F, 2, 30, 2, snowman);
      this.h.a(-3.0F, 2.0F + snowman, 0.0F);
      this.i = new bct(this, 56, 0);
      this.i.i = true;
      this.i.a(-1.0F, -2.0F, -1.0F, 2, 30, 2, snowman);
      this.i.a(5.0F, 2.0F + snowman, 0.0F);
      this.j = new bct(this, 56, 0);
      this.j.a(-1.0F, 0.0F, -1.0F, 2, 30, 2, snowman);
      this.j.a(-2.0F, 12.0F + snowman, 0.0F);
      this.k = new bct(this, 56, 0);
      this.k.i = true;
      this.k.a(-1.0F, 0.0F, -1.0F, 2, 30, 2, snowman);
      this.k.a(2.0F, 12.0F + snowman, 0.0F);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.e.j = true;
      float snowman = -14.0F;
      this.g.f = 0.0F;
      this.g.d = snowman;
      this.g.e = -0.0F;
      this.j.f -= 0.0F;
      this.k.f -= 0.0F;
      this.h.f = (float)(this.h.f * 0.5);
      this.i.f = (float)(this.i.f * 0.5);
      this.j.f = (float)(this.j.f * 0.5);
      this.k.f = (float)(this.k.f * 0.5);
      float snowmanx = 0.4F;
      if (this.h.f > snowmanx) {
         this.h.f = snowmanx;
      }

      if (this.i.f > snowmanx) {
         this.i.f = snowmanx;
      }

      if (this.h.f < -snowmanx) {
         this.h.f = -snowmanx;
      }

      if (this.i.f < -snowmanx) {
         this.i.f = -snowmanx;
      }

      if (this.j.f > snowmanx) {
         this.j.f = snowmanx;
      }

      if (this.k.f > snowmanx) {
         this.k.f = snowmanx;
      }

      if (this.j.f < -snowmanx) {
         this.j.f = -snowmanx;
      }

      if (this.k.f < -snowmanx) {
         this.k.f = -snowmanx;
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
      this.j.d = 9.0F + snowman;
      this.k.d = 9.0F + snowman;
      this.e.e = -0.0F;
      this.e.d = snowman + 1.0F;
      this.f.c = this.e.c;
      this.f.d = this.e.d;
      this.f.e = this.e.e;
      this.f.f = this.e.f;
      this.f.g = this.e.g;
      this.f.h = this.e.h;
      if (this.b) {
         float snowmanxx = 1.0F;
         this.e.d -= snowmanxx * 5.0F;
      }
   }
}
