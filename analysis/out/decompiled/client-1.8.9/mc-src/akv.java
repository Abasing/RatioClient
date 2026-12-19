import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;

public class akv extends alk implements km, og {
   public static final pe[][] a = new pe[][]{{pe.c, pe.e}, {pe.m, pe.j}, {pe.g}, {pe.l}};
   private final List<akv.a> f = Lists.newArrayList();
   private long g;
   private float h;
   private boolean i;
   private int j = -1;
   private int k;
   private int l;
   private zx m;
   private String n;

   @Override
   public void c() {
      if (this.b.K() % 80L == 0L) {
         this.m();
      }
   }

   public void m() {
      this.B();
      this.A();
   }

   private void A() {
      if (this.i && this.j > 0 && !this.b.D && this.k > 0) {
         double ☃ = this.j * 10 + 10;
         int ☃x = 0;
         if (this.j >= 4 && this.k == this.l) {
            ☃x = 1;
         }

         int ☃xx = this.c.n();
         int ☃xxx = this.c.o();
         int ☃xxxx = this.c.p();
         aug ☃xxxxx = new aug(☃xx, ☃xxx, ☃xxxx, ☃xx + 1, ☃xxx + 1, ☃xxxx + 1).b(☃, ☃, ☃).a(0.0, this.b.U(), 0.0);
         List<wn> ☃xxxxxx = this.b.a(wn.class, ☃xxxxx);

         for (wn ☃xxxxxxx : ☃xxxxxx) {
            ☃xxxxxxx.c(new pf(this.k, 180, ☃x, true, true));
         }

         if (this.j >= 4 && this.k != this.l && this.l > 0) {
            for (wn ☃xxxxxxx : ☃xxxxxx) {
               ☃xxxxxxx.c(new pf(this.l, 180, 0, true, true));
            }
         }
      }
   }

   private void B() {
      int ☃ = this.j;
      int ☃x = this.c.n();
      int ☃xx = this.c.o();
      int ☃xxx = this.c.p();
      this.j = 0;
      this.f.clear();
      this.i = true;
      akv.a ☃xxxx = new akv.a(tv.a(zd.a));
      this.f.add(☃xxxx);
      boolean ☃xxxxx = true;
      cj.a ☃xxxxxx = new cj.a();

      for (int ☃xxxxxxx = ☃xx + 1; ☃xxxxxxx < 256; ☃xxxxxxx++) {
         alz ☃xxxxxxxx = this.b.p(☃xxxxxx.c(☃x, ☃xxxxxxx, ☃xxx));
         float[] ☃xxxxxxxxx;
         if (☃xxxxxxxx.c() == afi.cG) {
            ☃xxxxxxxxx = tv.a(☃xxxxxxxx.b(ajs.a));
         } else {
            if (☃xxxxxxxx.c() != afi.cH) {
               if (☃xxxxxxxx.c().p() >= 15 && ☃xxxxxxxx.c() != afi.h) {
                  this.i = false;
                  this.f.clear();
                  break;
               }

               ☃xxxx.a();
               continue;
            }

            ☃xxxxxxxxx = tv.a(☃xxxxxxxx.b(ajt.a));
         }

         if (!☃xxxxx) {
            ☃xxxxxxxxx = new float[]{(☃xxxx.b()[0] + ☃xxxxxxxxx[0]) / 2.0F, (☃xxxx.b()[1] + ☃xxxxxxxxx[1]) / 2.0F, (☃xxxx.b()[2] + ☃xxxxxxxxx[2]) / 2.0F};
         }

         if (Arrays.equals(☃xxxxxxxxx, ☃xxxx.b())) {
            ☃xxxx.a();
         } else {
            ☃xxxx = new akv.a(☃xxxxxxxxx);
            this.f.add(☃xxxx);
         }

         ☃xxxxx = false;
      }

      if (this.i) {
         for (int ☃xxxxxxx = 1; ☃xxxxxxx <= 4; this.j = ☃xxxxxxx++) {
            int ☃xxxxxxxxxx = ☃xx - ☃xxxxxxx;
            if (☃xxxxxxxxxx < 0) {
               break;
            }

            boolean ☃xxxxxxxxxxx = true;

            for (int ☃xxxxxxxxxxxx = ☃x - ☃xxxxxxx; ☃xxxxxxxxxxxx <= ☃x + ☃xxxxxxx && ☃xxxxxxxxxxx; ☃xxxxxxxxxxxx++) {
               for (int ☃xxxxxxxxxxxxx = ☃xxx - ☃xxxxxxx; ☃xxxxxxxxxxxxx <= ☃xxx + ☃xxxxxxx; ☃xxxxxxxxxxxxx++) {
                  afh ☃xxxxxxxxxxxxxx = this.b.p(new cj(☃xxxxxxxxxxxx, ☃xxxxxxxxxx, ☃xxxxxxxxxxxxx)).c();
                  if (☃xxxxxxxxxxxxxx != afi.bT && ☃xxxxxxxxxxxxxx != afi.R && ☃xxxxxxxxxxxxxx != afi.ah && ☃xxxxxxxxxxxxxx != afi.S) {
                     ☃xxxxxxxxxxx = false;
                     break;
                  }
               }
            }

            if (!☃xxxxxxxxxxx) {
               break;
            }
         }

         if (this.j == 0) {
            this.i = false;
         }
      }

      if (!this.b.D && this.j == 4 && ☃ < this.j) {
         for (wn ☃xxxxxxx : this.b.a(wn.class, new aug(☃x, ☃xx, ☃xxx, ☃x, ☃xx - 4, ☃xxx).b(10.0, 5.0, 10.0))) {
            ☃xxxxxxx.b(mr.K);
         }
      }
   }

