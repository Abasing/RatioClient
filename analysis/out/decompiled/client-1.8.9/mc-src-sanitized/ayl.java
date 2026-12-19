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
      this.h = snowman;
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
      int snowman = this.i;
      int snowmanx = this.r;
      this.a(snowman, snowman, snowman);
      bfl.C();
      avc.a();
      bfl.f();
      bfl.i();
      super.a(snowman, snowman, snowman);
      avc.c();
      bfl.E();
      bfl.b((float)snowman, (float)snowmanx, 0.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.B();
      this.u = null;
      int snowmanxx = 240;
      int snowmanxxx = 240;
      bqs.a(bqs.r, snowmanxx / 1.0F, snowmanxxx / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);

      for (int snowmanxxxx = 0; snowmanxxxx < this.h.c.size(); snowmanxxxx++) {
         yg snowmanxxxxx = this.h.c.get(snowmanxxxx);
         this.a(snowmanxxxxx);
         if (this.a(snowmanxxxxx, snowman, snowman) && snowmanxxxxx.b()) {
            this.u = snowmanxxxxx;
            bfl.f();
            bfl.i();
            int snowmanxxxxxx = snowmanxxxxx.f;
            int snowmanxxxxxxx = snowmanxxxxx.g;
            bfl.a(true, true, true, false);
            this.a(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxx + 16, snowmanxxxxxxx + 16, -2130706433, -2130706433);
            bfl.a(true, true, true, true);
            bfl.e();
            bfl.j();
         }
      }

      avc.a();
      this.b(snowman, snowman);
      avc.c();
      wm snowmanxxxxx = this.j.h.bi;
      zx snowmanxxxxxx = this.x == null ? snowmanxxxxx.p() : this.x;
      if (snowmanxxxxxx != null) {
         int snowmanxxxxxxx = 8;
         int snowmanxxxxxxxx = this.x == null ? 8 : 16;
         String snowmanxxxxxxxxx = null;
         if (this.x != null && this.w) {
            snowmanxxxxxx = snowmanxxxxxx.k();
            snowmanxxxxxx.b = ns.f(snowmanxxxxxx.b / 2.0F);
         } else if (this.t && this.s.size() > 1) {
            snowmanxxxxxx = snowmanxxxxxx.k();
            snowmanxxxxxx.b = this.I;
            if (snowmanxxxxxx.b == 0) {
               snowmanxxxxxxxxx = "" + a.o + "0";
            }
         }

         this.a(snowmanxxxxxx, snowman - snowman - snowmanxxxxxxx, snowman - snowmanx - snowmanxxxxxxxx, snowmanxxxxxxxxx);
      }

      if (this.C != null) {
         float snowmanxxxxxxx = (float)(ave.J() - this.B) / 100.0F;
         if (snowmanxxxxxxx >= 1.0F) {
            snowmanxxxxxxx = 1.0F;
            this.C = null;
         }

         int snowmanxxxxxxxx = this.A.f - this.y;
         int snowmanxxxxxxxxx = this.A.g - this.z;
         int snowmanxxxxxxxxxx = this.y + (int)(snowmanxxxxxxxx * snowmanxxxxxxx);
         int snowmanxxxxxxxxxxx = this.z + (int)(snowmanxxxxxxxxx * snowmanxxxxxxx);
         this.a(this.C, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxx, null);
      }

      bfl.F();
      if (snowmanxxxxx.p() == null && this.u != null && this.u.e()) {
         zx snowmanxxxxxxx = this.u.d();
         this.a(snowmanxxxxxxx, snowman, snowman);
      }

      bfl.e();
      bfl.j();
      avc.b();
   }

   private void a(zx var1, int var2, int var3, String var4) {
      bfl.b(0.0F, 0.0F, 32.0F);
      this.e = 200.0F;
      this.k.a = 200.0F;
      this.k.b(snowman, snowman, snowman);
      this.k.a(this.q, snowman, snowman, snowman - (this.x == null ? 0 : 8), snowman);
      this.e = 0.0F;
      this.k.a = 0.0F;
   }

   protected void b(int var1, int var2) {
   }

   protected abstract void a(float var1, int var2, int var3);

   private void a(yg var1) {
      int snowman = snowman.f;
      int snowmanx = snowman.g;
      zx snowmanxx = snowman.d();
      boolean snowmanxxx = false;
      boolean snowmanxxxx = snowman == this.v && this.x != null && !this.w;
      zx snowmanxxxxx = this.j.h.bi.p();
      String snowmanxxxxxx = null;
      if (snowman == this.v && this.x != null && this.w && snowmanxx != null) {
         snowmanxx = snowmanxx.k();
         snowmanxx.b /= 2;
      } else if (this.t && this.s.contains(snowman) && snowmanxxxxx != null) {
         if (this.s.size() == 1) {
            return;
         }

         if (xi.a(snowman, snowmanxxxxx, true) && this.h.b(snowman)) {
            snowmanxx = snowmanxxxxx.k();
            snowmanxxx = true;
            xi.a(this.s, this.F, snowmanxx, snowman.d() == null ? 0 : snowman.d().b);
            if (snowmanxx.b > snowmanxx.c()) {
               snowmanxxxxxx = a.o + "" + snowmanxx.c();
               snowmanxx.b = snowmanxx.c();
            }

            if (snowmanxx.b > snowman.b(snowmanxx)) {
               snowmanxxxxxx = a.o + "" + snowman.b(snowmanxx);
               snowmanxx.b = snowman.b(snowmanxx);
            }
         } else {
            this.s.remove(snowman);
            this.a();
         }
      }

      this.e = 100.0F;
      this.k.a = 100.0F;
      if (snowmanxx == null) {
         String snowmanxxxxxxx = snowman.c();
         if (snowmanxxxxxxx != null) {
            bmi snowmanxxxxxxxx = this.j.T().a(snowmanxxxxxxx);
            bfl.f();
            this.j.P().a(bmh.g);
            this.a(snowman, snowmanx, snowmanxxxxxxxx, 16, 16);
            bfl.e();
            snowmanxxxx = true;
         }
      }

      if (!snowmanxxxx) {
         if (snowmanxxx) {
            a(snowman, snowmanx, snowman + 16, snowmanx + 16, -2130706433);
         }

         bfl.j();
         this.k.b(snowmanxx, snowman, snowmanx);
         this.k.a(this.q, snowmanxx, snowman, snowmanx, snowmanxxxxxx);
      }

      this.k.a = 0.0F;
      this.e = 0.0F;
   }

   private void a() {
      zx snowman = this.j.h.bi.p();
      if (snowman != null && this.t) {
         this.I = snowman.b;

         for (yg snowmanx : this.s) {
            zx snowmanxx = snowman.k();
            int snowmanxxx = snowmanx.d() == null ? 0 : snowmanx.d().b;
            xi.a(this.s, this.F, snowmanxx, snowmanxxx);
            if (snowmanxx.b > snowmanxx.c()) {
               snowmanxx.b = snowmanxx.c();
            }

            if (snowmanxx.b > snowmanx.b(snowmanxx)) {
               snowmanxx.b = snowmanx.b(snowmanxx);
            }

            this.I = this.I - (snowmanxx.b - snowmanxxx);
         }
      }
   }

   private yg c(int var1, int var2) {
      for (int snowman = 0; snowman < this.h.c.size(); snowman++) {
         yg snowmanx = this.h.c.get(snowman);
         if (this.a(snowmanx, snowman, snowman)) {
            return snowmanx;
         }
      }

      return null;
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      super.a(snowman, snowman, snowman);
      boolean snowman = snowman == this.j.t.aj.i() + 100;
      yg snowmanx = this.c(snowman, snowman);
      long snowmanxx = ave.J();
      this.M = this.K == snowmanx && snowmanxx - this.J < 250L && this.L == snowman;
      this.H = false;
      if (snowman == 0 || snowman == 1 || snowman) {
         int snowmanxxx = this.i;
         int snowmanxxxx = this.r;
         boolean snowmanxxxxx = snowman < snowmanxxx || snowman < snowmanxxxx || snowman >= snowmanxxx + this.f || snowman >= snowmanxxxx + this.g;
         int snowmanxxxxxx = -1;
         if (snowmanx != null) {
            snowmanxxxxxx = snowmanx.e;
         }

         if (snowmanxxxxx) {
            snowmanxxxxxx = -999;
         }

         if (this.j.t.A && snowmanxxxxx && this.j.h.bi.p() == null) {
            this.j.a(null);
            return;
         }

         if (snowmanxxxxxx != -1) {
            if (this.j.t.A) {
               if (snowmanx != null && snowmanx.e()) {
                  this.v = snowmanx;
                  this.x = null;
                  this.w = snowman == 1;
               } else {
                  this.v = null;
               }
            } else if (!this.t) {
               if (this.j.h.bi.p() == null) {
                  if (snowman == this.j.t.aj.i() + 100) {
                     this.a(snowmanx, snowmanxxxxxx, snowman, 3);
                  } else {
                     boolean snowmanxxxxxxx = snowmanxxxxxx != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
                     int snowmanxxxxxxxx = 0;
                     if (snowmanxxxxxxx) {
                        this.N = snowmanx != null && snowmanx.e() ? snowmanx.d() : null;
                        snowmanxxxxxxxx = 1;
                     } else if (snowmanxxxxxx == -999) {
                        snowmanxxxxxxxx = 4;
                     }

                     this.a(snowmanx, snowmanxxxxxx, snowman, snowmanxxxxxxxx);
                  }

                  this.H = true;
               } else {
                  this.t = true;
                  this.G = snowman;
                  this.s.clear();
                  if (snowman == 0) {
                     this.F = 0;
                  } else if (snowman == 1) {
                     this.F = 1;
                  } else if (snowman == this.j.t.aj.i() + 100) {
                     this.F = 2;
                  }
               }
            }
         }
      }

      this.K = snowmanx;
      this.J = snowmanxx;
      this.L = snowman;
   }

   @Override
   protected void a(int var1, int var2, int var3, long var4) {
      yg snowman = this.c(snowman, snowman);
      zx snowmanx = this.j.h.bi.p();
      if (this.v != null && this.j.t.A) {
         if (snowman == 0 || snowman == 1) {
            if (this.x == null) {
               if (snowman != this.v && this.v.d() != null) {
                  this.x = this.v.d().k();
               }
            } else if (this.x.b > 1 && snowman != null && xi.a(snowman, this.x, false)) {
               long snowmanxx = ave.J();
               if (this.D == snowman) {
                  if (snowmanxx - this.E > 500L) {
                     this.a(this.v, this.v.e, 0, 0);
                     this.a(snowman, snowman.e, 1, 0);
                     this.a(this.v, this.v.e, 0, 0);
                     this.E = snowmanxx + 750L;
                     this.x.b--;
                  }
               } else {
                  this.D = snowman;
                  this.E = snowmanxx;
               }
            }
         }
      } else if (this.t && snowman != null && snowmanx != null && snowmanx.b > this.s.size() && xi.a(snowman, snowmanx, true) && snowman.a(snowmanx) && this.h.b(snowman)) {
         this.s.add(snowman);
         this.a();
      }
   }

   @Override
   protected void b(int var1, int var2, int var3) {
      yg snowman = this.c(snowman, snowman);
      int snowmanx = this.i;
      int snowmanxx = this.r;
      boolean snowmanxxx = snowman < snowmanx || snowman < snowmanxx || snowman >= snowmanx + this.f || snowman >= snowmanxx + this.g;
      int snowmanxxxx = -1;
      if (snowman != null) {
         snowmanxxxx = snowman.e;
      }

      if (snowmanxxx) {
         snowmanxxxx = -999;
      }

      if (this.M && snowman != null && snowman == 0 && this.h.a(null, snowman)) {
         if (r()) {
            if (snowman != null && snowman.d != null && this.N != null) {
               for (yg snowmanxxxxx : this.h.c) {
                  if (snowmanxxxxx != null && snowmanxxxxx.a(this.j.h) && snowmanxxxxx.e() && snowmanxxxxx.d == snowman.d && xi.a(snowmanxxxxx, this.N, true)) {
                     this.a(snowmanxxxxx, snowmanxxxxx.e, snowman, 1);
                  }
               }
            }
         } else {
            this.a(snowman, snowmanxxxx, snowman, 6);
         }

         this.M = false;
         this.J = 0L;
      } else {
         if (this.t && this.G != snowman) {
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
            if (snowman == 0 || snowman == 1) {
               if (this.x == null && snowman != this.v) {
                  this.x = this.v.d();
               }

               boolean snowmanxxxxxx = xi.a(snowman, this.x, false);
               if (snowmanxxxx != -1 && this.x != null && snowmanxxxxxx) {
                  this.a(this.v, this.v.e, snowman, 0);
                  this.a(snowman, snowmanxxxx, 0, 0);
                  if (this.j.h.bi.p() != null) {
                     this.a(this.v, this.v.e, snowman, 0);
                     this.y = snowman - snowmanx;
                     this.z = snowman - snowmanxx;
                     this.A = this.v;
                     this.C = this.x;
                     this.B = ave.J();
                  } else {
                     this.C = null;
                  }
               } else if (this.x != null) {
                  this.y = snowman - snowmanx;
                  this.z = snowman - snowmanxx;
                  this.A = this.v;
                  this.C = this.x;
                  this.B = ave.J();
               }

               this.x = null;
               this.v = null;
            }
         } else if (this.t && !this.s.isEmpty()) {
            this.a(null, -999, xi.d(0, this.F), 5);

            for (yg snowmanxxxxxx : this.s) {
               this.a(snowmanxxxxxx, snowmanxxxxxx.e, xi.d(1, this.F), 5);
            }

            this.a(null, -999, xi.d(2, this.F), 5);
         } else if (this.j.h.bi.p() != null) {
            if (snowman == this.j.t.aj.i() + 100) {
               this.a(snowman, snowmanxxxx, snowman, 3);
            } else {
               boolean snowmanxxxxxx = snowmanxxxx != -999 && (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54));
               if (snowmanxxxxxx) {
                  this.N = snowman != null && snowman.e() ? snowman.d() : null;
               }

               this.a(snowman, snowmanxxxx, snowman, snowmanxxxxxx ? 1 : 0);
            }
         }
      }

      if (this.j.h.bi.p() == null) {
         this.J = 0L;
      }

      this.t = false;
   }

   private boolean a(yg var1, int var2, int var3) {
      return this.c(snowman.f, snowman.g, 16, 16, snowman, snowman);
   }

   protected boolean c(int var1, int var2, int var3, int var4, int var5, int var6) {
      int snowman = this.i;
      int snowmanx = this.r;
      snowman -= snowman;
      snowman -= snowmanx;
      return snowman >= snowman - 1 && snowman < snowman + snowman + 1 && snowman >= snowman - 1 && snowman < snowman + snowman + 1;
   }

   protected void a(yg var1, int var2, int var3, int var4) {
      if (snowman != null) {
         snowman = snowman.e;
      }

      this.j.c.a(this.h.d, snowman, snowman, snowman, this.j.h);
   }

   @Override
   protected void a(char var1, int var2) {
      if (snowman == 1 || snowman == this.j.t.af.i()) {
         this.j.h.n();
      }

      this.b(snowman);
      if (this.u != null && this.u.e()) {
         if (snowman == this.j.t.aj.i()) {
            this.a(this.u, this.u.e, 0, 3);
         } else if (snowman == this.j.t.ah.i()) {
            this.a(this.u, this.u.e, q() ? 1 : 0, 4);
         }
      }
   }

   protected boolean b(int var1) {
      if (this.j.h.bi.p() == null && this.u != null) {
         for (int snowman = 0; snowman < 9; snowman++) {
            if (snowman == this.j.t.aw[snowman].i()) {
               this.a(this.u, this.u.e, snowman, 2);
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
