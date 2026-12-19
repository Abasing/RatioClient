import java.util.List;

public abstract class ws extends pk {
   private int e = -1;
   private int f = -1;
   private int g = -1;
   private afh h;
   private boolean i;
   public pr a;
   private int ar;
   private int as;
   public double b;
   public double c;
   public double d;

   public ws(adm var1) {
      super(☃);
      this.a(1.0F, 1.0F);
   }

   @Override
   protected void h() {
   }

   @Override
   public boolean a(double var1) {
      double ☃ = this.aR().a() * 4.0;
      if (Double.isNaN(☃)) {
         ☃ = 4.0;
      }

      ☃ *= 64.0;
      return ☃ < ☃ * ☃;
   }

   public ws(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(☃);
      this.a(1.0F, 1.0F);
      this.b(☃, ☃, ☃, this.y, this.z);
      this.b(☃, ☃, ☃);
      double ☃ = ns.a(☃ * ☃ + ☃ * ☃ + ☃ * ☃);
      this.b = ☃ / ☃ * 0.1;
      this.c = ☃ / ☃ * 0.1;
      this.d = ☃ / ☃ * 0.1;
   }

   public ws(adm var1, pr var2, double var3, double var5, double var7) {
      super(☃);
      this.a = ☃;
      this.a(1.0F, 1.0F);
      this.b(☃.s, ☃.t, ☃.u, ☃.y, ☃.z);
      this.b(this.s, this.t, this.u);
      this.v = this.w = this.x = 0.0;
      ☃ += this.V.nextGaussian() * 0.4;
      ☃ += this.V.nextGaussian() * 0.4;
      ☃ += this.V.nextGaussian() * 0.4;
      double ☃ = ns.a(☃ * ☃ + ☃ * ☃ + ☃ * ☃);
      this.b = ☃ / ☃ * 0.1;
      this.c = ☃ / ☃ * 0.1;
      this.d = ☃ / ☃ * 0.1;
   }

   @Override
   public void t_() {
      if (this.o.D || (this.a == null || !this.a.I) && this.o.e(new cj(this))) {
         super.t_();
         this.e(1);
         if (this.i) {
            if (this.o.p(new cj(this.e, this.f, this.g)).c() == this.h) {
               this.ar++;
               if (this.ar == 600) {
                  this.J();
               }

               return;
            }

            this.i = false;
            this.v = this.v * (this.V.nextFloat() * 0.2F);
            this.w = this.w * (this.V.nextFloat() * 0.2F);
            this.x = this.x * (this.V.nextFloat() * 0.2F);
            this.ar = 0;
            this.as = 0;
         } else {
            this.as++;
         }

         aui ☃ = new aui(this.s, this.t, this.u);
         aui ☃x = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh ☃xx = this.o.a(☃, ☃x);
         ☃ = new aui(this.s, this.t, this.u);
         ☃x = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (☃xx != null) {
            ☃x = new aui(☃xx.c.a, ☃xx.c.b, ☃xx.c.c);
         }

         pk ☃xxx = null;
         List<pk> ☃xxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double ☃xxxxx = 0.0;

         for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxx.size(); ☃xxxxxx++) {
            pk ☃xxxxxxx = ☃xxxx.get(☃xxxxxx);
            if (☃xxxxxxx.ad() && (!☃xxxxxxx.k(this.a) || this.as >= 25)) {
               float ☃xxxxxxxx = 0.3F;
               aug ☃xxxxxxxxx = ☃xxxxxxx.aR().b(☃xxxxxxxx, ☃xxxxxxxx, ☃xxxxxxxx);
               auh ☃xxxxxxxxxx = ☃xxxxxxxxx.a(☃, ☃x);
               if (☃xxxxxxxxxx != null) {
                  double ☃xxxxxxxxxxx = ☃.g(☃xxxxxxxxxx.c);
                  if (☃xxxxxxxxxxx < ☃xxxxx || ☃xxxxx == 0.0) {
                     ☃xxx = ☃xxxxxxx;
                     ☃xxxxx = ☃xxxxxxxxxxx;
                  }
               }
            }
         }

         if (☃xxx != null) {
            ☃xx = new auh(☃xxx);
         }

         if (☃xx != null) {
            this.a(☃xx);
         }

         this.s = this.s + this.v;
         this.t = this.t + this.w;
         this.u = this.u + this.x;
         float ☃xxxxxxx = ns.a(this.v * this.v + this.x * this.x);
         this.y = (float)(ns.b(this.x, this.v) * 180.0 / (float) Math.PI) + 90.0F;
         this.z = (float)(ns.b((double)☃xxxxxxx, this.w) * 180.0 / (float) Math.PI) - 90.0F;

         while (this.z - this.B < -180.0F) {
            this.B -= 360.0F;
         }

         while (this.z - this.B >= 180.0F) {
            this.B += 360.0F;
         }

         while (this.y - this.A < -180.0F) {
            this.A -= 360.0F;
         }

         while (this.y - this.A >= 180.0F) {
            this.A += 360.0F;
         }

         this.z = this.B + (this.z - this.B) * 0.2F;
         this.y = this.A + (this.y - this.A) * 0.2F;
         float ☃xxxxxxxx = this.j();
         if (this.V()) {
            for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 4; ☃xxxxxxxxx++) {
               float ☃xxxxxxxxxx = 0.25F;
               this.o.a(cy.e, this.s - this.v * ☃xxxxxxxxxx, this.t - this.w * ☃xxxxxxxxxx, this.u - this.x * ☃xxxxxxxxxx, this.v, this.w, this.x);
            }

            ☃xxxxxxxx = 0.8F;
         }

