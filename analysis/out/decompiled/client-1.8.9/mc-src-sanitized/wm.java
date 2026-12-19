import java.util.concurrent.Callable;

public class wm implements og {
   public zx[] a = new zx[36];
   public zx[] b = new zx[4];
   public int c;
   public wn d;
   private zx f;
   public boolean e;

   public wm(wn var1) {
      this.d = snowman;
   }

   public zx h() {
      return this.c < 9 && this.c >= 0 ? this.a[this.c] : null;
   }

   public static int i() {
      return 9;
   }

   private int c(zw var1) {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         if (this.a[snowman] != null && this.a[snowman].b() == snowman) {
            return snowman;
         }
      }

      return -1;
   }

   private int a(zw var1, int var2) {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         if (this.a[snowman] != null && this.a[snowman].b() == snowman && this.a[snowman].i() == snowman) {
            return snowman;
         }
      }

      return -1;
   }

   private int d(zx var1) {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         if (this.a[snowman] != null
            && this.a[snowman].b() == snowman.b()
            && this.a[snowman].d()
            && this.a[snowman].b < this.a[snowman].c()
            && this.a[snowman].b < this.q_()
            && (!this.a[snowman].f() || this.a[snowman].i() == snowman.i())
            && zx.a(this.a[snowman], snowman)) {
            return snowman;
         }
      }

      return -1;
   }

   public int j() {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         if (this.a[snowman] == null) {
            return snowman;
         }
      }

      return -1;
   }

   public void a(zw var1, int var2, boolean var3, boolean var4) {
      zx snowman = this.h();
      int snowmanx = snowman ? this.a(snowman, snowman) : this.c(snowman);
      if (snowmanx >= 0 && snowmanx < 9) {
         this.c = snowmanx;
      } else if (snowman && snowman != null) {
         int snowmanxx = this.j();
         if (snowmanxx >= 0 && snowmanxx < 9) {
            this.c = snowmanxx;
         }

         if (snowman == null || !snowman.v() || this.a(snowman.b(), snowman.h()) != this.c) {
            int snowmanxxx = this.a(snowman, snowman);
            int snowmanxxxx;
            if (snowmanxxx >= 0) {
               snowmanxxxx = this.a[snowmanxxx].b;
               this.a[snowmanxxx] = this.a[this.c];
            } else {
               snowmanxxxx = 1;
            }

            this.a[this.c] = new zx(snowman, snowmanxxxx, snowman);
         }
      }
   }

   public void d(int var1) {
      if (snowman > 0) {
         snowman = 1;
      }

      if (snowman < 0) {
         snowman = -1;
      }

      this.c -= snowman;

      while (this.c < 0) {
         this.c += 9;
      }

      while (this.c >= 9) {
         this.c -= 9;
      }
   }

   public int a(zw var1, int var2, int var3, dn var4) {
      int snowman = 0;

      for (int snowmanx = 0; snowmanx < this.a.length; snowmanx++) {
         zx snowmanxx = this.a[snowmanx];
         if (snowmanxx != null && (snowman == null || snowmanxx.b() == snowman) && (snowman <= -1 || snowmanxx.i() == snowman) && (snowman == null || dy.a(snowman, snowmanxx.o(), true))) {
            int snowmanxxx = snowman <= 0 ? snowmanxx.b : Math.min(snowman - snowman, snowmanxx.b);
            snowman += snowmanxxx;
            if (snowman != 0) {
               this.a[snowmanx].b -= snowmanxxx;
               if (this.a[snowmanx].b == 0) {
                  this.a[snowmanx] = null;
               }

               if (snowman > 0 && snowman >= snowman) {
                  return snowman;
               }
            }
         }
      }

      for (int snowmanxx = 0; snowmanxx < this.b.length; snowmanxx++) {
         zx snowmanxxx = this.b[snowmanxx];
         if (snowmanxxx != null && (snowman == null || snowmanxxx.b() == snowman) && (snowman <= -1 || snowmanxxx.i() == snowman) && (snowman == null || dy.a(snowman, snowmanxxx.o(), false))) {
            int snowmanxxxx = snowman <= 0 ? snowmanxxx.b : Math.min(snowman - snowman, snowmanxxx.b);
            snowman += snowmanxxxx;
            if (snowman != 0) {
               this.b[snowmanxx].b -= snowmanxxxx;
               if (this.b[snowmanxx].b == 0) {
                  this.b[snowmanxx] = null;
               }

               if (snowman > 0 && snowman >= snowman) {
                  return snowman;
               }
            }
         }
      }

      if (this.f != null) {
         if (snowman != null && this.f.b() != snowman) {
            return snowman;
         }

         if (snowman > -1 && this.f.i() != snowman) {
            return snowman;
         }

         if (snowman != null && !dy.a(snowman, this.f.o(), false)) {
            return snowman;
         }

         int snowmanxxx = snowman <= 0 ? this.f.b : Math.min(snowman - snowman, this.f.b);
         snowman += snowmanxxx;
         if (snowman != 0) {
            this.f.b -= snowmanxxx;
            if (this.f.b == 0) {
               this.f = null;
            }

            if (snowman > 0 && snowman >= snowman) {
               return snowman;
            }
         }
      }

      return snowman;
   }

   private int e(zx var1) {
      zw snowman = snowman.b();
      int snowmanx = snowman.b;
      int snowmanxx = this.d(snowman);
      if (snowmanxx < 0) {
         snowmanxx = this.j();
      }

      if (snowmanxx < 0) {
         return snowmanx;
      } else {
         if (this.a[snowmanxx] == null) {
            this.a[snowmanxx] = new zx(snowman, 0, snowman.i());
            if (snowman.n()) {
               this.a[snowmanxx].d((dn)snowman.o().b());
            }
         }

         int snowmanxxx = snowmanx;
         if (snowmanx > this.a[snowmanxx].c() - this.a[snowmanxx].b) {
            snowmanxxx = this.a[snowmanxx].c() - this.a[snowmanxx].b;
         }

         if (snowmanxxx > this.q_() - this.a[snowmanxx].b) {
            snowmanxxx = this.q_() - this.a[snowmanxx].b;
         }

         if (snowmanxxx == 0) {
            return snowmanx;
         } else {
            snowmanx -= snowmanxxx;
            this.a[snowmanxx].b += snowmanxxx;
            this.a[snowmanxx].c = 5;
            return snowmanx;
         }
      }
   }

   public void k() {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         if (this.a[snowman] != null) {
            this.a[snowman].a(this.d.o, this.d, snowman, this.c == snowman);
         }
      }
   }

   public boolean a(zw var1) {
      int snowman = this.c(snowman);
      if (snowman < 0) {
         return false;
      } else {
         if (--this.a[snowman].b <= 0) {
            this.a[snowman] = null;
         }

         return true;
      }
   }

   public boolean b(zw var1) {
      int snowman = this.c(snowman);
      return snowman >= 0;
   }

   public boolean a(final zx var1) {
      if (snowman != null && snowman.b != 0 && snowman.b() != null) {
         try {
            if (snowman.g()) {
               int snowman = this.j();
               if (snowman >= 0) {
                  this.a[snowman] = zx.b(snowman);
                  this.a[snowman].c = 5;
                  snowman.b = 0;
                  return true;
               } else if (this.d.bA.d) {
                  snowman.b = 0;
                  return true;
               } else {
                  return false;
               }
            } else {
               int snowman;
               do {
                  snowman = snowman.b;
                  snowman.b = this.e(snowman);
               } while (snowman.b > 0 && snowman.b < snowman);

               if (snowman.b == snowman && this.d.bA.d) {
                  snowman.b = 0;
                  return true;
               } else {
                  return snowman.b < snowman;
               }
            }
         } catch (Throwable var5) {
            b snowmanx = b.a(var5, "Adding item to inventory");
            c snowmanxx = snowmanx.a("Item being added");
            snowmanxx.a("Item ID", zw.b(snowman.b()));
            snowmanxx.a("Item data", snowman.i());
            snowmanxx.a("Item name", new Callable<String>() {
               public String a() throws Exception {
                  return snowman.q();
               }
            });
            throw new e(snowmanx);
         }
      } else {
         return false;
      }
   }

   @Override
   public zx a(int var1, int var2) {
      zx[] snowman = this.a;
      if (snowman >= this.a.length) {
         snowman = this.b;
         snowman -= this.a.length;
      }

      if (snowman[snowman] != null) {
         if (snowman[snowman].b <= snowman) {
            zx snowmanx = snowman[snowman];
            snowman[snowman] = null;
            return snowmanx;
         } else {
            zx snowmanx = snowman[snowman].a(snowman);
            if (snowman[snowman].b == 0) {
               snowman[snowman] = null;
            }

            return snowmanx;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      zx[] snowman = this.a;
      if (snowman >= this.a.length) {
         snowman = this.b;
         snowman -= this.a.length;
      }

      if (snowman[snowman] != null) {
         zx snowmanx = snowman[snowman];
         snowman[snowman] = null;
         return snowmanx;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      zx[] snowman = this.a;
      if (snowman >= snowman.length) {
         snowman -= snowman.length;
         snowman = this.b;
      }

      snowman[snowman] = snowman;
   }

   public float a(afh var1) {
      float snowman = 1.0F;
      if (this.a[this.c] != null) {
         snowman *= this.a[this.c].a(snowman);
      }

      return snowman;
   }

   public du a(du var1) {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         if (this.a[snowman] != null) {
            dn snowmanx = new dn();
            snowmanx.a("Slot", (byte)snowman);
            this.a[snowman].b(snowmanx);
            snowman.a(snowmanx);
         }
      }

      for (int snowmanx = 0; snowmanx < this.b.length; snowmanx++) {
         if (this.b[snowmanx] != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Slot", (byte)(snowmanx + 100));
            this.b[snowmanx].b(snowmanxx);
            snowman.a(snowmanxx);
         }
      }

      return snowman;
   }

   public void b(du var1) {
      this.a = new zx[36];
      this.b = new zx[4];

      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         dn snowmanx = snowman.b(snowman);
         int snowmanxx = snowmanx.d("Slot") & 255;
         zx snowmanxxx = zx.a(snowmanx);
         if (snowmanxxx != null) {
            if (snowmanxx >= 0 && snowmanxx < this.a.length) {
               this.a[snowmanxx] = snowmanxxx;
            }

            if (snowmanxx >= 100 && snowmanxx < this.b.length + 100) {
               this.b[snowmanxx - 100] = snowmanxxx;
            }
         }
      }
   }

   @Override
   public int o_() {
      return this.a.length + 4;
   }

   @Override
   public zx a(int var1) {
      zx[] snowman = this.a;
      if (snowman >= snowman.length) {
         snowman -= snowman.length;
         snowman = this.b;
      }

      return snowman[snowman];
   }

   @Override
   public String e_() {
      return "container.inventory";
   }

   @Override
   public boolean l_() {
      return false;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }

   @Override
   public int q_() {
      return 64;
   }

   public boolean b(afh var1) {
      if (snowman.t().l()) {
         return true;
      } else {
         zx snowman = this.a(this.c);
         return snowman != null ? snowman.b(snowman) : false;
      }
   }

   public zx e(int var1) {
      return this.b[snowman];
   }

   public int m() {
      int snowman = 0;

      for (int snowmanx = 0; snowmanx < this.b.length; snowmanx++) {
         if (this.b[snowmanx] != null && this.b[snowmanx].b() instanceof yj) {
            int snowmanxx = ((yj)this.b[snowmanx].b()).c;
            snowman += snowmanxx;
         }
      }

      return snowman;
   }

   public void a(float var1) {
      snowman /= 4.0F;
      if (snowman < 1.0F) {
         snowman = 1.0F;
      }

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         if (this.b[snowman] != null && this.b[snowman].b() instanceof yj) {
            this.b[snowman].a((int)snowman, this.d);
            if (this.b[snowman].b == 0) {
               this.b[snowman] = null;
            }
         }
      }
   }

   public void n() {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         if (this.a[snowman] != null) {
            this.d.a(this.a[snowman], true, false);
            this.a[snowman] = null;
         }
      }

      for (int snowmanx = 0; snowmanx < this.b.length; snowmanx++) {
         if (this.b[snowmanx] != null) {
            this.d.a(this.b[snowmanx], true, false);
            this.b[snowmanx] = null;
         }
      }
   }

   @Override
   public void p_() {
      this.e = true;
   }

   public void b(zx var1) {
      this.f = snowman;
   }

   public zx p() {
      return this.f;
   }

   @Override
   public boolean a(wn var1) {
      return this.d.I ? false : !(snowman.h(this.d) > 64.0);
   }

   public boolean c(zx var1) {
      for (int snowman = 0; snowman < this.b.length; snowman++) {
         if (this.b[snowman] != null && this.b[snowman].a(snowman)) {
            return true;
         }
      }

      for (int snowmanx = 0; snowmanx < this.a.length; snowmanx++) {
         if (this.a[snowmanx] != null && this.a[snowmanx].a(snowman)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   public void b(wm var1) {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman] = zx.b(snowman.a[snowman]);
      }

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman] = zx.b(snowman.b[snowman]);
      }

      this.c = snowman.c;
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void l() {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman] = null;
      }

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         this.b[snowman] = null;
      }
   }
}
