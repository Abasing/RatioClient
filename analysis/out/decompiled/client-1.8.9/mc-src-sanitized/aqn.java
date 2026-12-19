import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aqn {
   public static void a() {
      aqr.a(aqn.a.class, "TeDP");
      aqr.a(aqn.b.class, "TeJP");
      aqr.a(aqn.d.class, "TeSH");
   }

   public static class a extends aqn.c {
      private boolean[] e = new boolean[4];
      private static final List<ob> f = Lists.newArrayList(
         new ob[]{
            new ob(zy.i, 0, 1, 3, 3),
            new ob(zy.j, 0, 1, 5, 10),
            new ob(zy.k, 0, 2, 7, 15),
            new ob(zy.bO, 0, 1, 3, 2),
            new ob(zy.aX, 0, 4, 6, 20),
            new ob(zy.bt, 0, 3, 7, 16),
            new ob(zy.aA, 0, 1, 1, 3),
            new ob(zy.ck, 0, 1, 1, 1),
            new ob(zy.cl, 0, 1, 1, 1),
            new ob(zy.cm, 0, 1, 1, 1)
         }
      );

      public a() {
      }

      public a(Random var1, int var2, int var3) {
         super(snowman, snowman, 64, snowman, 21, 15, 21);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("hasPlacedChest0", this.e[0]);
         snowman.a("hasPlacedChest1", this.e[1]);
         snowman.a("hasPlacedChest2", this.e[2]);
         snowman.a("hasPlacedChest3", this.e[3]);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.e[0] = snowman.n("hasPlacedChest0");
         this.e[1] = snowman.n("hasPlacedChest1");
         this.e[2] = snowman.n("hasPlacedChest2");
         this.e[3] = snowman.n("hasPlacedChest3");
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, -4, 0, this.a - 1, 0, this.c - 1, afi.A.Q(), afi.A.Q(), false);

         for (int snowman = 1; snowman <= 9; snowman++) {
            this.a(snowman, snowman, snowman, snowman, snowman, this.a - 1 - snowman, snowman, this.c - 1 - snowman, afi.A.Q(), afi.A.Q(), false);
            this.a(snowman, snowman, snowman + 1, snowman, snowman + 1, this.a - 2 - snowman, snowman, this.c - 2 - snowman, afi.a.Q(), afi.a.Q(), false);
         }

         for (int snowman = 0; snowman < this.a; snowman++) {
            for (int snowmanx = 0; snowmanx < this.c; snowmanx++) {
               int snowmanxx = -5;
               this.b(snowman, afi.A.Q(), snowman, snowmanxx, snowmanx, snowman);
            }
         }

         int snowman = this.a(afi.bO, 3);
         int snowmanx = this.a(afi.bO, 2);
         int snowmanxx = this.a(afi.bO, 0);
         int snowmanxxx = this.a(afi.bO, 1);
         int snowmanxxxx = ~zd.b.b() & 15;
         int snowmanxxxxx = ~zd.l.b() & 15;
         this.a(snowman, snowman, 0, 0, 0, 4, 9, 4, afi.A.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 1, 10, 1, 3, 10, 3, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, afi.bO.a(snowman), 2, 10, 0, snowman);
         this.a(snowman, afi.bO.a(snowmanx), 2, 10, 4, snowman);
         this.a(snowman, afi.bO.a(snowmanxx), 0, 10, 2, snowman);
         this.a(snowman, afi.bO.a(snowmanxxx), 4, 10, 2, snowman);
         this.a(snowman, snowman, this.a - 5, 0, 0, this.a - 1, 9, 4, afi.A.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, this.a - 4, 10, 1, this.a - 2, 10, 3, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, afi.bO.a(snowman), this.a - 3, 10, 0, snowman);
         this.a(snowman, afi.bO.a(snowmanx), this.a - 3, 10, 4, snowman);
         this.a(snowman, afi.bO.a(snowmanxx), this.a - 5, 10, 2, snowman);
         this.a(snowman, afi.bO.a(snowmanxxx), this.a - 1, 10, 2, snowman);
         this.a(snowman, snowman, 8, 0, 0, 12, 4, 4, afi.A.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 9, 1, 0, 11, 3, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, afi.A.a(aji.a.c.a()), 9, 1, 1, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 9, 2, 1, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 9, 3, 1, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 10, 3, 1, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 11, 3, 1, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 11, 2, 1, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 11, 1, 1, snowman);
         this.a(snowman, snowman, 4, 1, 1, 8, 3, 3, afi.A.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 4, 1, 2, 8, 2, 2, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 12, 1, 1, 16, 3, 3, afi.A.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 12, 1, 2, 16, 2, 2, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 5, 4, 5, this.a - 6, 4, this.c - 6, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, 9, 4, 9, 11, 4, 11, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 8, 1, 8, 8, 3, 8, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, snowman, 12, 1, 8, 12, 3, 8, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, snowman, 8, 1, 12, 8, 3, 12, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, snowman, 12, 1, 12, 12, 3, 12, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, snowman, 1, 1, 5, 4, 4, 11, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, this.a - 5, 1, 5, this.a - 2, 4, 11, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, 6, 7, 9, 6, 7, 11, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, this.a - 7, 7, 9, this.a - 7, 7, 11, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, 5, 5, 9, 5, 7, 11, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, snowman, this.a - 6, 5, 9, this.a - 6, 7, 11, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, afi.a.Q(), 5, 5, 10, snowman);
         this.a(snowman, afi.a.Q(), 5, 6, 10, snowman);
         this.a(snowman, afi.a.Q(), 6, 6, 10, snowman);
         this.a(snowman, afi.a.Q(), this.a - 6, 5, 10, snowman);
         this.a(snowman, afi.a.Q(), this.a - 6, 6, 10, snowman);
         this.a(snowman, afi.a.Q(), this.a - 7, 6, 10, snowman);
         this.a(snowman, snowman, 2, 4, 4, 2, 6, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, this.a - 3, 4, 4, this.a - 3, 6, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, afi.bO.a(snowman), 2, 4, 5, snowman);
         this.a(snowman, afi.bO.a(snowman), 2, 3, 4, snowman);
         this.a(snowman, afi.bO.a(snowman), this.a - 3, 4, 5, snowman);
         this.a(snowman, afi.bO.a(snowman), this.a - 3, 3, 4, snowman);
         this.a(snowman, snowman, 1, 1, 3, 2, 2, 3, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, this.a - 3, 1, 3, this.a - 2, 2, 3, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, afi.bO.Q(), 1, 1, 2, snowman);
         this.a(snowman, afi.bO.Q(), this.a - 2, 1, 2, snowman);
         this.a(snowman, afi.U.a(akb.a.b.a()), 1, 2, 2, snowman);
         this.a(snowman, afi.U.a(akb.a.b.a()), this.a - 2, 2, 2, snowman);
         this.a(snowman, afi.bO.a(snowmanxxx), 2, 1, 2, snowman);
         this.a(snowman, afi.bO.a(snowmanxx), this.a - 3, 1, 2, snowman);
         this.a(snowman, snowman, 4, 3, 5, 4, 3, 18, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, this.a - 5, 3, 5, this.a - 5, 3, 17, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, 3, 1, 5, 4, 2, 16, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, this.a - 6, 1, 5, this.a - 5, 2, 16, afi.a.Q(), afi.a.Q(), false);

         for (int snowmanxxxxxx = 5; snowmanxxxxxx <= 17; snowmanxxxxxx += 2) {
            this.a(snowman, afi.A.a(aji.a.c.a()), 4, 1, snowmanxxxxxx, snowman);
            this.a(snowman, afi.A.a(aji.a.b.a()), 4, 2, snowmanxxxxxx, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), this.a - 5, 1, snowmanxxxxxx, snowman);
            this.a(snowman, afi.A.a(aji.a.b.a()), this.a - 5, 2, snowmanxxxxxx, snowman);
         }

         this.a(snowman, afi.cu.a(snowmanxxxx), 10, 0, 7, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 10, 0, 8, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 9, 0, 9, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 11, 0, 9, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 8, 0, 10, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 12, 0, 10, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 7, 0, 10, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 13, 0, 10, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 9, 0, 11, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 11, 0, 11, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 10, 0, 12, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 10, 0, 13, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxxx), 10, 0, 10, snowman);

         for (int snowmanxxxxxx = 0; snowmanxxxxxx <= this.a - 1; snowmanxxxxxx += this.a - 1) {
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 2, 1, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 2, 2, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 2, 3, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 3, 1, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 3, 2, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 3, 3, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 4, 1, snowman);
            this.a(snowman, afi.A.a(aji.a.b.a()), snowmanxxxxxx, 4, 2, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 4, 3, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 5, 1, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 5, 2, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 5, 3, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 6, 1, snowman);
            this.a(snowman, afi.A.a(aji.a.b.a()), snowmanxxxxxx, 6, 2, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 6, 3, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 7, 1, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 7, 2, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 7, 3, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 8, 1, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 8, 2, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 8, 3, snowman);
         }

         for (int snowmanxxxxxx = 2; snowmanxxxxxx <= this.a - 3; snowmanxxxxxx += this.a - 3 - 2) {
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx - 1, 2, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 2, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx + 1, 2, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx - 1, 3, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 3, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx + 1, 3, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx - 1, 4, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.b.a()), snowmanxxxxxx, 4, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx + 1, 4, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx - 1, 5, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 5, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx + 1, 5, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx - 1, 6, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.b.a()), snowmanxxxxxx, 6, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx + 1, 6, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx - 1, 7, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx, 7, 0, snowman);
            this.a(snowman, afi.cu.a(snowmanxxxx), snowmanxxxxxx + 1, 7, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx - 1, 8, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx, 8, 0, snowman);
            this.a(snowman, afi.A.a(aji.a.c.a()), snowmanxxxxxx + 1, 8, 0, snowman);
         }

         this.a(snowman, snowman, 8, 4, 0, 12, 6, 0, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, afi.a.Q(), 8, 6, 0, snowman);
         this.a(snowman, afi.a.Q(), 12, 6, 0, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 9, 5, 0, snowman);
         this.a(snowman, afi.A.a(aji.a.b.a()), 10, 5, 0, snowman);
         this.a(snowman, afi.cu.a(snowmanxxxx), 11, 5, 0, snowman);
         this.a(snowman, snowman, 8, -14, 8, 12, -11, 12, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, snowman, 8, -10, 8, 12, -10, 12, afi.A.a(aji.a.b.a()), afi.A.a(aji.a.b.a()), false);
         this.a(snowman, snowman, 8, -9, 8, 12, -9, 12, afi.A.a(aji.a.c.a()), afi.A.a(aji.a.c.a()), false);
         this.a(snowman, snowman, 8, -8, 8, 12, -1, 12, afi.A.Q(), afi.A.Q(), false);
         this.a(snowman, snowman, 9, -11, 9, 11, -1, 11, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, afi.az.Q(), 10, -11, 10, snowman);
         this.a(snowman, snowman, 9, -13, 9, 11, -13, 11, afi.W.Q(), afi.a.Q(), false);
         this.a(snowman, afi.a.Q(), 8, -11, 10, snowman);
         this.a(snowman, afi.a.Q(), 8, -10, 10, snowman);
         this.a(snowman, afi.A.a(aji.a.b.a()), 7, -10, 10, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 7, -11, 10, snowman);
         this.a(snowman, afi.a.Q(), 12, -11, 10, snowman);
         this.a(snowman, afi.a.Q(), 12, -10, 10, snowman);
         this.a(snowman, afi.A.a(aji.a.b.a()), 13, -10, 10, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 13, -11, 10, snowman);
         this.a(snowman, afi.a.Q(), 10, -11, 8, snowman);
         this.a(snowman, afi.a.Q(), 10, -10, 8, snowman);
         this.a(snowman, afi.A.a(aji.a.b.a()), 10, -10, 7, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 10, -11, 7, snowman);
         this.a(snowman, afi.a.Q(), 10, -11, 12, snowman);
         this.a(snowman, afi.a.Q(), 10, -10, 12, snowman);
         this.a(snowman, afi.A.a(aji.a.b.a()), 10, -10, 13, snowman);
         this.a(snowman, afi.A.a(aji.a.c.a()), 10, -11, 13, snowman);

         for (cq snowmanxxxxxx : cq.c.a) {
            if (!this.e[snowmanxxxxxx.b()]) {
               int snowmanxxxxxxx = snowmanxxxxxx.g() * 2;
               int snowmanxxxxxxxx = snowmanxxxxxx.i() * 2;
               this.e[snowmanxxxxxx.b()] = this.a(snowman, snowman, snowman, 10 + snowmanxxxxxxx, -11, 10 + snowmanxxxxxxxx, ob.a(f, zy.cd.b(snowman)), 2 + snowman.nextInt(5));
            }
         }

         return true;
      }
   }

   public static class b extends aqn.c {
      private boolean e;
      private boolean f;
      private boolean g;
      private boolean h;
      private static final List<ob> i = Lists.newArrayList(
         new ob[]{
            new ob(zy.i, 0, 1, 3, 3),
            new ob(zy.j, 0, 1, 5, 10),
            new ob(zy.k, 0, 2, 7, 15),
            new ob(zy.bO, 0, 1, 3, 2),
            new ob(zy.aX, 0, 4, 6, 20),
            new ob(zy.bt, 0, 3, 7, 16),
            new ob(zy.aA, 0, 1, 1, 3),
            new ob(zy.ck, 0, 1, 1, 1),
            new ob(zy.cl, 0, 1, 1, 1),
            new ob(zy.cm, 0, 1, 1, 1)
         }
      );
      private static final List<ob> j = Lists.newArrayList(new ob[]{new ob(zy.g, 0, 2, 7, 30)});
      private static aqn.b.a k = new aqn.b.a();

      public b() {
      }

      public b(Random var1, int var2, int var3) {
         super(snowman, snowman, 64, snowman, 12, 10, 15);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("placedMainChest", this.e);
         snowman.a("placedHiddenChest", this.f);
         snowman.a("placedTrap1", this.g);
         snowman.a("placedTrap2", this.h);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.e = snowman.n("placedMainChest");
         this.f = snowman.n("placedHiddenChest");
         this.g = snowman.n("placedTrap1");
         this.h = snowman.n("placedTrap2");
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (!this.a(snowman, snowman, 0)) {
            return false;
         } else {
            int snowman = this.a(afi.aw, 3);
            int snowmanx = this.a(afi.aw, 2);
            int snowmanxx = this.a(afi.aw, 0);
            int snowmanxxx = this.a(afi.aw, 1);
            this.a(snowman, snowman, 0, -4, 0, this.a - 1, 0, this.c - 1, false, snowman, k);
            this.a(snowman, snowman, 2, 1, 2, 9, 2, 2, false, snowman, k);
            this.a(snowman, snowman, 2, 1, 12, 9, 2, 12, false, snowman, k);
            this.a(snowman, snowman, 2, 1, 3, 2, 2, 11, false, snowman, k);
            this.a(snowman, snowman, 9, 1, 3, 9, 2, 11, false, snowman, k);
            this.a(snowman, snowman, 1, 3, 1, 10, 6, 1, false, snowman, k);
            this.a(snowman, snowman, 1, 3, 13, 10, 6, 13, false, snowman, k);
            this.a(snowman, snowman, 1, 3, 2, 1, 6, 12, false, snowman, k);
            this.a(snowman, snowman, 10, 3, 2, 10, 6, 12, false, snowman, k);
            this.a(snowman, snowman, 2, 3, 2, 9, 3, 12, false, snowman, k);
            this.a(snowman, snowman, 2, 6, 2, 9, 6, 12, false, snowman, k);
            this.a(snowman, snowman, 3, 7, 3, 8, 7, 11, false, snowman, k);
            this.a(snowman, snowman, 4, 8, 4, 7, 8, 10, false, snowman, k);
            this.a(snowman, snowman, 3, 1, 3, 8, 2, 11);
            this.a(snowman, snowman, 4, 3, 6, 7, 3, 9);
            this.a(snowman, snowman, 2, 4, 2, 9, 5, 12);
            this.a(snowman, snowman, 4, 6, 5, 7, 6, 9);
            this.a(snowman, snowman, 5, 7, 6, 6, 7, 8);
            this.a(snowman, snowman, 5, 1, 2, 6, 2, 2);
            this.a(snowman, snowman, 5, 2, 12, 6, 2, 12);
            this.a(snowman, snowman, 5, 5, 1, 6, 5, 1);
            this.a(snowman, snowman, 5, 5, 13, 6, 5, 13);
            this.a(snowman, afi.a.Q(), 1, 5, 5, snowman);
            this.a(snowman, afi.a.Q(), 10, 5, 5, snowman);
            this.a(snowman, afi.a.Q(), 1, 5, 9, snowman);
            this.a(snowman, afi.a.Q(), 10, 5, 9, snowman);

            for (int snowmanxxxx = 0; snowmanxxxx <= 14; snowmanxxxx += 14) {
               this.a(snowman, snowman, 2, 4, snowmanxxxx, 2, 5, snowmanxxxx, false, snowman, k);
               this.a(snowman, snowman, 4, 4, snowmanxxxx, 4, 5, snowmanxxxx, false, snowman, k);
               this.a(snowman, snowman, 7, 4, snowmanxxxx, 7, 5, snowmanxxxx, false, snowman, k);
               this.a(snowman, snowman, 9, 4, snowmanxxxx, 9, 5, snowmanxxxx, false, snowman, k);
            }

            this.a(snowman, snowman, 5, 6, 0, 6, 6, 0, false, snowman, k);

            for (int snowmanxxxx = 0; snowmanxxxx <= 11; snowmanxxxx += 11) {
               for (int snowmanxxxxx = 2; snowmanxxxxx <= 12; snowmanxxxxx += 2) {
                  this.a(snowman, snowman, snowmanxxxx, 4, snowmanxxxxx, snowmanxxxx, 5, snowmanxxxxx, false, snowman, k);
               }

               this.a(snowman, snowman, snowmanxxxx, 6, 5, snowmanxxxx, 6, 5, false, snowman, k);
               this.a(snowman, snowman, snowmanxxxx, 6, 9, snowmanxxxx, 6, 9, false, snowman, k);
            }

            this.a(snowman, snowman, 2, 7, 2, 2, 9, 2, false, snowman, k);
            this.a(snowman, snowman, 9, 7, 2, 9, 9, 2, false, snowman, k);
            this.a(snowman, snowman, 2, 7, 12, 2, 9, 12, false, snowman, k);
            this.a(snowman, snowman, 9, 7, 12, 9, 9, 12, false, snowman, k);
            this.a(snowman, snowman, 4, 9, 4, 4, 9, 4, false, snowman, k);
            this.a(snowman, snowman, 7, 9, 4, 7, 9, 4, false, snowman, k);
            this.a(snowman, snowman, 4, 9, 10, 4, 9, 10, false, snowman, k);
            this.a(snowman, snowman, 7, 9, 10, 7, 9, 10, false, snowman, k);
            this.a(snowman, snowman, 5, 9, 7, 6, 9, 7, false, snowman, k);
            this.a(snowman, afi.aw.a(snowman), 5, 9, 6, snowman);
            this.a(snowman, afi.aw.a(snowman), 6, 9, 6, snowman);
            this.a(snowman, afi.aw.a(snowmanx), 5, 9, 8, snowman);
            this.a(snowman, afi.aw.a(snowmanx), 6, 9, 8, snowman);
            this.a(snowman, afi.aw.a(snowman), 4, 0, 0, snowman);
            this.a(snowman, afi.aw.a(snowman), 5, 0, 0, snowman);
            this.a(snowman, afi.aw.a(snowman), 6, 0, 0, snowman);
            this.a(snowman, afi.aw.a(snowman), 7, 0, 0, snowman);
            this.a(snowman, afi.aw.a(snowman), 4, 1, 8, snowman);
            this.a(snowman, afi.aw.a(snowman), 4, 2, 9, snowman);
            this.a(snowman, afi.aw.a(snowman), 4, 3, 10, snowman);
            this.a(snowman, afi.aw.a(snowman), 7, 1, 8, snowman);
            this.a(snowman, afi.aw.a(snowman), 7, 2, 9, snowman);
            this.a(snowman, afi.aw.a(snowman), 7, 3, 10, snowman);
            this.a(snowman, snowman, 4, 1, 9, 4, 1, 9, false, snowman, k);
            this.a(snowman, snowman, 7, 1, 9, 7, 1, 9, false, snowman, k);
            this.a(snowman, snowman, 4, 1, 10, 7, 2, 10, false, snowman, k);
            this.a(snowman, snowman, 5, 4, 5, 6, 4, 5, false, snowman, k);
            this.a(snowman, afi.aw.a(snowmanxx), 4, 4, 5, snowman);
            this.a(snowman, afi.aw.a(snowmanxxx), 7, 4, 5, snowman);

            for (int snowmanxxxx = 0; snowmanxxxx < 4; snowmanxxxx++) {
               this.a(snowman, afi.aw.a(snowmanx), 5, 0 - snowmanxxxx, 6 + snowmanxxxx, snowman);
               this.a(snowman, afi.aw.a(snowmanx), 6, 0 - snowmanxxxx, 6 + snowmanxxxx, snowman);
               this.a(snowman, snowman, 5, 0 - snowmanxxxx, 7 + snowmanxxxx, 6, 0 - snowmanxxxx, 9 + snowmanxxxx);
            }

            this.a(snowman, snowman, 1, -3, 12, 10, -1, 13);
            this.a(snowman, snowman, 1, -3, 1, 3, -1, 13);
            this.a(snowman, snowman, 1, -3, 1, 9, -1, 5);

            for (int snowmanxxxx = 1; snowmanxxxx <= 13; snowmanxxxx += 2) {
               this.a(snowman, snowman, 1, -3, snowmanxxxx, 1, -2, snowmanxxxx, false, snowman, k);
            }

            for (int snowmanxxxx = 2; snowmanxxxx <= 12; snowmanxxxx += 2) {
               this.a(snowman, snowman, 1, -1, snowmanxxxx, 3, -1, snowmanxxxx, false, snowman, k);
            }

            this.a(snowman, snowman, 2, -2, 1, 5, -2, 1, false, snowman, k);
            this.a(snowman, snowman, 7, -2, 1, 9, -2, 1, false, snowman, k);
            this.a(snowman, snowman, 6, -3, 1, 6, -3, 1, false, snowman, k);
            this.a(snowman, snowman, 6, -1, 1, 6, -1, 1, false, snowman, k);
            this.a(snowman, afi.bR.a(this.a(afi.bR, cq.f.b())).a(akj.N, true), 1, -3, 8, snowman);
            this.a(snowman, afi.bR.a(this.a(afi.bR, cq.e.b())).a(akj.N, true), 4, -3, 8, snowman);
            this.a(snowman, afi.bS.Q().a(aki.N, true), 2, -3, 8, snowman);
            this.a(snowman, afi.bS.Q().a(aki.N, true), 3, -3, 8, snowman);
            this.a(snowman, afi.af.Q(), 5, -3, 7, snowman);
            this.a(snowman, afi.af.Q(), 5, -3, 6, snowman);
            this.a(snowman, afi.af.Q(), 5, -3, 5, snowman);
            this.a(snowman, afi.af.Q(), 5, -3, 4, snowman);
            this.a(snowman, afi.af.Q(), 5, -3, 3, snowman);
            this.a(snowman, afi.af.Q(), 5, -3, 2, snowman);
            this.a(snowman, afi.af.Q(), 5, -3, 1, snowman);
            this.a(snowman, afi.af.Q(), 4, -3, 1, snowman);
            this.a(snowman, afi.Y.Q(), 3, -3, 1, snowman);
            if (!this.g) {
               this.g = this.a(snowman, snowman, snowman, 3, -2, 1, cq.c.a(), j, 2);
            }

            this.a(snowman, afi.bn.a(15), 3, -2, 2, snowman);
            this.a(snowman, afi.bR.a(this.a(afi.bR, cq.c.b())).a(akj.N, true), 7, -3, 1, snowman);
            this.a(snowman, afi.bR.a(this.a(afi.bR, cq.d.b())).a(akj.N, true), 7, -3, 5, snowman);
            this.a(snowman, afi.bS.Q().a(aki.N, true), 7, -3, 2, snowman);
            this.a(snowman, afi.bS.Q().a(aki.N, true), 7, -3, 3, snowman);
            this.a(snowman, afi.bS.Q().a(aki.N, true), 7, -3, 4, snowman);
            this.a(snowman, afi.af.Q(), 8, -3, 6, snowman);
            this.a(snowman, afi.af.Q(), 9, -3, 6, snowman);
            this.a(snowman, afi.af.Q(), 9, -3, 5, snowman);
            this.a(snowman, afi.Y.Q(), 9, -3, 4, snowman);
            this.a(snowman, afi.af.Q(), 9, -2, 4, snowman);
            if (!this.h) {
               this.h = this.a(snowman, snowman, snowman, 9, -2, 3, cq.e.a(), j, 2);
            }

            this.a(snowman, afi.bn.a(15), 8, -1, 3, snowman);
            this.a(snowman, afi.bn.a(15), 8, -2, 3, snowman);
            if (!this.e) {
               this.e = this.a(snowman, snowman, snowman, 8, -3, 3, ob.a(i, zy.cd.b(snowman)), 2 + snowman.nextInt(5));
            }

            this.a(snowman, afi.Y.Q(), 9, -3, 2, snowman);
            this.a(snowman, afi.Y.Q(), 8, -3, 1, snowman);
            this.a(snowman, afi.Y.Q(), 4, -3, 5, snowman);
            this.a(snowman, afi.Y.Q(), 5, -2, 5, snowman);
            this.a(snowman, afi.Y.Q(), 5, -1, 5, snowman);
            this.a(snowman, afi.Y.Q(), 6, -3, 5, snowman);
            this.a(snowman, afi.Y.Q(), 7, -2, 5, snowman);
            this.a(snowman, afi.Y.Q(), 7, -1, 5, snowman);
            this.a(snowman, afi.Y.Q(), 8, -3, 5, snowman);
            this.a(snowman, snowman, 9, -1, 1, 9, -1, 5, false, snowman, k);
            this.a(snowman, snowman, 8, -3, 8, 10, -1, 10);
            this.a(snowman, afi.bf.a(ajz.P), 8, -2, 11, snowman);
            this.a(snowman, afi.bf.a(ajz.P), 9, -2, 11, snowman);
            this.a(snowman, afi.bf.a(ajz.P), 10, -2, 11, snowman);
            this.a(snowman, afi.ay.a(ahu.a(cq.a(this.a(afi.ay, cq.c.a())))), 8, -2, 12, snowman);
            this.a(snowman, afi.ay.a(ahu.a(cq.a(this.a(afi.ay, cq.c.a())))), 9, -2, 12, snowman);
            this.a(snowman, afi.ay.a(ahu.a(cq.a(this.a(afi.ay, cq.c.a())))), 10, -2, 12, snowman);
            this.a(snowman, snowman, 8, -3, 8, 8, -3, 10, false, snowman, k);
            this.a(snowman, snowman, 10, -3, 8, 10, -3, 10, false, snowman, k);
            this.a(snowman, afi.Y.Q(), 10, -2, 9, snowman);
            this.a(snowman, afi.af.Q(), 8, -2, 9, snowman);
            this.a(snowman, afi.af.Q(), 8, -2, 10, snowman);
            this.a(snowman, afi.af.Q(), 10, -1, 9, snowman);
            this.a(snowman, afi.F.a(cq.b.a()), 9, -2, 8, snowman);
            this.a(snowman, afi.F.a(this.a(afi.F, cq.e.a())), 10, -2, 8, snowman);
            this.a(snowman, afi.F.a(this.a(afi.F, cq.e.a())), 10, -1, 8, snowman);
            this.a(snowman, afi.bb.a(this.a(afi.bb, cq.c.b())), 10, -2, 10, snowman);
            if (!this.f) {
               this.f = this.a(snowman, snowman, snowman, 9, -3, 10, ob.a(i, zy.cd.b(snowman)), 2 + snowman.nextInt(5));
            }

            return true;
         }
      }

      static class a extends aqt.a {
         private a() {
         }

         @Override
         public void a(Random var1, int var2, int var3, int var4, boolean var5) {
            if (snowman.nextFloat() < 0.4F) {
               this.a = afi.e.Q();
            } else {
               this.a = afi.Y.Q();
            }
         }
      }
   }

   abstract static class c extends aqt {
      protected int a;
      protected int b;
      protected int c;
      protected int d = -1;

      public c() {
      }

      protected c(Random var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         super(0);
         this.a = snowman;
         this.b = snowman;
         this.c = snowman;
         this.m = cq.c.a.a(snowman);
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(snowman, snowman, snowman, snowman + snowman - 1, snowman + snowman - 1, snowman + snowman - 1);
               break;
            default:
               this.l = new aqe(snowman, snowman, snowman, snowman + snowman - 1, snowman + snowman - 1, snowman + snowman - 1);
         }
      }

      @Override
      protected void a(dn var1) {
         snowman.a("Width", this.a);
         snowman.a("Height", this.b);
         snowman.a("Depth", this.c);
         snowman.a("HPos", this.d);
      }

      @Override
      protected void b(dn var1) {
         this.a = snowman.f("Width");
         this.b = snowman.f("Height");
         this.c = snowman.f("Depth");
         this.d = snowman.f("HPos");
      }

      protected boolean a(adm var1, aqe var2, int var3) {
         if (this.d >= 0) {
            return true;
         } else {
            int snowman = 0;
            int snowmanx = 0;
            cj.a snowmanxx = new cj.a();

            for (int snowmanxxx = this.l.c; snowmanxxx <= this.l.f; snowmanxxx++) {
               for (int snowmanxxxx = this.l.a; snowmanxxxx <= this.l.d; snowmanxxxx++) {
                  snowmanxx.c(snowmanxxxx, 64, snowmanxxx);
                  if (snowman.b(snowmanxx)) {
                     snowman += Math.max(snowman.r(snowmanxx).o(), snowman.t.i());
                     snowmanx++;
                  }
               }
            }

            if (snowmanx == 0) {
               return false;
            } else {
               this.d = snowman / snowmanx;
               this.l.a(0, this.d - this.l.b + snowman, 0);
               return true;
            }
         }
      }
   }

   public static class d extends aqn.c {
      private boolean e;

      public d() {
      }

      public d(Random var1, int var2, int var3) {
         super(snowman, snowman, 64, snowman, 7, 7, 9);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Witch", this.e);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.e = snowman.n("Witch");
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (!this.a(snowman, snowman, 0)) {
            return false;
         } else {
            this.a(snowman, snowman, 1, 1, 1, 5, 1, 7, afi.f.a(aio.a.b.a()), afi.f.a(aio.a.b.a()), false);
            this.a(snowman, snowman, 1, 4, 2, 5, 4, 7, afi.f.a(aio.a.b.a()), afi.f.a(aio.a.b.a()), false);
            this.a(snowman, snowman, 2, 1, 0, 4, 1, 0, afi.f.a(aio.a.b.a()), afi.f.a(aio.a.b.a()), false);
            this.a(snowman, snowman, 2, 2, 2, 3, 3, 2, afi.f.a(aio.a.b.a()), afi.f.a(aio.a.b.a()), false);
            this.a(snowman, snowman, 1, 2, 3, 1, 3, 6, afi.f.a(aio.a.b.a()), afi.f.a(aio.a.b.a()), false);
            this.a(snowman, snowman, 5, 2, 3, 5, 3, 6, afi.f.a(aio.a.b.a()), afi.f.a(aio.a.b.a()), false);
            this.a(snowman, snowman, 2, 2, 7, 4, 3, 7, afi.f.a(aio.a.b.a()), afi.f.a(aio.a.b.a()), false);
            this.a(snowman, snowman, 1, 0, 2, 1, 3, 2, afi.r.Q(), afi.r.Q(), false);
            this.a(snowman, snowman, 5, 0, 2, 5, 3, 2, afi.r.Q(), afi.r.Q(), false);
            this.a(snowman, snowman, 1, 0, 7, 1, 3, 7, afi.r.Q(), afi.r.Q(), false);
            this.a(snowman, snowman, 5, 0, 7, 5, 3, 7, afi.r.Q(), afi.r.Q(), false);
            this.a(snowman, afi.aO.Q(), 2, 3, 2, snowman);
            this.a(snowman, afi.aO.Q(), 3, 3, 7, snowman);
            this.a(snowman, afi.a.Q(), 1, 3, 4, snowman);
            this.a(snowman, afi.a.Q(), 5, 3, 4, snowman);
            this.a(snowman, afi.a.Q(), 5, 3, 5, snowman);
            this.a(snowman, afi.ca.Q().a(agx.b, agx.a.r), 1, 3, 5, snowman);
            this.a(snowman, afi.ai.Q(), 3, 2, 6, snowman);
            this.a(snowman, afi.bE.Q(), 4, 2, 6, snowman);
            this.a(snowman, afi.aO.Q(), 1, 2, 1, snowman);
            this.a(snowman, afi.aO.Q(), 5, 2, 1, snowman);
            int snowman = this.a(afi.ad, 3);
            int snowmanx = this.a(afi.ad, 1);
            int snowmanxx = this.a(afi.ad, 0);
            int snowmanxxx = this.a(afi.ad, 2);
            this.a(snowman, snowman, 0, 4, 1, 6, 4, 1, afi.bU.a(snowman), afi.bU.a(snowman), false);
            this.a(snowman, snowman, 0, 4, 2, 0, 4, 7, afi.bU.a(snowmanxx), afi.bU.a(snowmanxx), false);
            this.a(snowman, snowman, 6, 4, 2, 6, 4, 7, afi.bU.a(snowmanx), afi.bU.a(snowmanx), false);
            this.a(snowman, snowman, 0, 4, 8, 6, 4, 8, afi.bU.a(snowmanxxx), afi.bU.a(snowmanxxx), false);

            for (int snowmanxxxx = 2; snowmanxxxx <= 7; snowmanxxxx += 5) {
               for (int snowmanxxxxx = 1; snowmanxxxxx <= 5; snowmanxxxxx += 4) {
                  this.b(snowman, afi.r.Q(), snowmanxxxxx, -1, snowmanxxxx, snowman);
               }
            }

            if (!this.e) {
               int snowmanxxxx = this.a(2, 5);
               int snowmanxxxxx = this.d(2);
               int snowmanxxxxxx = this.b(2, 5);
               if (snowman.b(new cj(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx))) {
                  this.e = true;
                  wd snowmanxxxxxxx = new wd(snowman);
                  snowmanxxxxxxx.b(snowmanxxxx + 0.5, snowmanxxxxx, snowmanxxxxxx + 0.5, 0.0F, 0.0F);
                  snowmanxxxxxxx.a(snowman.E(new cj(snowmanxxxx, snowmanxxxxx, snowmanxxxxxx)), null);
                  snowman.d(snowmanxxxxxxx);
               }
            }

            return true;
         }
      }
   }
}
