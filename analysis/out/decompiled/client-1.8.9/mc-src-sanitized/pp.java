public class pp extends pk {
   public int a;
   public int b;
   public int c;
   private int d = 5;
   private int e;
   private wn f;
   private int g;

   public pp(adm var1, double var2, double var4, double var6, int var8) {
      super(snowman);
      this.a(0.5F, 0.5F);
      this.b(snowman, snowman, snowman);
      this.y = (float)(Math.random() * 360.0);
      this.v = (float)(Math.random() * 0.2F - 0.1F) * 2.0F;
      this.w = (float)(Math.random() * 0.2) * 2.0F;
      this.x = (float)(Math.random() * 0.2F - 0.1F) * 2.0F;
      this.e = snowman;
   }

   @Override
   protected boolean s_() {
      return false;
   }

   public pp(adm var1) {
      super(snowman);
      this.a(0.25F, 0.25F);
   }

   @Override
   protected void h() {
   }

   @Override
   public int b(float var1) {
      float snowman = 0.5F;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      int snowmanx = super.b(snowman);
      int snowmanxx = snowmanx & 0xFF;
      int snowmanxxx = snowmanx >> 16 & 0xFF;
      snowmanxx += (int)(snowman * 15.0F * 16.0F);
      if (snowmanxx > 240) {
         snowmanxx = 240;
      }

      return snowmanxx | snowmanxxx << 16;
   }

   @Override
   public void t_() {
      super.t_();
      if (this.c > 0) {
         this.c--;
      }

      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.w -= 0.03F;
      if (this.o.p(new cj(this)).c().t() == arm.i) {
         this.w = 0.2F;
         this.v = (this.V.nextFloat() - this.V.nextFloat()) * 0.2F;
         this.x = (this.V.nextFloat() - this.V.nextFloat()) * 0.2F;
         this.a("random.fizz", 0.4F, 2.0F + this.V.nextFloat() * 0.4F);
      }

      this.j(this.s, (this.aR().b + this.aR().e) / 2.0, this.u);
      double snowman = 8.0;
      if (this.g < this.a - 20 + this.F() % 100) {
         if (this.f == null || this.f.h(this) > snowman * snowman) {
            this.f = this.o.a(this, snowman);
         }

         this.g = this.a;
      }

      if (this.f != null && this.f.v()) {
         this.f = null;
      }

      if (this.f != null) {
         double snowmanx = (this.f.s - this.s) / snowman;
         double snowmanxx = (this.f.t + this.f.aS() - this.t) / snowman;
         double snowmanxxx = (this.f.u - this.u) / snowman;
         double snowmanxxxx = Math.sqrt(snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx);
         double snowmanxxxxx = 1.0 - snowmanxxxx;
         if (snowmanxxxxx > 0.0) {
            snowmanxxxxx *= snowmanxxxxx;
            this.v += snowmanx / snowmanxxxx * snowmanxxxxx * 0.1;
            this.w += snowmanxx / snowmanxxxx * snowmanxxxxx * 0.1;
            this.x += snowmanxxx / snowmanxxxx * snowmanxxxxx * 0.1;
         }
      }

      this.d(this.v, this.w, this.x);
      float snowmanx = 0.98F;
      if (this.C) {
         snowmanx = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.98F;
      }

      this.v *= snowmanx;
      this.w *= 0.98F;
      this.x *= snowmanx;
      if (this.C) {
         this.w *= -0.9F;
      }

      this.a++;
      this.b++;
      if (this.b >= 6000) {
         this.J();
      }
   }

   @Override
   public boolean W() {
      return this.o.a(this.aR(), arm.h, this);
   }

   @Override
   protected void f(int var1) {
      this.a(ow.a, snowman);
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         this.ac();
         this.d = (int)(this.d - snowman);
         if (this.d <= 0) {
            this.J();
         }

         return false;
      }
   }

   @Override
   public void b(dn var1) {
      snowman.a("Health", (short)((byte)this.d));
      snowman.a("Age", (short)this.b);
      snowman.a("Value", (short)this.e);
   }

   @Override
   public void a(dn var1) {
      this.d = snowman.e("Health") & 255;
      this.b = snowman.e("Age");
      this.e = snowman.e("Value");
   }

   @Override
   public void d(wn var1) {
      if (!this.o.D) {
         if (this.c == 0 && snowman.bp == 0) {
            snowman.bp = 2;
            this.o.a((pk)snowman, "random.orb", 0.1F, 0.5F * ((this.V.nextFloat() - this.V.nextFloat()) * 0.7F + 1.8F));
            snowman.a(this, 1);
            snowman.u(this.e);
            this.J();
         }
      }
   }

   public int j() {
      return this.e;
   }

   public int l() {
      if (this.e >= 2477) {
         return 10;
      } else if (this.e >= 1237) {
         return 9;
      } else if (this.e >= 617) {
         return 8;
      } else if (this.e >= 307) {
         return 7;
      } else if (this.e >= 149) {
         return 6;
      } else if (this.e >= 73) {
         return 5;
      } else if (this.e >= 37) {
         return 4;
      } else if (this.e >= 17) {
         return 3;
      } else if (this.e >= 7) {
         return 2;
      } else {
         return this.e >= 3 ? 1 : 0;
      }
   }

   public static int a(int var0) {
      if (snowman >= 2477) {
         return 2477;
      } else if (snowman >= 1237) {
         return 1237;
      } else if (snowman >= 617) {
         return 617;
      } else if (snowman >= 307) {
         return 307;
      } else if (snowman >= 149) {
         return 149;
      } else if (snowman >= 73) {
         return 73;
      } else if (snowman >= 37) {
         return 37;
      } else if (snowman >= 17) {
         return 17;
      } else if (snowman >= 7) {
         return 7;
      } else {
         return snowman >= 3 ? 3 : 1;
      }
   }

   @Override
   public boolean aD() {
      return false;
   }
}
