import com.google.common.base.Predicate;
import com.google.common.base.Predicates;

public class avw extends avp {
   private final int g;
   private final avn h;
   public int a;
   public int f;
   private final int i;
   private final int j;
   private String k = "";
   private int l = 32;
   private int m;
   private boolean n = true;
   private boolean o = true;
   private boolean p;
   private boolean q = true;
   private int r;
   private int s;
   private int t;
   private int u = 14737632;
   private int v = 7368816;
   private boolean w = true;
   private awg.b x;
   private Predicate<String> y = Predicates.alwaysTrue();

   public avw(int var1, avn var2, int var3, int var4, int var5, int var6) {
      this.g = ☃;
      this.h = ☃;
      this.a = ☃;
      this.f = ☃;
      this.i = ☃;
      this.j = ☃;
   }

   public void a(awg.b var1) {
      this.x = ☃;
   }

   public void a() {
      this.m++;
   }

   public void a(String var1) {
      if (this.y.apply(☃)) {
         if (☃.length() > this.l) {
            this.k = ☃.substring(0, this.l);
         } else {
            this.k = ☃;
         }

         this.f();
      }
   }

   public String b() {
      return this.k;
   }

   public String c() {
      int ☃ = this.s < this.t ? this.s : this.t;
      int ☃x = this.s < this.t ? this.t : this.s;
      return this.k.substring(☃, ☃x);
   }

   public void a(Predicate<String> var1) {
      this.y = ☃;
   }

   public void b(String var1) {
      String ☃ = "";
      String ☃x = f.a(☃);
      int ☃xx = this.s < this.t ? this.s : this.t;
      int ☃xxx = this.s < this.t ? this.t : this.s;
      int ☃xxxx = this.l - this.k.length() - (☃xx - ☃xxx);
      int ☃xxxxx = 0;
      if (this.k.length() > 0) {
         ☃ = ☃ + this.k.substring(0, ☃xx);
      }

      if (☃xxxx < ☃x.length()) {
         ☃ = ☃ + ☃x.substring(0, ☃xxxx);
         ☃xxxxx = ☃xxxx;
      } else {
         ☃ = ☃ + ☃x;
         ☃xxxxx = ☃x.length();
      }

      if (this.k.length() > 0 && ☃xxx < this.k.length()) {
         ☃ = ☃ + this.k.substring(☃xxx);
      }

      if (this.y.apply(☃)) {
         this.k = ☃;
         this.d(☃xx - this.t + ☃xxxxx);
         if (this.x != null) {
            this.x.a(this.g, this.k);
         }
      }
   }

   public void a(int var1) {
      if (this.k.length() != 0) {
         if (this.t != this.s) {
            this.b("");
         } else {
            this.b(this.c(☃) - this.s);
         }
      }
   }

   public void b(int var1) {
      if (this.k.length() != 0) {
         if (this.t != this.s) {
            this.b("");
         } else {
            boolean ☃ = ☃ < 0;
            int ☃x = ☃ ? this.s + ☃ : this.s;
            int ☃xx = ☃ ? this.s : this.s + ☃;
            String ☃xxx = "";
            if (☃x >= 0) {
               ☃xxx = this.k.substring(0, ☃x);
            }

            if (☃xx < this.k.length()) {
               ☃xxx = ☃xxx + this.k.substring(☃xx);
            }

            if (this.y.apply(☃xxx)) {
               this.k = ☃xxx;
               if (☃) {
                  this.d(☃);
               }

               if (this.x != null) {
                  this.x.a(this.g, this.k);
               }
            }
         }
      }
   }

   public int d() {
      return this.g;
   }

   public int c(int var1) {
      return this.a(☃, this.i());
   }

   public int a(int var1, int var2) {
      return this.a(☃, ☃, true);
   }

   public int a(int var1, int var2, boolean var3) {
      int ☃ = ☃;
      boolean ☃x = ☃ < 0;
      int ☃xx = Math.abs(☃);

      for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
         if (!☃x) {
            int ☃xxxx = this.k.length();
            ☃ = this.k.indexOf(32, ☃);
            if (☃ == -1) {
               ☃ = ☃xxxx;
            } else {
               while (☃ && ☃ < ☃xxxx && this.k.charAt(☃) == ' ') {
                  ☃++;
               }
            }
         } else {
            while (☃ && ☃ > 0 && this.k.charAt(☃ - 1) == ' ') {
               ☃--;
            }

            while (☃ > 0 && this.k.charAt(☃ - 1) != ' ') {
               ☃--;
            }
         }
      }

