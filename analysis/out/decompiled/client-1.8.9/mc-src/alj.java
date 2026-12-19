import java.util.List;

public class alj extends alk implements ali, km {
   private zx[] a = new zx[5];
   private String f;
   private int g = -1;

   @Override
   public void a(dn var1) {
      super.a(☃);
      du ☃ = ☃.c("Items", 10);
      this.a = new zx[this.o_()];
      if (☃.b("CustomName", 8)) {
         this.f = ☃.j("CustomName");
      }

      this.g = ☃.f("TransferCooldown");

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         int ☃xxx = ☃xx.d("Slot");
         if (☃xxx >= 0 && ☃xxx < this.a.length) {
            this.a[☃xxx] = zx.a(☃xx);
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.a.length; ☃x++) {
         if (this.a[☃x] != null) {
            dn ☃xx = new dn();
            ☃xx.a("Slot", (byte)☃x);
            this.a[☃x].b(☃xx);
            ☃.a(☃xx);
         }
      }

      ☃.a("Items", ☃);
      ☃.a("TransferCooldown", this.g);
      if (this.l_()) {
         ☃.a("CustomName", this.f);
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
      return this.a[☃];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.a[☃] != null) {
         if (this.a[☃].b <= ☃) {
            zx ☃ = this.a[☃];
            this.a[☃] = null;
            return ☃;
         } else {
            zx ☃ = this.a[☃].a(☃);
            if (this.a[☃].b == 0) {
               this.a[☃] = null;
            }

            return ☃;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.a[☃] != null) {
         zx ☃ = this.a[☃];
         this.a[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.a[☃] = ☃;
      if (☃ != null && ☃.b > this.q_()) {
         ☃.b = this.q_();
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
      this.f = ☃;
   }

   @Override
   public int q_() {
      return 64;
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
            boolean ☃ = false;
            if (!this.p()) {
               ☃ = this.r();
            }

            if (!this.q()) {
               ☃ = a(this) || ☃;
            }

            if (☃) {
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
      for (zx ☃ : this.a) {
         if (☃ != null) {
            return false;
         }
      }

      return true;
   }

   private boolean q() {
      for (zx ☃ : this.a) {
         if (☃ == null || ☃.b != ☃.c()) {
            return false;
         }
      }

      return true;
   }

   private boolean r() {
      og ☃ = this.H();
      if (☃ == null) {
         return false;
      } else {
         cq ☃x = ahn.b(this.u()).d();
         if (this.a(☃, ☃x)) {
            return false;
         } else {
            for (int ☃xx = 0; ☃xx < this.o_(); ☃xx++) {
               if (this.a(☃xx) != null) {
                  zx ☃xxx = this.a(☃xx).k();
                  zx ☃xxxx = a(☃, this.a(☃xx, 1), ☃x);
                  if (☃xxxx == null || ☃xxxx.b == 0) {
                     ☃.p_();
                     return true;
                  }

                  this.a(☃xx, ☃xxx);
               }
            }

            return false;
         }
      }
   }

   private boolean a(og var1, cq var2) {
      if (☃ instanceof ot) {
         ot ☃ = (ot)☃;
         int[] ☃x = ☃.a(☃);

         for (int ☃xx = 0; ☃xx < ☃x.length; ☃xx++) {
            zx ☃xxx = ☃.a(☃x[☃xx]);
            if (☃xxx == null || ☃xxx.b != ☃xxx.c()) {
               return false;
            }
         }
      } else {
         int ☃ = ☃.o_();

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            zx ☃xxx = ☃.a(☃x);
            if (☃xxx == null || ☃xxx.b != ☃xxx.c()) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean b(og var0, cq var1) {
      if (☃ instanceof ot) {
         ot ☃ = (ot)☃;
         int[] ☃x = ☃.a(☃);

         for (int ☃xx = 0; ☃xx < ☃x.length; ☃xx++) {
            if (☃.a(☃x[☃xx]) != null) {
               return false;
            }
         }
      } else {
         int ☃ = ☃.o_();

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            if (☃.a(☃x) != null) {
               return false;
            }
         }
      }

      return true;
   }

   public static boolean a(ali var0) {
      og ☃ = b(☃);
      if (☃ != null) {
         cq ☃x = cq.a;
         if (b(☃, ☃x)) {
            return false;
         }

         if (☃ instanceof ot) {
            ot ☃xx = (ot)☃;
            int[] ☃xxx = ☃xx.a(☃x);

            for (int ☃xxxx = 0; ☃xxxx < ☃xxx.length; ☃xxxx++) {
               if (a(☃, ☃, ☃xxx[☃xxxx], ☃x)) {
                  return true;
               }
            }
         } else {
            int ☃xx = ☃.o_();

            for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
               if (a(☃, ☃, ☃xxx, ☃x)) {
                  return true;
               }
            }
         }
      } else {
         for (uz ☃xx : a(☃.z(), ☃.A(), ☃.B() + 1.0, ☃.C())) {
            if (a(☃, ☃xx)) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean a(ali var0, og var1, int var2, cq var3) {
      zx ☃ = ☃.a(☃);
      if (☃ != null && b(☃, ☃, ☃, ☃)) {
         zx ☃x = ☃.k();
         zx ☃xx = a(☃, ☃.a(☃, 1), null);
         if (☃xx == null || ☃xx.b == 0) {
            ☃.p_();
            return true;
         }

         ☃.a(☃, ☃x);
      }

      return false;
   }

   public static boolean a(og var0, uz var1) {
      boolean ☃ = false;
      if (☃ == null) {
         return false;
      } else {
         zx ☃x = ☃.l().k();
         zx ☃xx = a(☃, ☃x, null);
         if (☃xx != null && ☃xx.b != 0) {
            ☃.a(☃xx);
         } else {
            ☃ = true;
            ☃.J();
         }

         return ☃;
      }
   }

   public static zx a(og var0, zx var1, cq var2) {
      if (☃ instanceof ot && ☃ != null) {
         ot ☃ = (ot)☃;
         int[] ☃x = ☃.a(☃);

         for (int ☃xx = 0; ☃xx < ☃x.length && ☃ != null && ☃.b > 0; ☃xx++) {
            ☃ = c(☃, ☃, ☃x[☃xx], ☃);
         }
      } else {
         int ☃ = ☃.o_();

         for (int ☃x = 0; ☃x < ☃ && ☃ != null && ☃.b > 0; ☃x++) {
            ☃ = c(☃, ☃, ☃x, ☃);
         }
      }

      if (☃ != null && ☃.b == 0) {
         ☃ = null;
      }

      return ☃;
   }

   private static boolean a(og var0, zx var1, int var2, cq var3) {
      return !☃.b(☃, ☃) ? false : !(☃ instanceof ot) || ((ot)☃).a(☃, ☃, ☃);
   }

   private static boolean b(og var0, zx var1, int var2, cq var3) {
      return !(☃ instanceof ot) || ((ot)☃).b(☃, ☃, ☃);
   }

   private static zx c(og var0, zx var1, int var2, cq var3) {
      zx ☃ = ☃.a(☃);
      if (a(☃, ☃, ☃, ☃)) {
         boolean ☃x = false;
         if (☃ == null) {
            ☃.a(☃, ☃);
            ☃ = null;
            ☃x = true;
         } else if (a(☃, ☃)) {
            int ☃xx = ☃.c() - ☃.b;
            int ☃xxx = Math.min(☃.b, ☃xx);
            ☃.b -= ☃xxx;
            ☃.b += ☃xxx;
            ☃x = ☃xxx > 0;
         }

         if (☃x) {
            if (☃ instanceof alj) {
               alj ☃xx = (alj)☃;
               if (☃xx.o()) {
                  ☃xx.d(8);
               }

               ☃.p_();
            }

            ☃.p_();
         }
      }

      return ☃;
   }

   private og H() {
      cq ☃ = ahn.b(this.u());
      return b(this.z(), this.c.n() + ☃.g(), this.c.o() + ☃.h(), this.c.p() + ☃.i());
   }

   public static og b(ali var0) {
      return b(☃.z(), ☃.A(), ☃.B() + 1.0, ☃.C());
   }

   public static List<uz> a(adm var0, double var1, double var3, double var5) {
      return ☃.a(uz.class, new aug(☃ - 0.5, ☃ - 0.5, ☃ - 0.5, ☃ + 0.5, ☃ + 0.5, ☃ + 0.5), po.a);
   }

   public static og b(adm var0, double var1, double var3, double var5) {
      og ☃ = null;
      int ☃x = ns.c(☃);
      int ☃xx = ns.c(☃);
      int ☃xxx = ns.c(☃);
      cj ☃xxxx = new cj(☃x, ☃xx, ☃xxx);
      afh ☃xxxxx = ☃.p(☃xxxx).c();
      if (☃xxxxx.z()) {
         akw ☃xxxxxx = ☃.s(☃xxxx);
         if (☃xxxxxx instanceof og) {
            ☃ = (og)☃xxxxxx;
            if (☃ instanceof aky && ☃xxxxx instanceof afs) {
               ☃ = ((afs)☃xxxxx).f(☃, ☃xxxx);
            }
         }
      }

      if (☃ == null) {
         List<pk> ☃xxxxxx = ☃.a(null, new aug(☃ - 0.5, ☃ - 0.5, ☃ - 0.5, ☃ + 0.5, ☃ + 0.5, ☃ + 0.5), po.c);
         if (☃xxxxxx.size() > 0) {
            ☃ = (og)☃xxxxxx.get(☃.s.nextInt(☃xxxxxx.size()));
         }
      }

      return ☃;
   }

   private static boolean a(zx var0, zx var1) {
      if (☃.b() != ☃.b()) {
         return false;
      } else if (☃.i() != ☃.i()) {
         return false;
      } else {
         return ☃.b > ☃.c() ? false : zx.a(☃, ☃);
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
      this.g = ☃;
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
      return new xw(☃, this, ☃);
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
   }
}
