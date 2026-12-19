import java.util.concurrent.Callable;

public class wm implements og {
   public zx[] a = new zx[36];
   public zx[] b = new zx[4];
   public int c;
   public wn d;
   private zx f;
   public boolean e;

   public wm(wn var1) {
      this.d = ☃;
   }

   public zx h() {
      return this.c < 9 && this.c >= 0 ? this.a[this.c] : null;
   }

   public static int i() {
      return 9;
   }

   private int c(zw var1) {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         if (this.a[☃] != null && this.a[☃].b() == ☃) {
            return ☃;
         }
      }

      return -1;
   }

   private int a(zw var1, int var2) {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         if (this.a[☃] != null && this.a[☃].b() == ☃ && this.a[☃].i() == ☃) {
            return ☃;
         }
      }

      return -1;
   }

   private int d(zx var1) {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         if (this.a[☃] != null
            && this.a[☃].b() == ☃.b()
            && this.a[☃].d()
            && this.a[☃].b < this.a[☃].c()
            && this.a[☃].b < this.q_()
            && (!this.a[☃].f() || this.a[☃].i() == ☃.i())
            && zx.a(this.a[☃], ☃)) {
            return ☃;
         }
      }

      return -1;
   }

   public int j() {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         if (this.a[☃] == null) {
            return ☃;
         }
      }

      return -1;
   }

   public void a(zw var1, int var2, boolean var3, boolean var4) {
      zx ☃ = this.h();
      int ☃x = ☃ ? this.a(☃, ☃) : this.c(☃);
      if (☃x >= 0 && ☃x < 9) {
         this.c = ☃x;
      } else if (☃ && ☃ != null) {
         int ☃xx = this.j();
         if (☃xx >= 0 && ☃xx < 9) {
            this.c = ☃xx;
         }

         if (☃ == null || !☃.v() || this.a(☃.b(), ☃.h()) != this.c) {
            int ☃xxx = this.a(☃, ☃);
            int ☃xxxx;
            if (☃xxx >= 0) {
               ☃xxxx = this.a[☃xxx].b;
               this.a[☃xxx] = this.a[this.c];
            } else {
               ☃xxxx = 1;
            }

            this.a[this.c] = new zx(☃, ☃xxxx, ☃);
         }
      }
   }

   public void d(int var1) {
      if (☃ > 0) {
         ☃ = 1;
      }

      if (☃ < 0) {
         ☃ = -1;
      }

      this.c -= ☃;

      while (this.c < 0) {
         this.c += 9;
      }

      while (this.c >= 9) {
         this.c -= 9;
      }
   }

   public int a(zw var1, int var2, int var3, dn var4) {
      int ☃ = 0;

      for (int ☃x = 0; ☃x < this.a.length; ☃x++) {
         zx ☃xx = this.a[☃x];
         if (☃xx != null && (☃ == null || ☃xx.b() == ☃) && (☃ <= -1 || ☃xx.i() == ☃) && (☃ == null || dy.a(☃, ☃xx.o(), true))) {
            int ☃xxx = ☃ <= 0 ? ☃xx.b : Math.min(☃ - ☃, ☃xx.b);
            ☃ += ☃xxx;
            if (☃ != 0) {
               this.a[☃x].b -= ☃xxx;
               if (this.a[☃x].b == 0) {
                  this.a[☃x] = null;
               }

               if (☃ > 0 && ☃ >= ☃) {
                  return ☃;
               }
            }
         }
      }

      for (int ☃xx = 0; ☃xx < this.b.length; ☃xx++) {
         zx ☃xxx = this.b[☃xx];
         if (☃xxx != null && (☃ == null || ☃xxx.b() == ☃) && (☃ <= -1 || ☃xxx.i() == ☃) && (☃ == null || dy.a(☃, ☃xxx.o(), false))) {
            int ☃xxxx = ☃ <= 0 ? ☃xxx.b : Math.min(☃ - ☃, ☃xxx.b);
            ☃ += ☃xxxx;
            if (☃ != 0) {
               this.b[☃xx].b -= ☃xxxx;
               if (this.b[☃xx].b == 0) {
                  this.b[☃xx] = null;
               }

               if (☃ > 0 && ☃ >= ☃) {
                  return ☃;
               }
            }
         }
      }

      if (this.f != null) {
         if (☃ != null && this.f.b() != ☃) {
            return ☃;
         }

         if (☃ > -1 && this.f.i() != ☃) {
            return ☃;
         }

         if (☃ != null && !dy.a(☃, this.f.o(), false)) {
            return ☃;
         }

         int ☃xxx = ☃ <= 0 ? this.f.b : Math.min(☃ - ☃, this.f.b);
         ☃ += ☃xxx;
         if (☃ != 0) {
            this.f.b -= ☃xxx;
            if (this.f.b == 0) {
               this.f = null;
            }

            if (☃ > 0 && ☃ >= ☃) {
               return ☃;
            }
         }
      }

      return ☃;
   }

   private int e(zx var1) {
      zw ☃ = ☃.b();
      int ☃x = ☃.b;
      int ☃xx = this.d(☃);
      if (☃xx < 0) {
         ☃xx = this.j();
      }

      if (☃xx < 0) {
         return ☃x;
      } else {
         if (this.a[☃xx] == null) {
            this.a[☃xx] = new zx(☃, 0, ☃.i());
            if (☃.n()) {
               this.a[☃xx].d((dn)☃.o().b());
            }
         }

         int ☃xxx = ☃x;
         if (☃x > this.a[☃xx].c() - this.a[☃xx].b) {
            ☃xxx = this.a[☃xx].c() - this.a[☃xx].b;
         }

         if (☃xxx > this.q_() - this.a[☃xx].b) {
            ☃xxx = this.q_() - this.a[☃xx].b;
         }

         if (☃xxx == 0) {
            return ☃x;
         } else {
            ☃x -= ☃xxx;
            this.a[☃xx].b += ☃xxx;
            this.a[☃xx].c = 5;
            return ☃x;
         }
      }
   }

   public void k() {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         if (this.a[☃] != null) {
            this.a[☃].a(this.d.o, this.d, ☃, this.c == ☃);
         }
      }
   }

   public boolean a(zw var1) {
      int ☃ = this.c(☃);
      if (☃ < 0) {
         return false;
      } else {
         if (--this.a[☃].b <= 0) {
            this.a[☃] = null;
         }

         return true;
      }
   }

   public boolean b(zw var1) {
      int ☃ = this.c(☃);
      return ☃ >= 0;
   }

   public boolean a(final zx var1) {
      if (☃ != null && ☃.b != 0 && ☃.b() != null) {
         try {
            if (☃.g()) {
               int ☃ = this.j();
               if (☃ >= 0) {
                  this.a[☃] = zx.b(☃);
                  this.a[☃].c = 5;
                  ☃.b = 0;
                  return true;
               } else if (this.d.bA.d) {
                  ☃.b = 0;
                  return true;
               } else {
                  return false;
               }
            } else {
               int ☃;
               do {
                  ☃ = ☃.b;
                  ☃.b = this.e(☃);
               } while (☃.b > 0 && ☃.b < ☃);

               if (☃.b == ☃ && this.d.bA.d) {
                  ☃.b = 0;
                  return true;
               } else {
                  return ☃.b < ☃;
               }
            }
         } catch (Throwable var5) {
            b ☃x = b.a(var5, "Adding item to inventory");
            c ☃xx = ☃x.a("Item being added");
            ☃xx.a("Item ID", zw.b(☃.b()));
            ☃xx.a("Item data", ☃.i());
            ☃xx.a("Item name", new Callable<String>() {
               public String a() throws Exception {
                  return ☃.q();
               }
            });
            throw new e(☃x);
         }
      } else {
         return false;
      }
   }

   @Override
   public zx a(int var1, int var2) {
      zx[] ☃ = this.a;
      if (☃ >= this.a.length) {
         ☃ = this.b;
         ☃ -= this.a.length;
      }

      if (☃[☃] != null) {
         if (☃[☃].b <= ☃) {
            zx ☃x = ☃[☃];
            ☃[☃] = null;
            return ☃x;
         } else {
            zx ☃x = ☃[☃].a(☃);
            if (☃[☃].b == 0) {
               ☃[☃] = null;
            }

            return ☃x;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      zx[] ☃ = this.a;
      if (☃ >= this.a.length) {
         ☃ = this.b;
         ☃ -= this.a.length;
      }

      if (☃[☃] != null) {
         zx ☃x = ☃[☃];
         ☃[☃] = null;
         return ☃x;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      zx[] ☃ = this.a;
      if (☃ >= ☃.length) {
         ☃ -= ☃.length;
         ☃ = this.b;
      }

      ☃[☃] = ☃;
   }

   public float a(afh var1) {
      float ☃ = 1.0F;
      if (this.a[this.c] != null) {
         ☃ *= this.a[this.c].a(☃);
      }

      return ☃;
   }

   public du a(du var1) {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         if (this.a[☃] != null) {
            dn ☃x = new dn();
            ☃x.a("Slot", (byte)☃);
            this.a[☃].b(☃x);
            ☃.a(☃x);
         }
      }

      for (int ☃x = 0; ☃x < this.b.length; ☃x++) {
         if (this.b[☃x] != null) {
            dn ☃xx = new dn();
            ☃xx.a("Slot", (byte)(☃x + 100));
            this.b[☃x].b(☃xx);
            ☃.a(☃xx);
         }
      }

      return ☃;
   }

   public void b(du var1) {
      this.a = new zx[36];
      this.b = new zx[4];

      for (int ☃ = 0; ☃ < ☃.c(); ☃++) {
         dn ☃x = ☃.b(☃);
         int ☃xx = ☃x.d("Slot") & 255;
         zx ☃xxx = zx.a(☃x);
         if (☃xxx != null) {
            if (☃xx >= 0 && ☃xx < this.a.length) {
               this.a[☃xx] = ☃xxx;
            }

            if (☃xx >= 100 && ☃xx < this.b.length + 100) {
               this.b[☃xx - 100] = ☃xxx;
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
      zx[] ☃ = this.a;
      if (☃ >= ☃.length) {
         ☃ -= ☃.length;
         ☃ = this.b;
      }

      return ☃[☃];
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
      if (☃.t().l()) {
         return true;
      } else {
         zx ☃ = this.a(this.c);
         return ☃ != null ? ☃.b(☃) : false;
      }
   }

   public zx e(int var1) {
      return this.b[☃];
   }

   public int m() {
      int ☃ = 0;

      for (int ☃x = 0; ☃x < this.b.length; ☃x++) {
         if (this.b[☃x] != null && this.b[☃x].b() instanceof yj) {
            int ☃xx = ((yj)this.b[☃x].b()).c;
            ☃ += ☃xx;
         }
      }

      return ☃;
   }

   public void a(float var1) {
      ☃ /= 4.0F;
      if (☃ < 1.0F) {
         ☃ = 1.0F;
      }

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         if (this.b[☃] != null && this.b[☃].b() instanceof yj) {
            this.b[☃].a((int)☃, this.d);
            if (this.b[☃].b == 0) {
               this.b[☃] = null;
            }
         }
      }
   }

   public void n() {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         if (this.a[☃] != null) {
            this.d.a(this.a[☃], true, false);
            this.a[☃] = null;
         }
      }

      for (int ☃x = 0; ☃x < this.b.length; ☃x++) {
         if (this.b[☃x] != null) {
            this.d.a(this.b[☃x], true, false);
            this.b[☃x] = null;
         }
      }
   }

   @Override
   public void p_() {
      this.e = true;
   }

   public void b(zx var1) {
      this.f = ☃;
   }

   public zx p() {
      return this.f;
   }

   @Override
   public boolean a(wn var1) {
      return this.d.I ? false : !(☃.h(this.d) > 64.0);
   }

   public boolean c(zx var1) {
      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         if (this.b[☃] != null && this.b[☃].a(☃)) {
            return true;
         }
      }

      for (int ☃x = 0; ☃x < this.a.length; ☃x++) {
         if (this.a[☃x] != null && this.a[☃x].a(☃)) {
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
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃] = zx.b(☃.a[☃]);
      }

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃] = zx.b(☃.b[☃]);
      }

      this.c = ☃.c;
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
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃] = null;
      }

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃] = null;
      }
   }
}
