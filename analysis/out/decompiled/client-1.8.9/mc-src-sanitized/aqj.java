import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aqj {
   private static final aqj.n[] a = new aqj.n[]{
      new aqj.n(aqj.c.class, 30, 0, true),
      new aqj.n(aqj.a.class, 10, 4),
      new aqj.n(aqj.o.class, 10, 4),
      new aqj.n(aqj.p.class, 10, 3),
      new aqj.n(aqj.l.class, 5, 2),
      new aqj.n(aqj.f.class, 5, 1)
   };
   private static final aqj.n[] b = new aqj.n[]{
      new aqj.n(aqj.i.class, 25, 0, true),
      new aqj.n(aqj.g.class, 15, 5),
      new aqj.n(aqj.j.class, 5, 10),
      new aqj.n(aqj.h.class, 5, 10),
      new aqj.n(aqj.d.class, 10, 3, true),
      new aqj.n(aqj.e.class, 7, 2),
      new aqj.n(aqj.k.class, 5, 2)
   };

   public static void a() {
      aqr.a(aqj.a.class, "NeBCr");
      aqr.a(aqj.b.class, "NeBEF");
      aqr.a(aqj.c.class, "NeBS");
      aqr.a(aqj.d.class, "NeCCS");
      aqr.a(aqj.e.class, "NeCTB");
      aqr.a(aqj.f.class, "NeCE");
      aqr.a(aqj.g.class, "NeSCSC");
      aqr.a(aqj.h.class, "NeSCLT");
      aqr.a(aqj.i.class, "NeSC");
      aqr.a(aqj.j.class, "NeSCRT");
      aqr.a(aqj.k.class, "NeCSR");
      aqr.a(aqj.l.class, "NeMT");
      aqr.a(aqj.o.class, "NeRC");
      aqr.a(aqj.p.class, "NeSR");
      aqr.a(aqj.q.class, "NeStart");
   }

   private static aqj.m b(aqj.n var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      Class<? extends aqj.m> snowman = snowman.a;
      aqj.m snowmanx = null;
      if (snowman == aqj.c.class) {
         snowmanx = aqj.c.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.a.class) {
         snowmanx = aqj.a.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.o.class) {
         snowmanx = aqj.o.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.p.class) {
         snowmanx = aqj.p.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.l.class) {
         snowmanx = aqj.l.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.f.class) {
         snowmanx = aqj.f.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.i.class) {
         snowmanx = aqj.i.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.j.class) {
         snowmanx = aqj.j.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.h.class) {
         snowmanx = aqj.h.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.d.class) {
         snowmanx = aqj.d.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.e.class) {
         snowmanx = aqj.e.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.g.class) {
         snowmanx = aqj.g.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqj.k.class) {
         snowmanx = aqj.k.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }

      return snowmanx;
   }

   public static class a extends aqj.m {
      public a() {
      }

      public a(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      protected a(Random var1, int var2, int var3) {
         super(0);
         this.m = cq.c.a.a(snowman);
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(snowman, 64, snowman, snowman + 19 - 1, 73, snowman + 19 - 1);
               break;
            default:
               this.l = new aqe(snowman, 64, snowman, snowman + 19 - 1, 73, snowman + 19 - 1);
         }
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 8, 3, false);
         this.b((aqj.q)snowman, snowman, snowman, 3, 8, false);
         this.c((aqj.q)snowman, snowman, snowman, 3, 8, false);
      }

      public static aqj.a a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -8, -3, 0, 19, 10, 19, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.a(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 7, 3, 0, 11, 4, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 3, 7, 18, 4, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 8, 5, 0, 10, 7, 18, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 5, 8, 18, 7, 10, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 7, 5, 0, 7, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 7, 5, 11, 7, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 11, 5, 0, 11, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 11, 5, 11, 11, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 5, 7, 7, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 11, 5, 7, 18, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 5, 11, 7, 5, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 11, 5, 11, 18, 5, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 7, 2, 0, 11, 2, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 7, 2, 13, 11, 2, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 7, 0, 0, 11, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 7, 0, 15, 11, 1, 18, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 7; snowman <= 11; snowman++) {
            for (int snowmanx = 0; snowmanx <= 2; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
               this.b(snowman, afi.by.Q(), snowman, -1, 18 - snowmanx, snowman);
            }
         }

         this.a(snowman, snowman, 0, 2, 7, 5, 2, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 13, 2, 7, 18, 2, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 0, 7, 3, 1, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 15, 0, 7, 18, 1, 11, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 0; snowman <= 2; snowman++) {
            for (int snowmanx = 7; snowmanx <= 11; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
               this.b(snowman, afi.by.Q(), 18 - snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   public static class b extends aqj.m {
      private int b;

      public b() {
      }

      public b(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
         this.b = snowman.nextInt();
      }

      public static aqj.b a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -3, 0, 5, 10, 8, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.b(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.b = snowman.f("Seed");
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Seed", this.b);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         Random snowman = new Random(this.b);

         for (int snowmanx = 0; snowmanx <= 4; snowmanx++) {
            for (int snowmanxx = 3; snowmanxx <= 4; snowmanxx++) {
               int snowmanxxx = snowman.nextInt(8);
               this.a(snowman, snowman, snowmanx, snowmanxx, 0, snowmanx, snowmanxx, snowmanxxx, afi.by.Q(), afi.by.Q(), false);
            }
         }

         int snowmanx = snowman.nextInt(8);
         this.a(snowman, snowman, 0, 5, 0, 0, 5, snowmanx, afi.by.Q(), afi.by.Q(), false);
         snowmanx = snowman.nextInt(8);
         this.a(snowman, snowman, 4, 5, 0, 4, 5, snowmanx, afi.by.Q(), afi.by.Q(), false);

         for (int snowmanxx = 0; snowmanxx <= 4; snowmanxx++) {
            int snowmanxxx = snowman.nextInt(5);
            this.a(snowman, snowman, snowmanxx, 2, 0, snowmanxx, 2, snowmanxxx, afi.by.Q(), afi.by.Q(), false);
         }

         for (int snowmanxx = 0; snowmanxx <= 4; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx <= 1; snowmanxxx++) {
               int snowmanxxxx = snowman.nextInt(3);
               this.a(snowman, snowman, snowmanxx, snowmanxxx, 0, snowmanxx, snowmanxxx, snowmanxxxx, afi.by.Q(), afi.by.Q(), false);
            }
         }

         return true;
      }
   }

   public static class c extends aqj.m {
      public c() {
      }

      public c(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 1, 3, false);
      }

      public static aqj.c a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -3, 0, 5, 10, 19, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.c(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 3, 0, 4, 4, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 5, 0, 3, 7, 18, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 5, 0, 0, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 5, 0, 4, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 4, 2, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 13, 4, 2, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 4, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 0, 15, 4, 1, 18, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 0; snowman <= 4; snowman++) {
            for (int snowmanx = 0; snowmanx <= 2; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
               this.b(snowman, afi.by.Q(), snowman, -1, 18 - snowmanx, snowman);
            }
         }

         this.a(snowman, snowman, 0, 1, 1, 0, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 3, 4, 0, 4, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 3, 14, 0, 4, 14, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 1, 17, 0, 4, 17, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 1, 1, 4, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 3, 4, 4, 4, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 3, 14, 4, 4, 14, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 1, 17, 4, 4, 17, afi.bz.Q(), afi.bz.Q(), false);
         return true;
      }
   }

   public static class d extends aqj.m {
      public d() {
      }

      public d(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 1, 0, true);
      }

      public static aqj.d a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -7, 0, 5, 14, 10, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.d(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         int snowman = this.a(afi.bA, 2);

         for (int snowmanx = 0; snowmanx <= 9; snowmanx++) {
            int snowmanxx = Math.max(1, 7 - snowmanx);
            int snowmanxxx = Math.min(Math.max(snowmanxx + 5, 14 - snowmanx), 13);
            int snowmanxxxx = snowmanx;
            this.a(snowman, snowman, 0, 0, snowmanx, 4, snowmanxx, snowmanx, afi.by.Q(), afi.by.Q(), false);
            this.a(snowman, snowman, 1, snowmanxx + 1, snowmanx, 3, snowmanxxx - 1, snowmanx, afi.a.Q(), afi.a.Q(), false);
            if (snowmanx <= 6) {
               this.a(snowman, afi.bA.a(snowman), 1, snowmanxx + 1, snowmanx, snowman);
               this.a(snowman, afi.bA.a(snowman), 2, snowmanxx + 1, snowmanx, snowman);
               this.a(snowman, afi.bA.a(snowman), 3, snowmanxx + 1, snowmanx, snowman);
            }

            this.a(snowman, snowman, 0, snowmanxxx, snowmanx, 4, snowmanxxx, snowmanx, afi.by.Q(), afi.by.Q(), false);
            this.a(snowman, snowman, 0, snowmanxx + 1, snowmanx, 0, snowmanxxx - 1, snowmanx, afi.by.Q(), afi.by.Q(), false);
            this.a(snowman, snowman, 4, snowmanxx + 1, snowmanx, 4, snowmanxxx - 1, snowmanx, afi.by.Q(), afi.by.Q(), false);
            if ((snowmanx & 1) == 0) {
               this.a(snowman, snowman, 0, snowmanxx + 2, snowmanx, 0, snowmanxx + 3, snowmanx, afi.bz.Q(), afi.bz.Q(), false);
               this.a(snowman, snowman, 4, snowmanxx + 2, snowmanx, 4, snowmanxx + 3, snowmanx, afi.bz.Q(), afi.bz.Q(), false);
            }

            for (int snowmanxxxxx = 0; snowmanxxxxx <= 4; snowmanxxxxx++) {
               this.b(snowman, afi.by.Q(), snowmanxxxxx, -1, snowmanxxxx, snowman);
            }
         }

         return true;
      }
   }

   public static class e extends aqj.m {
      public e() {
      }

      public e(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int snowman = 1;
         if (this.m == cq.e || this.m == cq.c) {
            snowman = 5;
         }

         this.b((aqj.q)snowman, snowman, snowman, 0, snowman, snowman.nextInt(8) > 0);
         this.c((aqj.q)snowman, snowman, snowman, 0, snowman, snowman.nextInt(8) > 0);
      }

      public static aqj.e a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -3, 0, 0, 9, 7, 9, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.e(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 8, 1, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 8, 5, 8, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 6, 0, 8, 6, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 2, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 2, 0, 8, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 3, 0, 1, 4, 0, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 7, 3, 0, 7, 4, 0, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 2, 4, 8, 2, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 1, 4, 2, 2, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 6, 1, 4, 7, 2, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 3, 8, 8, 3, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 3, 6, 0, 3, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 8, 3, 6, 8, 3, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 3, 4, 0, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 8, 3, 4, 8, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 3, 5, 2, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 3, 5, 7, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 4, 5, 1, 5, 5, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 7, 4, 5, 7, 5, 5, afi.bz.Q(), afi.bz.Q(), false);

         for (int snowman = 0; snowman <= 5; snowman++) {
            for (int snowmanx = 0; snowmanx <= 8; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowmanx, -1, snowman, snowman);
            }
         }

         return true;
      }
   }

   public static class f extends aqj.m {
      public f() {
      }

      public f(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 5, 3, true);
      }

      public static aqj.f a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -5, -3, 0, 13, 14, 13, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.f(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 3, 0, 12, 4, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 5, 0, 12, 13, 12, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 5, 0, 1, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 11, 5, 0, 12, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 11, 4, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 8, 5, 11, 10, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 9, 11, 7, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 0, 4, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 8, 5, 0, 10, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 9, 0, 7, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 11, 2, 10, 12, 10, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 8, 0, 7, 8, 0, afi.bz.Q(), afi.bz.Q(), false);

         for (int snowman = 1; snowman <= 11; snowman += 2) {
            this.a(snowman, snowman, snowman, 10, 0, snowman, 11, 0, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, snowman, 10, 12, snowman, 11, 12, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, 0, 10, snowman, 0, 11, snowman, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, 12, 10, snowman, 12, 11, snowman, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, afi.by.Q(), snowman, 13, 0, snowman);
            this.a(snowman, afi.by.Q(), snowman, 13, 12, snowman);
            this.a(snowman, afi.by.Q(), 0, 13, snowman, snowman);
            this.a(snowman, afi.by.Q(), 12, 13, snowman, snowman);
            this.a(snowman, afi.bz.Q(), snowman + 1, 13, 0, snowman);
            this.a(snowman, afi.bz.Q(), snowman + 1, 13, 12, snowman);
            this.a(snowman, afi.bz.Q(), 0, 13, snowman + 1, snowman);
            this.a(snowman, afi.bz.Q(), 12, 13, snowman + 1, snowman);
         }

         this.a(snowman, afi.bz.Q(), 0, 13, 0, snowman);
         this.a(snowman, afi.bz.Q(), 0, 13, 12, snowman);
         this.a(snowman, afi.bz.Q(), 0, 13, 0, snowman);
         this.a(snowman, afi.bz.Q(), 12, 13, 0, snowman);

         for (int snowman = 3; snowman <= 9; snowman += 2) {
            this.a(snowman, snowman, 1, 7, snowman, 1, 8, snowman, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, 11, 7, snowman, 11, 8, snowman, afi.bz.Q(), afi.bz.Q(), false);
         }

         this.a(snowman, snowman, 4, 2, 0, 8, 2, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 4, 12, 2, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 0, 0, 8, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 0, 9, 8, 1, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 0, 4, 3, 1, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 9, 0, 4, 12, 1, 8, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 4; snowman <= 8; snowman++) {
            for (int snowmanx = 0; snowmanx <= 2; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
               this.b(snowman, afi.by.Q(), snowman, -1, 12 - snowmanx, snowman);
            }
         }

         for (int snowman = 0; snowman <= 2; snowman++) {
            for (int snowmanx = 4; snowmanx <= 8; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
               this.b(snowman, afi.by.Q(), 12 - snowman, -1, snowmanx, snowman);
            }
         }

         this.a(snowman, snowman, 5, 5, 5, 7, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 1, 6, 6, 4, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, afi.by.Q(), 6, 0, 6, snowman);
         this.a(snowman, afi.k.Q(), 6, 5, 6, snowman);
         cj snowman = new cj(this.a(6, 6), this.d(5), this.b(6, 6));
         if (snowman.b(snowman)) {
            snowman.a(afi.k, snowman, snowman);
         }

         return true;
      }
   }

   public static class g extends aqj.m {
      public g() {
      }

      public g(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 1, 0, true);
         this.b((aqj.q)snowman, snowman, snowman, 0, 1, true);
         this.c((aqj.q)snowman, snowman, snowman, 0, 1, true);
      }

      public static aqj.g a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, 0, 0, 5, 7, 5, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.g(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 0, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 2, 0, 4, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 4, 0, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 2, 4, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 0; snowman <= 4; snowman++) {
            for (int snowmanx = 0; snowmanx <= 4; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   public static class h extends aqj.m {
      private boolean b;

      public h() {
      }

      public h(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
         this.b = snowman.nextInt(3) == 0;
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.b = snowman.n("Chest");
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Chest", this.b);
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.b((aqj.q)snowman, snowman, snowman, 0, 1, true);
      }

      public static aqj.h a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, 0, 0, 5, 7, 5, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.h(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 4, 2, 0, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 3, 1, 4, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 3, 3, 4, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 0, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 4, 3, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 3, 4, 1, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 3, 3, 4, 3, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         if (this.b && snowman.b(new cj(this.a(3, 3), this.d(2), this.b(3, 3)))) {
            this.b = false;
            this.a(snowman, snowman, snowman, 3, 2, 3, a, 2 + snowman.nextInt(4));
         }

         this.a(snowman, snowman, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 0; snowman <= 4; snowman++) {
            for (int snowmanx = 0; snowmanx <= 4; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   public static class i extends aqj.m {
      public i() {
      }

      public i(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 1, 0, true);
      }

      public static aqj.i a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, 0, 0, 5, 7, 5, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.i(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 0, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 2, 0, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 3, 1, 0, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 3, 3, 0, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 3, 1, 4, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 3, 3, 4, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 0; snowman <= 4; snowman++) {
            for (int snowmanx = 0; snowmanx <= 4; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   public static class j extends aqj.m {
      private boolean b;

      public j() {
      }

      public j(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
         this.b = snowman.nextInt(3) == 0;
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.b = snowman.n("Chest");
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Chest", this.b);
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.c((aqj.q)snowman, snowman, snowman, 0, 1, true);
      }

      public static aqj.j a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, 0, 0, 5, 7, 5, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.j(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 0, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 3, 1, 0, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 3, 3, 0, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 4, 2, 0, 4, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 2, 4, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 3, 4, 1, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 3, 3, 4, 3, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         if (this.b && snowman.b(new cj(this.a(1, 3), this.d(2), this.b(1, 3)))) {
            this.b = false;
            this.a(snowman, snowman, snowman, 1, 2, 3, a, 2 + snowman.nextInt(4));
         }

         this.a(snowman, snowman, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 0; snowman <= 4; snowman++) {
            for (int snowmanx = 0; snowmanx <= 4; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   public static class k extends aqj.m {
      public k() {
      }

      public k(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 5, 3, true);
         this.a((aqj.q)snowman, snowman, snowman, 5, 11, true);
      }

      public static aqj.k a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -5, -3, 0, 13, 14, 13, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.k(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 3, 0, 12, 4, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 5, 0, 12, 13, 12, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 5, 0, 1, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 11, 5, 0, 12, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 11, 4, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 8, 5, 11, 10, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 9, 11, 7, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 0, 4, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 8, 5, 0, 10, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 9, 0, 7, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 11, 2, 10, 12, 10, afi.by.Q(), afi.by.Q(), false);

         for (int snowman = 1; snowman <= 11; snowman += 2) {
            this.a(snowman, snowman, snowman, 10, 0, snowman, 11, 0, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, snowman, 10, 12, snowman, 11, 12, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, 0, 10, snowman, 0, 11, snowman, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, 12, 10, snowman, 12, 11, snowman, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, afi.by.Q(), snowman, 13, 0, snowman);
            this.a(snowman, afi.by.Q(), snowman, 13, 12, snowman);
            this.a(snowman, afi.by.Q(), 0, 13, snowman, snowman);
            this.a(snowman, afi.by.Q(), 12, 13, snowman, snowman);
            this.a(snowman, afi.bz.Q(), snowman + 1, 13, 0, snowman);
            this.a(snowman, afi.bz.Q(), snowman + 1, 13, 12, snowman);
            this.a(snowman, afi.bz.Q(), 0, 13, snowman + 1, snowman);
            this.a(snowman, afi.bz.Q(), 12, 13, snowman + 1, snowman);
         }

         this.a(snowman, afi.bz.Q(), 0, 13, 0, snowman);
         this.a(snowman, afi.bz.Q(), 0, 13, 12, snowman);
         this.a(snowman, afi.bz.Q(), 0, 13, 0, snowman);
         this.a(snowman, afi.bz.Q(), 12, 13, 0, snowman);

         for (int snowman = 3; snowman <= 9; snowman += 2) {
            this.a(snowman, snowman, 1, 7, snowman, 1, 8, snowman, afi.bz.Q(), afi.bz.Q(), false);
            this.a(snowman, snowman, 11, 7, snowman, 11, 8, snowman, afi.bz.Q(), afi.bz.Q(), false);
         }

         int snowman = this.a(afi.bA, 3);

         for (int snowmanx = 0; snowmanx <= 6; snowmanx++) {
            int snowmanxx = snowmanx + 4;

            for (int snowmanxxx = 5; snowmanxxx <= 7; snowmanxxx++) {
               this.a(snowman, afi.bA.a(snowman), snowmanxxx, 5 + snowmanx, snowmanxx, snowman);
            }

            if (snowmanxx >= 5 && snowmanxx <= 8) {
               this.a(snowman, snowman, 5, 5, snowmanxx, 7, snowmanx + 4, snowmanxx, afi.by.Q(), afi.by.Q(), false);
            } else if (snowmanxx >= 9 && snowmanxx <= 10) {
               this.a(snowman, snowman, 5, 8, snowmanxx, 7, snowmanx + 4, snowmanxx, afi.by.Q(), afi.by.Q(), false);
            }

            if (snowmanx >= 1) {
               this.a(snowman, snowman, 5, 6 + snowmanx, snowmanxx, 7, 9 + snowmanx, snowmanxx, afi.a.Q(), afi.a.Q(), false);
            }
         }

         for (int snowmanx = 5; snowmanx <= 7; snowmanx++) {
            this.a(snowman, afi.bA.a(snowman), snowmanx, 12, 11, snowman);
         }

         this.a(snowman, snowman, 5, 6, 7, 5, 7, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 7, 6, 7, 7, 7, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 5, 13, 12, 7, 13, 12, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 2, 5, 2, 3, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 9, 3, 5, 10, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 4, 2, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 9, 5, 2, 10, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 9, 5, 9, 10, 5, 10, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 10, 5, 4, 10, 5, 8, afi.by.Q(), afi.by.Q(), false);
         int snowmanx = this.a(afi.bA, 0);
         int snowmanxx = this.a(afi.bA, 1);
         this.a(snowman, afi.bA.a(snowmanxx), 4, 5, 2, snowman);
         this.a(snowman, afi.bA.a(snowmanxx), 4, 5, 3, snowman);
         this.a(snowman, afi.bA.a(snowmanxx), 4, 5, 9, snowman);
         this.a(snowman, afi.bA.a(snowmanxx), 4, 5, 10, snowman);
         this.a(snowman, afi.bA.a(snowmanx), 8, 5, 2, snowman);
         this.a(snowman, afi.bA.a(snowmanx), 8, 5, 3, snowman);
         this.a(snowman, afi.bA.a(snowmanx), 8, 5, 9, snowman);
         this.a(snowman, afi.bA.a(snowmanx), 8, 5, 10, snowman);
         this.a(snowman, snowman, 3, 4, 4, 4, 4, 8, afi.aW.Q(), afi.aW.Q(), false);
         this.a(snowman, snowman, 8, 4, 4, 9, 4, 8, afi.aW.Q(), afi.aW.Q(), false);
         this.a(snowman, snowman, 3, 5, 4, 4, 5, 8, afi.bB.Q(), afi.bB.Q(), false);
         this.a(snowman, snowman, 8, 5, 4, 9, 5, 8, afi.bB.Q(), afi.bB.Q(), false);
         this.a(snowman, snowman, 4, 2, 0, 8, 2, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 4, 12, 2, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 0, 0, 8, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 4, 0, 9, 8, 1, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 0, 4, 3, 1, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 9, 0, 4, 12, 1, 8, afi.by.Q(), afi.by.Q(), false);

         for (int snowmanxxx = 4; snowmanxxx <= 8; snowmanxxx++) {
            for (int snowmanxxxx = 0; snowmanxxxx <= 2; snowmanxxxx++) {
               this.b(snowman, afi.by.Q(), snowmanxxx, -1, snowmanxxxx, snowman);
               this.b(snowman, afi.by.Q(), snowmanxxx, -1, 12 - snowmanxxxx, snowman);
            }
         }

         for (int snowmanxxx = 0; snowmanxxx <= 2; snowmanxxx++) {
            for (int snowmanxxxx = 4; snowmanxxxx <= 8; snowmanxxxx++) {
               this.b(snowman, afi.by.Q(), snowmanxxx, -1, snowmanxxxx, snowman);
               this.b(snowman, afi.by.Q(), 12 - snowmanxxx, -1, snowmanxxxx, snowman);
            }
         }

         return true;
      }
   }

   public static class l extends aqj.m {
      private boolean b;

      public l() {
      }

      public l(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.b = snowman.n("Mob");
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Mob", this.b);
      }

      public static aqj.l a(List<aqt> var0, Random var1, int var2, int var3, int var4, int var5, cq var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -2, 0, 0, 7, 8, 9, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.l(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 2, 0, 6, 7, 7, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 1, 0, 0, 5, 1, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 2, 1, 5, 2, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 3, 2, 5, 3, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 4, 3, 5, 4, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 2, 0, 1, 4, 2, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 2, 0, 5, 4, 2, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 5, 2, 1, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 5, 2, 5, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 5, 3, 0, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 5, 3, 6, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 5, 8, 5, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, afi.bz.Q(), 1, 6, 3, snowman);
         this.a(snowman, afi.bz.Q(), 5, 6, 3, snowman);
         this.a(snowman, snowman, 0, 6, 3, 0, 6, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 6, 6, 3, 6, 6, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 1, 6, 8, 5, 7, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 2, 8, 8, 4, 8, 8, afi.bz.Q(), afi.bz.Q(), false);
         if (!this.b) {
            cj snowman = new cj(this.a(3, 5), this.d(5), this.b(3, 5));
            if (snowman.b(snowman)) {
               this.b = true;
               snowman.a(snowman, afi.ac.Q(), 2);
               akw snowmanx = snowman.s(snowman);
               if (snowmanx instanceof all) {
                  ((all)snowmanx).b().a("Blaze");
               }
            }
         }

         for (int snowman = 0; snowman <= 6; snowman++) {
            for (int snowmanx = 0; snowmanx <= 6; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   abstract static class m extends aqt {
      protected static final List<ob> a = Lists.newArrayList(
         new ob[]{
            new ob(zy.i, 0, 1, 3, 5),
            new ob(zy.j, 0, 1, 5, 5),
            new ob(zy.k, 0, 1, 3, 15),
            new ob(zy.B, 0, 1, 1, 5),
            new ob(zy.ah, 0, 1, 1, 5),
            new ob(zy.d, 0, 1, 1, 5),
            new ob(zy.by, 0, 3, 7, 5),
            new ob(zy.aA, 0, 1, 1, 10),
            new ob(zy.cl, 0, 1, 1, 8),
            new ob(zy.ck, 0, 1, 1, 5),
            new ob(zy.cm, 0, 1, 1, 3),
            new ob(zw.a(afi.Z), 0, 2, 4, 2)
         }
      );

      public m() {
      }

      protected m(int var1) {
         super(snowman);
      }

      @Override
      protected void b(dn var1) {
      }

      @Override
      protected void a(dn var1) {
      }

      private int a(List<aqj.n> var1) {
         boolean snowman = false;
         int snowmanx = 0;

         for (aqj.n snowmanxx : snowman) {
            if (snowmanxx.d > 0 && snowmanxx.c < snowmanxx.d) {
               snowman = true;
            }

            snowmanx += snowmanxx.b;
         }

         return snowman ? snowmanx : -1;
      }

      private aqj.m a(aqj.q var1, List<aqj.n> var2, List<aqt> var3, Random var4, int var5, int var6, int var7, cq var8, int var9) {
         int snowman = this.a(snowman);
         boolean snowmanx = snowman > 0 && snowman <= 30;
         int snowmanxx = 0;

         while (snowmanxx < 5 && snowmanx) {
            snowmanxx++;
            int snowmanxxx = snowman.nextInt(snowman);

            for (aqj.n snowmanxxxx : snowman) {
               snowmanxxx -= snowmanxxxx.b;
               if (snowmanxxx < 0) {
                  if (!snowmanxxxx.a(snowman) || snowmanxxxx == snowman.b && !snowmanxxxx.e) {
                     break;
                  }

                  aqj.m snowmanxxxxx = aqj.b(snowmanxxxx, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
                  if (snowmanxxxxx != null) {
                     snowmanxxxx.c++;
                     snowman.b = snowmanxxxx;
                     if (!snowmanxxxx.a()) {
                        snowman.remove(snowmanxxxx);
                     }

                     return snowmanxxxxx;
                  }
               }
            }
         }

         return aqj.b.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }

      private aqt a(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, int var6, cq var7, int var8, boolean var9) {
         if (Math.abs(snowman - snowman.c().a) <= 112 && Math.abs(snowman - snowman.c().c) <= 112) {
            List<aqj.n> snowman = snowman.c;
            if (snowman) {
               snowman = snowman.d;
            }

            aqt snowmanx = this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman + 1);
            if (snowmanx != null) {
               snowman.add(snowmanx);
               snowman.e.add(snowmanx);
            }

            return snowmanx;
         } else {
            return aqj.b.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         }
      }

      protected aqt a(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, boolean var6) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return this.a(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, this.m, this.d(), snowman);
               case d:
                  return this.a(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, this.m, this.d(), snowman);
               case e:
                  return this.a(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, this.m, this.d(), snowman);
               case f:
                  return this.a(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, this.m, this.d(), snowman);
            }
         }

         return null;
      }

      protected aqt b(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, boolean var6) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return this.a(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, cq.e, this.d(), snowman);
               case d:
                  return this.a(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, cq.e, this.d(), snowman);
               case e:
                  return this.a(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, cq.c, this.d(), snowman);
               case f:
                  return this.a(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, cq.c, this.d(), snowman);
            }
         }

         return null;
      }

      protected aqt c(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, boolean var6) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return this.a(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, cq.f, this.d(), snowman);
               case d:
                  return this.a(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, cq.f, this.d(), snowman);
               case e:
                  return this.a(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, cq.d, this.d(), snowman);
               case f:
                  return this.a(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, cq.d, this.d(), snowman);
            }
         }

         return null;
      }

      protected static boolean a(aqe var0) {
         return snowman != null && snowman.b > 10;
      }
   }

   static class n {
      public Class<? extends aqj.m> a;
      public final int b;
      public int c;
      public int d;
      public boolean e;

      public n(Class<? extends aqj.m> var1, int var2, int var3, boolean var4) {
         this.a = snowman;
         this.b = snowman;
         this.d = snowman;
         this.e = snowman;
      }

      public n(Class<? extends aqj.m> var1, int var2, int var3) {
         this(snowman, snowman, snowman, false);
      }

      public boolean a(int var1) {
         return this.d == 0 || this.c < this.d;
      }

      public boolean a() {
         return this.d == 0 || this.c < this.d;
      }
   }

   public static class o extends aqj.m {
      public o() {
      }

      public o(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)snowman, snowman, snowman, 2, 0, false);
         this.b((aqj.q)snowman, snowman, snowman, 0, 2, false);
         this.c((aqj.q)snowman, snowman, snowman, 0, 2, false);
      }

      public static aqj.o a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -2, 0, 0, 7, 9, 7, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.o(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 6, 1, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 6, 7, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 1, 6, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 6, 1, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 2, 0, 6, 6, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 2, 6, 6, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 0, 6, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 5, 0, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 2, 0, 6, 6, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 2, 5, 6, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 6, 0, 4, 6, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 0, 4, 5, 0, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 2, 6, 6, 4, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 6, 4, 5, 6, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 0, 6, 2, 0, 6, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 5, 2, 0, 5, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 6, 6, 2, 6, 6, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 5, 2, 6, 5, 4, afi.bz.Q(), afi.bz.Q(), false);

         for (int snowman = 0; snowman <= 6; snowman++) {
            for (int snowmanx = 0; snowmanx <= 6; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   public static class p extends aqj.m {
      public p() {
      }

      public p(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.c((aqj.q)snowman, snowman, snowman, 6, 2, false);
      }

      public static aqj.p a(List<aqt> var0, Random var1, int var2, int var3, int var4, int var5, cq var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -2, 0, 0, 7, 11, 7, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqj.p(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 6, 1, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 6, 10, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 1, 8, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 5, 2, 0, 6, 8, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 2, 1, 0, 8, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 2, 1, 6, 8, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 2, 6, 5, 8, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 0, 3, 2, 0, 5, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 6, 3, 2, 6, 5, 2, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, snowman, 6, 3, 4, 6, 5, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(snowman, afi.by.Q(), 5, 2, 5, snowman);
         this.a(snowman, snowman, 4, 2, 5, 4, 3, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 3, 2, 5, 3, 4, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 2, 5, 2, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 2, 5, 1, 6, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 1, 7, 1, 5, 7, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 6, 8, 2, 6, 8, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 2, 6, 0, 4, 8, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(snowman, snowman, 2, 5, 0, 4, 5, 0, afi.bz.Q(), afi.bz.Q(), false);

         for (int snowman = 0; snowman <= 6; snowman++) {
            for (int snowmanx = 0; snowmanx <= 6; snowmanx++) {
               this.b(snowman, afi.by.Q(), snowman, -1, snowmanx, snowman);
            }
         }

         return true;
      }
   }

   public static class q extends aqj.a {
      public aqj.n b;
      public List<aqj.n> c;
      public List<aqj.n> d;
      public List<aqt> e = Lists.newArrayList();

      public q() {
      }

      public q(Random var1, int var2, int var3) {
         super(snowman, snowman, snowman);
         this.c = Lists.newArrayList();

         for (aqj.n snowman : aqj.a) {
            snowman.c = 0;
            this.c.add(snowman);
         }

         this.d = Lists.newArrayList();

         for (aqj.n snowman : aqj.b) {
            snowman.c = 0;
            this.d.add(snowman);
         }
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
      }
   }
}
