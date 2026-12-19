public class pp extends pk {
   public int a;
   public int b;
   public int c;
   private int d = 5;
   private int e;
   private wn f;
   private int g;

   public pp(adm var1, double var2, double var4, double var6, int var8) {
      super(☃);
      this.a(0.5F, 0.5F);
      this.b(☃, ☃, ☃);
      this.y = (float)(Math.random() * 360.0);
      this.v = (float)(Math.random() * 0.2F - 0.1F) * 2.0F;
      this.w = (float)(Math.random() * 0.2) * 2.0F;
      this.x = (float)(Math.random() * 0.2F - 0.1F) * 2.0F;
      this.e = ☃;
   }

   @Override
   protected boolean s_() {
      return false;
   }

   public pp(adm var1) {
      super(☃);
      this.a(0.25F, 0.25F);
   }

   @Override
   protected void h() {
   }

   @Override
   public int b(float var1) {
      float ☃ = 0.5F;
      ☃ = ns.a(☃, 0.0F, 1.0F);
      int ☃x = super.b(☃);
      int ☃xx = ☃x & 0xFF;
      int ☃xxx = ☃x >> 16 & 0xFF;
      ☃xx += (int)(☃ * 15.0F * 16.0F);
      if (☃xx > 240) {
         ☃xx = 240;
      }

      return ☃xx | ☃xxx << 16;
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
      double ☃ = 8.0;
      if (this.g < this.a - 20 + this.F() % 100) {
         if (this.f == null || this.f.h(this) > ☃ * ☃) {
            this.f = this.o.a(this, ☃);
         }

         this.g = this.a;
      }

      if (this.f != null && this.f.v()) {
         this.f = null;
      }

      if (this.f != null) {
         double ☃x = (this.f.s - this.s) / ☃;
         double ☃xx = (this.f.t + this.f.aS() - this.t) / ☃;
         double ☃xxx = (this.f.u - this.u) / ☃;
         double ☃xxxx = Math.sqrt(☃x * ☃x + ☃xx * ☃xx + ☃xxx * ☃xxx);
         double ☃xxxxx = 1.0 - ☃xxxx;
         if (☃xxxxx > 0.0) {
            ☃xxxxx *= ☃xxxxx;
            this.v += ☃x / ☃xxxx * ☃xxxxx * 0.1;
            this.w += ☃xx / ☃xxxx * ☃xxxxx * 0.1;
            this.x += ☃xxx / ☃xxxx * ☃xxxxx * 0.1;
         }
      }

      this.d(this.v, this.w, this.x);
      float ☃x = 0.98F;
      if (this.C) {
         ☃x = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.98F;
      }

      this.v *= ☃x;
      this.w *= 0.98F;
      this.x *= ☃x;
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
      this.a(ow.a, ☃);
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         this.ac();
         this.d = (int)(this.d - ☃);
         if (this.d <= 0) {
            this.J();
         }

         return false;
      }
   }

   @Override
   public void b(dn var1) {
      ☃.a("Health", (short)((byte)this.d));
      ☃.a("Age", (short)this.b);
      ☃.a("Value", (short)this.e);
   }

   @Override
   public void a(dn var1) {
      this.d = ☃.e("Health") & 255;
      this.b = ☃.e("Age");
      this.e = ☃.e("Value");
   }

   @Override
   public void d(wn var1) {
      if (!this.o.D) {
         if (this.c == 0 && ☃.bp == 0) {
            ☃.bp = 2;
            this.o.a((pk)☃, "random.orb", 0.1F, 0.5F * ((this.V.nextFloat() - this.V.nextFloat()) * 0.7F + 1.8F));
            ☃.a(this, 1);
            ☃.u(this.e);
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
      if (☃ >= 2477) {
         return 2477;
      } else if (☃ >= 1237) {
         return 1237;
      } else if (☃ >= 617) {
         return 617;
      } else if (☃ >= 307) {
         return 307;
      } else if (☃ >= 149) {
         return 149;
      } else if (☃ >= 73) {
         return 73;
      } else if (☃ >= 37) {
         return 37;
      } else if (☃ >= 17) {
         return 17;
      } else if (☃ >= 7) {
         return 7;
      } else {
         return ☃ >= 3 ? 3 : 1;
      }
   }

   @Override
   public boolean aD() {
      return false;
   }
}
