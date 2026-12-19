import com.google.common.collect.Sets;
import java.util.Set;
import org.lwjgl.input.Keyboard;

public abstract class ayl extends axu {
   protected static final jy a = new jy("textures/gui/container/inventory.png");
   protected int f = 176;
   protected int g = 166;
   public xi h;
   protected int i;
   protected int r;
   private yg u;
   private yg v;
   private boolean w;
   private zx x;
   private int y;
   private int z;
   private yg A;
   private long B;
   private zx C;
   private yg D;
   private long E;
   protected final Set<yg> s = Sets.newHashSet();
   protected boolean t;
   private int F;
   private int G;
   private boolean H;
   private int I;
   private long J;
   private yg K;
   private int L;
   private boolean M;
   private zx N;

   public ayl(xi var1) {
      this.h = ☃;
      this.H = true;
   }

   @Override
   public void b() {
      super.b();
      this.j.h.bk = this.h;
      this.i = (this.l - this.f) / 2;
      this.r = (this.m - this.g) / 2;
   }

   @Override
   public void a(int var1, int var2, float var3) {
      this.c();
      int ☃ = this.i;
      int ☃x = this.r;
      this.a(☃, ☃, ☃);
      bfl.C();
      avc.a();
      bfl.f();
      bfl.i();
      super.a(☃, ☃, ☃);
      avc.c();
      bfl.E();
      bfl.b((float)☃, (float)☃x, 0.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.B();
      this.u = null;
      int ☃xx = 240;
      int ☃xxx = 240;
      bqs.a(bqs.r, ☃xx / 1.0F, ☃xxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);

      for (int ☃xxxx = 0; ☃xxxx < this.h.c.size(); ☃xxxx++) {
         yg ☃xxxxx = this.h.c.get(☃xxxx);
         this.a(☃xxxxx);
         if (this.a(☃xxxxx, ☃, ☃) && ☃xxxxx.b()) {
            this.u = ☃xxxxx;
            bfl.f();
            bfl.i();
            int ☃xxxxxx = ☃xxxxx.f;
            int ☃xxxxxxx = ☃xxxxx.g;
            bfl.a(true, true, true, false);
            this.a(☃xxxxxx, ☃xxxxxxx, ☃xxxxxx + 16, ☃xxxxxxx + 16, -2130706433, -2130706433);
            bfl.a(true, true, true, true);
            bfl.e();
            bfl.j();
         }
      }

      avc.a();
      this.b(☃, ☃);
      avc.c();
      wm ☃xxxxx = this.j.h.bi;
      zx ☃xxxxxx = this.x == null ? ☃xxxxx.p() : this.x;
      if (☃xxxxxx != null) {
         int ☃xxxxxxx = 8;
         int ☃xxxxxxxx = this.x == null ? 8 : 16;
         String ☃xxxxxxxxx = null;
         if (this.x != null && this.w) {
            ☃xxxxxx = ☃xxxxxx.k();
            ☃xxxxxx.b = ns.f(☃xxxxxx.b / 2.0F);
         } else if (this.t && this.s.size() > 1) {
            ☃xxxxxx = ☃xxxxxx.k();
            ☃xxxxxx.b = this.I;
            if (☃xxxxxx.b == 0) {
               ☃xxxxxxxxx = "" + a.o + "0";
            }
         }

         this.a(☃xxxxxx, ☃ - ☃ - ☃xxxxxxx, ☃ - ☃x - ☃xxxxxxxx, ☃xxxxxxxxx);
      }

      if (this.C != null) {
         float ☃xxxxxxx = (float)(ave.J() - this.B) / 100.0F;
         if (☃xxxxxxx >= 1.0F) {
            ☃xxxxxxx = 1.0F;
            this.C = null;
         }

         int ☃xxxxxxxx = this.A.f - this.y;
         int ☃xxxxxxxxx = this.A.g - this.z;
         int ☃xxxxxxxxxx = this.y + (int)(☃xxxxxxxx * ☃xxxxxxx);
         int ☃xxxxxxxxxxx = this.z + (int)(☃xxxxxxxxx * ☃xxxxxxx);
         this.a(this.C, ☃xxxxxxxxxx, ☃xxxxxxxxxxx, null);
      }

      bfl.F();
      if (☃xxxxx.p() == null && this.u != null && this.u.e()) {
         zx ☃xxxxxxx = this.u.d();
         this.a(☃xxxxxxx, ☃, ☃);
      }

      bfl.e();
      bfl.j();
      avc.b();
   }

   private void a(zx var1, int var2, int var3, String var4) {
      bfl.b(0.0F, 0.0F, 32.0F);
      this.e = 200.0F;
      this.k.a = 200.0F;
      this.k.b(☃, ☃, ☃);
      this.k.a(this.q, ☃, ☃, ☃ - (this.x == null ? 0 : 8), ☃);
      this.e = 0.0F;
      this.k.a = 0.0F;
   }

   protected void b(int var1, int var2) {
   }

   protected abstract void a(float var1, int var2, int var3);

   private void a(yg var1) {
      int ☃ = ☃.f;
      int ☃x = ☃.g;
      zx ☃xx = ☃.d();
      boolean ☃xxx = false;
      boolean ☃xxxx = ☃ == this.v && this.x != null && !this.w;
      zx ☃xxxxx = this.j.h.bi.p();
      String ☃xxxxxx = null;
      if (☃ == this.v && this.x != null && this.w && ☃xx != null) {
         ☃xx = ☃xx.k();
         ☃xx.b /= 2;
      } else if (this.t && this.s.contains(☃) && ☃xxxxx != null) {
         if (this.s.size() == 1) {
            return;
         }

         if (xi.a(☃, ☃xxxxx, true) && this.h.b(☃)) {
            ☃xx = ☃xxxxx.k();
            ☃xxx = true;
            xi.a(this.s, this.F, ☃xx, ☃.d() == null ? 0 : ☃.d().b);
            if (☃xx.b > ☃xx.c()) {
               ☃xxxxxx = a.o + "" + ☃xx.c();
               ☃xx.b = ☃xx.c();
            }

            if (☃xx.b > ☃.b(☃xx)) {
               ☃xxxxxx = a.o + "" + ☃.b(☃xx);
               ☃xx.b = ☃.b(☃xx);
            }
         } else {
            this.s.remove(☃);
            this.a();
         }
      }

      this.e = 100.0F;
      this.k.a = 100.0F;
      if (☃xx == null) {
         String ☃xxxxxxx = ☃.c();
         if (☃xxxxxxx != null) {
            bmi ☃xxxxxxxx = this.j.T().a(☃xxxxxxx);
            bfl.f();
            this.j.P().a(bmh.g);
            this.a(☃, ☃x, ☃xxxxxxxx, 16, 16);
            bfl.e();
            ☃xxxx = true;
         }
      }

      if (!☃xxxx) {
         if (☃xxx) {
            a(☃, ☃x, ☃ + 16, ☃x + 16, -2130706433);
         }

         bfl.j();
         this.k.b(☃xx, ☃, ☃x);
         this.k.a(this.q, ☃xx, ☃, ☃x, ☃xxxxxx);
      }

      this.k.a = 0.0F;
      this.e = 0.0F;
   }

   private void a() {
      zx ☃ = this.j.h.bi.p();
      if (☃ != null && this.t) {
         this.I = ☃.b;

         for (yg ☃x : this.s) {
            zx ☃xx = ☃.k();
            int ☃xxx = ☃x.d() == null ? 0 : ☃x.d().b;
            xi.a(this.s, this.F, ☃xx, ☃xxx);
            if (☃xx.b > ☃xx.c()) {
               ☃xx.b = ☃xx.c();
            }

            if (☃xx.b > ☃x.b(☃xx)) {
               ☃xx.b = ☃x.b(☃xx);
            }

            this.I = this.I - (☃xx.b - ☃xxx);
         }
      }
   }

   private yg c(int var1, int var2) {
      for (int ☃ = 0; ☃ < this.h.c.size(); ☃++) {
         yg ☃x = this.h.c.get(☃);
         if (this.a(☃x, ☃, ☃)) {
            return ☃x;
         }
      }

      return null;
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(☃, ☃, ☃);
      boolean ☃ = ☃ == this.j.t.aj.i() + 100;
      yg ☃x = this.c(☃, ☃);
      long ☃xx = ave.J();
      this.M = this.K == ☃x && ☃xx - this.J < 250L && this.L == ☃;
      this.H = false;
      if (☃ == 0 || ☃ == 1 || ☃) {
         int ☃xxx = this.i;
         int ☃xxxx = this.r;
         boolean ☃xxxxx = ☃ < ☃xxx || ☃ < ☃xxxx || ☃ >= ☃xxx + this.f || ☃ >= ☃xxxx + this.g;
         int ☃xxxxxx = -1;
         if (☃x != null) {
            ☃xxxxxx = ☃x.e;
         }

         if (☃xxxxx) {
            ☃xxxxxx = -999;
         }

         if (this.j.t.A && ☃xxxxx && this.j.h.bi.p() == null) {
            this.j.a(null);
            return;
         }

         if (☃xxxxxx != -1) {
            if (this.j.t.A) {
               if (☃x != null && ☃x.e()) {
                  this.v = ☃x;
                  this.x = null;
                  this.w = ☃ == 1;
               } else {
                  this.v = null;
               }
            } else if (!this.t) {
               if (this.j.h.bi.p() == null) {
                  if (☃ == this.j.t.aj.i() + 100) {
                     this.a(☃x, ☃xxxxxx, ☃, 3);
                  } else {
                     boolean ☃xxxxxxx = ☃xxxxxx != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
                     int ☃xxxxxxxx = 0;
                     if (☃xxxxxxx) {
                        this.N = ☃x != null && ☃x.e() ? ☃x.d() : null;
                        ☃xxxxxxxx = 1;
                     } else if (☃xxxxxx == -999) {
                        ☃xxxxxxxx = 4;
                     }

                     this.a(☃x, ☃xxxxxx, ☃, ☃xxxxxxxx);
                  }

                  this.H = true;
               } else {
                  this.t = true;
                  this.G = ☃;
                  this.s.clear();
                  if (☃ == 0) {
                     this.F = 0;
                  } else if (☃ == 1) {
                     this.F = 1;
                  } else if (☃ == this.j.t.aj.i() + 100) {
                     this.F = 2;
                  }
               }
            }
         }
      }

      this.K = ☃x;
      this.J = ☃xx;
      this.L = ☃;
   }

   @Override
   protected void a(int var1, int var2, int var3, long var4) {
      yg ☃ = this.c(☃, ☃);
      zx ☃x = this.j.h.bi.p();
      if (this.v != null && this.j.t.A) {
         if (☃ == 0 || ☃ == 1) {
            if (this.x == null) {
               if (☃ != this.v && this.v.d() != null) {
                  this.x = this.v.d().k();
               }
            } else if (this.x.b > 1 && ☃ != null && xi.a(☃, this.x, false)) {
               long ☃xx = ave.J();
               if (this.D == ☃) {
                  if (☃xx - this.E > 500L) {
                     this.a(this.v, this.v.e, 0, 0);
                     this.a(☃, ☃.e, 1, 0);
                     this.a(this.v, this.v.e, 0, 0);
                     this.E = ☃xx + 750L;
                     this.x.b--;
                  }
               } else {
                  this.D = ☃;
                  this.E = ☃xx;
               }
            }
         }
      } else if (this.t && ☃ != null && ☃x != null && ☃x.b > this.s.size() && xi.a(☃, ☃x, true) && ☃.a(☃x) && this.h.b(☃)) {
         this.s.add(☃);
         this.a();
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      yg ☃ = this.c(☃, ☃);
      int ☃x = this.i;
      int ☃xx = this.r;
      boolean ☃xxx = ☃ < ☃x || ☃ < ☃xx || ☃ >= ☃x + this.f || ☃ >= ☃xx + this.g;
      int ☃xxxx = -1;
      if (☃ != null) {
         ☃xxxx = ☃.e;
      }

      if (☃xxx) {
         ☃xxxx = -999;
      }

      if (this.M && ☃ != null && ☃ == 0 && this.h.a(null, ☃)) {
         if (r()) {
            if (☃ != null && ☃.d != null && this.N != null) {
               for (yg ☃xxxxx : this.h.c) {
                  if (☃xxxxx != null && ☃xxxxx.a(this.j.h) && ☃xxxxx.e() && ☃xxxxx.d == ☃.d && xi.a(☃xxxxx, this.N, true)) {
                     this.a(☃xxxxx, ☃xxxxx.e, ☃, 1);
                  }
               }
            }
         } else {
            this.a(☃, ☃xxxx, ☃, 6);
         }

         this.M = false;
         this.J = 0L;
      } else {
         if (this.t && this.G != ☃) {
            this.t = false;
            this.s.clear();
            this.H = true;
            return;
         }

         if (this.H) {
            this.H = false;
            return;
         }

         if (this.v != null && this.j.t.A) {
            if (☃ == 0 || ☃ == 1) {
               if (this.x == null && ☃ != this.v) {
                  this.x = this.v.d();
               }

               boolean ☃xxxxxx = xi.a(☃, this.x, false);
               if (☃xxxx != -1 && this.x != null && ☃xxxxxx) {
                  this.a(this.v, this.v.e, ☃, 0);
                  this.a(☃, ☃xxxx, 0, 0);
                  if (this.j.h.bi.p() != null) {
                     this.a(this.v, this.v.e, ☃, 0);
                     this.y = ☃ - ☃x;
                     this.z = ☃ - ☃xx;
                     this.A = this.v;
                     this.C = this.x;
                     this.B = ave.J();
                  } else {
                     this.C = null;
                  }
               } else if (this.x != null) {
                  this.y = ☃ - ☃x;
                  this.z = ☃ - ☃xx;
                  this.A = this.v;
                  this.C = this.x;
                  this.B = ave.J();
               }

               this.x = null;
               this.v = null;
            }
         } else if (this.t && !this.s.isEmpty()) {
            this.a(null, -999, xi.d(0, this.F), 5);

            for (yg ☃xxxxxx : this.s) {
               this.a(☃xxxxxx, ☃xxxxxx.e, xi.d(1, this.F), 5);
            }

            this.a(null, -999, xi.d(2, this.F), 5);
         } else if (this.j.h.bi.p() != null) {
            if (☃ == this.j.t.aj.i() + 100) {
               this.a(☃, ☃xxxx, ☃, 3);
            } else {
               boolean ☃xxxxxx = ☃xxxx != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
               if (☃xxxxxx) {
                  this.N = ☃ != null && ☃.e() ? ☃.d() : null;
               }

               this.a(☃, ☃xxxx, ☃, ☃xxxxxx ? 1 : 0);
            }
         }
      }

      if (this.j.h.bi.p() == null) {
         this.J = 0L;
      }

      this.t = false;
   }

   private boolean a(yg var1, int var2, int var3) {
      return this.c(☃.f, ☃.g, 16, 16, ☃, ☃);
   }

   protected boolean c(int var1, int var2, int var3, int var4, int var5, int var6) {
      int ☃ = this.i;
      int ☃x = this.r;
      ☃ -= ☃;
      ☃ -= ☃x;
      return ☃ >= ☃ - 1 && ☃ < ☃ + ☃ + 1 && ☃ >= ☃ - 1 && ☃ < ☃ + ☃ + 1;
   }

   protected void a(yg var1, int var2, int var3, int var4) {
      if (☃ != null) {
         ☃ = ☃.e;
      }

      this.j.c.a(this.h.d, ☃, ☃, ☃, this.j.h);
   }

   @Override
   protected void a(char var1, int var2) {
      if (☃ == 1 || ☃ == this.j.t.af.i()) {
         this.j.h.n();
      }

      this.b(☃);
      if (this.u != null && this.u.e()) {
         if (☃ == this.j.t.aj.i()) {
            this.a(this.u, this.u.e, 0, 3);
         } else if (☃ == this.j.t.ah.i()) {
            this.a(this.u, this.u.e, q() ? 1 : 0, 4);
         }
      }
   }

   protected boolean b(int var1) {
      if (this.j.h.bi.p() == null && this.u != null) {
         for (int ☃ = 0; ☃ < 9; ☃++) {
            if (☃ == this.j.t.aw[☃].i()) {
               this.a(this.u, this.u.e, ☃, 2);
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public void m() {
      if (this.j.h != null) {
         this.h.b(this.j.h);
      }
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public void e() {
      super.e();
      if (!this.j.h.ai() || this.j.h.I) {
         this.j.h.n();
      }
   }
}
