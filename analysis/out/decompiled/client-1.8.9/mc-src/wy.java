import java.util.List;
import java.util.UUID;

public abstract class wy extends pk implements wv {
   private int c = -1;
   private int d = -1;
   private int e = -1;
   private afh f;
   protected boolean a;
   public int b;
   private pr g;
   private String h;
   private int i;
   private int ar;

   public wy(adm var1) {
      super(☃);
      this.a(0.25F, 0.25F);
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

   public wy(adm var1, pr var2) {
      super(☃);
      this.g = ☃;
      this.a(0.25F, 0.25F);
      this.b(☃.s, ☃.t + ☃.aS(), ☃.u, ☃.y, ☃.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      float ☃ = 0.4F;
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * ☃;
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * ☃;
      this.w = -ns.a((this.z + this.l()) / 180.0F * (float) Math.PI) * ☃;
      this.c(this.v, this.w, this.x, this.j(), 1.0F);
   }

   public wy(adm var1, double var2, double var4, double var6) {
      super(☃);
      this.i = 0;
      this.a(0.25F, 0.25F);
      this.b(☃, ☃, ☃);
   }

   protected float j() {
      return 1.5F;
   }

   protected float l() {
      return 0.0F;
   }

   @Override
   public void c(double var1, double var3, double var5, float var7, float var8) {
      float ☃ = ns.a(☃ * ☃ + ☃ * ☃ + ☃ * ☃);
      ☃ /= ☃;
      ☃ /= ☃;
      ☃ /= ☃;
      ☃ += this.V.nextGaussian() * 0.0075F * ☃;
      ☃ += this.V.nextGaussian() * 0.0075F * ☃;
      ☃ += this.V.nextGaussian() * 0.0075F * ☃;
      ☃ *= ☃;
      ☃ *= ☃;
      ☃ *= ☃;
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      float ☃x = ns.a(☃ * ☃ + ☃ * ☃);
      this.A = this.y = (float)(ns.b(☃, ☃) * 180.0 / (float) Math.PI);
      this.B = this.z = (float)(ns.b(☃, (double)☃x) * 180.0 / (float) Math.PI);
      this.i = 0;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.v = ☃;
      this.w = ☃;
      this.x = ☃;
      if (this.B == 0.0F && this.A == 0.0F) {
         float ☃ = ns.a(☃ * ☃ + ☃ * ☃);
         this.A = this.y = (float)(ns.b(☃, ☃) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(☃, (double)☃) * 180.0 / (float) Math.PI);
      }
   }

   @Override
   public void t_() {
      this.P = this.s;
      this.Q = this.t;
      this.R = this.u;
      super.t_();
      if (this.b > 0) {
         this.b--;
      }

      if (this.a) {
         if (this.o.p(new cj(this.c, this.d, this.e)).c() == this.f) {
            this.i++;
            if (this.i == 1200) {
               this.J();
            }

            return;
         }

         this.a = false;
         this.v = this.v * (this.V.nextFloat() * 0.2F);
         this.w = this.w * (this.V.nextFloat() * 0.2F);
         this.x = this.x * (this.V.nextFloat() * 0.2F);
         this.i = 0;
         this.ar = 0;
      } else {
         this.ar++;
      }

      aui ☃ = new aui(this.s, this.t, this.u);
      aui ☃x = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
      auh ☃xx = this.o.a(☃, ☃x);
      ☃ = new aui(this.s, this.t, this.u);
      ☃x = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
      if (☃xx != null) {
         ☃x = new aui(☃xx.c.a, ☃xx.c.b, ☃xx.c.c);
      }

      if (!this.o.D) {
         pk ☃xxx = null;
         List<pk> ☃xxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double ☃xxxxx = 0.0;
         pr ☃xxxxxx = this.n();

         for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxx.size(); ☃xxxxxxx++) {
            pk ☃xxxxxxxx = ☃xxxx.get(☃xxxxxxx);
            if (☃xxxxxxxx.ad() && (☃xxxxxxxx != ☃xxxxxx || this.ar >= 5)) {
               float ☃xxxxxxxxx = 0.3F;
               aug ☃xxxxxxxxxx = ☃xxxxxxxx.aR().b(☃xxxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxx);
               auh ☃xxxxxxxxxxx = ☃xxxxxxxxxx.a(☃, ☃x);
               if (☃xxxxxxxxxxx != null) {
                  double ☃xxxxxxxxxxxx = ☃.g(☃xxxxxxxxxxx.c);
                  if (☃xxxxxxxxxxxx < ☃xxxxx || ☃xxxxx == 0.0) {
                     ☃xxx = ☃xxxxxxxx;
                     ☃xxxxx = ☃xxxxxxxxxxxx;
                  }
               }
            }
         }

         if (☃xxx != null) {
            ☃xx = new auh(☃xxx);
         }
      }

      if (☃xx != null) {
         if (☃xx.a == auh.a.b && this.o.p(☃xx.a()).c() == afi.aY) {
            this.d(☃xx.a());
         } else {
            this.a(☃xx);
         }
      }

      this.s = this.s + this.v;
      this.t = this.t + this.w;
      this.u = this.u + this.x;
      float ☃xxx = ns.a(this.v * this.v + this.x * this.x);
      this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
      this.z = (float)(ns.b(this.w, (double)☃xxx) * 180.0 / (float) Math.PI);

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
      float ☃xxxx = 0.99F;
      float ☃xxxxx = this.m();
      if (this.V()) {
         for (int ☃xxxxxx = 0; ☃xxxxxx < 4; ☃xxxxxx++) {
            float ☃xxxxxxxx = 0.25F;
            this.o.a(cy.e, this.s - this.v * ☃xxxxxxxx, this.t - this.w * ☃xxxxxxxx, this.u - this.x * ☃xxxxxxxx, this.v, this.w, this.x);
         }

         ☃xxxx = 0.8F;
      }

      this.v *= ☃xxxx;
      this.w *= ☃xxxx;
      this.x *= ☃xxxx;
      this.w -= ☃xxxxx;
      this.b(this.s, this.t, this.u);
   }

   protected float m() {
      return 0.03F;
   }

   protected abstract void a(auh var1);

   @Override
   public void b(dn var1) {
      ☃.a("xTile", (short)this.c);
      ☃.a("yTile", (short)this.d);
      ☃.a("zTile", (short)this.e);
      jy ☃ = afh.c.c(this.f);
      ☃.a("inTile", ☃ == null ? "" : ☃.toString());
      ☃.a("shake", (byte)this.b);
      ☃.a("inGround", (byte)(this.a ? 1 : 0));
      if ((this.h == null || this.h.length() == 0) && this.g instanceof wn) {
         this.h = this.g.e_();
      }

      ☃.a("ownerName", this.h == null ? "" : this.h);
   }

   @Override
   public void a(dn var1) {
      this.c = ☃.e("xTile");
      this.d = ☃.e("yTile");
      this.e = ☃.e("zTile");
      if (☃.b("inTile", 8)) {
         this.f = afh.b(☃.j("inTile"));
      } else {
         this.f = afh.c(☃.d("inTile") & 255);
      }

      this.b = ☃.d("shake") & 255;
      this.a = ☃.d("inGround") == 1;
      this.g = null;
      this.h = ☃.j("ownerName");
      if (this.h != null && this.h.length() == 0) {
         this.h = null;
      }

      this.g = this.n();
   }

   public pr n() {
      if (this.g == null && this.h != null && this.h.length() > 0) {
         this.g = this.o.a(this.h);
         if (this.g == null && this.o instanceof le) {
            try {
               pk ☃ = ((le)this.o).a(UUID.fromString(this.h));
               if (☃ instanceof pr) {
                  this.g = (pr)☃;
               }
            } catch (Throwable var2) {
               this.g = null;
            }
         }
      }

      return this.g;
   }
}
