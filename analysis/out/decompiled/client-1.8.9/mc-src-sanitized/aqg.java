import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aqg {
   private static final List<ob> a = Lists.newArrayList(
      new ob[]{
         new ob(zy.j, 0, 1, 5, 10),
         new ob(zy.k, 0, 1, 3, 5),
         new ob(zy.aC, 0, 4, 9, 5),
         new ob(zy.aW, zd.l.b(), 4, 9, 5),
         new ob(zy.i, 0, 1, 2, 3),
         new ob(zy.h, 0, 3, 8, 10),
         new ob(zy.P, 0, 1, 3, 15),
         new ob(zy.b, 0, 1, 1, 1),
         new ob(zw.a(afi.av), 0, 4, 8, 1),
         new ob(zy.bh, 0, 2, 4, 10),
         new ob(zy.bg, 0, 2, 4, 10),
         new ob(zy.aA, 0, 1, 1, 3),
         new ob(zy.ck, 0, 1, 1, 1)
      }
   );

   public static void a() {
      aqr.a(aqg.a.class, "MSCorridor");
      aqr.a(aqg.b.class, "MSCrossing");
      aqr.a(aqg.c.class, "MSRoom");
      aqr.a(aqg.d.class, "MSStairs");
   }

   private static aqt a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
      int snowman = snowman.nextInt(100);
      if (snowman >= 80) {
         aqe snowmanx = aqg.b.a(snowman, snowman, snowman, snowman, snowman, snowman);
         if (snowmanx != null) {
            return new aqg.b(snowman, snowman, snowmanx, snowman);
         }
      } else if (snowman >= 70) {
         aqe snowmanx = aqg.d.a(snowman, snowman, snowman, snowman, snowman, snowman);
         if (snowmanx != null) {
            return new aqg.d(snowman, snowman, snowmanx, snowman);
         }
      } else {
         aqe snowmanx = aqg.a.a(snowman, snowman, snowman, snowman, snowman, snowman);
         if (snowmanx != null) {
            return new aqg.a(snowman, snowman, snowmanx, snowman);
         }
      }

      return null;
   }

   private static aqt b(aqt var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (snowman > 8) {
         return null;
      } else if (Math.abs(snowman - snowman.c().a) <= 80 && Math.abs(snowman - snowman.c().c) <= 80) {
         aqt snowman = a(snowman, snowman, snowman, snowman, snowman, snowman, snowman + 1);
         if (snowman != null) {
            snowman.add(snowman);
            snowman.a(snowman, snowman, snowman);
         }

         return snowman;
      } else {
         return null;
      }
   }

   public static class a extends aqt {
      private boolean a;
      private boolean b;
      private boolean c;
      private int d;

      public a() {
      }

      @Override
      protected void a(dn var1) {
         snowman.a("hr", this.a);
         snowman.a("sc", this.b);
         snowman.a("hps", this.c);
         snowman.a("Num", this.d);
      }

      @Override
      protected void b(dn var1) {
         this.a = snowman.n("hr");
         this.b = snowman.n("sc");
         this.c = snowman.n("hps");
         this.d = snowman.f("Num");
      }

      public a(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
         this.a = snowman.nextInt(3) == 0;
         this.b = !this.a && snowman.nextInt(23) == 0;
         if (this.m != cq.c && this.m != cq.d) {
            this.d = snowman.c() / 5;
         } else {
            this.d = snowman.e() / 5;
         }
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         aqe snowman = new aqe(snowman, snowman, snowman, snowman, snowman + 2, snowman);

         int snowmanx;
         for (snowmanx = snowman.nextInt(3) + 2; snowmanx > 0; snowmanx--) {
            int snowmanxx = snowmanx * 5;
            switch (snowman) {
               case c:
                  snowman.d = snowman + 2;
                  snowman.c = snowman - (snowmanxx - 1);
                  break;
               case d:
                  snowman.d = snowman + 2;
                  snowman.f = snowman + (snowmanxx - 1);
                  break;
               case e:
                  snowman.a = snowman - (snowmanxx - 1);
                  snowman.f = snowman + 2;
                  break;
               case f:
                  snowman.d = snowman + (snowmanxx - 1);
                  snowman.f = snowman + 2;
            }

            if (aqt.a(snowman, snowman) == null) {
               break;
            }
         }

         return snowmanx > 0 ? snowman : null;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int snowman = this.d();
         int snowmanx = snowman.nextInt(4);
         if (this.m != null) {
            switch (this.m) {
               case c:
                  if (snowmanx <= 1) {
                     aqg.b(snowman, snowman, snowman, this.l.a, this.l.b - 1 + snowman.nextInt(3), this.l.c - 1, this.m, snowman);
                  } else if (snowmanx == 2) {
                     aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b - 1 + snowman.nextInt(3), this.l.c, cq.e, snowman);
                  } else {
                     aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b - 1 + snowman.nextInt(3), this.l.c, cq.f, snowman);
                  }
                  break;
               case d:
                  if (snowmanx <= 1) {
                     aqg.b(snowman, snowman, snowman, this.l.a, this.l.b - 1 + snowman.nextInt(3), this.l.f + 1, this.m, snowman);
                  } else if (snowmanx == 2) {
                     aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b - 1 + snowman.nextInt(3), this.l.f - 3, cq.e, snowman);
                  } else {
                     aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b - 1 + snowman.nextInt(3), this.l.f - 3, cq.f, snowman);
                  }
                  break;
               case e:
                  if (snowmanx <= 1) {
                     aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b - 1 + snowman.nextInt(3), this.l.c, this.m, snowman);
                  } else if (snowmanx == 2) {
                     aqg.b(snowman, snowman, snowman, this.l.a, this.l.b - 1 + snowman.nextInt(3), this.l.c - 1, cq.c, snowman);
                  } else {
                     aqg.b(snowman, snowman, snowman, this.l.a, this.l.b - 1 + snowman.nextInt(3), this.l.f + 1, cq.d, snowman);
                  }
                  break;
               case f:
                  if (snowmanx <= 1) {
                     aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b - 1 + snowman.nextInt(3), this.l.c, this.m, snowman);
                  } else if (snowmanx == 2) {
                     aqg.b(snowman, snowman, snowman, this.l.d - 3, this.l.b - 1 + snowman.nextInt(3), this.l.c - 1, cq.c, snowman);
                  } else {
                     aqg.b(snowman, snowman, snowman, this.l.d - 3, this.l.b - 1 + snowman.nextInt(3), this.l.f + 1, cq.d, snowman);
                  }
            }
         }

         if (snowman < 8) {
            if (this.m != cq.c && this.m != cq.d) {
               for (int snowmanxx = this.l.a + 3; snowmanxx + 3 <= this.l.d; snowmanxx += 5) {
                  int snowmanxxx = snowman.nextInt(5);
                  if (snowmanxxx == 0) {
                     aqg.b(snowman, snowman, snowman, snowmanxx, this.l.b, this.l.c - 1, cq.c, snowman + 1);
                  } else if (snowmanxxx == 1) {
                     aqg.b(snowman, snowman, snowman, snowmanxx, this.l.b, this.l.f + 1, cq.d, snowman + 1);
                  }
               }
            } else {
               for (int snowmanxxx = this.l.c + 3; snowmanxxx + 3 <= this.l.f; snowmanxxx += 5) {
                  int snowmanxxxx = snowman.nextInt(5);
                  if (snowmanxxxx == 0) {
                     aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b, snowmanxxx, cq.e, snowman + 1);
                  } else if (snowmanxxxx == 1) {
                     aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b, snowmanxxx, cq.f, snowman + 1);
                  }
               }
            }
         }
      }

      @Override
      protected boolean a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, List<ob> var7, int var8) {
         cj snowman = new cj(this.a(snowman, snowman), this.d(snowman), this.b(snowman, snowman));
         if (snowman.b(snowman) && snowman.p(snowman).c().t() == arm.a) {
            int snowmanx = snowman.nextBoolean() ? 1 : 0;
            snowman.a(snowman, afi.av.a(this.a(afi.av, snowmanx)), 2);
            vb snowmanxx = new vb(snowman, snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F);
            ob.a(snowman, snowman, snowmanxx, snowman);
            snowman.d(snowmanxx);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            int snowman = 0;
            int snowmanx = 2;
            int snowmanxx = 0;
            int snowmanxxx = 2;
            int snowmanxxxx = this.d * 5 - 1;
            this.a(snowman, snowman, 0, 0, 0, 2, 1, snowmanxxxx, afi.a.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, snowman, 0.8F, 0, 2, 0, 2, 2, snowmanxxxx, afi.a.Q(), afi.a.Q(), false);
            if (this.b) {
               this.a(snowman, snowman, snowman, 0.6F, 0, 0, 0, 2, 1, snowmanxxxx, afi.G.Q(), afi.a.Q(), false);
            }

            for (int snowmanxxxxx = 0; snowmanxxxxx < this.d; snowmanxxxxx++) {
               int snowmanxxxxxx = 2 + snowmanxxxxx * 5;
               this.a(snowman, snowman, 0, 0, snowmanxxxxxx, 0, 1, snowmanxxxxxx, afi.aO.Q(), afi.a.Q(), false);
               this.a(snowman, snowman, 2, 0, snowmanxxxxxx, 2, 1, snowmanxxxxxx, afi.aO.Q(), afi.a.Q(), false);
               if (snowman.nextInt(4) == 0) {
                  this.a(snowman, snowman, 0, 2, snowmanxxxxxx, 0, 2, snowmanxxxxxx, afi.f.Q(), afi.a.Q(), false);
                  this.a(snowman, snowman, 2, 2, snowmanxxxxxx, 2, 2, snowmanxxxxxx, afi.f.Q(), afi.a.Q(), false);
               } else {
                  this.a(snowman, snowman, 0, 2, snowmanxxxxxx, 2, 2, snowmanxxxxxx, afi.f.Q(), afi.a.Q(), false);
               }

               this.a(snowman, snowman, snowman, 0.1F, 0, 2, snowmanxxxxxx - 1, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.1F, 2, 2, snowmanxxxxxx - 1, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.1F, 0, 2, snowmanxxxxxx + 1, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.1F, 2, 2, snowmanxxxxxx + 1, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.05F, 0, 2, snowmanxxxxxx - 2, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.05F, 2, 2, snowmanxxxxxx - 2, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.05F, 0, 2, snowmanxxxxxx + 2, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.05F, 2, 2, snowmanxxxxxx + 2, afi.G.Q());
               this.a(snowman, snowman, snowman, 0.05F, 1, 2, snowmanxxxxxx - 1, afi.aa.a(cq.b.a()));
               this.a(snowman, snowman, snowman, 0.05F, 1, 2, snowmanxxxxxx + 1, afi.aa.a(cq.b.a()));
               if (snowman.nextInt(100) == 0) {
                  this.a(snowman, snowman, snowman, 2, 0, snowmanxxxxxx - 1, ob.a(aqg.a, zy.cd.b(snowman)), 3 + snowman.nextInt(4));
               }

               if (snowman.nextInt(100) == 0) {
                  this.a(snowman, snowman, snowman, 0, 0, snowmanxxxxxx + 1, ob.a(aqg.a, zy.cd.b(snowman)), 3 + snowman.nextInt(4));
               }

               if (this.b && !this.c) {
                  int snowmanxxxxxxx = this.d(0);
                  int snowmanxxxxxxxx = snowmanxxxxxx - 1 + snowman.nextInt(3);
                  int snowmanxxxxxxxxx = this.a(1, snowmanxxxxxxxx);
                  snowmanxxxxxxxx = this.b(1, snowmanxxxxxxxx);
                  cj snowmanxxxxxxxxxx = new cj(snowmanxxxxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx);
                  if (snowman.b(snowmanxxxxxxxxxx)) {
                     this.c = true;
                     snowman.a(snowmanxxxxxxxxxx, afi.ac.Q(), 2);
                     akw snowmanxxxxxxxxxxx = snowman.s(snowmanxxxxxxxxxx);
                     if (snowmanxxxxxxxxxxx instanceof all) {
                        ((all)snowmanxxxxxxxxxxx).b().a("CaveSpider");
                     }
                  }
               }
            }

            for (int snowmanxxxxx = 0; snowmanxxxxx <= 2; snowmanxxxxx++) {
               for (int snowmanxxxxxxx = 0; snowmanxxxxxxx <= snowmanxxxx; snowmanxxxxxxx++) {
                  int snowmanxxxxxxxx = -1;
                  alz snowmanxxxxxxxxx = this.a(snowman, snowmanxxxxx, snowmanxxxxxxxx, snowmanxxxxxxx, snowman);
                  if (snowmanxxxxxxxxx.c().t() == arm.a) {
                     int snowmanxxxxxxxxxx = -1;
                     this.a(snowman, afi.f.Q(), snowmanxxxxx, snowmanxxxxxxxxxx, snowmanxxxxxxx, snowman);
                  }
               }
            }

            if (this.a) {
               for (int snowmanxxxxx = 0; snowmanxxxxx <= snowmanxxxx; snowmanxxxxx++) {
                  alz snowmanxxxxxxxx = this.a(snowman, 1, -1, snowmanxxxxx, snowman);
                  if (snowmanxxxxxxxx.c().t() != arm.a && snowmanxxxxxxxx.c().o()) {
                     this.a(snowman, snowman, snowman, 0.7F, 1, 0, snowmanxxxxx, afi.av.a(this.a(afi.av, 0)));
                  }
               }
            }

            return true;
         }
      }
   }

   public static class b extends aqt {
      private cq a;
      private boolean b;

      public b() {
      }

      @Override
      protected void a(dn var1) {
         snowman.a("tf", this.b);
         snowman.a("D", this.a.b());
      }

      @Override
      protected void b(dn var1) {
         this.b = snowman.n("tf");
         this.a = cq.b(snowman.f("D"));
      }

      public b(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.a = snowman;
         this.l = snowman;
         this.b = snowman.d() > 3;
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         aqe snowman = new aqe(snowman, snowman, snowman, snowman, snowman + 2, snowman);
         if (snowman.nextInt(4) == 0) {
            snowman.e += 4;
         }

         switch (snowman) {
            case c:
               snowman.a = snowman - 1;
               snowman.d = snowman + 3;
               snowman.c = snowman - 4;
               break;
            case d:
               snowman.a = snowman - 1;
               snowman.d = snowman + 3;
               snowman.f = snowman + 4;
               break;
            case e:
               snowman.a = snowman - 4;
               snowman.c = snowman - 1;
               snowman.f = snowman + 3;
               break;
            case f:
               snowman.d = snowman + 4;
               snowman.c = snowman - 1;
               snowman.f = snowman + 3;
         }

         return aqt.a(snowman, snowman) != null ? null : snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int snowman = this.d();
         switch (this.a) {
            case c:
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b, this.l.c - 1, cq.c, snowman);
               aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b, this.l.c + 1, cq.e, snowman);
               aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b, this.l.c + 1, cq.f, snowman);
               break;
            case d:
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b, this.l.f + 1, cq.d, snowman);
               aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b, this.l.c + 1, cq.e, snowman);
               aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b, this.l.c + 1, cq.f, snowman);
               break;
            case e:
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b, this.l.c - 1, cq.c, snowman);
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b, this.l.f + 1, cq.d, snowman);
               aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b, this.l.c + 1, cq.e, snowman);
               break;
            case f:
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b, this.l.c - 1, cq.c, snowman);
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b, this.l.f + 1, cq.d, snowman);
               aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b, this.l.c + 1, cq.f, snowman);
         }

         if (this.b) {
            if (snowman.nextBoolean()) {
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b + 3 + 1, this.l.c - 1, cq.c, snowman);
            }

            if (snowman.nextBoolean()) {
               aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b + 3 + 1, this.l.c + 1, cq.e, snowman);
            }

            if (snowman.nextBoolean()) {
               aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b + 3 + 1, this.l.c + 1, cq.f, snowman);
            }

            if (snowman.nextBoolean()) {
               aqg.b(snowman, snowman, snowman, this.l.a + 1, this.l.b + 3 + 1, this.l.f + 1, cq.d, snowman);
            }
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            if (this.b) {
               this.a(snowman, snowman, this.l.a + 1, this.l.b, this.l.c, this.l.d - 1, this.l.b + 3 - 1, this.l.f, afi.a.Q(), afi.a.Q(), false);
               this.a(snowman, snowman, this.l.a, this.l.b, this.l.c + 1, this.l.d, this.l.b + 3 - 1, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
               this.a(snowman, snowman, this.l.a + 1, this.l.e - 2, this.l.c, this.l.d - 1, this.l.e, this.l.f, afi.a.Q(), afi.a.Q(), false);
               this.a(snowman, snowman, this.l.a, this.l.e - 2, this.l.c + 1, this.l.d, this.l.e, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
               this.a(snowman, snowman, this.l.a + 1, this.l.b + 3, this.l.c + 1, this.l.d - 1, this.l.b + 3, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
            } else {
               this.a(snowman, snowman, this.l.a + 1, this.l.b, this.l.c, this.l.d - 1, this.l.e, this.l.f, afi.a.Q(), afi.a.Q(), false);
               this.a(snowman, snowman, this.l.a, this.l.b, this.l.c + 1, this.l.d, this.l.e, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
            }

            this.a(snowman, snowman, this.l.a + 1, this.l.b, this.l.c + 1, this.l.a + 1, this.l.e, this.l.c + 1, afi.f.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, this.l.a + 1, this.l.b, this.l.f - 1, this.l.a + 1, this.l.e, this.l.f - 1, afi.f.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, this.l.d - 1, this.l.b, this.l.c + 1, this.l.d - 1, this.l.e, this.l.c + 1, afi.f.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, this.l.d - 1, this.l.b, this.l.f - 1, this.l.d - 1, this.l.e, this.l.f - 1, afi.f.Q(), afi.a.Q(), false);

            for (int snowman = this.l.a; snowman <= this.l.d; snowman++) {
               for (int snowmanx = this.l.c; snowmanx <= this.l.f; snowmanx++) {
                  if (this.a(snowman, snowman, this.l.b - 1, snowmanx, snowman).c().t() == arm.a) {
                     this.a(snowman, afi.f.Q(), snowman, this.l.b - 1, snowmanx, snowman);
                  }
               }
            }

            return true;
         }
      }
   }

   public static class c extends aqt {
      private List<aqe> a = Lists.newLinkedList();

      public c() {
      }

      public c(int var1, Random var2, int var3, int var4) {
         super(snowman);
         this.l = new aqe(snowman, 50, snowman, snowman + 7 + snowman.nextInt(6), 54 + snowman.nextInt(6), snowman + 7 + snowman.nextInt(6));
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int snowman = this.d();
         int snowmanx = this.l.d() - 3 - 1;
         if (snowmanx <= 0) {
            snowmanx = 1;
         }

         int snowmanxx = 0;

         while (snowmanxx < this.l.c()) {
            snowmanxx += snowman.nextInt(this.l.c());
            if (snowmanxx + 3 > this.l.c()) {
               break;
            }

            aqt snowmanxxx = aqg.b(snowman, snowman, snowman, this.l.a + snowmanxx, this.l.b + snowman.nextInt(snowmanx) + 1, this.l.c - 1, cq.c, snowman);
            if (snowmanxxx != null) {
               aqe snowmanxxxx = snowmanxxx.c();
               this.a.add(new aqe(snowmanxxxx.a, snowmanxxxx.b, this.l.c, snowmanxxxx.d, snowmanxxxx.e, this.l.c + 1));
            }

            snowmanxx += 4;
         }

         snowmanxx = 0;

         while (snowmanxx < this.l.c()) {
            snowmanxx += snowman.nextInt(this.l.c());
            if (snowmanxx + 3 > this.l.c()) {
               break;
            }

            aqt snowmanxxx = aqg.b(snowman, snowman, snowman, this.l.a + snowmanxx, this.l.b + snowman.nextInt(snowmanx) + 1, this.l.f + 1, cq.d, snowman);
            if (snowmanxxx != null) {
               aqe snowmanxxxx = snowmanxxx.c();
               this.a.add(new aqe(snowmanxxxx.a, snowmanxxxx.b, this.l.f - 1, snowmanxxxx.d, snowmanxxxx.e, this.l.f));
            }

            snowmanxx += 4;
         }

         snowmanxx = 0;

         while (snowmanxx < this.l.e()) {
            snowmanxx += snowman.nextInt(this.l.e());
            if (snowmanxx + 3 > this.l.e()) {
               break;
            }

            aqt snowmanxxx = aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman.nextInt(snowmanx) + 1, this.l.c + snowmanxx, cq.e, snowman);
            if (snowmanxxx != null) {
               aqe snowmanxxxx = snowmanxxx.c();
               this.a.add(new aqe(this.l.a, snowmanxxxx.b, snowmanxxxx.c, this.l.a + 1, snowmanxxxx.e, snowmanxxxx.f));
            }

            snowmanxx += 4;
         }

         snowmanxx = 0;

         while (snowmanxx < this.l.e()) {
            snowmanxx += snowman.nextInt(this.l.e());
            if (snowmanxx + 3 > this.l.e()) {
               break;
            }

            aqt snowmanxxx = aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman.nextInt(snowmanx) + 1, this.l.c + snowmanxx, cq.f, snowman);
            if (snowmanxxx != null) {
               aqe snowmanxxxx = snowmanxxx.c();
               this.a.add(new aqe(this.l.d - 1, snowmanxxxx.b, snowmanxxxx.c, this.l.d, snowmanxxxx.e, snowmanxxxx.f));
            }

            snowmanxx += 4;
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, this.l.a, this.l.b, this.l.c, this.l.d, this.l.b, this.l.f, afi.d.Q(), afi.a.Q(), true);
            this.a(snowman, snowman, this.l.a, this.l.b + 1, this.l.c, this.l.d, Math.min(this.l.b + 3, this.l.e), this.l.f, afi.a.Q(), afi.a.Q(), false);

            for (aqe snowman : this.a) {
               this.a(snowman, snowman, snowman.a, snowman.e - 2, snowman.c, snowman.d, snowman.e, snowman.f, afi.a.Q(), afi.a.Q(), false);
            }

            this.a(snowman, snowman, this.l.a, this.l.b + 4, this.l.c, this.l.d, this.l.e, this.l.f, afi.a.Q(), false);
            return true;
         }
      }

      @Override
      public void a(int var1, int var2, int var3) {
         super.a(snowman, snowman, snowman);

         for (aqe snowman : this.a) {
            snowman.a(snowman, snowman, snowman);
         }
      }

      @Override
      protected void a(dn var1) {
         du snowman = new du();

         for (aqe snowmanx : this.a) {
            snowman.a(snowmanx.g());
         }

         snowman.a("Entrances", snowman);
      }

      @Override
      protected void b(dn var1) {
         du snowman = snowman.c("Entrances", 11);

         for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
            this.a.add(new aqe(snowman.c(snowmanx)));
         }
      }
   }

   public static class d extends aqt {
      public d() {
      }

      public d(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      protected void a(dn var1) {
      }

      @Override
      protected void b(dn var1) {
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         aqe snowman = new aqe(snowman, snowman - 5, snowman, snowman, snowman + 2, snowman);
         switch (snowman) {
            case c:
               snowman.d = snowman + 2;
               snowman.c = snowman - 8;
               break;
            case d:
               snowman.d = snowman + 2;
               snowman.f = snowman + 8;
               break;
            case e:
               snowman.a = snowman - 8;
               snowman.f = snowman + 2;
               break;
            case f:
               snowman.d = snowman + 8;
               snowman.f = snowman + 2;
         }

         return aqt.a(snowman, snowman) != null ? null : snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int snowman = this.d();
         if (this.m != null) {
            switch (this.m) {
               case c:
                  aqg.b(snowman, snowman, snowman, this.l.a, this.l.b, this.l.c - 1, cq.c, snowman);
                  break;
               case d:
                  aqg.b(snowman, snowman, snowman, this.l.a, this.l.b, this.l.f + 1, cq.d, snowman);
                  break;
               case e:
                  aqg.b(snowman, snowman, snowman, this.l.a - 1, this.l.b, this.l.c, cq.e, snowman);
                  break;
               case f:
                  aqg.b(snowman, snowman, snowman, this.l.d + 1, this.l.b, this.l.c, cq.f, snowman);
            }
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 5, 0, 2, 7, 1, afi.a.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, 0, 0, 7, 2, 2, 8, afi.a.Q(), afi.a.Q(), false);

            for (int snowman = 0; snowman < 5; snowman++) {
               this.a(snowman, snowman, 0, 5 - snowman - (snowman < 4 ? 1 : 0), 2 + snowman, 2, 7 - snowman, 2 + snowman, afi.a.Q(), afi.a.Q(), false);
            }

            return true;
         }
      }
   }
}
