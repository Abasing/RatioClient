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
         double snowman = this.j * 10 + 10;
         int snowmanx = 0;
         if (this.j >= 4 && this.k == this.l) {
            snowmanx = 1;
         }

         int snowmanxx = this.c.n();
         int snowmanxxx = this.c.o();
         int snowmanxxxx = this.c.p();
         aug snowmanxxxxx = new aug(snowmanxx, snowmanxxx, snowmanxxxx, snowmanxx + 1, snowmanxxx + 1, snowmanxxxx + 1).b(snowman, snowman, snowman).a(0.0, this.b.U(), 0.0);
         List<wn> snowmanxxxxxx = this.b.a(wn.class, snowmanxxxxx);

         for (wn snowmanxxxxxxx : snowmanxxxxxx) {
            snowmanxxxxxxx.c(new pf(this.k, 180, snowmanx, true, true));
         }

         if (this.j >= 4 && this.k != this.l && this.l > 0) {
            for (wn snowmanxxxxxxx : snowmanxxxxxx) {
               snowmanxxxxxxx.c(new pf(this.l, 180, 0, true, true));
            }
         }
      }
   }

   private void B() {
      int snowman = this.j;
      int snowmanx = this.c.n();
      int snowmanxx = this.c.o();
      int snowmanxxx = this.c.p();
      this.j = 0;
      this.f.clear();
      this.i = true;
      akv.a snowmanxxxx = new akv.a(tv.a(zd.a));
      this.f.add(snowmanxxxx);
      boolean snowmanxxxxx = true;
      cj.a snowmanxxxxxx = new cj.a();

      for (int snowmanxxxxxxx = snowmanxx + 1; snowmanxxxxxxx < 256; snowmanxxxxxxx++) {
         alz snowmanxxxxxxxx = this.b.p(snowmanxxxxxx.c(snowmanx, snowmanxxxxxxx, snowmanxxx));
         float[] snowmanxxxxxxxxx;
         if (snowmanxxxxxxxx.c() == afi.cG) {
            snowmanxxxxxxxxx = tv.a(snowmanxxxxxxxx.b(ajs.a));
         } else {
            if (snowmanxxxxxxxx.c() != afi.cH) {
               if (snowmanxxxxxxxx.c().p() >= 15 && snowmanxxxxxxxx.c() != afi.h) {
                  this.i = false;
                  this.f.clear();
                  break;
               }

               snowmanxxxx.a();
               continue;
            }

            snowmanxxxxxxxxx = tv.a(snowmanxxxxxxxx.b(ajt.a));
         }

         if (!snowmanxxxxx) {
            snowmanxxxxxxxxx = new float[]{(snowmanxxxx.b()[0] + snowmanxxxxxxxxx[0]) / 2.0F, (snowmanxxxx.b()[1] + snowmanxxxxxxxxx[1]) / 2.0F, (snowmanxxxx.b()[2] + snowmanxxxxxxxxx[2]) / 2.0F};
         }

         if (Arrays.equals(snowmanxxxxxxxxx, snowmanxxxx.b())) {
            snowmanxxxx.a();
         } else {
            snowmanxxxx = new akv.a(snowmanxxxxxxxxx);
            this.f.add(snowmanxxxx);
         }

         snowmanxxxxx = false;
      }

      if (this.i) {
         for (int snowmanxxxxxxx = 1; snowmanxxxxxxx <= 4; this.j = snowmanxxxxxxx++) {
            int snowmanxxxxxxxxxx = snowmanxx - snowmanxxxxxxx;
            if (snowmanxxxxxxxxxx < 0) {
               break;
            }

            boolean snowmanxxxxxxxxxxx = true;

            for (int snowmanxxxxxxxxxxxx = snowmanx - snowmanxxxxxxx; snowmanxxxxxxxxxxxx <= snowmanx + snowmanxxxxxxx && snowmanxxxxxxxxxxx; snowmanxxxxxxxxxxxx++) {
               for (int snowmanxxxxxxxxxxxxx = snowmanxxx - snowmanxxxxxxx; snowmanxxxxxxxxxxxxx <= snowmanxxx + snowmanxxxxxxx; snowmanxxxxxxxxxxxxx++) {
                  afh snowmanxxxxxxxxxxxxxx = this.b.p(new cj(snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxxxxxxxx)).c();
                  if (snowmanxxxxxxxxxxxxxx != afi.bT && snowmanxxxxxxxxxxxxxx != afi.R && snowmanxxxxxxxxxxxxxx != afi.ah && snowmanxxxxxxxxxxxxxx != afi.S) {
                     snowmanxxxxxxxxxxx = false;
                     break;
                  }
               }
            }

            if (!snowmanxxxxxxxxxxx) {
               break;
            }
         }

         if (this.j == 0) {
            this.i = false;
         }
      }

      if (!this.b.D && this.j == 4 && snowman < this.j) {
         for (wn snowmanxxxxxxx : this.b.a(wn.class, new aug(snowmanx, snowmanxx, snowmanxxx, snowmanx, snowmanxx - 4, snowmanxxx).b(10.0, 5.0, 10.0))) {
            snowmanxxxxxxx.b(mr.K);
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
         int snowman = (int)(this.b.K() - this.g);
         this.g = this.b.K();
         if (snowman > 1) {
            this.h -= snowman / 40.0F;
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
      dn snowman = new dn();
      this.b(snowman);
      return new ft(this.c, 3, snowman);
   }

   @Override
   public double s() {
      return 65536.0;
   }

   private int h(int var1) {
      if (snowman >= 0 && snowman < pe.a.length && pe.a[snowman] != null) {
         pe snowman = pe.a[snowman];
         return snowman != pe.c && snowman != pe.e && snowman != pe.m && snowman != pe.j && snowman != pe.g && snowman != pe.l ? 0 : snowman;
      } else {
         return 0;
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.k = this.h(snowman.f("Primary"));
      this.l = this.h(snowman.f("Secondary"));
      this.j = snowman.f("Levels");
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Primary", this.k);
      snowman.a("Secondary", this.l);
      snowman.a("Levels", this.j);
   }

   @Override
   public int o_() {
      return 1;
   }

   @Override
   public zx a(int var1) {
      return snowman == 0 ? this.m : null;
   }

   @Override
   public zx a(int var1, int var2) {
      if (snowman != 0 || this.m == null) {
         return null;
      } else if (snowman >= this.m.b) {
         zx snowman = this.m;
         this.m = null;
         return snowman;
      } else {
         this.m.b -= snowman;
         return new zx(this.m.b(), snowman, this.m.i());
      }
   }

   @Override
   public zx b(int var1) {
      if (snowman == 0 && this.m != null) {
         zx snowman = this.m;
         this.m = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      if (snowman == 0) {
         this.m = snowman;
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
      this.n = snowman;
   }

   @Override
   public int q_() {
      return 1;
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
      return snowman.b() == zy.bO || snowman.b() == zy.i || snowman.b() == zy.k || snowman.b() == zy.j;
   }

   @Override
   public String k() {
      return "minecraft:beacon";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xl(snowman, this);
   }

   @Override
   public int a_(int var1) {
      switch (snowman) {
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
      switch (snowman) {
         case 0:
            this.j = snowman;
            break;
         case 1:
            this.k = this.h(snowman);
            break;
         case 2:
            this.l = this.h(snowman);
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
      if (snowman == 1) {
         this.m();
         return true;
      } else {
         return super.c(snowman, snowman);
      }
   }

   public static class a {
      private final float[] a;
      private int b;

      public a(float[] var1) {
         this.a = snowman;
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
