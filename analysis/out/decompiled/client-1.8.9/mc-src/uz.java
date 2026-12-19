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
      super(☃);
      this.a(0.25F, 0.25F);
      this.b(☃, ☃, ☃);
      this.y = (float)(Math.random() * 360.0);
      this.v = (float)(Math.random() * 0.2F - 0.1F);
      this.w = 0.2F;
      this.x = (float)(Math.random() * 0.2F - 0.1F);
   }

   public uz(adm var1, double var2, double var4, double var6, zx var8) {
      this(☃, ☃, ☃, ☃);
      this.a(☃);
   }

   @Override
   protected boolean s_() {
      return false;
   }

   public uz(adm var1) {
      super(☃);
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
         boolean ☃ = (int)this.p != (int)this.s || (int)this.q != (int)this.t || (int)this.r != (int)this.u;
         if (☃ || this.W % 25 == 0) {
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

         float ☃x = 0.98F;
         if (this.C) {
            ☃x = this.o.p(new cj(ns.c(this.s), ns.c(this.aR().b) - 1, ns.c(this.u))).c().L * 0.98F;
         }

         this.v *= ☃x;
         this.w *= 0.98F;
         this.x *= ☃x;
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
      for (uz ☃ : this.o.a(uz.class, this.aR().b(0.5, 0.0, 0.5))) {
         this.a(☃);
      }
   }

   private boolean a(uz var1) {
      if (☃ == this) {
         return false;
      } else if (☃.ai() && this.ai()) {
         zx ☃ = this.l();
         zx ☃x = ☃.l();
         if (this.d == 32767 || ☃.d == 32767) {
            return false;
         } else if (this.c != -32768 && ☃.c != -32768) {
            if (☃x.b() != ☃.b()) {
               return false;
            } else if (☃x.n() ^ ☃.n()) {
               return false;
            } else if (☃x.n() && !☃x.o().equals(☃.o())) {
               return false;
            } else if (☃x.b() == null) {
               return false;
            } else if (☃x.b().k() && ☃x.i() != ☃.i()) {
               return false;
            } else if (☃x.b < ☃.b) {
               return ☃.a(this);
            } else if (☃x.b + ☃.b > ☃x.c()) {
               return false;
            } else {
               ☃x.b = ☃x.b + ☃.b;
               ☃.d = Math.max(☃.d, this.d);
               ☃.c = Math.min(☃.c, this.c);
               ☃.a(☃x);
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
      this.a(ow.a, ☃);
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else if (this.l() != null && this.l().b() == zy.bZ && ☃.c()) {
         return false;
      } else {
         this.ac();
         this.e = (int)(this.e - ☃);
         if (this.e <= 0) {
            this.J();
         }

         return false;
      }
   }

   @Override
   public void b(dn var1) {
      ☃.a("Health", (short)((byte)this.e));
      ☃.a("Age", (short)this.c);
      ☃.a("PickupDelay", (short)this.d);
      if (this.n() != null) {
         ☃.a("Thrower", this.f);
      }

      if (this.m() != null) {
         ☃.a("Owner", this.g);
      }

      if (this.l() != null) {
         ☃.a("Item", this.l().b(new dn()));
      }
   }

   @Override
   public void a(dn var1) {
      this.e = ☃.e("Health") & 255;
      this.c = ☃.e("Age");
      if (☃.c("PickupDelay")) {
         this.d = ☃.e("PickupDelay");
      }

      if (☃.c("Owner")) {
         this.g = ☃.j("Owner");
      }

      if (☃.c("Thrower")) {
         this.f = ☃.j("Thrower");
      }

      dn ☃ = ☃.m("Item");
      this.a(zx.a(☃));
      if (this.l() == null) {
         this.J();
      }
   }

   @Override
   public void d(wn var1) {
      if (!this.o.D) {
         zx ☃ = this.l();
         int ☃x = ☃.b;
         if (this.d == 0 && (this.g == null || 6000 - this.c <= 200 || this.g.equals(☃.e_())) && ☃.bi.a(☃)) {
            if (☃.b() == zw.a(afi.r)) {
               ☃.b(mr.g);
            }

            if (☃.b() == zw.a(afi.s)) {
               ☃.b(mr.g);
            }

            if (☃.b() == zy.aF) {
               ☃.b(mr.t);
            }

            if (☃.b() == zy.i) {
               ☃.b(mr.w);
            }

            if (☃.b() == zy.bv) {
               ☃.b(mr.A);
            }

            if (☃.b() == zy.i && this.n() != null) {
               wn ☃xx = this.o.a(this.n());
               if (☃xx != null && ☃xx != ☃) {
                  ☃xx.b(mr.x);
               }
            }

            if (!this.R()) {
               this.o.a((pk)☃, "random.pop", 0.2F, ((this.V.nextFloat() - this.V.nextFloat()) * 0.7F + 1.0F) * 2.0F);
            }

            ☃.a(this, ☃x);
            if (☃.b <= 0) {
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
      super.c(☃);
      if (!this.o.D) {
         this.w();
      }
   }

   public zx l() {
      zx ☃ = this.H().f(10);
      if (☃ == null) {
         if (this.o != null) {
            b.error("Item entity " + this.F() + " has no item?!");
         }

         return new zx(afi.b);
      } else {
         return ☃;
      }
   }

   public void a(zx var1) {
      this.H().b(10, ☃);
      this.H().i(10);
   }

   public String m() {
      return this.g;
   }

   public void b(String var1) {
      this.g = ☃;
   }

   public String n() {
      return this.f;
   }

   public void c(String var1) {
      this.f = ☃;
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
      this.d = ☃;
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
