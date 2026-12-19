import java.util.List;

public class alj extends alk implements ali, km {
   private zx[] a = new zx[5];
   private String f;
   private int g = -1;

   @Override
   public void a(dn var1) {
      super.a(snowman);
      du snowman = snowman.c("Items", 10);
      this.a = new zx[this.o_()];
      if (snowman.b("CustomName", 8)) {
         this.f = snowman.j("CustomName");
      }

      this.g = snowman.f("TransferCooldown");

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         int snowmanxxx = snowmanxx.d("Slot");
         if (snowmanxxx >= 0 && snowmanxxx < this.a.length) {
            this.a[snowmanxxx] = zx.a(snowmanxx);
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.a.length; snowmanx++) {
         if (this.a[snowmanx] != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Slot", (byte)snowmanx);
            this.a[snowmanx].b(snowmanxx);
            snowman.a(snowmanxx);
         }
      }

      snowman.a("Items", snowman);
      snowman.a("TransferCooldown", this.g);
      if (this.l_()) {
         snowman.a("CustomName", this.f);
      }
   }

   @Override
   public void p_() {
      super.p_();
   }

   @Override
   public int o_() {
      return this.a.length;
   }

   @Override
   public zx a(int var1) {
      return this.a[snowman];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.a[snowman] != null) {
         if (this.a[snowman].b <= snowman) {
            zx snowman = this.a[snowman];
            this.a[snowman] = null;
            return snowman;
         } else {
            zx snowman = this.a[snowman].a(snowman);
            if (this.a[snowman].b == 0) {
               this.a[snowman] = null;
            }

            return snowman;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.a[snowman] != null) {
         zx snowman = this.a[snowman];
         this.a[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.a[snowman] = snowman;
      if (snowman != null && snowman.b > this.q_()) {
         snowman.b = this.q_();
      }
   }

   @Override
   public String e_() {
      return this.l_() ? this.f : "container.hopper";
   }

   @Override
   public boolean l_() {
      return this.f != null && this.f.length() > 0;
   }

   public void a(String var1) {
      this.f = snowman;
   }

   @Override
   public int q_() {
      return 64;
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
      return true;
   }

   @Override
   public void c() {
      if (this.b != null && !this.b.D) {
         this.g--;
         if (!this.n()) {
            this.d(0);
            this.m();
         }
      }
   }

   public boolean m() {
      if (this.b != null && !this.b.D) {
         if (!this.n() && ahn.f(this.u())) {
            boolean snowman = false;
            if (!this.p()) {
               snowman = this.r();
            }

            if (!this.q()) {
               snowman = a(this) || snowman;
            }

            if (snowman) {
               this.d(8);
               this.p_();
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean p() {
      for (zx snowman : this.a) {
         if (snowman != null) {
            return false;
         }
      }

      return true;
   }

   private boolean q() {
      for (zx snowman : this.a) {
         if (snowman == null || snowman.b != snowman.c()) {
            return false;
         }
      }

      return true;
   }

   private boolean r() {
      og snowman = this.H();
      if (snowman == null) {
         return false;
      } else {
         cq snowmanx = ahn.b(this.u()).d();
         if (this.a(snowman, snowmanx)) {
            return false;
         } else {
            for (int snowmanxx = 0; snowmanxx < this.o_(); snowmanxx++) {
               if (this.a(snowmanxx) != null) {
                  zx snowmanxxx = this.a(snowmanxx).k();
                  zx snowmanxxxx = a(snowman, this.a(snowmanxx, 1), snowmanx);
                  if (snowmanxxxx == null || snowmanxxxx.b == 0) {
                     snowman.p_();
                     return true;
                  }

                  this.a(snowmanxx, snowmanxxx);
               }
            }

            return false;
         }
      }
   }

   private boolean a(og var1, cq var2) {
      if (snowman instanceof ot) {
         ot snowman = (ot)snowman;
         int[] snowmanx = snowman.a(snowman);

         for (int snowmanxx = 0; snowmanxx < snowmanx.length; snowmanxx++) {
            zx snowmanxxx = snowman.a(snowmanx[snowmanxx]);
            if (snowmanxxx == null || snowmanxxx.b != snowmanxxx.c()) {
               return false;
            }
         }
      } else {
         int snowman = snowman.o_();

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            zx snowmanxxx = snowman.a(snowmanx);
            if (snowmanxxx == null || snowmanxxx.b != snowmanxxx.c()) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean b(og var0, cq var1) {
      if (snowman instanceof ot) {
         ot snowman = (ot)snowman;
         int[] snowmanx = snowman.a(snowman);

         for (int snowmanxx = 0; snowmanxx < snowmanx.length; snowmanxx++) {
            if (snowman.a(snowmanx[snowmanxx]) != null) {
               return false;
            }
         }
      } else {
         int snowman = snowman.o_();

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            if (snowman.a(snowmanx) != null) {
               return false;
            }
         }
      }

      return true;
   }

   public static boolean a(ali var0) {
      og snowman = b(snowman);
      if (snowman != null) {
         cq snowmanx = cq.a;
         if (b(snowman, snowmanx)) {
            return false;
         }

         if (snowman instanceof ot) {
            ot snowmanxx = (ot)snowman;
            int[] snowmanxxx = snowmanxx.a(snowmanx);

            for (int snowmanxxxx = 0; snowmanxxxx < snowmanxxx.length; snowmanxxxx++) {
               if (a(snowman, snowman, snowmanxxx[snowmanxxxx], snowmanx)) {
                  return true;
               }
            }
         } else {
            int snowmanxx = snowman.o_();

            for (int snowmanxxx = 0; snowmanxxx < snowmanxx; snowmanxxx++) {
               if (a(snowman, snowman, snowmanxxx, snowmanx)) {
                  return true;
               }
            }
         }
      } else {
         for (uz snowmanxx : a(snowman.z(), snowman.A(), snowman.B() + 1.0, snowman.C())) {
            if (a(snowman, snowmanxx)) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean a(ali var0, og var1, int var2, cq var3) {
      zx snowman = snowman.a(snowman);
      if (snowman != null && b(snowman, snowman, snowman, snowman)) {
         zx snowmanx = snowman.k();
         zx snowmanxx = a(snowman, snowman.a(snowman, 1), null);
         if (snowmanxx == null || snowmanxx.b == 0) {
            snowman.p_();
            return true;
         }

         snowman.a(snowman, snowmanx);
      }

      return false;
   }

   public static boolean a(og var0, uz var1) {
      boolean snowman = false;
      if (snowman == null) {
         return false;
      } else {
         zx snowmanx = snowman.l().k();
         zx snowmanxx = a(snowman, snowmanx, null);
         if (snowmanxx != null && snowmanxx.b != 0) {
            snowman.a(snowmanxx);
         } else {
            snowman = true;
            snowman.J();
         }

         return snowman;
      }
   }

   public static zx a(og var0, zx var1, cq var2) {
      if (snowman instanceof ot && snowman != null) {
         ot snowman = (ot)snowman;
         int[] snowmanx = snowman.a(snowman);

         for (int snowmanxx = 0; snowmanxx < snowmanx.length && snowman != null && snowman.b > 0; snowmanxx++) {
            snowman = c(snowman, snowman, snowmanx[snowmanxx], snowman);
         }
      } else {
         int snowman = snowman.o_();

         for (int snowmanx = 0; snowmanx < snowman && snowman != null && snowman.b > 0; snowmanx++) {
            snowman = c(snowman, snowman, snowmanx, snowman);
         }
      }

      if (snowman != null && snowman.b == 0) {
         snowman = null;
      }

      return snowman;
   }

   private static boolean a(og var0, zx var1, int var2, cq var3) {
      return !snowman.b(snowman, snowman) ? false : !(snowman instanceof ot) || ((ot)snowman).a(snowman, snowman, snowman);
   }

   private static boolean b(og var0, zx var1, int var2, cq var3) {
      return !(snowman instanceof ot) || ((ot)snowman).b(snowman, snowman, snowman);
   }

   private static zx c(og var0, zx var1, int var2, cq var3) {
      zx snowman = snowman.a(snowman);
      if (a(snowman, snowman, snowman, snowman)) {
         boolean snowmanx = false;
         if (snowman == null) {
            snowman.a(snowman, snowman);
            snowman = null;
            snowmanx = true;
         } else if (a(snowman, snowman)) {
            int snowmanxx = snowman.c() - snowman.b;
            int snowmanxxx = Math.min(snowman.b, snowmanxx);
            snowman.b -= snowmanxxx;
            snowman.b += snowmanxxx;
            snowmanx = snowmanxxx > 0;
         }

         if (snowmanx) {
            if (snowman instanceof alj) {
               alj snowmanxx = (alj)snowman;
               if (snowmanxx.o()) {
                  snowmanxx.d(8);
               }

               snowman.p_();
            }

            snowman.p_();
         }
      }

      return snowman;
   }

   private og H() {
      cq snowman = ahn.b(this.u());
      return b(this.z(), this.c.n() + snowman.g(), this.c.o() + snowman.h(), this.c.p() + snowman.i());
   }

   public static og b(ali var0) {
      return b(snowman.z(), snowman.A(), snowman.B() + 1.0, snowman.C());
   }

   public static List<uz> a(adm var0, double var1, double var3, double var5) {
      return snowman.a(uz.class, new aug(snowman - 0.5, snowman - 0.5, snowman - 0.5, snowman + 0.5, snowman + 0.5, snowman + 0.5), po.a);
   }

   public static og b(adm var0, double var1, double var3, double var5) {
      og snowman = null;
      int snowmanx = ns.c(snowman);
      int snowmanxx = ns.c(snowman);
      int snowmanxxx = ns.c(snowman);
      cj snowmanxxxx = new cj(snowmanx, snowmanxx, snowmanxxx);
      afh snowmanxxxxx = snowman.p(snowmanxxxx).c();
      if (snowmanxxxxx.z()) {
         akw snowmanxxxxxx = snowman.s(snowmanxxxx);
         if (snowmanxxxxxx instanceof og) {
            snowman = (og)snowmanxxxxxx;
            if (snowman instanceof aky && snowmanxxxxx instanceof afs) {
               snowman = ((afs)snowmanxxxxx).f(snowman, snowmanxxxx);
            }
         }
      }

      if (snowman == null) {
         List<pk> snowmanxxxxxx = snowman.a(null, new aug(snowman - 0.5, snowman - 0.5, snowman - 0.5, snowman + 0.5, snowman + 0.5, snowman + 0.5), po.c);
         if (snowmanxxxxxx.size() > 0) {
            snowman = (og)snowmanxxxxxx.get(snowman.s.nextInt(snowmanxxxxxx.size()));
         }
      }

      return snowman;
   }

   private static boolean a(zx var0, zx var1) {
      if (snowman.b() != snowman.b()) {
         return false;
      } else if (snowman.i() != snowman.i()) {
         return false;
      } else {
         return snowman.b > snowman.c() ? false : zx.a(snowman, snowman);
      }
   }

   @Override
   public double A() {
      return this.c.n() + 0.5;
   }

   @Override
   public double B() {
      return this.c.o() + 0.5;
   }

   @Override
   public double C() {
      return this.c.p() + 0.5;
   }

   public void d(int var1) {
      this.g = snowman;
   }

   public boolean n() {
      return this.g > 0;
   }

   public boolean o() {
      return this.g <= 1;
   }

   @Override
   public String k() {
      return "minecraft:hopper";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xw(snowman, this, snowman);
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
   }
}