      return ☃;
   }

   public void d(int var1) {
      this.e(this.t + ☃);
   }

   public void e(int var1) {
      this.s = ☃;
      int ☃ = this.k.length();
      this.s = ns.a(this.s, 0, ☃);
      this.i(this.s);
   }

   public void e() {
      this.e(0);
   }

   public void f() {
      this.e(this.k.length());
   }

   public boolean a(char var1, int var2) {
      if (!this.p) {
         return false;
      } else if (axu.g(☃)) {
         this.f();
         this.i(0);
         return true;
      } else if (axu.f(☃)) {
         axu.e(this.c());
         return true;
      } else if (axu.e(☃)) {
         if (this.q) {
            this.b(axu.o());
         }

         return true;
      } else if (axu.d(☃)) {
         axu.e(this.c());
         if (this.q) {
            this.b("");
         }

         return true;
      } else {
         switch (☃) {
            case 14:
               if (axu.q()) {
                  if (this.q) {
                     this.a(-1);
                  }
               } else if (this.q) {
                  this.b(-1);
               }

               return true;
            case 199:
               if (axu.r()) {
                  this.i(0);
               } else {
                  this.e();
               }

               return true;
            case 203:
               if (axu.r()) {
                  if (axu.q()) {
                     this.i(this.a(-1, this.o()));
                  } else {
                     this.i(this.o() - 1);
                  }
               } else if (axu.q()) {
                  this.e(this.c(-1));
               } else {
                  this.d(-1);
               }

               return true;
            case 205:
               if (axu.r()) {
                  if (axu.q()) {
                     this.i(this.a(1, this.o()));
                  } else {
                     this.i(this.o() + 1);
                  }
               } else if (axu.q()) {
                  this.e(this.c(1));
               } else {
                  this.d(1);
               }

               return true;
            case 207:
               if (axu.r()) {
                  this.i(this.k.length());
               } else {
                  this.f();
               }

               return true;
            case 211:
               if (axu.q()) {
                  if (this.q) {
                     this.a(1);
                  }
               } else if (this.q) {
                  this.b(1);
               }

               return true;
            default:
               if (f.a(☃)) {
                  if (this.q) {
                     this.b(Character.toString(☃));
                  }

                  return true;
               } else {
                  return false;
               }
         }
      }
   }

   public void a(int var1, int var2, int var3) {
      boolean ☃ = ☃ >= this.a && ☃ < this.a + this.i && ☃ >= this.f && ☃ < this.f + this.j;
      if (this.o) {
         this.b(☃);
      }

      if (this.p && ☃ && ☃ == 0) {
         int ☃x = ☃ - this.a;
         if (this.n) {
            ☃x -= 4;
         }

         String ☃xx = this.h.a(this.k.substring(this.r), this.p());
         this.e(this.h.a(☃xx, ☃x).length() + this.r);
      }
   }

   public void g() {
      if (this.r()) {
         if (this.j()) {
            a(this.a - 1, this.f - 1, this.a + this.i + 1, this.f + this.j + 1, -6250336);
            a(this.a, this.f, this.a + this.i, this.f + this.j, -16777216);
         }

         int ☃ = this.q ? this.u : this.v;
         int ☃x = this.s - this.r;
         int ☃xx = this.t - this.r;
         String ☃xxx = this.h.a(this.k.substring(this.r), this.p());
         boolean ☃xxxx = ☃x >= 0 && ☃x <= ☃xxx.length();
         boolean ☃xxxxx = this.p && this.m / 6 % 2 == 0 && ☃xxxx;
         int ☃xxxxxx = this.n ? this.a + 4 : this.a;
         int ☃xxxxxxx = this.n ? this.f + (this.j - 8) / 2 : this.f;
         int ☃xxxxxxxx = ☃xxxxxx;
         if (☃xx > ☃xxx.length()) {
            ☃xx = ☃xxx.length();
         }

         if (☃xxx.length() > 0) {
            String ☃xxxxxxxxx = ☃xxxx ? ☃xxx.substring(0, ☃x) : ☃xxx;
            ☃xxxxxxxx = this.h.a(☃xxxxxxxxx, (float)☃xxxxxx, (float)☃xxxxxxx, ☃);
         }

         boolean ☃xxxxxxxxx = this.s < this.k.length() || this.k.length() >= this.h();
         int ☃xxxxxxxxxx = ☃xxxxxxxx;
         if (!☃xxxx) {
            ☃xxxxxxxxxx = ☃x > 0 ? ☃xxxxxx + this.i : ☃xxxxxx;
         } else if (☃xxxxxxxxx) {
            ☃xxxxxxxxxx = ☃xxxxxxxx - 1;
            ☃xxxxxxxx--;
         }

         if (☃xxx.length() > 0 && ☃xxxx && ☃x < ☃xxx.length()) {
            ☃xxxxxxxx = this.h.a(☃xxx.substring(☃x), (float)☃xxxxxxxx, (float)☃xxxxxxx, ☃);
         }

         if (☃xxxxx) {
            if (☃xxxxxxxxx) {
               avp.a(☃xxxxxxxxxx, ☃xxxxxxx - 1, ☃xxxxxxxxxx + 1, ☃xxxxxxx + 1 + this.h.a, -3092272);
            } else {
               this.h.a("_", (float)☃xxxxxxxxxx, (float)☃xxxxxxx, ☃);
            }
         }

         if (☃xx != ☃x) {
            int ☃xxxxxxxxxxx = ☃xxxxxx + this.h.a(☃xxx.substring(0, ☃xx));
            this.c(☃xxxxxxxxxx, ☃xxxxxxx - 1, ☃xxxxxxxxxxx - 1, ☃xxxxxxx + 1 + this.h.a);
         }
      }
   }

   private void c(int var1, int var2, int var3, int var4) {
      if (☃ < ☃) {
         int ☃ = ☃;
         ☃ = ☃;
         ☃ = ☃;
      }

      if (☃ < ☃) {
         int ☃ = ☃;
         ☃ = ☃;
         ☃ = ☃;
      }

      if (☃ > this.a + this.i) {
         ☃ = this.a + this.i;
      }

      if (☃ > this.a + this.i) {
         ☃ = this.a + this.i;
      }

      bfx ☃ = bfx.a();
      bfd ☃x = ☃.c();
      bfl.c(0.0F, 0.0F, 255.0F, 255.0F);
      bfl.x();
      bfl.u();
      bfl.f(5387);
      ☃x.a(7, bms.e);
      ☃x.b((double)☃, (double)☃, 0.0).d();
      ☃x.b((double)☃, (double)☃, 0.0).d();
      ☃x.b((double)☃, (double)☃, 0.0).d();
      ☃x.b((double)☃, (double)☃, 0.0).d();
      ☃.b();
      bfl.v();
      bfl.w();
   }

   public void f(int var1) {
      this.l = ☃;
      if (this.k.length() > ☃) {
         this.k = this.k.substring(0, ☃);
      }
   }

   public int h() {
      return this.l;
   }

   public int i() {
      return this.s;
   }

   public boolean j() {
      return this.n;
   }

   public void a(boolean var1) {
      this.n = ☃;
   }

   public void g(int var1) {
      this.u = ☃;
   }

   public void h(int var1) {
      this.v = ☃;
   }

   public void b(boolean var1) {
      if (☃ && !this.p) {
         this.m = 0;
      }

      this.p = ☃;
   }

   public boolean m() {
      return this.p;
   }

   public void c(boolean var1) {
      this.q = ☃;
   }

   public int o() {
      return this.t;
   }

   public int p() {
      return this.j() ? this.i - 8 : this.i;
   }

   public void i(int var1) {
      int ☃ = this.k.length();
      if (☃ > ☃) {
         ☃ = ☃;
      }

      if (☃ < 0) {
         ☃ = 0;
      }

      this.t = ☃;
      if (this.h != null) {
         if (this.r > ☃) {
            this.r = ☃;
         }

         int ☃x = this.p();
         String ☃xx = this.h.a(this.k.substring(this.r), ☃x);
         int ☃xxx = ☃xx.length() + this.r;
         if (☃ == this.r) {
            this.r = this.r - this.h.a(this.k, ☃x, true).length();
         }

         if (☃ > ☃xxx) {
            this.r += ☃ - ☃xxx;
         } else if (☃ <= this.r) {
            this.r = this.r - (this.r - ☃);
         }

         this.r = ns.a(this.r, 0, ☃);
      }
   }

   public void d(boolean var1) {
      this.o = ☃;
   }

   public boolean r() {
      return this.w;
   }

   public void e(boolean var1) {
      this.w = ☃;
   }
}
