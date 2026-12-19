import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class uz extends pk {
   private static final Logger b = LogManager.getLogger();
   private int c;
   private int d;
   private int e = 5;
   private String f;
   private String g;
   public float a = (float)(Math.random() * Math.PI * 2.0);

   public uz(adm var1, double var2, double var4, double var6) {
      super(snowman);
      this.a(0.25F, 0.25F);
      this.b(snowman, snowman, snowman);
      this.y = (float)(Math.random() * 360.0);
      this.v = (float)(Math.random() * 0.2F - 0.1F);
      this.w = 0.2F;
      this.x = (float)(Math.random() * 0.2F - 0.1F);
   }

   public uz(adm var1, double var2, double var4, double var6, zx var8) {
      this(snowman, snowman, snowman, snowman);
      this.a(snowman);
   }

   @Override
   protected boolean s_() {
      return false;
   }

   public uz(adm var1) {
      super(snowman);
      this.a(0.25F, 0.25F);
      this.a(new zx(afi.a, 0));
   }

   @Override
   protected void h() {
      this.H().a(10, 5);
   }

   @Override
   public void t_() {
      if (this.l() == null) {
         this.J();
      } else {
         super.t_();
         if (this.d > 0 && this.d != 32767) {
            this.d--;
         }

         this.p = this.s;
         this.q = this.t;
         this.r = this.u;
         this.w -= 0.04F;
         this.T = this.j(this.s, (this.aR().b + this.aR().e) / 2.0, this.u);
         this.d(this.v, this.w, this.x);
         boolean snowman = (int)this.p != (int)this.s || (int)this.q != (int)this.t || (int)this.r != (int)this.u;
         if (snowman || this.W % 25 == 0) {
            if (this.o.p(new cj(this)).c().t() == arm.i) {
               this.w = 0.2F;
               this.v = (this.V.nextFloat() - this.V.nextFloat()) * 0.2F;
               this.x = (this.V.nextFloat() - this.V.nextFloat()) * 0.2F;
               this.a("random.fizz", 0.4F, 2.0F + this.V.nextFloat() * 0.4F);
            }

            if (!this.o.D) {
               this.w();
            }
         }

         float snowmanx = 0.98F;
         if (this.C) {
            snowmanx = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.98F;
         }

         this.v *= snowmanx;
         this.w *= 0.98F;
         this.x *= snowmanx;
         if (this.C) {
            this.w *= -0.5;
         }

         if (this.c != -32768) {
            this.c++;
         }

         this.W();
         if (!this.o.D && this.c >= 6000) {
            this.J();
         }
      }
   }

   private void w() {
      for (uz snowman : this.o.a(uz.class, this.aR().b(0.5, 0.0, 0.5))) {
         this.a(snowman);
      }
   }

   private boolean a(uz var1) {
      if (snowman == this) {
         return false;
      } else if (snowman.ai() && this.ai()) {
         zx snowman = this.l();
         zx snowmanx = snowman.l();
         if (this.d == 32767 || snowman.d == 32767) {
            return false;
         } else if (this.c != -32768 && snowman.c != -32768) {
            if (snowmanx.b() != snowman.b()) {
               return false;
            } else if (snowmanx.n() ^ snowman.n()) {
               return false;
            } else if (snowmanx.n() && !snowmanx.o().equals(snowman.o())) {
               return false;
            } else if (snowmanx.b() == null) {
               return false;
            } else if (snowmanx.b().k() && snowmanx.i() != snowman.i()) {
               return false;
            } else if (snowmanx.b < snowman.b) {
               return snowman.a(this);
            } else if (snowmanx.b + snowman.b > snowmanx.c()) {
               return false;
            } else {
               snowmanx.b = snowmanx.b + snowman.b;
               snowman.d = Math.max(snowman.d, this.d);
               snowman.c = Math.min(snowman.c, this.c);
               snowman.a(snowmanx);
               this.J();
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void j() {
      this.c = 4800;
   }

   @Override
   public boolean W() {
      if (this.o.a(this.aR(), arm.h, this)) {
         if (!this.Y && !this.aa) {
            this.X();
         }

         this.Y = true;
      } else {
         this.Y = false;
      }

      return this.Y;
   }

   @Override
   protected void f(int var1) {
      this.a(ow.a, snowman);
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else if (this.l() != null && this.l().b() == zy.bZ && snowman.c()) {
         return false;
      } else {
         this.ac();
         this.e = (int)(this.e - snowman);
         if (this.e <= 0) {
            this.J();
         }

         return false;
      }
   }

   @Override
   public void b(dn var1) {
      snowman.a("Health", (short)((byte)this.e));
      snowman.a("Age", (short)this.c);
      snowman.a("PickupDelay", (short)this.d);
      if (this.n() != null) {
         snowman.a("Thrower", this.f);
      }

      if (this.m() != null) {
         snowman.a("Owner", this.g);
      }

      if (this.l() != null) {
         snowman.a("Item", this.l().b(new dn()));
      }
   }

   @Override
   public void a(dn var1) {
      this.e = snowman.e("Health") & 255;
      this.c = snowman.e("Age");
      if (snowman.c("PickupDelay")) {
         this.d = snowman.e("PickupDelay");
      }

      if (snowman.c("Owner")) {
         this.g = snowman.j("Owner");
      }

      if (snowman.c("Thrower")) {
         this.f = snowman.j("Thrower");
      }

      dn snowman = snowman.m("Item");
      this.a(zx.a(snowman));
      if (this.l() == null) {
         this.J();
      }
   }

   @Override
   public void d(wn var1) {
      if (!this.o.D) {
         zx snowman = this.l();
         int snowmanx = snowman.b;
         if (this.d == 0 && (this.g == null || 6000 - this.c <= 200 || this.g.equals(snowman.e_())) && snowman.bi.a(snowman)) {
            if (snowman.b() == zw.a(afi.r)) {
               snowman.b(mr.g);
            }

            if (snowman.b() == zw.a(afi.s)) {
               snowman.b(mr.g);
            }

            if (snowman.b() == zy.aF) {
               snowman.b(mr.t);
            }

            if (snowman.b() == zy.i) {
               snowman.b(mr.w);
            }

            if (snowman.b() == zy.bv) {
               snowman.b(mr.A);
            }

            if (snowman.b() == zy.i && this.n() != null) {
               wn snowmanxx = this.o.a(this.n());
               if (snowmanxx != null && snowmanxx != snowman) {
                  snowmanxx.b(mr.x);
               }
            }

            if (!this.R()) {
               this.o.a((pk)snowman, "random.pop", 0.2F, ((this.V.nextFloat() - this.V.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            }

            snowman.a(this, snowmanx);
            if (snowman.b <= 0) {
               this.J();
            }
         }
      }
   }

   @Override
   public String e_() {
      return this.l_() ? this.aM() : di.a("item." + this.l().a());
   }

   @Override
   public boolean aD() {
      return false;
   }

   @Override
   public void c(int var1) {
      super.c(snowman);
      if (!this.o.D) {
         this.w();
      }
   }

   public zx l() {
      zx snowman = this.H().f(10);
      if (snowman == null) {
         if (this.o != null) {
            b.error("Item entity " + this.F() + " has no item?!");
         }

         return new zx(afi.b);
      } else {
         return snowman;
      }
   }

   public void a(zx var1) {
      this.H().b(10, snowman);
      this.H().i(10);
   }

   public String m() {
      return this.g;
   }

   public void b(String var1) {
      this.g = snowman;
   }

   public String n() {
      return this.f;
   }

   public void c(String var1) {
      this.f = snowman;
   }

   public int o() {
      return this.c;
   }

   public void p() {
      this.d = 10;
   }

   public void q() {
      this.d = 0;
   }

   public void r() {
      this.d = 32767;
   }

   public void a(int var1) {
      this.d = snowman;
   }

   public boolean s() {
      return this.d > 0;
   }

   public void u() {
      this.c = -6000;
   }

   public void v() {
      this.r();
      this.c = 5999;
   }
}
