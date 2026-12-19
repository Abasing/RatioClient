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
      return this.h[snowman];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.h[snowman] != null) {
         if (this.h[snowman].b <= snowman) {
            zx snowman = this.h[snowman];
            this.h[snowman] = null;
            return snowman;
         } else {
            zx snowman = this.h[snowman].a(snowman);
            if (this.h[snowman].b == 0) {
               this.h[snowman] = null;
            }

            return snowman;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.h[snowman] != null) {
         zx snowman = this.h[snowman];
         this.h[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      boolean snowman = snowman != null && snowman.a(this.h[snowman]) && zx.a(snowman, this.h[snowman]);
      this.h[snowman] = snowman;
      if (snowman != null && snowman.b > this.q_()) {
         snowman.b = this.q_();
      }

      if (snowman == 0 && !snowman) {
         this.l = this.a(snowman);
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
      this.m = snowman;
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      du snowman = snowman.c("Items", 10);
      this.h = new zx[this.o_()];

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         int snowmanxxx = snowmanxx.d("Slot");
         if (snowmanxxx >= 0 && snowmanxxx < this.h.length) {
            this.h[snowmanxxx] = zx.a(snowmanxx);
         }
      }

      this.i = snowman.e("BurnTime");
      this.k = snowman.e("CookTime");
      this.l = snowman.e("CookTimeTotal");
      this.j = b(this.h[1]);
      if (snowman.b("CustomName", 8)) {
         this.m = snowman.j("CustomName");
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("BurnTime", (short)this.i);
      snowman.a("CookTime", (short)this.k);
      snowman.a("CookTimeTotal", (short)this.l);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.h.length; snowmanx++) {
         if (this.h[snowmanx] != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Slot", (byte)snowmanx);
            this.h[snowmanx].b(snowmanxx);
            snowman.a(snowmanxx);
         }
      }

      snowman.a("Items", snowman);
      if (this.l_()) {
         snowman.a("CustomName", this.m);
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
      return snowman.a_(0) > 0;
   }

   @Override
   public void c() {
      boolean snowman = this.m();
      boolean snowmanx = false;
      if (this.m()) {
         this.i--;
      }

      if (!this.b.D) {
         if (this.m() || this.h[1] != null && this.h[0] != null) {
            if (!this.m() && this.o()) {
               this.j = this.i = b(this.h[1]);
               if (this.m()) {
                  snowmanx = true;
                  if (this.h[1] != null) {
                     this.h[1].b--;
                     if (this.h[1].b == 0) {
                        zw snowmanxx = this.h[1].b().q();
                        this.h[1] = snowmanxx != null ? new zx(snowmanxx) : null;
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
                  snowmanx = true;
               }
            } else {
               this.k = 0;
            }
         } else if (!this.m() && this.k > 0) {
            this.k = ns.a(this.k - 2, 0, this.l);
         }

         if (snowman != this.m()) {
            snowmanx = true;
            ahb.a(this.m(), this.b, this.c);
         }
      }

      if (snowmanx) {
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
         zx snowman = abo.a().a(this.h[0]);
         if (snowman == null) {
            return false;
         } else if (this.h[2] == null) {
            return true;
         } else if (!this.h[2].a(snowman)) {
            return false;
         } else {
            return this.h[2].b < this.q_() && this.h[2].b < this.h[2].c() ? true : this.h[2].b < snowman.c();
         }
      }
   }

   public void n() {
      if (this.o()) {
         zx snowman = abo.a().a(this.h[0]);
         if (this.h[2] == null) {
            this.h[2] = snowman.k();
         } else if (this.h[2].b() == snowman.b()) {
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
      if (snowman == null) {
         return 0;
      } else {
         zw snowman = snowman.b();
         if (snowman instanceof yo && afh.a(snowman) != afi.a) {
            afh snowmanx = afh.a(snowman);
            if (snowmanx == afi.bM) {
               return 150;
            }

            if (snowmanx.t() == arm.d) {
               return 300;
            }

            if (snowmanx == afi.cA) {
               return 16000;
            }
         }

         if (snowman instanceof za && ((za)snowman).h().equals("WOOD")) {
            return 200;
         } else if (snowman instanceof aay && ((aay)snowman).h().equals("WOOD")) {
            return 200;
         } else if (snowman instanceof zv && ((zv)snowman).g().equals("WOOD")) {
            return 200;
         } else if (snowman == zy.y) {
            return 100;
         } else if (snowman == zy.h) {
            return 1600;
         } else if (snowman == zy.ay) {
            return 20000;
         } else if (snowman == zw.a(afi.g)) {
            return 100;
         } else {
            return snowman == zy.bv ? 2400 : 0;
         }
      }
   }

   public static boolean c(zx var0) {
      return b(snowman) > 0;
   }

   @Override
   public boolean a(wn var1) {
      return this.b.s(this.c) != this ? false : !(snowman.e(this.c.n() + 0.5, this.c.o() + 0.5, this.c.p() + 0.5) > 64.0);
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      if (snowman == 2) {
         return false;
      } else {
         return snowman != 1 ? true : c(snowman) || xt.c_(snowman);
      }
   }

   @Override
   public int[] a(cq var1) {
      if (snowman == cq.a) {
         return f;
      } else {
         return snowman == cq.b ? a : g;
      }
   }

   @Override
   public boolean a(int var1, zx var2, cq var3) {
      return this.b(snowman, snowman);
   }

   @Override
   public boolean b(int var1, zx var2, cq var3) {
      if (snowman == cq.a && snowman == 1) {
         zw snowman = snowman.b();
         if (snowman != zy.ax && snowman != zy.aw) {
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
      return new xu(snowman, this);
   }

   @Override
   public int a_(int var1) {
      switch (snowman) {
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
      switch (snowman) {
         case 0:
            this.i = snowman;
            break;
         case 1:
            this.j = snowman;
            break;
         case 2:
            this.k = snowman;
            break;
         case 3:
            this.l = snowman;
      }
   }

   @Override
   public int g() {
      return 4;
   }

   @Override
   public void l() {
      for (int snowman = 0; snowman < this.h.length; snowman++) {
         this.h[snowman] = null;
      }
   }
}
