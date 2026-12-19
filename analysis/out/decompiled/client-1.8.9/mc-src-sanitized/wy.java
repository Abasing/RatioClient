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
      super(snowman);
      this.a(0.25F, 0.25F);
   }

   @Override
   protected void h() {
   }

   @Override
   public boolean a(double var1) {
      double snowman = this.aR().a() * 4.0;
      if (Double.isNaN(snowman)) {
         snowman = 4.0;
      }

      snowman *= 64.0;
      return snowman < snowman * snowman;
   }

   public wy(adm var1, pr var2) {
      super(snowman);
      this.g = snowman;
      this.a(0.25F, 0.25F);
      this.b(snowman.s, snowman.t + snowman.aS(), snowman.u, snowman.y, snowman.z);
      this.s = this.s - ns.b(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.t -= 0.1F;
      this.u = this.u - ns.a(this.y / 180.0F * (float) Math.PI) * 0.16F;
      this.b(this.s, this.t, this.u);
      float snowman = 0.4F;
      this.v = -ns.a(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * snowman;
      this.x = ns.b(this.y / 180.0F * (float) Math.PI) * ns.b(this.z / 180.0F * (float) Math.PI) * snowman;
      this.w = -ns.a((this.z + this.l()) / 180.0F * (float) Math.PI) * snowman;
      this.c(this.v, this.w, this.x, this.j(), 1.0F);
   }

   public wy(adm var1, double var2, double var4, double var6) {
      super(snowman);
      this.i = 0;
      this.a(0.25F, 0.25F);
      this.b(snowman, snowman, snowman);
   }

   protected float j() {
      return 1.5F;
   }

   protected float l() {
      return 0.0F;
   }

   @Override
   public void c(double var1, double var3, double var5, float var7, float var8) {
      float snowman = ns.a(snowman * snowman + snowman * snowman + snowman * snowman);
      snowman /= snowman;
      snowman /= snowman;
      snowman /= snowman;
      snowman += this.V.nextGaussian() * 0.0075F * snowman;
      snowman += this.V.nextGaussian() * 0.0075F * snowman;
      snowman += this.V.nextGaussian() * 0.0075F * snowman;
      snowman *= snowman;
      snowman *= snowman;
      snowman *= snowman;
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      float snowmanx = ns.a(snowman * snowman + snowman * snowman);
      this.A = this.y = (float)(ns.b(snowman, snowman) * 180.0 / (float) Math.PI);
      this.B = this.z = (float)(ns.b(snowman, (double)snowmanx) * 180.0 / (float) Math.PI);
      this.i = 0;
   }

   @Override
   public void i(double var1, double var3, double var5) {
      this.v = snowman;
      this.w = snowman;
      this.x = snowman;
      if (this.B == 0.0F && this.A == 0.0F) {
         float snowman = ns.a(snowman * snowman + snowman * snowman);
         this.A = this.y = (float)(ns.b(snowman, snowman) * 180.0 / (float) Math.PI);
         this.B = this.z = (float)(ns.b(snowman, (double)snowman) * 180.0 / (float) Math.PI);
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

      aui snowman = new aui(this.s, this.t, this.u);
      aui snowmanx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
      auh snowmanxx = this.o.a(snowman, snowmanx);
      snowman = new aui(this.s, this.t, this.u);
      snowmanx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
      if (snowmanxx != null) {
         snowmanx = new aui(snowmanxx.c.a, snowmanxx.c.b, snowmanxx.c.c);
      }

      if (!this.o.D) {
         pk snowmanxxx = null;
         List<pk> snowmanxxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double snowmanxxxxx = 0.0;
         pr snowmanxxxxxx = this.n();

         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxx.size(); snowmanxxxxxxx++) {
            pk snowmanxxxxxxxx = snowmanxxxx.get(snowmanxxxxxxx);
            if (snowmanxxxxxxxx.ad() && (snowmanxxxxxxxx != snowmanxxxxxx || this.ar >= 5)) {
               float snowmanxxxxxxxxx = 0.3F;
               aug snowmanxxxxxxxxxx = snowmanxxxxxxxx.aR().b(snowmanxxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxx);
               auh snowmanxxxxxxxxxxx = snowmanxxxxxxxxxx.a(snowman, snowmanx);
               if (snowmanxxxxxxxxxxx != null) {
                  double snowmanxxxxxxxxxxxx = snowman.g(snowmanxxxxxxxxxxx.c);
                  if (snowmanxxxxxxxxxxxx < snowmanxxxxx || snowmanxxxxx == 0.0) {
                     snowmanxxx = snowmanxxxxxxxx;
                     snowmanxxxxx = snowmanxxxxxxxxxxxx;
                  }
               }
            }
         }

         if (snowmanxxx != null) {
            snowmanxx = new auh(snowmanxxx);
         }
      }

      if (snowmanxx != null) {
         if (snowmanxx.a == auh.a.b && this.o.p(snowmanxx.a()).c() == afi.aY) {
            this.d(snowmanxx.a());
         } else {
            this.a(snowmanxx);
         }
      }

      this.s = this.s + this.v;
      this.t = this.t + this.w;
      this.u = this.u + this.x;
      float snowmanxxx = ns.a(this.v * this.v + this.x * this.x);
      this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
      this.z = (float)(ns.b(this.w, (double)snowmanxxx) * 180.0 / (float) Math.PI);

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
      float snowmanxxxx = 0.99F;
      float snowmanxxxxx = this.m();
      if (this.V()) {
         for (int snowmanxxxxxx = 0; snowmanxxxxxx < 4; snowmanxxxxxx++) {
            float snowmanxxxxxxxx = 0.25F;
            this.o.a(cy.e, this.s - this.v * snowmanxxxxxxxx, this.t - this.w * snowmanxxxxxxxx, this.u - this.x * snowmanxxxxxxxx, this.v, this.w, this.x);
         }

         snowmanxxxx = 0.8F;
      }

      this.v *= snowmanxxxx;
      this.w *= snowmanxxxx;
      this.x *= snowmanxxxx;
      this.w -= snowmanxxxxx;
      this.b(this.s, this.t, this.u);
   }

   protected float m() {
      return 0.03F;
   }

   protected abstract void a(auh var1);

   @Override
   public void b(dn var1) {
      snowman.a("xTile", (short)this.c);
      snowman.a("yTile", (short)this.d);
      snowman.a("zTile", (short)this.e);
      jy snowman = afh.c.c(this.f);
      snowman.a("inTile", snowman == null ? "" : snowman.toString());
      snowman.a("shake", (byte)this.b);
      snowman.a("inGround", (byte)(this.a ? 1 : 0));
      if ((this.h == null || this.h.length() == 0) && this.g instanceof wn) {
         this.h = this.g.e_();
      }

      snowman.a("ownerName", this.h == null ? "" : this.h);
   }

   @Override
   public void a(dn var1) {
      this.c = snowman.e("xTile");
      this.d = snowman.e("yTile");
      this.e = snowman.e("zTile");
      if (snowman.b("inTile", 8)) {
         this.f = afh.b(snowman.j("inTile"));
      } else {
         this.f = afh.c(snowman.d("inTile") & 255);
      }

      this.b = snowman.d("shake") & 255;
      this.a = snowman.d("inGround") == 1;
      this.g = null;
      this.h = snowman.j("ownerName");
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
               pk snowman = ((le)this.o).a(UUID.fromString(this.h));
               if (snowman instanceof pr) {
                  this.g = (pr)snowman;
               }
            } catch (Throwable var2) {
               this.g = null;
            }
         }
      }

      return this.g;
   }
}