   public List<akv.a> n() {
      return this.f;
   }

   public float o() {
      if (!this.i) {
         return 0.0F;
      } else {
         int ☃ = (int)(this.b.K() - this.g);
         this.g = this.b.K();
         if (☃ > 1) {
            this.h -= ☃ / 40.0F;
            if (this.h < 0.0F) {
               this.h = 0.0F;
            }
         }

         this.h += 0.025F;
         if (this.h > 1.0F) {
            this.h = 1.0F;
         }

         return this.h;
      }
   }

   @Override
   public ff y_() {
      dn ☃ = new dn();
      this.b(☃);
      return new ft(this.c, 3, ☃);
   }

   @Override
   public double s() {
      return 65536.0;
   }

   private int h(int var1) {
      if (☃ >= 0 && ☃ < pe.a.length && pe.a[☃] != null) {
         pe ☃ = pe.a[☃];
         return ☃ != pe.c && ☃ != pe.e && ☃ != pe.m && ☃ != pe.j && ☃ != pe.g && ☃ != pe.l ? 0 : ☃;
      } else {
         return 0;
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.k = this.h(☃.f("Primary"));
      this.l = this.h(☃.f("Secondary"));
      this.j = ☃.f("Levels");
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("Primary", this.k);
      ☃.a("Secondary", this.l);
      ☃.a("Levels", this.j);
   }

   @Override
   public int o_() {
      return 1;
   }

   @Override
   public zx a(int var1) {
      return ☃ == 0 ? this.m : null;
   }

   @Override
   public zx a(int var1, int var2) {
      if (☃ != 0 || this.m == null) {
         return null;
      } else if (☃ >= this.m.b) {
         zx ☃ = this.m;
         this.m = null;
         return ☃;
      } else {
         this.m.b -= ☃;
         return new zx(this.m.b(), ☃, this.m.i());
      }
   }

   @Override
   public zx b(int var1) {
      if (☃ == 0 && this.m != null) {
         zx ☃ = this.m;
         this.m = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      if (☃ == 0) {
         this.m = ☃;
      }
   }

   @Override
   public String e_() {
      return this.l_() ? this.n : "container.beacon";
   }

   @Override
   public boolean l_() {
      return this.n != null && this.n.length() > 0;
   }

   public void a(String var1) {
      this.n = ☃;
   }

   @Override
   public int q_() {
      return 1;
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
      return ☃.b() == zy.bO || ☃.b() == zy.i || ☃.b() == zy.k || ☃.b() == zy.j;
   }

   @Override
   public String k() {
      return "minecraft:beacon";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xl(☃, this);
   }

   @Override
   public int a_(int var1) {
      switch (☃) {
         case 0:
            return this.j;
         case 1:
            return this.k;
         case 2:
            return this.l;
         default:
            return 0;
      }
   }

   @Override
   public void b(int var1, int var2) {
      switch (☃) {
         case 0:
            this.j = ☃;
            break;
         case 1:
            this.k = this.h(☃);
            break;
         case 2:
            this.l = this.h(☃);
      }
   }

   @Override
   public int g() {
      return 3;
   }

   @Override
   public void l() {
      this.m = null;
   }

   @Override
   public boolean c(int var1, int var2) {
      if (☃ == 1) {
         this.m();
         return true;
      } else {
         return super.c(☃, ☃);
      }
   }

   public static class a {
      private final float[] a;
      private int b;

      public a(float[] var1) {
         this.a = ☃;
         this.b = 1;
      }

      protected void a() {
         this.b++;
      }

      public float[] b() {
         return this.a;
      }

      public int c() {
         return this.b;
      }
   }
}
