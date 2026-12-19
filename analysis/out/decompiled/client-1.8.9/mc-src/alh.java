public class alh extends alk implements km, ot {
   private static final int[] a = new int[]{0};
   private static final int[] f = new int[]{2, 1};
   private static final int[] g = new int[]{1};
   private zx[] h = new zx[3];
   private int i;
   private int j;
   private int k;
   private int l;
   private String m;

   @Override
   public int o_() {
      return this.h.length;
   }

   @Override
   public zx a(int var1) {
      return this.h[☃];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.h[☃] != null) {
         if (this.h[☃].b <= ☃) {
            zx ☃ = this.h[☃];
            this.h[☃] = null;
            return ☃;
         } else {
            zx ☃ = this.h[☃].a(☃);
            if (this.h[☃].b == 0) {
               this.h[☃] = null;
            }

            return ☃;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.h[☃] != null) {
         zx ☃ = this.h[☃];
         this.h[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      boolean ☃ = ☃ != null && ☃.a(this.h[☃]) && zx.a(☃, this.h[☃]);
      this.h[☃] = ☃;
      if (☃ != null && ☃.b > this.q_()) {
         ☃.b = this.q_();
      }

      if (☃ == 0 && !☃) {
         this.l = this.a(☃);
         this.k = 0;
         this.p_();
      }
   }

   @Override
   public String e_() {
      return this.l_() ? this.m : "container.furnace";
   }

   @Override
   public boolean l_() {
      return this.m != null && this.m.length() > 0;
   }

   public void a(String var1) {
      this.m = ☃;
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      du ☃ = ☃.c("Items", 10);
      this.h = new zx[this.o_()];

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         int ☃xxx = ☃xx.d("Slot");
         if (☃xxx >= 0 && ☃xxx < this.h.length) {
            this.h[☃xxx] = zx.a(☃xx);
         }
      }

      this.i = ☃.e("BurnTime");
      this.k = ☃.e("CookTime");
      this.l = ☃.e("CookTimeTotal");
      this.j = b(this.h[1]);
      if (☃.b("CustomName", 8)) {
         this.m = ☃.j("CustomName");
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("BurnTime", (short)this.i);
      ☃.a("CookTime", (short)this.k);
      ☃.a("CookTimeTotal", (short)this.l);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.h.length; ☃x++) {
         if (this.h[☃x] != null) {
            dn ☃xx = new dn();
            ☃xx.a("Slot", (byte)☃x);
            this.h[☃x].b(☃xx);
            ☃.a(☃xx);
         }
      }

      ☃.a("Items", ☃);
      if (this.l_()) {
         ☃.a("CustomName", this.m);
      }
   }

   @Override
   public int q_() {
      return 64;
   }

   public boolean m() {
      return this.i > 0;
   }

   public static boolean a(og var0) {
      return ☃.a_(0) > 0;
   }

   @Override
   public void c() {
      boolean ☃ = this.m();
      boolean ☃x = false;
      if (this.m()) {
         this.i--;
      }

      if (!this.b.D) {
         if (this.m() || this.h[1] != null && this.h[0] != null) {
            if (!this.m() && this.o()) {
               this.j = this.i = b(this.h[1]);
               if (this.m()) {
                  ☃x = true;
                  if (this.h[1] != null) {
                     this.h[1].b--;
                     if (this.h[1].b == 0) {
                        zw ☃xx = this.h[1].b().q();
                        this.h[1] = ☃xx != null ? new zx(☃xx) : null;
                     }
                  }
               }
            }

            if (this.m() && this.o()) {
               this.k++;
               if (this.k == this.l) {
                  this.k = 0;
                  this.l = this.a(this.h[0]);
                  this.n();
                  ☃x = true;
               }
            } else {
               this.k = 0;
            }
         } else if (!this.m() && this.k > 0) {
            this.k = ns.a(this.k - 2, 0, this.l);
         }

         if (☃ != this.m()) {
            ☃x = true;
            ahb.a(this.m(), this.b, this.c);
         }
      }

      if (☃x) {
         this.p_();
      }
   }

   public int a(zx var1) {
      return 200;
   }

   private boolean o() {
      if (this.h[0] == null) {
         return false;
      } else {
         zx ☃ = abo.a().a(this.h[0]);
         if (☃ == null) {
            return false;
         } else if (this.h[2] == null) {
            return true;
         } else if (!this.h[2].a(☃)) {
            return false;
         } else {
            return this.h[2].b < this.q_() && this.h[2].b < this.h[2].c() ? true : this.h[2].b < ☃.c();
         }
      }
   }

   public void n() {
      if (this.o()) {
         zx ☃ = abo.a().a(this.h[0]);
         if (this.h[2] == null) {
            this.h[2] = ☃.k();
         } else if (this.h[2].b() == ☃.b()) {
            this.h[2].b++;
         }

         if (this.h[0].b() == zw.a(afi.v) && this.h[0].i() == 1 && this.h[1] != null && this.h[1].b() == zy.aw) {
            this.h[1] = new zx(zy.ax);
         }

         this.h[0].b--;
         if (this.h[0].b <= 0) {
            this.h[0] = null;
         }
      }
   }

   public static int b(zx var0) {
      if (☃ == null) {
         return 0;
      } else {
         zw ☃ = ☃.b();
         if (☃ instanceof yo && afh.a(☃) != afi.a) {
            afh ☃x = afh.a(☃);
            if (☃x == afi.bM) {
               return 150;
            }

            if (☃x.t() == arm.d) {
               return 300;
            }

            if (☃x == afi.cA) {
               return 16000;
            }
         }

         if (☃ instanceof za && ((za)☃).h().equals("WOOD")) {
            return 200;
         } else if (☃ instanceof aay && ((aay)☃).h().equals("WOOD")) {
            return 200;
         } else if (☃ instanceof zv && ((zv)☃).g().equals("WOOD")) {
            return 200;
         } else if (☃ == zy.y) {
            return 100;
         } else if (☃ == zy.h) {
            return 1600;
         } else if (☃ == zy.ay) {
            return 20000;
         } else if (☃ == zw.a(afi.g)) {
            return 100;
         } else {
            return ☃ == zy.bv ? 2400 : 0;
         }
      }
   }

   public static boolean c(zx var0) {
      return b(☃) > 0;
   }

   @Override
   public boolean a(wn var1) {
      return this.b.s(this.c) != this ? false : !(☃.e(this.c.n() + 0.5, this.c.o() + 0.5, this.c.p() + 0.5) > 64.0);
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      if (☃ == 2) {
         return false;
      } else {
         return ☃ != 1 ? true : c(☃) || xt.c_(☃);
      }
   }

   @Override
   public int[] a(cq var1) {
      if (☃ == cq.a) {
         return f;
      } else {
         return ☃ == cq.b ? a : g;
      }
   }

   @Override
   public boolean a(int var1, zx var2, cq var3) {
      return this.b(☃, ☃);
   }

   @Override
   public boolean b(int var1, zx var2, cq var3) {
      if (☃ == cq.a && ☃ == 1) {
         zw ☃ = ☃.b();
         if (☃ != zy.ax && ☃ != zy.aw) {
            return false;
         }
      }

      return true;
   }

   @Override
   public String k() {
      return "minecraft:furnace";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xu(☃, this);
   }

   @Override
   public int a_(int var1) {
      switch (☃) {
         case 0:
            return this.i;
         case 1:
            return this.j;
         case 2:
            return this.k;
         case 3:
            return this.l;
         default:
            return 0;
      }
   }

   @Override
   public void b(int var1, int var2) {
      switch (☃) {
         case 0:
            this.i = ☃;
            break;
         case 1:
            this.j = ☃;
            break;
         case 2:
            this.k = ☃;
            break;
         case 3:
            this.l = ☃;
      }
   }

   @Override
   public int g() {
      return 4;
   }

   @Override
   public void l() {
      for (int ☃ = 0; ☃ < this.h.length; ☃++) {
         this.h[☃] = null;
      }
   }
}
