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
      this.g = snowman;
      this.h = snowman;
      this.a = snowman;
      this.f = snowman;
      this.i = snowman;
      this.j = snowman;
   }

   public void a(awg.b var1) {
      this.x = snowman;
   }

   public void a() {
      this.m++;
   }

   public void a(String var1) {
      if (this.y.apply(snowman)) {
         if (snowman.length() > this.l) {
            this.k = snowman.substring(0, this.l);
         } else {
            this.k = snowman;
         }

         this.f();
      }
   }

   public String b() {
      return this.k;
   }

   public String c() {
      int snowman = this.s < this.t ? this.s : this.t;
      int snowmanx = this.s < this.t ? this.t : this.s;
      return this.k.substring(snowman, snowmanx);
   }

   public void a(Predicate<String> var1) {
      this.y = snowman;
   }

   public void b(String var1) {
      String snowman = "";
      String snowmanx = f.a(snowman);
      int snowmanxx = this.s < this.t ? this.s : this.t;
      int snowmanxxx = this.s < this.t ? this.t : this.s;
      int snowmanxxxx = this.l - this.k.length() - (snowmanxx - snowmanxxx);
      int snowmanxxxxx = 0;
      if (this.k.length() > 0) {
         snowman = snowman + this.k.substring(0, snowmanxx);
      }

      if (snowmanxxxx < snowmanx.length()) {
         snowman = snowman + snowmanx.substring(0, snowmanxxxx);
         snowmanxxxxx = snowmanxxxx;
      } else {
         snowman = snowman + snowmanx;
         snowmanxxxxx = snowmanx.length();
      }

      if (this.k.length() > 0 && snowmanxxx < this.k.length()) {
         snowman = snowman + this.k.substring(snowmanxxx);
      }

      if (this.y.apply(snowman)) {
         this.k = snowman;
         this.d(snowmanxx - this.t + snowmanxxxxx);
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
            this.b(this.c(snowman) - this.s);
         }
      }
   }

   public void b(int var1) {
      if (this.k.length() != 0) {
         if (this.t != this.s) {
            this.b("");
         } else {
            boolean snowman = snowman < 0;
            int snowmanx = snowman ? this.s + snowman : this.s;
            int snowmanxx = snowman ? this.s : this.s + snowman;
            String snowmanxxx = "";
            if (snowmanx >= 0) {
               snowmanxxx = this.k.substring(0, snowmanx);
            }

            if (snowmanxx < this.k.length()) {
               snowmanxxx = snowmanxxx + this.k.substring(snowmanxx);
            }

            if (this.y.apply(snowmanxxx)) {
               this.k = snowmanxxx;
               if (snowman) {
                  this.d(snowman);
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
      return this.a(snowman, this.i());
   }

   public int a(int var1, int var2) {
      return this.a(snowman, snowman, true);
   }

   public int a(int var1, int var2, boolean var3) {
      int snowman = snowman;
      boolean snowmanx = snowman < 0;
      int snowmanxx = Math.abs(snowman);

      for (int snowmanxxx = 0; snowmanxxx < snowmanxx; snowmanxxx++) {
         if (!snowmanx) {
            int snowmanxxxx = this.k.length();
            snowman = this.k.indexOf(32, snowman);
            if (snowman == -1) {
               snowman = snowmanxxxx;
            } else {
               while (snowman && snowman < snowmanxxxx && this.k.charAt(snowman) == ' ') {
                  snowman++;
               }
            }
         } else {
            while (snowman && snowman > 0 && this.k.charAt(snowman - 1) == ' ') {
               snowman--;
            }

            while (snowman > 0 && this.k.charAt(snowman - 1) != ' ') {
               snowman--;
            }
         }
      }

      return snowman;
   }

   public void d(int var1) {
      this.e(this.t + snowman);
   }

   public void e(int var1) {
      this.s = snowman;
      int snowman = this.k.length();
      this.s = ns.a(this.s, 0, snowman);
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
      } else if (axu.g(snowman)) {
         this.f();
         this.i(0);
         return true;
      } else if (axu.f(snowman)) {
         axu.e(this.c());
         return true;
      } else if (axu.e(snowman)) {
         if (this.q) {
            this.b(axu.o());
         }

         return true;
      } else if (axu.d(snowman)) {
         axu.e(this.c());
         if (this.q) {
            this.b("");
         }

         return true;
      } else {
         switch (snowman) {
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
               if (f.a(snowman)) {
                  if (this.q) {
                     this.b(Character.toString(snowman));
                  }

                  return true;
               } else {
                  return false;
               }
         }
      }
   }

   public void a(int var1, int var2, int var3) {
      boolean snowman = snowman >= this.a && snowman < this.a + this.i && snowman >= this.f && snowman < this.f + this.j;
      if (this.o) {
         this.b(snowman);
      }

      if (this.p && snowman && snowman == 0) {
         int snowmanx = snowman - this.a;
         if (this.n) {
            snowmanx -= 4;
         }

         String snowmanxx = this.h.a(this.k.substring(this.r), this.p());
         this.e(this.h.a(snowmanxx, snowmanx).length() + this.r);
      }
   }

   public void g() {
      if (this.r()) {
         if (this.j()) {
            a(this.a - 1, this.f - 1, this.a + this.i + 1, this.f + this.j + 1, -6250336);
            a(this.a, this.f, this.a + this.i, this.f + this.j, -16777216);
         }

         int snowman = this.q ? this.u : this.v;
         int snowmanx = this.s - this.r;
         int snowmanxx = this.t - this.r;
         String snowmanxxx = this.h.a(this.k.substring(this.r), this.p());
         boolean snowmanxxxx = snowmanx >= 0 && snowmanx <= snowmanxxx.length();
         boolean snowmanxxxxx = this.p && this.m / 6 % 2 == 0 && snowmanxxxx;
         int snowmanxxxxxx = this.n ? this.a + 4 : this.a;
         int snowmanxxxxxxx = this.n ? this.f + (this.j - 8) / 2 : this.f;
         int snowmanxxxxxxxx = snowmanxxxxxx;
         if (snowmanxx > snowmanxxx.length()) {
            snowmanxx = snowmanxxx.length();
         }

         if (snowmanxxx.length() > 0) {
            String snowmanxxxxxxxxx = snowmanxxxx ? snowmanxxx.substring(0, snowmanx) : snowmanxxx;
            snowmanxxxxxxxx = this.h.a(snowmanxxxxxxxxx, (float)snowmanxxxxxx, (float)snowmanxxxxxxx, snowman);
         }

         boolean snowmanxxxxxxxxx = this.s < this.k.length() || this.k.length() >= this.h();
         int snowmanxxxxxxxxxx = snowmanxxxxxxxx;
         if (!snowmanxxxx) {
            snowmanxxxxxxxxxx = snowmanx > 0 ? snowmanxxxxxx + this.i : snowmanxxxxxx;
         } else if (snowmanxxxxxxxxx) {
            snowmanxxxxxxxxxx = snowmanxxxxxxxx - 1;
            snowmanxxxxxxxx--;
         }

         if (snowmanxxx.length() > 0 && snowmanxxxx && snowmanx < snowmanxxx.length()) {
            snowmanxxxxxxxx = this.h.a(snowmanxxx.substring(snowmanx), (float)snowmanxxxxxxxx, (float)snowmanxxxxxxx, snowman);
         }

         if (snowmanxxxxx) {
            if (snowmanxxxxxxxxx) {
               avp.a(snowmanxxxxxxxxxx, snowmanxxxxxxx - 1, snowmanxxxxxxxxxx + 1, snowmanxxxxxxx + 1 + this.h.a, -3092272);
            } else {
               this.h.a("_", (float)snowmanxxxxxxxxxx, (float)snowmanxxxxxxx, snowman);
            }
         }

         if (snowmanxx != snowmanx) {
            int snowmanxxxxxxxxxxx = snowmanxxxxxx + this.h.a(snowmanxxx.substring(0, snowmanxx));
            this.c(snowmanxxxxxxxxxx, snowmanxxxxxxx - 1, snowmanxxxxxxxxxxx - 1, snowmanxxxxxxx + 1 + this.h.a);
         }
      }
   }

   private void c(int var1, int var2, int var3, int var4) {
      if (snowman < snowman) {
         int snowman = snowman;
         snowman = snowman;
         snowman = snowman;
      }

      if (snowman < snowman) {
         int snowman = snowman;
         snowman = snowman;
         snowman = snowman;
      }

      if (snowman > this.a + this.i) {
         snowman = this.a + this.i;
      }

      if (snowman > this.a + this.i) {
         snowman = this.a + this.i;
      }

      bfx snowman = bfx.a();
      bfd snowmanx = snowman.c();
      bfl.c(0.0F, 0.0F, 255.0F, 255.0F);
      bfl.x();
      bfl.u();
      bfl.f(5387);
      snowmanx.a(7, bms.e);
      snowmanx.b((double)snowman, (double)snowman, 0.0).d();
      snowmanx.b((double)snowman, (double)snowman, 0.0).d();
      snowmanx.b((double)snowman, (double)snowman, 0.0).d();
      snowmanx.b((double)snowman, (double)snowman, 0.0).d();
      snowman.b();
      bfl.v();
      bfl.w();
   }

   public void f(int var1) {
      this.l = snowman;
      if (this.k.length() > snowman) {
         this.k = this.k.substring(0, snowman);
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
      this.n = snowman;
   }

   public void g(int var1) {
      this.u = snowman;
   }

   public void h(int var1) {
      this.v = snowman;
   }

   public void b(boolean var1) {
      if (snowman && !this.p) {
         this.m = 0;
      }

      this.p = snowman;
   }

   public boolean m() {
      return this.p;
   }

   public void c(boolean var1) {
      this.q = snowman;
   }

   public int o() {
      return this.t;
   }

   public int p() {
      return this.j() ? this.i - 8 : this.i;
   }

   public void i(int var1) {
      int snowman = this.k.length();
      if (snowman > snowman) {
         snowman = snowman;
      }

      if (snowman < 0) {
         snowman = 0;
      }

      this.t = snowman;
      if (this.h != null) {
         if (this.r > snowman) {
            this.r = snowman;
         }

         int snowmanx = this.p();
         String snowmanxx = this.h.a(this.k.substring(this.r), snowmanx);
         int snowmanxxx = snowmanxx.length() + this.r;
         if (snowman == this.r) {
            this.r = this.r - this.h.a(this.k, snowmanx, true).length();
         }

         if (snowman > snowmanxxx) {
            this.r += snowman - snowmanxxx;
         } else if (snowman <= this.r) {
            this.r = this.r - (this.r - snowman);
         }

         this.r = ns.a(this.r, 0, snowman);
      }
   }

   public void d(boolean var1) {
      this.o = snowman;
   }

   public boolean r() {
      return this.w;
   }

   public void e(boolean var1) {
      this.w = snowman;
   }
}
