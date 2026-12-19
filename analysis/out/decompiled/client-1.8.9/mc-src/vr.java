import java.util.Random;

public class vr extends pq implements vq {
   private int a = 1;

   public vr(adm var1) {
      super(☃);
      this.a(4.0F, 4.0F);
      this.ab = true;
      this.b_ = 5;
      this.f = new vr.b(this);
      this.i.a(5, new vr.d(this));
      this.i.a(7, new vr.a(this));
      this.i.a(7, new vr.c(this));
      this.bi.a(1, new so(this));
   }

   public boolean n() {
      return this.ac.a(16) != 0;
   }

   public void a(boolean var1) {
      this.ac.b(16, Byte.valueOf((byte)(☃ ? 1 : 0)));
   }

   public int cf() {
      return this.a;
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D && this.o.aa() == oj.a) {
         this.J();
      }
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else if ("fireball".equals(☃.p()) && ☃.j() instanceof wn) {
         super.a(☃, 1000.0F);
         ((wn)☃.j()).b(mr.z);
         return true;
      } else {
         return super.a(☃, ☃);
      }
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Byte.valueOf((byte)0));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(10.0);
      this.a(vy.b).a(100.0);
   }

   @Override
   protected String z() {
      return "mob.ghast.moan";
   }

   @Override
   protected String bo() {
      return "mob.ghast.scream";
   }

   @Override
   protected String bp() {
      return "mob.ghast.death";
   }

   @Override
   protected zw A() {
      return zy.H;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int ☃ = this.V.nextInt(2) + this.V.nextInt(1 + ☃);

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.a(zy.bw, 1);
      }

      ☃ = this.V.nextInt(3) + this.V.nextInt(1 + ☃);

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.a(zy.H, 1);
      }
   }

   @Override
   protected float bB() {
      return 10.0F;
   }

   @Override
   public boolean bR() {
      return this.V.nextInt(20) == 0 && super.bR() && this.o.aa() != oj.a;
   }

   @Override
   public int bV() {
      return 1;
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("ExplosionPower", this.a);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("ExplosionPower", 99)) {
         this.a = ☃.f("ExplosionPower");
      }
   }

   @Override
   public float aS() {
      return 2.6F;
   }

   static class a extends rd {
      private vr a;

      public a(vr var1) {
         this.a = ☃;
         this.a(2);
      }

      @Override
      public boolean a() {
         return true;
      }

      @Override
      public void e() {
         if (this.a.u() == null) {
            this.a.aI = this.a.y = -((float)ns.b(this.a.v, this.a.x)) * 180.0F / (float) Math.PI;
         } else {
            pr ☃ = this.a.u();
            double ☃x = 64.0;
            if (☃.h(this.a) < ☃x * ☃x) {
               double ☃xx = ☃.s - this.a.s;
               double ☃xxx = ☃.u - this.a.u;
               this.a.aI = this.a.y = -((float)ns.b(☃xx, ☃xxx)) * 180.0F / (float) Math.PI;
            }
         }
      }
   }

   static class b extends qq {
      private vr g;
      private int h;

      public b(vr var1) {
         super(☃);
         this.g = ☃;
      }

      @Override
      public void c() {
         if (this.f) {
            double ☃ = this.b - this.g.s;
            double ☃x = this.c - this.g.t;
            double ☃xx = this.d - this.g.u;
            double ☃xxx = ☃ * ☃ + ☃x * ☃x + ☃xx * ☃xx;
            if (this.h-- <= 0) {
               this.h = this.h + this.g.bc().nextInt(5) + 2;
               ☃xxx = ns.a(☃xxx);
               if (this.b(this.b, this.c, this.d, ☃xxx)) {
                  this.g.v += ☃ / ☃xxx * 0.1;
                  this.g.w += ☃x / ☃xxx * 0.1;
                  this.g.x += ☃xx / ☃xxx * 0.1;
               } else {
                  this.f = false;
               }
            }
         }
      }

      private boolean b(double var1, double var3, double var5, double var7) {
         double ☃ = (☃ - this.g.s) / ☃;
         double ☃x = (☃ - this.g.t) / ☃;
         double ☃xx = (☃ - this.g.u) / ☃;
         aug ☃xxx = this.g.aR();

         for (int ☃xxxx = 1; ☃xxxx < ☃; ☃xxxx++) {
            ☃xxx = ☃xxx.c(☃, ☃x, ☃xx);
            if (!this.g.o.a(this.g, ☃xxx).isEmpty()) {
               return false;
            }
         }

         return true;
      }
   }

   static class c extends rd {
      private vr b;
      public int a;

      public c(vr var1) {
         this.b = ☃;
      }

      @Override
      public boolean a() {
         return this.b.u() != null;
      }

      @Override
      public void c() {
         this.a = 0;
      }

      @Override
      public void d() {
         this.b.a(false);
      }

      @Override
      public void e() {
         pr ☃ = this.b.u();
         double ☃x = 64.0;
         if (☃.h(this.b) < ☃x * ☃x && this.b.t(☃)) {
            adm ☃xx = this.b.o;
            this.a++;
            if (this.a == 10) {
               ☃xx.a(null, 1007, new cj(this.b), 0);
            }

            if (this.a == 20) {
               double ☃xxx = 4.0;
               aui ☃xxxx = this.b.d(1.0F);
               double ☃xxxxx = ☃.s - (this.b.s + ☃xxxx.a * ☃xxx);
               double ☃xxxxxx = ☃.aR().b + ☃.K / 2.0F - (0.5 + this.b.t + this.b.K / 2.0F);
               double ☃xxxxxxx = ☃.u - (this.b.u + ☃xxxx.c * ☃xxx);
               ☃xx.a(null, 1008, new cj(this.b), 0);
               wu ☃xxxxxxxx = new wu(☃xx, this.b, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
               ☃xxxxxxxx.e = this.b.cf();
               ☃xxxxxxxx.s = this.b.s + ☃xxxx.a * ☃xxx;
               ☃xxxxxxxx.t = this.b.t + this.b.K / 2.0F + 0.5;
               ☃xxxxxxxx.u = this.b.u + ☃xxxx.c * ☃xxx;
               ☃xx.d(☃xxxxxxxx);
               this.a = -40;
            }
         } else if (this.a > 0) {
            this.a--;
         }

         this.b.a(this.a > 10);
      }
   }

   static class d extends rd {
      private vr a;

      public d(vr var1) {
         this.a = ☃;
         this.a(1);
      }

      @Override
      public boolean a() {
         qq ☃ = this.a.q();
         if (!☃.a()) {
            return true;
         } else {
            double ☃x = ☃.d() - this.a.s;
            double ☃xx = ☃.e() - this.a.t;
            double ☃xxx = ☃.f() - this.a.u;
            double ☃xxxx = ☃x * ☃x + ☃xx * ☃xx + ☃xxx * ☃xxx;
            return ☃xxxx < 1.0 || ☃xxxx > 3600.0;
         }
      }

      @Override
      public boolean b() {
         return false;
      }

      @Override
      public void c() {
         Random ☃ = this.a.bc();
         double ☃x = this.a.s + (☃.nextFloat() * 2.0F - 1.0F) * 16.0F;
         double ☃xx = this.a.t + (☃.nextFloat() * 2.0F - 1.0F) * 16.0F;
         double ☃xxx = this.a.u + (☃.nextFloat() * 2.0F - 1.0F) * 16.0F;
         this.a.q().a(☃x, ☃xx, ☃xxx, 1.0);
      }
   }
}
