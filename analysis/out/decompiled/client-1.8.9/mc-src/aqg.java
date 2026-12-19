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
      int ☃ = ☃.nextInt(100);
      if (☃ >= 80) {
         aqe ☃x = aqg.b.a(☃, ☃, ☃, ☃, ☃, ☃);
         if (☃x != null) {
            return new aqg.b(☃, ☃, ☃x, ☃);
         }
      } else if (☃ >= 70) {
         aqe ☃x = aqg.d.a(☃, ☃, ☃, ☃, ☃, ☃);
         if (☃x != null) {
            return new aqg.d(☃, ☃, ☃x, ☃);
         }
      } else {
         aqe ☃x = aqg.a.a(☃, ☃, ☃, ☃, ☃, ☃);
         if (☃x != null) {
            return new aqg.a(☃, ☃, ☃x, ☃);
         }
      }

      return null;
   }

   private static aqt b(aqt var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (☃ > 8) {
         return null;
      } else if (Math.abs(☃ - ☃.c().a) <= 80 && Math.abs(☃ - ☃.c().c) <= 80) {
         aqt ☃ = a(☃, ☃, ☃, ☃, ☃, ☃, ☃ + 1);
         if (☃ != null) {
            ☃.add(☃);
            ☃.a(☃, ☃, ☃);
         }

         return ☃;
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
         ☃.a("hr", this.a);
         ☃.a("sc", this.b);
         ☃.a("hps", this.c);
         ☃.a("Num", this.d);
      }

      @Override
      protected void b(dn var1) {
         this.a = ☃.n("hr");
         this.b = ☃.n("sc");
         this.c = ☃.n("hps");
         this.d = ☃.f("Num");
      }

      public a(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
         this.a = ☃.nextInt(3) == 0;
         this.b = !this.a && ☃.nextInt(23) == 0;
         if (this.m != cq.c && this.m != cq.d) {
            this.d = ☃.c() / 5;
         } else {
            this.d = ☃.e() / 5;
         }
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         aqe ☃ = new aqe(☃, ☃, ☃, ☃, ☃ + 2, ☃);

         int ☃x;
         for (☃x = ☃.nextInt(3) + 2; ☃x > 0; ☃x--) {
            int ☃xx = ☃x * 5;
            switch (☃) {
               case c:
                  ☃.d = ☃ + 2;
                  ☃.c = ☃ - (☃xx - 1);
                  break;
               case d:
                  ☃.d = ☃ + 2;
                  ☃.f = ☃ + (☃xx - 1);
                  break;
               case e:
                  ☃.a = ☃ - (☃xx - 1);
                  ☃.f = ☃ + 2;
                  break;
               case f:
                  ☃.d = ☃ + (☃xx - 1);
                  ☃.f = ☃ + 2;
            }

            if (aqt.a(☃, ☃) == null) {
               break;
            }
         }

         return ☃x > 0 ? ☃ : null;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int ☃ = this.d();
         int ☃x = ☃.nextInt(4);
         if (this.m != null) {
            switch (this.m) {
               case c:
                  if (☃x <= 1) {
                     aqg.b(☃, ☃, ☃, this.l.a, this.l.b - 1 + ☃.nextInt(3), this.l.c - 1, this.m, ☃);
                  } else if (☃x == 2) {
                     aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b - 1 + ☃.nextInt(3), this.l.c, cq.e, ☃);
                  } else {
                     aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b - 1 + ☃.nextInt(3), this.l.c, cq.f, ☃);
                  }
                  break;
               case d:
                  if (☃x <= 1) {
                     aqg.b(☃, ☃, ☃, this.l.a, this.l.b - 1 + ☃.nextInt(3), this.l.f + 1, this.m, ☃);
                  } else if (☃x == 2) {
                     aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b - 1 + ☃.nextInt(3), this.l.f - 3, cq.e, ☃);
                  } else {
                     aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b - 1 + ☃.nextInt(3), this.l.f - 3, cq.f, ☃);
                  }
                  break;
               case e:
                  if (☃x <= 1) {
                     aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b - 1 + ☃.nextInt(3), this.l.c, this.m, ☃);
                  } else if (☃x == 2) {
                     aqg.b(☃, ☃, ☃, this.l.a, this.l.b - 1 + ☃.nextInt(3), this.l.c - 1, cq.c, ☃);
                  } else {
                     aqg.b(☃, ☃, ☃, this.l.a, this.l.b - 1 + ☃.nextInt(3), this.l.f + 1, cq.d, ☃);
                  }
                  break;
               case f:
                  if (☃x <= 1) {
                     aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b - 1 + ☃.nextInt(3), this.l.c, this.m, ☃);
                  } else if (☃x == 2) {
                     aqg.b(☃, ☃, ☃, this.l.d - 3, this.l.b - 1 + ☃.nextInt(3), this.l.c - 1, cq.c, ☃);
                  } else {
                     aqg.b(☃, ☃, ☃, this.l.d - 3, this.l.b - 1 + ☃.nextInt(3), this.l.f + 1, cq.d, ☃);
                  }
            }
         }

         if (☃ < 8) {
            if (this.m != cq.c && this.m != cq.d) {
               for (int ☃xx = this.l.a + 3; ☃xx + 3 <= this.l.d; ☃xx += 5) {
                  int ☃xxx = ☃.nextInt(5);
                  if (☃xxx == 0) {
                     aqg.b(☃, ☃, ☃, ☃xx, this.l.b, this.l.c - 1, cq.c, ☃ + 1);
                  } else if (☃xxx == 1) {
                     aqg.b(☃, ☃, ☃, ☃xx, this.l.b, this.l.f + 1, cq.d, ☃ + 1);
                  }
               }
            } else {
               for (int ☃xxx = this.l.c + 3; ☃xxx + 3 <= this.l.f; ☃xxx += 5) {
                  int ☃xxxx = ☃.nextInt(5);
                  if (☃xxxx == 0) {
                     aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b, ☃xxx, cq.e, ☃ + 1);
                  } else if (☃xxxx == 1) {
                     aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b, ☃xxx, cq.f, ☃ + 1);
                  }
               }
            }
         }
      }

      @Override
      protected boolean a(adm var1, aqe var2, Random var3, int var4, int var5, int var6, List<ob> var7, int var8) {
         cj ☃ = new cj(this.a(☃, ☃), this.d(☃), this.b(☃, ☃));
         if (☃.b(☃) && ☃.p(☃).c().t() == arm.a) {
            int ☃x = ☃.nextBoolean() ? 1 : 0;
            ☃.a(☃, afi.av.a(this.a(afi.av, ☃x)), 2);
            vb ☃xx = new vb(☃, ☃.n() + 0.5F, ☃.o() + 0.5F, ☃.p() + 0.5F);
            ob.a(☃, ☃, ☃xx, ☃);
            ☃.d(☃xx);
            return true;
         } else {
            return false;
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            int ☃ = 0;
            int ☃x = 2;
            int ☃xx = 0;
            int ☃xxx = 2;
            int ☃xxxx = this.d * 5 - 1;
            this.a(☃, ☃, 0, 0, 0, 2, 1, ☃xxxx, afi.a.Q(), afi.a.Q(), false);
            this.a(☃, ☃, ☃, 0.8F, 0, 2, 0, 2, 2, ☃xxxx, afi.a.Q(), afi.a.Q(), false);
            if (this.b) {
               this.a(☃, ☃, ☃, 0.6F, 0, 0, 0, 2, 1, ☃xxxx, afi.G.Q(), afi.a.Q(), false);
            }

            for (int ☃xxxxx = 0; ☃xxxxx < this.d; ☃xxxxx++) {
               int ☃xxxxxx = 2 + ☃xxxxx * 5;
               this.a(☃, ☃, 0, 0, ☃xxxxxx, 0, 1, ☃xxxxxx, afi.aO.Q(), afi.a.Q(), false);
               this.a(☃, ☃, 2, 0, ☃xxxxxx, 2, 1, ☃xxxxxx, afi.aO.Q(), afi.a.Q(), false);
               if (☃.nextInt(4) == 0) {
                  this.a(☃, ☃, 0, 2, ☃xxxxxx, 0, 2, ☃xxxxxx, afi.f.Q(), afi.a.Q(), false);
                  this.a(☃, ☃, 2, 2, ☃xxxxxx, 2, 2, ☃xxxxxx, afi.f.Q(), afi.a.Q(), false);
               } else {
                  this.a(☃, ☃, 0, 2, ☃xxxxxx, 2, 2, ☃xxxxxx, afi.f.Q(), afi.a.Q(), false);
               }

               this.a(☃, ☃, ☃, 0.1F, 0, 2, ☃xxxxxx - 1, afi.G.Q());
               this.a(☃, ☃, ☃, 0.1F, 2, 2, ☃xxxxxx - 1, afi.G.Q());
               this.a(☃, ☃, ☃, 0.1F, 0, 2, ☃xxxxxx + 1, afi.G.Q());
               this.a(☃, ☃, ☃, 0.1F, 2, 2, ☃xxxxxx + 1, afi.G.Q());
               this.a(☃, ☃, ☃, 0.05F, 0, 2, ☃xxxxxx - 2, afi.G.Q());
               this.a(☃, ☃, ☃, 0.05F, 2, 2, ☃xxxxxx - 2, afi.G.Q());
               this.a(☃, ☃, ☃, 0.05F, 0, 2, ☃xxxxxx + 2, afi.G.Q());
               this.a(☃, ☃, ☃, 0.05F, 2, 2, ☃xxxxxx + 2, afi.G.Q());
               this.a(☃, ☃, ☃, 0.05F, 1, 2, ☃xxxxxx - 1, afi.aa.a(cq.b.a()));
               this.a(☃, ☃, ☃, 0.05F, 1, 2, ☃xxxxxx + 1, afi.aa.a(cq.b.a()));
               if (☃.nextInt(100) == 0) {
                  this.a(☃, ☃, ☃, 2, 0, ☃xxxxxx - 1, ob.a(aqg.a, zy.cd.b(☃)), 3 + ☃.nextInt(4));
               }

               if (☃.nextInt(100) == 0) {
                  this.a(☃, ☃, ☃, 0, 0, ☃xxxxxx + 1, ob.a(aqg.a, zy.cd.b(☃)), 3 + ☃.nextInt(4));
               }

               if (this.b && !this.c) {
                  int ☃xxxxxxx = this.d(0);
                  int ☃xxxxxxxx = ☃xxxxxx - 1 + ☃.nextInt(3);
                  int ☃xxxxxxxxx = this.a(1, ☃xxxxxxxx);
                  ☃xxxxxxxx = this.b(1, ☃xxxxxxxx);
                  cj ☃xxxxxxxxxx = new cj(☃xxxxxxxxx, ☃xxxxxxx, ☃xxxxxxxx);
                  if (☃.b(☃xxxxxxxxxx)) {
                     this.c = true;
                     ☃.a(☃xxxxxxxxxx, afi.ac.Q(), 2);
                     akw ☃xxxxxxxxxxx = ☃.s(☃xxxxxxxxxx);
                     if (☃xxxxxxxxxxx instanceof all) {
                        ((all)☃xxxxxxxxxxx).b().a("CaveSpider");
                     }
                  }
               }
            }

            for (int ☃xxxxx = 0; ☃xxxxx <= 2; ☃xxxxx++) {
               for (int ☃xxxxxxx = 0; ☃xxxxxxx <= ☃xxxx; ☃xxxxxxx++) {
                  int ☃xxxxxxxx = -1;
                  alz ☃xxxxxxxxx = this.a(☃, ☃xxxxx, ☃xxxxxxxx, ☃xxxxxxx, ☃);
                  if (☃xxxxxxxxx.c().t() == arm.a) {
                     int ☃xxxxxxxxxx = -1;
                     this.a(☃, afi.f.Q(), ☃xxxxx, ☃xxxxxxxxxx, ☃xxxxxxx, ☃);
                  }
               }
            }

            if (this.a) {
               for (int ☃xxxxx = 0; ☃xxxxx <= ☃xxxx; ☃xxxxx++) {
                  alz ☃xxxxxxxx = this.a(☃, 1, -1, ☃xxxxx, ☃);
                  if (☃xxxxxxxx.c().t() != arm.a && ☃xxxxxxxx.c().o()) {
                     this.a(☃, ☃, ☃, 0.7F, 1, 0, ☃xxxxx, afi.av.a(this.a(afi.av, 0)));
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
         ☃.a("tf", this.b);
         ☃.a("D", this.a.b());
      }

      @Override
      protected void b(dn var1) {
         this.b = ☃.n("tf");
         this.a = cq.b(☃.f("D"));
      }

      public b(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.a = ☃;
         this.l = ☃;
         this.b = ☃.d() > 3;
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         aqe ☃ = new aqe(☃, ☃, ☃, ☃, ☃ + 2, ☃);
         if (☃.nextInt(4) == 0) {
            ☃.e += 4;
         }

         switch (☃) {
            case c:
               ☃.a = ☃ - 1;
               ☃.d = ☃ + 3;
               ☃.c = ☃ - 4;
               break;
            case d:
               ☃.a = ☃ - 1;
               ☃.d = ☃ + 3;
               ☃.f = ☃ + 4;
               break;
            case e:
               ☃.a = ☃ - 4;
               ☃.c = ☃ - 1;
               ☃.f = ☃ + 3;
               break;
            case f:
               ☃.d = ☃ + 4;
               ☃.c = ☃ - 1;
               ☃.f = ☃ + 3;
         }

         return aqt.a(☃, ☃) != null ? null : ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int ☃ = this.d();
         switch (this.a) {
            case c:
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b, this.l.c - 1, cq.c, ☃);
               aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b, this.l.c + 1, cq.e, ☃);
               aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b, this.l.c + 1, cq.f, ☃);
               break;
            case d:
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b, this.l.f + 1, cq.d, ☃);
               aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b, this.l.c + 1, cq.e, ☃);
               aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b, this.l.c + 1, cq.f, ☃);
               break;
            case e:
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b, this.l.c - 1, cq.c, ☃);
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b, this.l.f + 1, cq.d, ☃);
               aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b, this.l.c + 1, cq.e, ☃);
               break;
            case f:
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b, this.l.c - 1, cq.c, ☃);
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b, this.l.f + 1, cq.d, ☃);
               aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b, this.l.c + 1, cq.f, ☃);
         }

         if (this.b) {
            if (☃.nextBoolean()) {
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b + 3 + 1, this.l.c - 1, cq.c, ☃);
            }

            if (☃.nextBoolean()) {
               aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b + 3 + 1, this.l.c + 1, cq.e, ☃);
            }

            if (☃.nextBoolean()) {
               aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b + 3 + 1, this.l.c + 1, cq.f, ☃);
            }

            if (☃.nextBoolean()) {
               aqg.b(☃, ☃, ☃, this.l.a + 1, this.l.b + 3 + 1, this.l.f + 1, cq.d, ☃);
            }
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            if (this.b) {
               this.a(☃, ☃, this.l.a + 1, this.l.b, this.l.c, this.l.d - 1, this.l.b + 3 - 1, this.l.f, afi.a.Q(), afi.a.Q(), false);
               this.a(☃, ☃, this.l.a, this.l.b, this.l.c + 1, this.l.d, this.l.b + 3 - 1, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
               this.a(☃, ☃, this.l.a + 1, this.l.e - 2, this.l.c, this.l.d - 1, this.l.e, this.l.f, afi.a.Q(), afi.a.Q(), false);
               this.a(☃, ☃, this.l.a, this.l.e - 2, this.l.c + 1, this.l.d, this.l.e, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
               this.a(☃, ☃, this.l.a + 1, this.l.b + 3, this.l.c + 1, this.l.d - 1, this.l.b + 3, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
            } else {
               this.a(☃, ☃, this.l.a + 1, this.l.b, this.l.c, this.l.d - 1, this.l.e, this.l.f, afi.a.Q(), afi.a.Q(), false);
               this.a(☃, ☃, this.l.a, this.l.b, this.l.c + 1, this.l.d, this.l.e, this.l.f - 1, afi.a.Q(), afi.a.Q(), false);
            }

            this.a(☃, ☃, this.l.a + 1, this.l.b, this.l.c + 1, this.l.a + 1, this.l.e, this.l.c + 1, afi.f.Q(), afi.a.Q(), false);
            this.a(☃, ☃, this.l.a + 1, this.l.b, this.l.f - 1, this.l.a + 1, this.l.e, this.l.f - 1, afi.f.Q(), afi.a.Q(), false);
            this.a(☃, ☃, this.l.d - 1, this.l.b, this.l.c + 1, this.l.d - 1, this.l.e, this.l.c + 1, afi.f.Q(), afi.a.Q(), false);
            this.a(☃, ☃, this.l.d - 1, this.l.b, this.l.f - 1, this.l.d - 1, this.l.e, this.l.f - 1, afi.f.Q(), afi.a.Q(), false);

            for (int ☃ = this.l.a; ☃ <= this.l.d; ☃++) {
               for (int ☃x = this.l.c; ☃x <= this.l.f; ☃x++) {
                  if (this.a(☃, ☃, this.l.b - 1, ☃x, ☃).c().t() == arm.a) {
                     this.a(☃, afi.f.Q(), ☃, this.l.b - 1, ☃x, ☃);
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
         super(☃);
         this.l = new aqe(☃, 50, ☃, ☃ + 7 + ☃.nextInt(6), 54 + ☃.nextInt(6), ☃ + 7 + ☃.nextInt(6));
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int ☃ = this.d();
         int ☃x = this.l.d() - 3 - 1;
         if (☃x <= 0) {
            ☃x = 1;
         }

         int ☃xx = 0;

         while (☃xx < this.l.c()) {
            ☃xx += ☃.nextInt(this.l.c());
            if (☃xx + 3 > this.l.c()) {
               break;
            }

            aqt ☃xxx = aqg.b(☃, ☃, ☃, this.l.a + ☃xx, this.l.b + ☃.nextInt(☃x) + 1, this.l.c - 1, cq.c, ☃);
            if (☃xxx != null) {
               aqe ☃xxxx = ☃xxx.c();
               this.a.add(new aqe(☃xxxx.a, ☃xxxx.b, this.l.c, ☃xxxx.d, ☃xxxx.e, this.l.c + 1));
            }

            ☃xx += 4;
         }

         ☃xx = 0;

         while (☃xx < this.l.c()) {
            ☃xx += ☃.nextInt(this.l.c());
            if (☃xx + 3 > this.l.c()) {
               break;
            }

            aqt ☃xxx = aqg.b(☃, ☃, ☃, this.l.a + ☃xx, this.l.b + ☃.nextInt(☃x) + 1, this.l.f + 1, cq.d, ☃);
            if (☃xxx != null) {
               aqe ☃xxxx = ☃xxx.c();
               this.a.add(new aqe(☃xxxx.a, ☃xxxx.b, this.l.f - 1, ☃xxxx.d, ☃xxxx.e, this.l.f));
            }

            ☃xx += 4;
         }

         ☃xx = 0;

         while (☃xx < this.l.e()) {
            ☃xx += ☃.nextInt(this.l.e());
            if (☃xx + 3 > this.l.e()) {
               break;
            }

            aqt ☃xxx = aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃.nextInt(☃x) + 1, this.l.c + ☃xx, cq.e, ☃);
            if (☃xxx != null) {
               aqe ☃xxxx = ☃xxx.c();
               this.a.add(new aqe(this.l.a, ☃xxxx.b, ☃xxxx.c, this.l.a + 1, ☃xxxx.e, ☃xxxx.f));
            }

            ☃xx += 4;
         }

         ☃xx = 0;

         while (☃xx < this.l.e()) {
            ☃xx += ☃.nextInt(this.l.e());
            if (☃xx + 3 > this.l.e()) {
               break;
            }

            aqt ☃xxx = aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃.nextInt(☃x) + 1, this.l.c + ☃xx, cq.f, ☃);
            if (☃xxx != null) {
               aqe ☃xxxx = ☃xxx.c();
               this.a.add(new aqe(this.l.d - 1, ☃xxxx.b, ☃xxxx.c, this.l.d, ☃xxxx.e, ☃xxxx.f));
            }

            ☃xx += 4;
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, this.l.a, this.l.b, this.l.c, this.l.d, this.l.b, this.l.f, afi.d.Q(), afi.a.Q(), true);
            this.a(☃, ☃, this.l.a, this.l.b + 1, this.l.c, this.l.d, Math.min(this.l.b + 3, this.l.e), this.l.f, afi.a.Q(), afi.a.Q(), false);

            for (aqe ☃ : this.a) {
               this.a(☃, ☃, ☃.a, ☃.e - 2, ☃.c, ☃.d, ☃.e, ☃.f, afi.a.Q(), afi.a.Q(), false);
            }

            this.a(☃, ☃, this.l.a, this.l.b + 4, this.l.c, this.l.d, this.l.e, this.l.f, afi.a.Q(), false);
            return true;
         }
      }

      @Override
      public void a(int var1, int var2, int var3) {
         super.a(☃, ☃, ☃);

         for (aqe ☃ : this.a) {
            ☃.a(☃, ☃, ☃);
         }
      }

      @Override
      protected void a(dn var1) {
         du ☃ = new du();

         for (aqe ☃x : this.a) {
            ☃.a(☃x.g());
         }

         ☃.a("Entrances", ☃);
      }

      @Override
      protected void b(dn var1) {
         du ☃ = ☃.c("Entrances", 11);

         for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
            this.a.add(new aqe(☃.c(☃x)));
         }
      }
   }

   public static class d extends aqt {
      public d() {
      }

      public d(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      protected void a(dn var1) {
      }

      @Override
      protected void b(dn var1) {
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         aqe ☃ = new aqe(☃, ☃ - 5, ☃, ☃, ☃ + 2, ☃);
         switch (☃) {
            case c:
               ☃.d = ☃ + 2;
               ☃.c = ☃ - 8;
               break;
            case d:
               ☃.d = ☃ + 2;
               ☃.f = ☃ + 8;
               break;
            case e:
               ☃.a = ☃ - 8;
               ☃.f = ☃ + 2;
               break;
            case f:
               ☃.d = ☃ + 8;
               ☃.f = ☃ + 2;
         }

         return aqt.a(☃, ☃) != null ? null : ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int ☃ = this.d();
         if (this.m != null) {
            switch (this.m) {
               case c:
                  aqg.b(☃, ☃, ☃, this.l.a, this.l.b, this.l.c - 1, cq.c, ☃);
                  break;
               case d:
                  aqg.b(☃, ☃, ☃, this.l.a, this.l.b, this.l.f + 1, cq.d, ☃);
                  break;
               case e:
                  aqg.b(☃, ☃, ☃, this.l.a - 1, this.l.b, this.l.c, cq.e, ☃);
                  break;
               case f:
                  aqg.b(☃, ☃, ☃, this.l.d + 1, this.l.b, this.l.c, cq.f, ☃);
            }
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 5, 0, 2, 7, 1, afi.a.Q(), afi.a.Q(), false);
            this.a(☃, ☃, 0, 0, 7, 2, 2, 8, afi.a.Q(), afi.a.Q(), false);

            for (int ☃ = 0; ☃ < 5; ☃++) {
               this.a(☃, ☃, 0, 5 - ☃ - (☃ < 4 ? 1 : 0), 2 + ☃, 2, 7 - ☃, 2 + ☃, afi.a.Q(), afi.a.Q(), false);
            }

            return true;
         }
      }
   }
}
