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
      super(snowman);
      this.a(1.0F, 1.0F);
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

   public ws(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman);
      this.a(1.0F, 1.0F);
      this.b(snowman, snowman, snowman, this.y, this.z);
      this.b(snowman, snowman, snowman);
      double snowman = ns.a(snowman * snowman + snowman * snowman + snowman * snowman);
      this.b = snowman / snowman * 0.1;
      this.c = snowman / snowman * 0.1;
      this.d = snowman / snowman * 0.1;
   }

   public ws(adm var1, pr var2, double var3, double var5, double var7) {
      super(snowman);
      this.a = snowman;
      this.a(1.0F, 1.0F);
      this.b(snowman.s, snowman.t, snowman.u, snowman.y, snowman.z);
      this.b(this.s, this.t, this.u);
      this.v = this.w = this.x = 0.0;
      snowman += this.V.nextGaussian() * 0.4;
      snowman += this.V.nextGaussian() * 0.4;
      snowman += this.V.nextGaussian() * 0.4;
      double snowman = ns.a(snowman * snowman + snowman * snowman + snowman * snowman);
      this.b = snowman / snowman * 0.1;
      this.c = snowman / snowman * 0.1;
      this.d = snowman / snowman * 0.1;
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

         aui snowman = new aui(this.s, this.t, this.u);
         aui snowmanx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         auh snowmanxx = this.o.a(snowman, snowmanx);
         snowman = new aui(this.s, this.t, this.u);
         snowmanx = new aui(this.s + this.v, this.t + this.w, this.u + this.x);
         if (snowmanxx != null) {
            snowmanx = new aui(snowmanxx.c.a, snowmanxx.c.b, snowmanxx.c.c);
         }

         pk snowmanxxx = null;
         List<pk> snowmanxxxx = this.o.b(this, this.aR().a(this.v, this.w, this.x).b(1.0, 1.0, 1.0));
         double snowmanxxxxx = 0.0;

         for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxx.size(); snowmanxxxxxx++) {
            pk snowmanxxxxxxx = snowmanxxxx.get(snowmanxxxxxx);
            if (snowmanxxxxxxx.ad() && (!snowmanxxxxxxx.k(this.a) || this.as >= 25)) {
               float snowmanxxxxxxxx = 0.3F;
               aug snowmanxxxxxxxxx = snowmanxxxxxxx.aR().b(snowmanxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxx);
               auh snowmanxxxxxxxxxx = snowmanxxxxxxxxx.a(snowman, snowmanx);
               if (snowmanxxxxxxxxxx != null) {
                  double snowmanxxxxxxxxxxx = snowman.g(snowmanxxxxxxxxxx.c);
                  if (snowmanxxxxxxxxxxx < snowmanxxxxx || snowmanxxxxx == 0.0) {
                     snowmanxxx = snowmanxxxxxxx;
                     snowmanxxxxx = snowmanxxxxxxxxxxx;
                  }
               }
            }
         }

         if (snowmanxxx != null) {
            snowmanxx = new auh(snowmanxxx);
         }

         if (snowmanxx != null) {
            this.a(snowmanxx);
         }

         this.s = this.s + this.v;
         this.t = this.t + this.w;
         this.u = this.u + this.x;
         float snowmanxxxxxxx = ns.a(this.v * this.v + this.x * this.x);
         this.y = (float)(ns.b(this.x, this.v) * 180.0 / (float) Math.PI) + 90.0F;
         this.z = (float)(ns.b((double)snowmanxxxxxxx, this.w) * 180.0 / (float) Math.PI) - 90.0F;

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
         float snowmanxxxxxxxx = this.j();
         if (this.V()) {
            for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 4; snowmanxxxxxxxxx++) {
               float snowmanxxxxxxxxxx = 0.25F;
               this.o.a(cy.e, this.s - this.v * snowmanxxxxxxxxxx, this.t - this.w * snowmanxxxxxxxxxx, this.u - this.x * snowmanxxxxxxxxxx, this.v, this.w, this.x);
            }

            snowmanxxxxxxxx = 0.8F;
         }

         this.v = this.v + this.b;
         this.w = this.w + this.c;
         this.x = this.x + this.d;
         this.v *= snowmanxxxxxxxx;
         this.w *= snowmanxxxxxxxx;
         this.x *= snowmanxxxxxxxx;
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
      snowman.a("xTile", (short)this.e);
      snowman.a("yTile", (short)this.f);
      snowman.a("zTile", (short)this.g);
      jy snowman = afh.c.c(this.h);
      snowman.a("inTile", snowman == null ? "" : snowman.toString());
      snowman.a("inGround", (byte)(this.i ? 1 : 0));
      snowman.a("direction", this.a(new double[]{this.v, this.w, this.x}));
   }

   @Override
   public void a(dn var1) {
      this.e = snowman.e("xTile");
      this.f = snowman.e("yTile");
      this.g = snowman.e("zTile");
      if (snowman.b("inTile", 8)) {
         this.h = afh.b(snowman.j("inTile"));
      } else {
         this.h = afh.c(snowman.d("inTile") & 255);
      }

      this.i = snowman.d("inGround") == 1;
      if (snowman.b("direction", 9)) {
         du snowman = snowman.c("direction", 6);
         this.v = snowman.d(0);
         this.w = snowman.d(1);
         this.x = snowman.d(2);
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
      if (this.b(snowman)) {
         return false;
      } else {
         this.ac();
         if (snowman.j() != null) {
            aui snowman = snowman.j().ap();
            if (snowman != null) {
               this.v = snowman.a;
               this.w = snowman.b;
               this.x = snowman.c;
               this.b = this.v * 0.1;
               this.c = this.w * 0.1;
               this.d = this.x * 0.1;
            }

            if (snowman.j() instanceof pr) {
               this.a = (pr)snowman.j();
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
