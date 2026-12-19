import java.util.Random;

public class vr extends pq implements vq {
   private int a = 1;

   public vr(adm var1) {
      super(snowman);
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
      this.ac.b(16, Byte.valueOf((byte)(snowman ? 1 : 0)));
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
      if (this.b(snowman)) {
         return false;
      } else if ("fireball".equals(snowman.p()) && snowman.j() instanceof wn) {
         super.a(snowman, 1000.0F);
         ((wn)snowman.j()).b(mr.z);
         return true;
      } else {
         return super.a(snowman, snowman);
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
      int snowman = this.V.nextInt(2) + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(zy.bw, 1);
      }

      snowman = this.V.nextInt(3) + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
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
      super.b(snowman);
      snowman.a("ExplosionPower", this.a);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("ExplosionPower", 99)) {
         this.a = snowman.f("ExplosionPower");
      }
   }

   @Override
   public float aS() {
      return 2.6F;
   }

   static class a extends rd {
      private vr a;

      public a(vr var1) {
         this.a = snowman;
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
            pr snowman = this.a.u();
            double snowmanx = 64.0;
            if (snowman.h(this.a) < snowmanx * snowmanx) {
               double snowmanxx = snowman.s - this.a.s;
               double snowmanxxx = snowman.u - this.a.u;
               this.a.aI = this.a.y = -((float)ns.b(snowmanxx, snowmanxxx)) * 180.0F / (float) Math.PI;
            }
         }
      }
   }

   static class b extends qq {
      private vr g;
      private int h;

      public b(vr var1) {
         super(snowman);
         this.g = snowman;
      }

      @Override
      public void c() {
         if (this.f) {
            double snowman = this.b - this.g.s;
            double snowmanx = this.c - this.g.t;
            double snowmanxx = this.d - this.g.u;
            double snowmanxxx = snowman * snowman + snowmanx * snowmanx + snowmanxx * snowmanxx;
            if (this.h-- <= 0) {
               this.h = this.h + this.g.bc().nextInt(5) + 2;
               snowmanxxx = ns.a(snowmanxxx);
               if (this.b(this.b, this.c, this.d, snowmanxxx)) {
                  this.g.v += snowman / snowmanxxx * 0.1;
                  this.g.w += snowmanx / snowmanxxx * 0.1;
                  this.g.x += snowmanxx / snowmanxxx * 0.1;
               } else {
                  this.f = false;
               }
            }
         }
      }

      private boolean b(double var1, double var3, double var5, double var7) {
         double snowman = (snowman - this.g.s) / snowman;
         double snowmanx = (snowman - this.g.t) / snowman;
         double snowmanxx = (snowman - this.g.u) / snowman;
         aug snowmanxxx = this.g.aR();

         for (int snowmanxxxx = 1; snowmanxxxx < snowman; snowmanxxxx++) {
            snowmanxxx = snowmanxxx.c(snowman, snowmanx, snowmanxx);
            if (!this.g.o.a(this.g, snowmanxxx).isEmpty()) {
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
         this.b = snowman;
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
         pr snowman = this.b.u();
         double snowmanx = 64.0;
         if (snowman.h(this.b) < snowmanx * snowmanx && this.b.t(snowman)) {
            adm snowmanxx = this.b.o;
            this.a++;
            if (this.a == 10) {
               snowmanxx.a(null, 1007, new cj(this.b), 0);
            }

            if (this.a == 20) {
               double snowmanxxx = 4.0;
               aui snowmanxxxx = this.b.d(1.0F);
               double snowmanxxxxx = snowman.s - (this.b.s + snowmanxxxx.a * snowmanxxx);
               double snowmanxxxxxx = snowman.aR().b + snowman.K / 2.0F - (0.5 + this.b.t + this.b.K / 2.0F);
               double snowmanxxxxxxx = snowman.u - (this.b.u + snowmanxxxx.c * snowmanxxx);
               snowmanxx.a(null, 1008, new cj(this.b), 0);
               wu snowmanxxxxxxxx = new wu(snowmanxx, this.b, snowmanxxxxx, snowmanxxxxxx, snowmanxxxxxxx);
               snowmanxxxxxxxx.e = this.b.cf();
               snowmanxxxxxxxx.s = this.b.s + snowmanxxxx.a * snowmanxxx;
               snowmanxxxxxxxx.t = this.b.t + this.b.K / 2.0F + 0.5;
               snowmanxxxxxxxx.u = this.b.u + snowmanxxxx.c * snowmanxxx;
               snowmanxx.d(snowmanxxxxxxxx);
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
         this.a = snowman;
         this.a(1);
      }

      @Override
      public boolean a() {
         qq snowman = this.a.q();
         if (!snowman.a()) {
            return true;
         } else {
            double snowmanx = snowman.d() - this.a.s;
            double snowmanxx = snowman.e() - this.a.t;
            double snowmanxxx = snowman.f() - this.a.u;
            double snowmanxxxx = snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx;
            return snowmanxxxx < 1.0 || snowmanxxxx > 3600.0;
         }
      }

      @Override
      public boolean b() {
         return false;
      }

      @Override
      public void c() {
         Random snowman = this.a.bc();
         double snowmanx = this.a.s + (snowman.nextFloat() * 2.0F - 1.0F) * 16.0F;
         double snowmanxx = this.a.t + (snowman.nextFloat() * 2.0F - 1.0F) * 16.0F;
         double snowmanxxx = this.a.u + (snowman.nextFloat() * 2.0F - 1.0F) * 16.0F;
         this.a.q().a(snowmanx, snowmanxx, snowmanxxx, 1.0);
      }
   }
}
