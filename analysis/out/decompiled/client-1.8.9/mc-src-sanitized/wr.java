public class wr extends pk {
   private double a;
   private double b;
   private double c;
   private int d;
   private boolean e;

   public wr(adm var1) {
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

   public wr(adm var1, double var2, double var4, double var6) {
      super(snowman);
      this.d = 0;
      this.a(0.25F, 0.25F);
      this.b(snowman, snowman, snowman);
   }

   public void a(cj var1) {
      double snowman = snowman.n();
      int snowmanx = snowman.o();
      double snowmanxx = snowman.p();
      double snowmanxxx = snowman - this.s;
      double snowmanxxxx = snowmanxx - this.u;
      float snowmanxxxxx = ns.a(snowmanxxx * snowmanxxx + snowmanxxxx * snowmanxxxx);
      if (snowmanxxxxx > 12.0F) {
         this.a = this.s + snowmanxxx / snowmanxxxxx * 12.0;
         this.c = this.u + snowmanxxxx / snowmanxxxxx * 12.0;
         this.b = this.t + 8.0;
      } else {
         this.a = snowman;
         this.b = snowmanx;
         this.c = snowmanxx;
      }

      this.d = 0;
      this.e = this.V.nextInt(5) > 0;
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
      this.s = this.s + this.v;
      this.t = this.t + this.w;
      this.u = this.u + this.x;
      float snowman = ns.a(this.v * this.v + this.x * this.x);
      this.y = (float)(ns.b(this.v, this.x) * 180.0 / (float) Math.PI);
      this.z = (float)(ns.b(this.w, (double)snowman) * 180.0 / (float) Math.PI);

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
      if (!this.o.D) {
         double snowmanx = this.a - this.s;
         double snowmanxx = this.c - this.u;
         float snowmanxxx = (float)Math.sqrt(snowmanx * snowmanx + snowmanxx * snowmanxx);
         float snowmanxxxx = (float)ns.b(snowmanxx, snowmanx);
         double snowmanxxxxx = snowman + (snowmanxxx - snowman) * 0.0025;
         if (snowmanxxx < 1.0F) {
            snowmanxxxxx *= 0.8;
            this.w *= 0.8;
         }

         this.v = Math.cos(snowmanxxxx) * snowmanxxxxx;
         this.x = Math.sin(snowmanxxxx) * snowmanxxxxx;
         if (this.t < this.b) {
            this.w = this.w + (1.0 - this.w) * 0.015F;
         } else {
            this.w = this.w + (-1.0 - this.w) * 0.015F;
         }
      }

      float snowmanxxxxxx = 0.25F;
      if (this.V()) {
         for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < 4; snowmanxxxxxxx++) {
            this.o.a(cy.e, this.s - this.v * snowmanxxxxxx, this.t - this.w * snowmanxxxxxx, this.u - this.x * snowmanxxxxxx, this.v, this.w, this.x);
         }
      } else {
         this.o
            .a(
               cy.y,
               this.s - this.v * snowmanxxxxxx + this.V.nextDouble() * 0.6 - 0.3,
               this.t - this.w * snowmanxxxxxx - 0.5,
               this.u - this.x * snowmanxxxxxx + this.V.nextDouble() * 0.6 - 0.3,
               this.v,
               this.w,
               this.x
            );
      }

      if (!this.o.D) {
         this.b(this.s, this.t, this.u);
         this.d++;
         if (this.d > 80 && !this.o.D) {
            this.J();
            if (this.e) {
               this.o.d(new uz(this.o, this.s, this.t, this.u, new zx(zy.bH)));
            } else {
               this.o.b(2003, new cj(this), 0);
            }
         }
      }
   }

   @Override
   public void b(dn var1) {
   }

   @Override
   public void a(dn var1) {
   }

   @Override
   public float c(float var1) {
      return 1.0F;
   }

   @Override
   public int b(float var1) {
      return 15728880;
   }

   @Override
   public boolean aD() {
      return false;
   }
}