         this.v = this.v + this.b;
         this.w = this.w + this.c;
         this.x = this.x + this.d;
         this.v *= ☃xxxxxxxx;
         this.w *= ☃xxxxxxxx;
         this.x *= ☃xxxxxxxx;
         this.o.a(cy.l, this.s, this.t + 0.5, this.u, 0.0, 0.0, 0.0);
         this.b(this.s, this.t, this.u);
      } else {
         this.J();
      }
   }

   protected float j() {
      return 0.95F;
   }

   protected abstract void a(auh var1);

   @Override
   public void b(dn var1) {
      ☃.a("xTile", (short)this.e);
      ☃.a("yTile", (short)this.f);
      ☃.a("zTile", (short)this.g);
      jy ☃ = afh.c.c(this.h);
      ☃.a("inTile", ☃ == null ? "" : ☃.toString());
      ☃.a("inGround", (byte)(this.i ? 1 : 0));
      ☃.a("direction", this.a(new double[]{this.v, this.w, this.x}));
   }

   @Override
   public void a(dn var1) {
      this.e = ☃.e("xTile");
      this.f = ☃.e("yTile");
      this.g = ☃.e("zTile");
      if (☃.b("inTile", 8)) {
         this.h = afh.b(☃.j("inTile"));
      } else {
         this.h = afh.c(☃.d("inTile") & 255);
      }

      this.i = ☃.d("inGround") == 1;
      if (☃.b("direction", 9)) {
         du ☃ = ☃.c("direction", 6);
         this.v = ☃.d(0);
         this.w = ☃.d(1);
         this.x = ☃.d(2);
      } else {
         this.J();
      }
   }

   @Override
   public boolean ad() {
      return true;
   }

   @Override
   public float ao() {
      return 1.0F;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         this.ac();
         if (☃.j() != null) {
            aui ☃ = ☃.j().ap();
            if (☃ != null) {
               this.v = ☃.a;
               this.w = ☃.b;
               this.x = ☃.c;
               this.b = this.v * 0.1;
               this.c = this.w * 0.1;
               this.d = this.x * 0.1;
            }

            if (☃.j() instanceof pr) {
               this.a = (pr)☃.j();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public float c(float var1) {
      return 1.0F;
   }

   @Override
   public int b(float var1) {
      return 15728880;
   }
}
