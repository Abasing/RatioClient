import java.util.Arrays;
import java.util.List;

public class akx extends alk implements km, ot {
   private static final int[] a = new int[]{3};
   private static final int[] f = new int[]{0, 1, 2};
   private zx[] g = new zx[4];
   private int h;
   private boolean[] i;
   private zw j;
   private String k;

   @Override
   public String e_() {
      return this.l_() ? this.k : "container.brewing";
   }

   @Override
   public boolean l_() {
      return this.k != null && this.k.length() > 0;
   }

   public void a(String var1) {
      this.k = ☃;
   }

   @Override
   public int o_() {
      return this.g.length;
   }

   @Override
   public void c() {
      if (this.h > 0) {
         this.h--;
         if (this.h == 0) {
            this.o();
            this.p_();
         } else if (!this.n()) {
            this.h = 0;
            this.p_();
         } else if (this.j != this.g[3].b()) {
            this.h = 0;
            this.p_();
         }
      } else if (this.n()) {
         this.h = 400;
         this.j = this.g[3].b();
      }

      if (!this.b.D) {
         boolean[] ☃ = this.m();
         if (!Arrays.equals(☃, this.i)) {
            this.i = ☃;
            alz ☃x = this.b.p(this.v());
            if (!(☃x.c() instanceof afl)) {
               return;
            }

            for (int ☃xx = 0; ☃xx < afl.a.length; ☃xx++) {
               ☃x = ☃x.a(afl.a[☃xx], ☃[☃xx]);
            }

            this.b.a(this.c, ☃x, 2);
         }
      }
   }

   private boolean n() {
      if (this.g[3] != null && this.g[3].b > 0) {
         zx ☃ = this.g[3];
         if (!☃.b().l(☃)) {
            return false;
         } else {
            boolean ☃x = false;

            for (int ☃xx = 0; ☃xx < 3; ☃xx++) {
               if (this.g[☃xx] != null && this.g[☃xx].b() == zy.bz) {
                  int ☃xxx = this.g[☃xx].i();
                  int ☃xxxx = this.c(☃xxx, ☃);
                  if (!aai.f(☃xxx) && aai.f(☃xxxx)) {
                     ☃x = true;
                     break;
                  }

                  List<pf> ☃xxxxx = zy.bz.e(☃xxx);
                  List<pf> ☃xxxxxx = zy.bz.e(☃xxxx);
                  if ((☃xxx <= 0 || ☃xxxxx != ☃xxxxxx) && (☃xxxxx == null || !☃xxxxx.equals(☃xxxxxx) && ☃xxxxxx != null) && ☃xxx != ☃xxxx) {
                     ☃x = true;
                     break;
                  }
               }
            }

            return ☃x;
         }
      } else {
         return false;
      }
   }

   private void o() {
      if (this.n()) {
         zx ☃ = this.g[3];

         for (int ☃x = 0; ☃x < 3; ☃x++) {
            if (this.g[☃x] != null && this.g[☃x].b() == zy.bz) {
               int ☃xx = this.g[☃x].i();
               int ☃xxx = this.c(☃xx, ☃);
               List<pf> ☃xxxx = zy.bz.e(☃xx);
               List<pf> ☃xxxxx = zy.bz.e(☃xxx);
               if (☃xx > 0 && ☃xxxx == ☃xxxxx || ☃xxxx != null && (☃xxxx.equals(☃xxxxx) || ☃xxxxx == null)) {
                  if (!aai.f(☃xx) && aai.f(☃xxx)) {
                     this.g[☃x].b(☃xxx);
                  }
               } else if (☃xx != ☃xxx) {
                  this.g[☃x].b(☃xxx);
               }
            }
         }

         if (☃.b().r()) {
            this.g[3] = new zx(☃.b().q());
         } else {
            this.g[3].b--;
            if (this.g[3].b <= 0) {
               this.g[3] = null;
            }
         }
      }
   }

   private int c(int var1, zx var2) {
      if (☃ == null) {
         return ☃;
      } else {
         return ☃.b().l(☃) ? abe.a(☃, ☃.b().j(☃)) : ☃;
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      du ☃ = ☃.c("Items", 10);
      this.g = new zx[this.o_()];

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         int ☃xxx = ☃xx.d("Slot");
         if (☃xxx >= 0 && ☃xxx < this.g.length) {
            this.g[☃xxx] = zx.a(☃xx);
         }
      }

      this.h = ☃.e("BrewTime");
      if (☃.b("CustomName", 8)) {
         this.k = ☃.j("CustomName");
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("BrewTime", (short)this.h);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.g.length; ☃x++) {
         if (this.g[☃x] != null) {
            dn ☃xx = new dn();
            ☃xx.a("Slot", (byte)☃x);
            this.g[☃x].b(☃xx);
            ☃.a(☃xx);
         }
      }

      ☃.a("Items", ☃);
      if (this.l_()) {
         ☃.a("CustomName", this.k);
      }
   }

   @Override
   public zx a(int var1) {
      return ☃ >= 0 && ☃ < this.g.length ? this.g[☃] : null;
   }

   @Override
   public zx a(int var1, int var2) {
      if (☃ >= 0 && ☃ < this.g.length) {
         zx ☃ = this.g[☃];
         this.g[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (☃ >= 0 && ☃ < this.g.length) {
         zx ☃ = this.g[☃];
         this.g[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      if (☃ >= 0 && ☃ < this.g.length) {
         this.g[☃] = ☃;
      }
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
      return ☃ == 3 ? ☃.b().l(☃) : ☃.b() == zy.bz || ☃.b() == zy.bA;
   }

   public boolean[] m() {
      boolean[] ☃ = new boolean[3];

      for (int ☃x = 0; ☃x < 3; ☃x++) {
         if (this.g[☃x] != null) {
            ☃[☃x] = true;
         }
      }

      return ☃;
   }

   @Override
   public int[] a(cq var1) {
      return ☃ == cq.b ? a : f;
   }

   @Override
   public boolean a(int var1, zx var2, cq var3) {
      return this.b(☃, ☃);
   }

   @Override
   public boolean b(int var1, zx var2, cq var3) {
      return true;
   }

   @Override
   public String k() {
      return "minecraft:brewing_stand";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xm(☃, this);
   }

   @Override
   public int a_(int var1) {
      switch (☃) {
         case 0:
            return this.h;
         default:
            return 0;
      }
   }

   @Override
   public void b(int var1, int var2) {
      switch (☃) {
         case 0:
            this.h = ☃;
      }
   }

   @Override
   public int g() {
      return 1;
   }

   @Override
   public void l() {
      for (int ☃ = 0; ☃ < this.g.length; ☃++) {
         this.g[☃] = null;
      }
   }
}
