public class bbj extends bbo {
   public bct e;
   public bct f;
   public bct g;
   public bct h;
   public bct i;
   public bct j;
   public bct k;
   public int l;
   public int m;
   public boolean n;
   public boolean o;

   public bbj() {
      this(0.0F);
   }

   public bbj(float var1) {
      this(☃, 0.0F, 64, 32);
   }

   public bbj(float var1, float var2, int var3, int var4) {
      this.t = ☃;
      this.u = ☃;
      this.e = new bct(this, 0, 0);
      this.e.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, ☃);
      this.e.a(0.0F, 0.0F + ☃, 0.0F);
      this.f = new bct(this, 32, 0);
      this.f.a(-4.0F, -8.0F, -4.0F, 8, 8, 8, ☃ + 0.5F);
      this.f.a(0.0F, 0.0F + ☃, 0.0F);
      this.g = new bct(this, 16, 16);
      this.g.a(-4.0F, 0.0F, -2.0F, 8, 12, 4, ☃);
      this.g.a(0.0F, 0.0F + ☃, 0.0F);
      this.h = new bct(this, 40, 16);
      this.h.a(-3.0F, -2.0F, -2.0F, 4, 12, 4, ☃);
      this.h.a(-5.0F, 2.0F + ☃, 0.0F);
      this.i = new bct(this, 40, 16);
      this.i.i = true;
      this.i.a(-1.0F, -2.0F, -2.0F, 4, 12, 4, ☃);
      this.i.a(5.0F, 2.0F + ☃, 0.0F);
      this.j = new bct(this, 0, 16);
      this.j.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, ☃);
      this.j.a(-1.9F, 12.0F + ☃, 0.0F);
      this.k = new bct(this, 0, 16);
      this.k.i = true;
      this.k.a(-2.0F, 0.0F, -2.0F, 4, 12, 4, ☃);
      this.k.a(1.9F, 12.0F + ☃, 0.0F);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      bfl.E();
      if (this.r) {
         float ☃ = 2.0F;
         bfl.a(1.5F / ☃, 1.5F / ☃, 1.5F / ☃);
         bfl.b(0.0F, 16.0F * ☃, 0.0F);
         this.e.a(☃);
         bfl.F();
         bfl.E();
         bfl.a(1.0F / ☃, 1.0F / ☃, 1.0F / ☃);
         bfl.b(0.0F, 24.0F * ☃, 0.0F);
         this.g.a(☃);
         this.h.a(☃);
         this.i.a(☃);
         this.j.a(☃);
         this.k.a(☃);
         this.f.a(☃);
      } else {
         if (☃.av()) {
            bfl.b(0.0F, 0.2F, 0.0F);
         }

         this.e.a(☃);
         this.g.a(☃);
         this.h.a(☃);
         this.i.a(☃);
         this.j.a(☃);
         this.k.a(☃);
         this.f.a(☃);
      }

      bfl.F();
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      this.e.g = ☃ / (180.0F / (float)Math.PI);
      this.e.f = ☃ / (180.0F / (float)Math.PI);
      this.h.f = ns.b(☃ * 0.6662F + (float) Math.PI) * 2.0F * ☃ * 0.5F;
      this.i.f = ns.b(☃ * 0.6662F) * 2.0F * ☃ * 0.5F;
      this.h.h = 0.0F;
      this.i.h = 0.0F;
      this.j.f = ns.b(☃ * 0.6662F) * 1.4F * ☃;
      this.k.f = ns.b(☃ * 0.6662F + (float) Math.PI) * 1.4F * ☃;
      this.j.g = 0.0F;
      this.k.g = 0.0F;
      if (this.q) {
         this.h.f += (float) (-Math.PI / 5);
         this.i.f += (float) (-Math.PI / 5);
         this.j.f = (float) (-Math.PI * 2.0 / 5.0);
         this.k.f = (float) (-Math.PI * 2.0 / 5.0);
         this.j.g = (float) (Math.PI / 10);
         this.k.g = (float) (-Math.PI / 10);
      }

      if (this.l != 0) {
         this.i.f = this.i.f * 0.5F - (float) (Math.PI / 10) * this.l;
      }

      this.h.g = 0.0F;
      this.h.h = 0.0F;
      switch (this.m) {
         case 0:
         case 2:
         default:
            break;
         case 1:
            this.h.f = this.h.f * 0.5F - (float) (Math.PI / 10) * this.m;
            break;
         case 3:
            this.h.f = this.h.f * 0.5F - (float) (Math.PI / 10) * this.m;
            this.h.g = (float) (-Math.PI / 6);
      }

      this.i.g = 0.0F;
      if (this.p > -9990.0F) {
         float ☃ = this.p;
         this.g.g = ns.a(ns.c(☃) * (float) Math.PI * 2.0F) * 0.2F;
         this.h.e = ns.a(this.g.g) * 5.0F;
         this.h.c = -ns.b(this.g.g) * 5.0F;
         this.i.e = -ns.a(this.g.g) * 5.0F;
         this.i.c = ns.b(this.g.g) * 5.0F;
         this.h.g = this.h.g + this.g.g;
         this.i.g = this.i.g + this.g.g;
         this.i.f = this.i.f + this.g.g;
         ☃ = 1.0F - this.p;
         ☃ *= ☃;
         ☃ *= ☃;
         ☃ = 1.0F - ☃;
         float ☃x = ns.a(☃ * (float) Math.PI);
         float ☃xx = ns.a(this.p * (float) Math.PI) * -(this.e.f - 0.7F) * 0.75F;
         this.h.f = (float)(this.h.f - (☃x * 1.2 + ☃xx));
         this.h.g = this.h.g + this.g.g * 2.0F;
         this.h.h = this.h.h + ns.a(this.p * (float) Math.PI) * -0.4F;
      }

      if (this.n) {
         this.g.f = 0.5F;
         this.h.f += 0.4F;
         this.i.f += 0.4F;
         this.j.e = 4.0F;
         this.k.e = 4.0F;
         this.j.d = 9.0F;
         this.k.d = 9.0F;
         this.e.d = 1.0F;
      } else {
         this.g.f = 0.0F;
         this.j.e = 0.1F;
         this.k.e = 0.1F;
         this.j.d = 12.0F;
         this.k.d = 12.0F;
         this.e.d = 0.0F;
      }

      this.h.h = this.h.h + (ns.b(☃ * 0.09F) * 0.05F + 0.05F);
      this.i.h = this.i.h - (ns.b(☃ * 0.09F) * 0.05F + 0.05F);
      this.h.f = this.h.f + ns.a(☃ * 0.067F) * 0.05F;
      this.i.f = this.i.f - ns.a(☃ * 0.067F) * 0.05F;
      if (this.o) {
         float ☃ = 0.0F;
         float ☃x = 0.0F;
         this.h.h = 0.0F;
         this.i.h = 0.0F;
         this.h.g = -(0.1F - ☃ * 0.6F) + this.e.g;
         this.i.g = 0.1F - ☃ * 0.6F + this.e.g + 0.4F;
         this.h.f = (float) (-Math.PI / 2) + this.e.f;
         this.i.f = (float) (-Math.PI / 2) + this.e.f;
         this.h.f -= ☃ * 1.2F - ☃x * 0.4F;
         this.i.f -= ☃ * 1.2F - ☃x * 0.4F;
         this.h.h = this.h.h + (ns.b(☃ * 0.09F) * 0.05F + 0.05F);
         this.i.h = this.i.h - (ns.b(☃ * 0.09F) * 0.05F + 0.05F);
         this.h.f = this.h.f + ns.a(☃ * 0.067F) * 0.05F;
         this.i.f = this.i.f - ns.a(☃ * 0.067F) * 0.05F;
      }

      a(this.e, this.f);
   }

   @Override
   public void a(bbo var1) {
      super.a(☃);
      if (☃ instanceof bbj) {
         bbj ☃ = (bbj)☃;
         this.l = ☃.l;
         this.m = ☃.m;
         this.n = ☃.n;
         this.o = ☃.o;
      }
   }

   public void a(boolean var1) {
      this.e.j = ☃;
      this.f.j = ☃;
      this.g.j = ☃;
      this.h.j = ☃;
      this.i.j = ☃;
      this.j.j = ☃;
      this.k.j = ☃;
   }

   public void a(float var1) {
      this.h.c(☃);
   }
}
