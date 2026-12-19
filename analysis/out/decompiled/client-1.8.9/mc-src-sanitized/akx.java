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
      this.k = snowman;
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
         boolean[] snowman = this.m();
         if (!Arrays.equals(snowman, this.i)) {
            this.i = snowman;
            alz snowmanx = this.b.p(this.v());
            if (!(snowmanx.c() instanceof afl)) {
               return;
            }

            for (int snowmanxx = 0; snowmanxx < afl.a.length; snowmanxx++) {
               snowmanx = snowmanx.a(afl.a[snowmanxx], snowman[snowmanxx]);
            }

            this.b.a(this.c, snowmanx, 2);
         }
      }
   }

   private boolean n() {
      if (this.g[3] != null && this.g[3].b > 0) {
         zx snowman = this.g[3];
         if (!snowman.b().l(snowman)) {
            return false;
         } else {
            boolean snowmanx = false;

            for (int snowmanxx = 0; snowmanxx < 3; snowmanxx++) {
               if (this.g[snowmanxx] != null && this.g[snowmanxx].b() == zy.bz) {
                  int snowmanxxx = this.g[snowmanxx].i();
                  int snowmanxxxx = this.c(snowmanxxx, snowman);
                  if (!aai.f(snowmanxxx) && aai.f(snowmanxxxx)) {
                     snowmanx = true;
                     break;
                  }

                  List<pf> snowmanxxxxx = zy.bz.e(snowmanxxx);
                  List<pf> snowmanxxxxxx = zy.bz.e(snowmanxxxx);
                  if ((snowmanxxx <= 0 || snowmanxxxxx != snowmanxxxxxx) && (snowmanxxxxx == null || !snowmanxxxxx.equals(snowmanxxxxxx) && snowmanxxxxxx != null) && snowmanxxx != snowmanxxxx) {
                     snowmanx = true;
                     break;
                  }
               }
            }

            return snowmanx;
         }
      } else {
         return false;
      }
   }

   private void o() {
      if (this.n()) {
         zx snowman = this.g[3];

         for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
            if (this.g[snowmanx] != null && this.g[snowmanx].b() == zy.bz) {
               int snowmanxx = this.g[snowmanx].i();
               int snowmanxxx = this.c(snowmanxx, snowman);
               List<pf> snowmanxxxx = zy.bz.e(snowmanxx);
               List<pf> snowmanxxxxx = zy.bz.e(snowmanxxx);
               if (snowmanxx > 0 && snowmanxxxx == snowmanxxxxx || snowmanxxxx != null && (snowmanxxxx.equals(snowmanxxxxx) || snowmanxxxxx == null)) {
                  if (!aai.f(snowmanxx) && aai.f(snowmanxxx)) {
                     this.g[snowmanx].b(snowmanxxx);
                  }
               } else if (snowmanxx != snowmanxxx) {
                  this.g[snowmanx].b(snowmanxxx);
               }
            }
         }

         if (snowman.b().r()) {
            this.g[3] = new zx(snowman.b().q());
         } else {
            this.g[3].b--;
            if (this.g[3].b <= 0) {
               this.g[3] = null;
            }
         }
      }
   }

   private int c(int var1, zx var2) {
      if (snowman == null) {
         return snowman;
      } else {
         return snowman.b().l(snowman) ? abe.a(snowman, snowman.b().j(snowman)) : snowman;
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      du snowman = snowman.c("Items", 10);
      this.g = new zx[this.o_()];

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         int snowmanxxx = snowmanxx.d("Slot");
         if (snowmanxxx >= 0 && snowmanxxx < this.g.length) {
            this.g[snowmanxxx] = zx.a(snowmanxx);
         }
      }

      this.h = snowman.e("BrewTime");
      if (snowman.b("CustomName", 8)) {
         this.k = snowman.j("CustomName");
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("BrewTime", (short)this.h);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.g.length; snowmanx++) {
         if (this.g[snowmanx] != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Slot", (byte)snowmanx);
            this.g[snowmanx].b(snowmanxx);
            snowman.a(snowmanxx);
         }
      }

      snowman.a("Items", snowman);
      if (this.l_()) {
         snowman.a("CustomName", this.k);
      }
   }

   @Override
   public zx a(int var1) {
      return snowman >= 0 && snowman < this.g.length ? this.g[snowman] : null;
   }

   @Override
   public zx a(int var1, int var2) {
      if (snowman >= 0 && snowman < this.g.length) {
         zx snowman = this.g[snowman];
         this.g[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (snowman >= 0 && snowman < this.g.length) {
         zx snowman = this.g[snowman];
         this.g[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      if (snowman >= 0 && snowman < this.g.length) {
         this.g[snowman] = snowman;
      }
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
      return snowman == 3 ? snowman.b().l(snowman) : snowman.b() == zy.bz || snowman.b() == zy.bA;
   }

   public boolean[] m() {
      boolean[] snowman = new boolean[3];

      for (int snowmanx = 0; snowmanx < 3; snowmanx++) {
         if (this.g[snowmanx] != null) {
            snowman[snowmanx] = true;
         }
      }

      return snowman;
   }

   @Override
   public int[] a(cq var1) {
      return snowman == cq.b ? a : f;
   }

   @Override
   public boolean a(int var1, zx var2, cq var3) {
      return this.b(snowman, snowman);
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
      return new xm(snowman, this);
   }

   @Override
   public int a_(int var1) {
      switch (snowman) {
         case 0:
            return this.h;
         default:
            return 0;
      }
   }

   @Override
   public void b(int var1, int var2) {
      switch (snowman) {
         case 0:
            this.h = snowman;
      }
   }

   @Override
   public int g() {
      return 1;
   }

   @Override
   public void l() {
      for (int snowman = 0; snowman < this.g.length; snowman++) {
         this.g[snowman] = null;
      }
   }
}
