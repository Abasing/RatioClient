import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class aqw {
   public static void a() {
      aqr.a(aqw.a.class, "ViBH");
      aqr.a(aqw.b.class, "ViDF");
      aqr.a(aqw.c.class, "ViF");
      aqr.a(aqw.d.class, "ViL");
      aqr.a(aqw.f.class, "ViPH");
      aqr.a(aqw.g.class, "ViSH");
      aqr.a(aqw.h.class, "ViSmH");
      aqr.a(aqw.i.class, "ViST");
      aqr.a(aqw.j.class, "ViS");
      aqr.a(aqw.k.class, "ViStart");
      aqr.a(aqw.l.class, "ViSR");
      aqr.a(aqw.m.class, "ViTRH");
      aqr.a(aqw.p.class, "ViW");
   }

   public static List<aqw.e> a(Random var0, int var1) {
      List<aqw.e> snowman = Lists.newArrayList();
      snowman.add(new aqw.e(aqw.g.class, 4, ns.a(snowman, 2 + snowman, 4 + snowman * 2)));
      snowman.add(new aqw.e(aqw.i.class, 20, ns.a(snowman, 0 + snowman, 1 + snowman)));
      snowman.add(new aqw.e(aqw.a.class, 20, ns.a(snowman, 0 + snowman, 2 + snowman)));
      snowman.add(new aqw.e(aqw.h.class, 3, ns.a(snowman, 2 + snowman, 5 + snowman * 3)));
      snowman.add(new aqw.e(aqw.f.class, 15, ns.a(snowman, 0 + snowman, 2 + snowman)));
      snowman.add(new aqw.e(aqw.b.class, 3, ns.a(snowman, 1 + snowman, 4 + snowman)));
      snowman.add(new aqw.e(aqw.c.class, 3, ns.a(snowman, 2 + snowman, 4 + snowman * 2)));
      snowman.add(new aqw.e(aqw.j.class, 15, ns.a(snowman, 0, 1 + snowman)));
      snowman.add(new aqw.e(aqw.m.class, 8, ns.a(snowman, 0 + snowman, 3 + snowman * 2)));
      Iterator<aqw.e> snowmanx = snowman.iterator();

      while (snowmanx.hasNext()) {
         if (snowmanx.next().d == 0) {
            snowmanx.remove();
         }
      }

      return snowman;
   }

   private static int a(List<aqw.e> var0) {
      boolean snowman = false;
      int snowmanx = 0;

      for (aqw.e snowmanxx : snowman) {
         if (snowmanxx.d > 0 && snowmanxx.c < snowmanxx.d) {
            snowman = true;
         }

         snowmanx += snowmanxx.b;
      }

      return snowman ? snowmanx : -1;
   }

   private static aqw.n a(aqw.k var0, aqw.e var1, List<aqt> var2, Random var3, int var4, int var5, int var6, cq var7, int var8) {
      Class<? extends aqw.n> snowman = snowman.a;
      aqw.n snowmanx = null;
      if (snowman == aqw.g.class) {
         snowmanx = aqw.g.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.i.class) {
         snowmanx = aqw.i.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.a.class) {
         snowmanx = aqw.a.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.h.class) {
         snowmanx = aqw.h.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.f.class) {
         snowmanx = aqw.f.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.b.class) {
         snowmanx = aqw.b.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.c.class) {
         snowmanx = aqw.c.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.j.class) {
         snowmanx = aqw.j.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqw.m.class) {
         snowmanx = aqw.m.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }

      return snowmanx;
   }

   private static aqw.n c(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      int snowman = a(snowman.e);
      if (snowman <= 0) {
         return null;
      } else {
         int snowmanx = 0;

         while (snowmanx < 5) {
            snowmanx++;
            int snowmanxx = snowman.nextInt(snowman);

            for (aqw.e snowmanxxx : snowman.e) {
               snowmanxx -= snowmanxxx.b;
               if (snowmanxx < 0) {
                  if (!snowmanxxx.a(snowman) || snowmanxxx == snowman.d && snowman.e.size() > 1) {
                     break;
                  }

                  aqw.n snowmanxxxx = a(snowman, snowmanxxx, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
                  if (snowmanxxxx != null) {
                     snowmanxxx.c++;
                     snowman.d = snowmanxxx;
                     if (!snowmanxxx.a()) {
                        snowman.e.remove(snowmanxxx);
                     }

                     return snowmanxxxx;
                  }
               }
            }
         }

         aqe snowmanxx = aqw.d.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         return snowmanxx != null ? new aqw.d(snowman, snowman, snowman, snowmanxx, snowman) : null;
      }
   }

   private static aqt d(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (snowman > 50) {
         return null;
      } else if (Math.abs(snowman - snowman.c().a) <= 112 && Math.abs(snowman - snowman.c().c) <= 112) {
         aqt snowman = c(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman + 1);
         if (snowman != null) {
            int snowmanx = (snowman.l.a + snowman.l.d) / 2;
            int snowmanxx = (snowman.l.c + snowman.l.f) / 2;
            int snowmanxxx = snowman.l.d - snowman.l.a;
            int snowmanxxxx = snowman.l.f - snowman.l.c;
            int snowmanxxxxx = snowmanxxx > snowmanxxxx ? snowmanxxx : snowmanxxxx;
            if (snowman.e().a(snowmanx, snowmanxx, snowmanxxxxx / 2 + 4, aqv.d)) {
               snowman.add(snowman);
               snowman.f.add(snowman);
               return snowman;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static aqt e(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (snowman > 3 + snowman.c) {
         return null;
      } else if (Math.abs(snowman - snowman.c().a) <= 112 && Math.abs(snowman - snowman.c().c) <= 112) {
         aqe snowman = aqw.l.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         if (snowman != null && snowman.b > 10) {
            aqt snowmanx = new aqw.l(snowman, snowman, snowman, snowman, snowman);
            int snowmanxx = (snowmanx.l.a + snowmanx.l.d) / 2;
            int snowmanxxx = (snowmanx.l.c + snowmanx.l.f) / 2;
            int snowmanxxxx = snowmanx.l.d - snowmanx.l.a;
            int snowmanxxxxx = snowmanx.l.f - snowmanx.l.c;
            int snowmanxxxxxx = snowmanxxxx > snowmanxxxxx ? snowmanxxxx : snowmanxxxxx;
            if (snowman.e().a(snowmanxx, snowmanxxx, snowmanxxxxxx / 2 + 4, aqv.d)) {
               snowman.add(snowmanx);
               snowman.g.add(snowmanx);
               return snowmanx;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static class a extends aqw.n {
      public a() {
      }

      public a(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
      }

      public static aqw.a a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 9, 9, 6, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.a(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 9 - 1, 0);
         }

         this.a(snowman, snowman, 1, 1, 1, 7, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 8, 0, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 5, 0, 8, 5, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 6, 1, 8, 6, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 7, 2, 8, 7, 3, afi.e.Q(), afi.e.Q(), false);
         int snowman = this.a(afi.ad, 3);
         int snowmanx = this.a(afi.ad, 2);

         for (int snowmanxx = -1; snowmanxx <= 2; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx <= 8; snowmanxxx++) {
               this.a(snowman, afi.ad.a(snowman), snowmanxxx, 6 + snowmanxx, snowmanxx, snowman);
               this.a(snowman, afi.ad.a(snowmanx), snowmanxxx, 6 + snowmanxx, 5 - snowmanxx, snowman);
            }
         }

         this.a(snowman, snowman, 0, 1, 0, 0, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 1, 5, 8, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 8, 1, 0, 8, 1, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 2, 1, 0, 7, 1, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 2, 0, 0, 4, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 2, 5, 0, 4, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 8, 2, 5, 8, 4, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 8, 2, 0, 8, 4, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 2, 1, 0, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 2, 5, 7, 4, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 8, 2, 1, 8, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 2, 0, 7, 4, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, afi.bj.Q(), 4, 2, 0, snowman);
         this.a(snowman, afi.bj.Q(), 5, 2, 0, snowman);
         this.a(snowman, afi.bj.Q(), 6, 2, 0, snowman);
         this.a(snowman, afi.bj.Q(), 4, 3, 0, snowman);
         this.a(snowman, afi.bj.Q(), 5, 3, 0, snowman);
         this.a(snowman, afi.bj.Q(), 6, 3, 0, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 3, snowman);
         this.a(snowman, afi.bj.Q(), 0, 3, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 3, 3, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 3, snowman);
         this.a(snowman, afi.bj.Q(), 8, 3, 2, snowman);
         this.a(snowman, afi.bj.Q(), 8, 3, 3, snowman);
         this.a(snowman, afi.bj.Q(), 2, 2, 5, snowman);
         this.a(snowman, afi.bj.Q(), 3, 2, 5, snowman);
         this.a(snowman, afi.bj.Q(), 5, 2, 5, snowman);
         this.a(snowman, afi.bj.Q(), 6, 2, 5, snowman);
         this.a(snowman, snowman, 1, 4, 1, 7, 4, 1, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 4, 4, 7, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 3, 4, 7, 3, 4, afi.X.Q(), afi.X.Q(), false);
         this.a(snowman, afi.f.Q(), 7, 1, 4, snowman);
         this.a(snowman, afi.ad.a(this.a(afi.ad, 0)), 7, 1, 3, snowman);
         int snowmanxx = this.a(afi.ad, 3);
         this.a(snowman, afi.ad.a(snowmanxx), 6, 1, 4, snowman);
         this.a(snowman, afi.ad.a(snowmanxx), 5, 1, 4, snowman);
         this.a(snowman, afi.ad.a(snowmanxx), 4, 1, 4, snowman);
         this.a(snowman, afi.ad.a(snowmanxx), 3, 1, 4, snowman);
         this.a(snowman, afi.aO.Q(), 6, 1, 3, snowman);
         this.a(snowman, afi.aB.Q(), 6, 2, 3, snowman);
         this.a(snowman, afi.aO.Q(), 4, 1, 3, snowman);
         this.a(snowman, afi.aB.Q(), 4, 2, 3, snowman);
         this.a(snowman, afi.ai.Q(), 7, 1, 1, snowman);
         this.a(snowman, afi.a.Q(), 1, 1, 0, snowman);
         this.a(snowman, afi.a.Q(), 1, 2, 0, snowman);
         this.a(snowman, snowman, snowman, 1, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(snowman, 1, 0, -1, snowman).c().t() == arm.a && this.a(snowman, 1, -1, -1, snowman).c().t() != arm.a) {
            this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 1, 0, -1, snowman);
         }

         for (int snowmanxxx = 0; snowmanxxx < 6; snowmanxxx++) {
            for (int snowmanxxxx = 0; snowmanxxxx < 9; snowmanxxxx++) {
               this.b(snowman, snowmanxxxx, 9, snowmanxxx, snowman);
               this.b(snowman, afi.e.Q(), snowmanxxxx, -1, snowmanxxx, snowman);
            }
         }

         this.a(snowman, snowman, 2, 1, 2, 1);
         return true;
      }

      @Override
      protected int c(int var1, int var2) {
         return 1;
      }
   }

   public static class b extends aqw.n {
      private afh a;
      private afh b;
      private afh c;
      private afh d;

      public b() {
      }

      public b(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
         this.a = this.a(snowman);
         this.b = this.a(snowman);
         this.c = this.a(snowman);
         this.d = this.a(snowman);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("CA", afh.c.b(this.a));
         snowman.a("CB", afh.c.b(this.b));
         snowman.a("CC", afh.c.b(this.c));
         snowman.a("CD", afh.c.b(this.d));
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = afh.c(snowman.f("CA"));
         this.b = afh.c(snowman.f("CB"));
         this.c = afh.c(snowman.f("CC"));
         this.d = afh.c(snowman.f("CD"));
      }

      private afh a(Random var1) {
         switch (snowman.nextInt(5)) {
            case 0:
               return afi.cb;
            case 1:
               return afi.cc;
            default:
               return afi.aj;
         }
      }

      public static aqw.b a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 13, 4, 9, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.b(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 4 - 1, 0);
         }

         this.a(snowman, snowman, 0, 1, 0, 12, 4, 8, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 1, 0, 1, 2, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(snowman, snowman, 4, 0, 1, 5, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(snowman, snowman, 7, 0, 1, 8, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(snowman, snowman, 10, 0, 1, 11, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 0, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 6, 0, 0, 6, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 12, 0, 0, 12, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 1, 0, 0, 11, 0, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 1, 0, 8, 11, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 3, 0, 1, 3, 0, 7, afi.j.Q(), afi.j.Q(), false);
         this.a(snowman, snowman, 9, 0, 1, 9, 0, 7, afi.j.Q(), afi.j.Q(), false);

         for (int snowman = 1; snowman <= 7; snowman++) {
            this.a(snowman, this.a.a(ns.a(snowman, 2, 7)), 1, 1, snowman, snowman);
            this.a(snowman, this.a.a(ns.a(snowman, 2, 7)), 2, 1, snowman, snowman);
            this.a(snowman, this.b.a(ns.a(snowman, 2, 7)), 4, 1, snowman, snowman);
            this.a(snowman, this.b.a(ns.a(snowman, 2, 7)), 5, 1, snowman, snowman);
            this.a(snowman, this.c.a(ns.a(snowman, 2, 7)), 7, 1, snowman, snowman);
            this.a(snowman, this.c.a(ns.a(snowman, 2, 7)), 8, 1, snowman, snowman);
            this.a(snowman, this.d.a(ns.a(snowman, 2, 7)), 10, 1, snowman, snowman);
            this.a(snowman, this.d.a(ns.a(snowman, 2, 7)), 11, 1, snowman, snowman);
         }

         for (int snowman = 0; snowman < 9; snowman++) {
            for (int snowmanx = 0; snowmanx < 13; snowmanx++) {
               this.b(snowman, snowmanx, 4, snowman, snowman);
               this.b(snowman, afi.d.Q(), snowmanx, -1, snowman, snowman);
            }
         }

         return true;
      }
   }

   public static class c extends aqw.n {
      private afh a;
      private afh b;

      public c() {
      }

      public c(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
         this.a = this.a(snowman);
         this.b = this.a(snowman);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("CA", afh.c.b(this.a));
         snowman.a("CB", afh.c.b(this.b));
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = afh.c(snowman.f("CA"));
         this.b = afh.c(snowman.f("CB"));
      }

      private afh a(Random var1) {
         switch (snowman.nextInt(5)) {
            case 0:
               return afi.cb;
            case 1:
               return afi.cc;
            default:
               return afi.aj;
         }
      }

      public static aqw.c a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 7, 4, 9, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.c(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 4 - 1, 0);
         }

         this.a(snowman, snowman, 0, 1, 0, 6, 4, 8, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 1, 0, 1, 2, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(snowman, snowman, 4, 0, 1, 5, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 0, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 6, 0, 0, 6, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 1, 0, 0, 5, 0, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 1, 0, 8, 5, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 3, 0, 1, 3, 0, 7, afi.j.Q(), afi.j.Q(), false);

         for (int snowman = 1; snowman <= 7; snowman++) {
            this.a(snowman, this.a.a(ns.a(snowman, 2, 7)), 1, 1, snowman, snowman);
            this.a(snowman, this.a.a(ns.a(snowman, 2, 7)), 2, 1, snowman, snowman);
            this.a(snowman, this.b.a(ns.a(snowman, 2, 7)), 4, 1, snowman, snowman);
            this.a(snowman, this.b.a(ns.a(snowman, 2, 7)), 5, 1, snowman, snowman);
         }

         for (int snowman = 0; snowman < 9; snowman++) {
            for (int snowmanx = 0; snowmanx < 7; snowmanx++) {
               this.b(snowman, snowmanx, 4, snowman, snowman);
               this.b(snowman, afi.d.Q(), snowmanx, -1, snowman, snowman);
            }
         }

         return true;
      }
   }

   public static class d extends aqw.n {
      public d() {
      }

      public d(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
      }

      public static aqe a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 3, 4, 2, snowman);
         return aqt.a(snowman, snowman) != null ? null : snowman;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 4 - 1, 0);
         }

         this.a(snowman, snowman, 0, 0, 0, 2, 3, 1, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, afi.aO.Q(), 1, 0, 0, snowman);
         this.a(snowman, afi.aO.Q(), 1, 1, 0, snowman);
         this.a(snowman, afi.aO.Q(), 1, 2, 0, snowman);
         this.a(snowman, afi.L.a(zd.a.b()), 1, 3, 0, snowman);
         boolean snowman = this.m == cq.f || this.m == cq.c;
         this.a(snowman, afi.aa.Q().a(akf.a, this.m.e()), snowman ? 2 : 0, 3, 0, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m), 1, 3, 1, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m.f()), snowman ? 0 : 2, 3, 0, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m.d()), 1, 3, -1, snowman);
         return true;
      }
   }

   public static class e {
      public Class<? extends aqw.n> a;
      public final int b;
      public int c;
      public int d;

      public e(Class<? extends aqw.n> var1, int var2, int var3) {
         this.a = snowman;
         this.b = snowman;
         this.d = snowman;
      }

      public boolean a(int var1) {
         return this.d == 0 || this.c < this.d;
      }

      public boolean a() {
         return this.d == 0 || this.c < this.d;
      }
   }

   public static class f extends aqw.n {
      public f() {
      }

      public f(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
      }

      public static aqw.f a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 9, 7, 11, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.f(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 7 - 1, 0);
         }

         this.a(snowman, snowman, 1, 1, 1, 7, 4, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 2, 1, 6, 8, 4, 10, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 2, 0, 6, 8, 0, 10, afi.d.Q(), afi.d.Q(), false);
         this.a(snowman, afi.e.Q(), 6, 0, 6, snowman);
         this.a(snowman, snowman, 2, 1, 6, 2, 1, 10, afi.aO.Q(), afi.aO.Q(), false);
         this.a(snowman, snowman, 8, 1, 6, 8, 1, 10, afi.aO.Q(), afi.aO.Q(), false);
         this.a(snowman, snowman, 3, 1, 10, 7, 1, 10, afi.aO.Q(), afi.aO.Q(), false);
         this.a(snowman, snowman, 1, 0, 1, 7, 0, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 0, 3, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 8, 0, 0, 8, 3, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 0, 0, 7, 1, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 0, 5, 7, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 2, 0, 7, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 2, 5, 7, 3, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 4, 1, 8, 4, 1, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 4, 4, 8, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 5, 2, 8, 5, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, afi.f.Q(), 0, 4, 2, snowman);
         this.a(snowman, afi.f.Q(), 0, 4, 3, snowman);
         this.a(snowman, afi.f.Q(), 8, 4, 2, snowman);
         this.a(snowman, afi.f.Q(), 8, 4, 3, snowman);
         int snowman = this.a(afi.ad, 3);
         int snowmanx = this.a(afi.ad, 2);

         for (int snowmanxx = -1; snowmanxx <= 2; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx <= 8; snowmanxxx++) {
               this.a(snowman, afi.ad.a(snowman), snowmanxxx, 4 + snowmanxx, snowmanxx, snowman);
               this.a(snowman, afi.ad.a(snowmanx), snowmanxxx, 4 + snowmanxx, 5 - snowmanxx, snowman);
            }
         }

         this.a(snowman, afi.r.Q(), 0, 2, 1, snowman);
         this.a(snowman, afi.r.Q(), 0, 2, 4, snowman);
         this.a(snowman, afi.r.Q(), 8, 2, 1, snowman);
         this.a(snowman, afi.r.Q(), 8, 2, 4, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 3, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 3, snowman);
         this.a(snowman, afi.bj.Q(), 2, 2, 5, snowman);
         this.a(snowman, afi.bj.Q(), 3, 2, 5, snowman);
         this.a(snowman, afi.bj.Q(), 5, 2, 0, snowman);
         this.a(snowman, afi.bj.Q(), 6, 2, 5, snowman);
         this.a(snowman, afi.aO.Q(), 2, 1, 3, snowman);
         this.a(snowman, afi.aB.Q(), 2, 2, 3, snowman);
         this.a(snowman, afi.f.Q(), 1, 1, 4, snowman);
         this.a(snowman, afi.ad.a(this.a(afi.ad, 3)), 2, 1, 4, snowman);
         this.a(snowman, afi.ad.a(this.a(afi.ad, 1)), 1, 1, 3, snowman);
         this.a(snowman, snowman, 5, 0, 1, 7, 0, 3, afi.T.Q(), afi.T.Q(), false);
         this.a(snowman, afi.T.Q(), 6, 1, 1, snowman);
         this.a(snowman, afi.T.Q(), 6, 1, 2, snowman);
         this.a(snowman, afi.a.Q(), 2, 1, 0, snowman);
         this.a(snowman, afi.a.Q(), 2, 2, 0, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m), 2, 3, 1, snowman);
         this.a(snowman, snowman, snowman, 2, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(snowman, 2, 0, -1, snowman).c().t() == arm.a && this.a(snowman, 2, -1, -1, snowman).c().t() != arm.a) {
            this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, snowman);
         }

         this.a(snowman, afi.a.Q(), 6, 1, 5, snowman);
         this.a(snowman, afi.a.Q(), 6, 2, 5, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m.d()), 6, 3, 4, snowman);
         this.a(snowman, snowman, snowman, 6, 1, 5, cq.b(this.a(afi.ao, 1)));

         for (int snowmanxx = 0; snowmanxx < 5; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx < 9; snowmanxxx++) {
               this.b(snowman, snowmanxxx, 7, snowmanxx, snowman);
               this.b(snowman, afi.e.Q(), snowmanxxx, -1, snowmanxx, snowman);
            }
         }

         this.a(snowman, snowman, 4, 1, 2, 2);
         return true;
      }

      @Override
      protected int c(int var1, int var2) {
         return snowman == 0 ? 4 : super.c(snowman, snowman);
      }
   }

   public static class g extends aqw.n {
      private boolean a;

      public g() {
      }

      public g(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
         this.a = snowman.nextBoolean();
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Terrace", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.n("Terrace");
      }

      public static aqw.g a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 5, 6, 5, snowman);
         return aqt.a(snowman, snowman) != null ? null : new aqw.g(snowman, snowman, snowman, snowman, snowman);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 6 - 1, 0);
         }

         this.a(snowman, snowman, 0, 0, 0, 4, 0, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 4, 0, 4, 4, 4, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 1, 4, 1, 3, 4, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, afi.e.Q(), 0, 1, 0, snowman);
         this.a(snowman, afi.e.Q(), 0, 2, 0, snowman);
         this.a(snowman, afi.e.Q(), 0, 3, 0, snowman);
         this.a(snowman, afi.e.Q(), 4, 1, 0, snowman);
         this.a(snowman, afi.e.Q(), 4, 2, 0, snowman);
         this.a(snowman, afi.e.Q(), 4, 3, 0, snowman);
         this.a(snowman, afi.e.Q(), 0, 1, 4, snowman);
         this.a(snowman, afi.e.Q(), 0, 2, 4, snowman);
         this.a(snowman, afi.e.Q(), 0, 3, 4, snowman);
         this.a(snowman, afi.e.Q(), 4, 1, 4, snowman);
         this.a(snowman, afi.e.Q(), 4, 2, 4, snowman);
         this.a(snowman, afi.e.Q(), 4, 3, 4, snowman);
         this.a(snowman, snowman, 0, 1, 1, 0, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 4, 1, 1, 4, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 1, 4, 3, 3, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, afi.bj.Q(), 0, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 2, 2, 4, snowman);
         this.a(snowman, afi.bj.Q(), 4, 2, 2, snowman);
         this.a(snowman, afi.f.Q(), 1, 1, 0, snowman);
         this.a(snowman, afi.f.Q(), 1, 2, 0, snowman);
         this.a(snowman, afi.f.Q(), 1, 3, 0, snowman);
         this.a(snowman, afi.f.Q(), 2, 3, 0, snowman);
         this.a(snowman, afi.f.Q(), 3, 3, 0, snowman);
         this.a(snowman, afi.f.Q(), 3, 2, 0, snowman);
         this.a(snowman, afi.f.Q(), 3, 1, 0, snowman);
         if (this.a(snowman, 2, 0, -1, snowman).c().t() == arm.a && this.a(snowman, 2, -1, -1, snowman).c().t() != arm.a) {
            this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, snowman);
         }

         this.a(snowman, snowman, 1, 1, 1, 3, 3, 3, afi.a.Q(), afi.a.Q(), false);
         if (this.a) {
            this.a(snowman, afi.aO.Q(), 0, 5, 0, snowman);
            this.a(snowman, afi.aO.Q(), 1, 5, 0, snowman);
            this.a(snowman, afi.aO.Q(), 2, 5, 0, snowman);
            this.a(snowman, afi.aO.Q(), 3, 5, 0, snowman);
            this.a(snowman, afi.aO.Q(), 4, 5, 0, snowman);
            this.a(snowman, afi.aO.Q(), 0, 5, 4, snowman);
            this.a(snowman, afi.aO.Q(), 1, 5, 4, snowman);
            this.a(snowman, afi.aO.Q(), 2, 5, 4, snowman);
            this.a(snowman, afi.aO.Q(), 3, 5, 4, snowman);
            this.a(snowman, afi.aO.Q(), 4, 5, 4, snowman);
            this.a(snowman, afi.aO.Q(), 4, 5, 1, snowman);
            this.a(snowman, afi.aO.Q(), 4, 5, 2, snowman);
            this.a(snowman, afi.aO.Q(), 4, 5, 3, snowman);
            this.a(snowman, afi.aO.Q(), 0, 5, 1, snowman);
            this.a(snowman, afi.aO.Q(), 0, 5, 2, snowman);
            this.a(snowman, afi.aO.Q(), 0, 5, 3, snowman);
         }

         if (this.a) {
            int snowman = this.a(afi.au, 3);
            this.a(snowman, afi.au.a(snowman), 3, 1, 3, snowman);
            this.a(snowman, afi.au.a(snowman), 3, 2, 3, snowman);
            this.a(snowman, afi.au.a(snowman), 3, 3, 3, snowman);
            this.a(snowman, afi.au.a(snowman), 3, 4, 3, snowman);
         }

         this.a(snowman, afi.aa.Q().a(akf.a, this.m), 2, 3, 1, snowman);

         for (int snowman = 0; snowman < 5; snowman++) {
            for (int snowmanx = 0; snowmanx < 5; snowmanx++) {
               this.b(snowman, snowmanx, 6, snowman, snowman);
               this.b(snowman, afi.e.Q(), snowmanx, -1, snowman, snowman);
            }
         }

         this.a(snowman, snowman, 1, 1, 2, 1);
         return true;
      }
   }

   public static class h extends aqw.n {
      private boolean a;
      private int b;

      public h() {
      }

      public h(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
         this.a = snowman.nextBoolean();
         this.b = snowman.nextInt(3);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("T", this.b);
         snowman.a("C", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.b = snowman.f("T");
         this.a = snowman.n("C");
      }

      public static aqw.h a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 4, 6, 5, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.h(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 6 - 1, 0);
         }

         this.a(snowman, snowman, 1, 1, 1, 3, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 3, 0, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 0, 1, 2, 0, 3, afi.d.Q(), afi.d.Q(), false);
         if (this.a) {
            this.a(snowman, snowman, 1, 4, 1, 2, 4, 3, afi.r.Q(), afi.r.Q(), false);
         } else {
            this.a(snowman, snowman, 1, 5, 1, 2, 5, 3, afi.r.Q(), afi.r.Q(), false);
         }

         this.a(snowman, afi.r.Q(), 1, 4, 0, snowman);
         this.a(snowman, afi.r.Q(), 2, 4, 0, snowman);
         this.a(snowman, afi.r.Q(), 1, 4, 4, snowman);
         this.a(snowman, afi.r.Q(), 2, 4, 4, snowman);
         this.a(snowman, afi.r.Q(), 0, 4, 1, snowman);
         this.a(snowman, afi.r.Q(), 0, 4, 2, snowman);
         this.a(snowman, afi.r.Q(), 0, 4, 3, snowman);
         this.a(snowman, afi.r.Q(), 3, 4, 1, snowman);
         this.a(snowman, afi.r.Q(), 3, 4, 2, snowman);
         this.a(snowman, afi.r.Q(), 3, 4, 3, snowman);
         this.a(snowman, snowman, 0, 1, 0, 0, 3, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 3, 1, 0, 3, 3, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 0, 1, 4, 0, 3, 4, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 3, 1, 4, 3, 3, 4, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 0, 1, 1, 0, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 3, 1, 1, 3, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 1, 0, 2, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 1, 4, 2, 3, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, afi.bj.Q(), 0, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 3, 2, 2, snowman);
         if (this.b > 0) {
            this.a(snowman, afi.aO.Q(), this.b, 1, 3, snowman);
            this.a(snowman, afi.aB.Q(), this.b, 2, 3, snowman);
         }

         this.a(snowman, afi.a.Q(), 1, 1, 0, snowman);
         this.a(snowman, afi.a.Q(), 1, 2, 0, snowman);
         this.a(snowman, snowman, snowman, 1, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(snowman, 1, 0, -1, snowman).c().t() == arm.a && this.a(snowman, 1, -1, -1, snowman).c().t() != arm.a) {
            this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 1, 0, -1, snowman);
         }

         for (int snowman = 0; snowman < 5; snowman++) {
            for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
               this.b(snowman, snowmanx, 6, snowman, snowman);
               this.b(snowman, afi.e.Q(), snowmanx, -1, snowman, snowman);
            }
         }

         this.a(snowman, snowman, 1, 1, 2, 1);
         return true;
      }
   }

   public static class i extends aqw.n {
      public i() {
      }

      public i(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
      }

      public static aqw.i a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 5, 12, 9, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.i(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 12 - 1, 0);
         }

         this.a(snowman, snowman, 1, 1, 1, 3, 3, 7, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 1, 5, 1, 3, 9, 3, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 1, 0, 0, 3, 0, 8, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 1, 0, 3, 10, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 1, 1, 0, 10, 3, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 4, 1, 1, 4, 10, 3, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 0, 4, 0, 4, 7, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 4, 0, 4, 4, 4, 7, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 1, 8, 3, 4, 8, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 5, 4, 3, 10, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 5, 5, 3, 5, 7, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 9, 0, 4, 9, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 4, 0, 4, 4, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, afi.e.Q(), 0, 11, 2, snowman);
         this.a(snowman, afi.e.Q(), 4, 11, 2, snowman);
         this.a(snowman, afi.e.Q(), 2, 11, 0, snowman);
         this.a(snowman, afi.e.Q(), 2, 11, 4, snowman);
         this.a(snowman, afi.e.Q(), 1, 1, 6, snowman);
         this.a(snowman, afi.e.Q(), 1, 1, 7, snowman);
         this.a(snowman, afi.e.Q(), 2, 1, 7, snowman);
         this.a(snowman, afi.e.Q(), 3, 1, 6, snowman);
         this.a(snowman, afi.e.Q(), 3, 1, 7, snowman);
         this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 1, 1, 5, snowman);
         this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 2, 1, 6, snowman);
         this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 3, 1, 5, snowman);
         this.a(snowman, afi.aw.a(this.a(afi.aw, 1)), 1, 2, 7, snowman);
         this.a(snowman, afi.aw.a(this.a(afi.aw, 0)), 3, 2, 7, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 3, 2, snowman);
         this.a(snowman, afi.bj.Q(), 4, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 4, 3, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 6, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 7, 2, snowman);
         this.a(snowman, afi.bj.Q(), 4, 6, 2, snowman);
         this.a(snowman, afi.bj.Q(), 4, 7, 2, snowman);
         this.a(snowman, afi.bj.Q(), 2, 6, 0, snowman);
         this.a(snowman, afi.bj.Q(), 2, 7, 0, snowman);
         this.a(snowman, afi.bj.Q(), 2, 6, 4, snowman);
         this.a(snowman, afi.bj.Q(), 2, 7, 4, snowman);
         this.a(snowman, afi.bj.Q(), 0, 3, 6, snowman);
         this.a(snowman, afi.bj.Q(), 4, 3, 6, snowman);
         this.a(snowman, afi.bj.Q(), 2, 3, 8, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m.d()), 2, 4, 7, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m.e()), 1, 4, 6, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m.f()), 3, 4, 6, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m), 2, 4, 5, snowman);
         int snowman = this.a(afi.au, 4);

         for (int snowmanx = 1; snowmanx <= 9; snowmanx++) {
            this.a(snowman, afi.au.a(snowman), 3, snowmanx, 3, snowman);
         }

         this.a(snowman, afi.a.Q(), 2, 1, 0, snowman);
         this.a(snowman, afi.a.Q(), 2, 2, 0, snowman);
         this.a(snowman, snowman, snowman, 2, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(snowman, 2, 0, -1, snowman).c().t() == arm.a && this.a(snowman, 2, -1, -1, snowman).c().t() != arm.a) {
            this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, snowman);
         }

         for (int snowmanx = 0; snowmanx < 9; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < 5; snowmanxx++) {
               this.b(snowman, snowmanxx, 12, snowmanx, snowman);
               this.b(snowman, afi.e.Q(), snowmanxx, -1, snowmanx, snowman);
            }
         }

         this.a(snowman, snowman, 2, 1, 2, 1);
         return true;
      }

      @Override
      protected int c(int var1, int var2) {
         return 2;
      }
   }

   public static class j extends aqw.n {
      private static final List<ob> a = Lists.newArrayList(
         new ob[]{
            new ob(zy.i, 0, 1, 3, 3),
            new ob(zy.j, 0, 1, 5, 10),
            new ob(zy.k, 0, 1, 3, 5),
            new ob(zy.P, 0, 1, 3, 15),
            new ob(zy.e, 0, 1, 3, 15),
            new ob(zy.b, 0, 1, 1, 5),
            new ob(zy.l, 0, 1, 1, 5),
            new ob(zy.Z, 0, 1, 1, 5),
            new ob(zy.Y, 0, 1, 1, 5),
            new ob(zy.aa, 0, 1, 1, 5),
            new ob(zy.ab, 0, 1, 1, 5),
            new ob(zw.a(afi.Z), 0, 3, 7, 5),
            new ob(zw.a(afi.g), 0, 3, 7, 5),
            new ob(zy.aA, 0, 1, 1, 3),
            new ob(zy.ck, 0, 1, 1, 1),
            new ob(zy.cl, 0, 1, 1, 1),
            new ob(zy.cm, 0, 1, 1, 1)
         }
      );
      private boolean b;

      public j() {
      }

      public j(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
      }

      public static aqw.j a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 10, 6, 7, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.j(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Chest", this.b);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.b = snowman.n("Chest");
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 6 - 1, 0);
         }

         this.a(snowman, snowman, 0, 1, 0, 9, 4, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 9, 0, 6, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 4, 0, 9, 4, 6, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 0, 5, 0, 9, 5, 6, afi.U.Q(), afi.U.Q(), false);
         this.a(snowman, snowman, 1, 5, 1, 8, 5, 5, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 1, 1, 0, 2, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 1, 0, 0, 4, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 3, 1, 0, 3, 4, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, snowman, 0, 1, 6, 0, 4, 6, afi.r.Q(), afi.r.Q(), false);
         this.a(snowman, afi.f.Q(), 3, 3, 1, snowman);
         this.a(snowman, snowman, 3, 1, 2, 3, 3, 2, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 4, 1, 3, 5, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 1, 1, 0, 3, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 1, 6, 5, 3, 6, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 5, 1, 0, 5, 3, 0, afi.aO.Q(), afi.aO.Q(), false);
         this.a(snowman, snowman, 9, 1, 0, 9, 3, 0, afi.aO.Q(), afi.aO.Q(), false);
         this.a(snowman, snowman, 6, 1, 4, 9, 4, 6, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, afi.k.Q(), 7, 1, 5, snowman);
         this.a(snowman, afi.k.Q(), 8, 1, 5, snowman);
         this.a(snowman, afi.bi.Q(), 9, 2, 5, snowman);
         this.a(snowman, afi.bi.Q(), 9, 2, 4, snowman);
         this.a(snowman, snowman, 7, 2, 4, 8, 2, 5, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, afi.e.Q(), 6, 1, 3, snowman);
         this.a(snowman, afi.al.Q(), 6, 2, 3, snowman);
         this.a(snowman, afi.al.Q(), 6, 3, 3, snowman);
         this.a(snowman, afi.T.Q(), 8, 1, 1, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 4, snowman);
         this.a(snowman, afi.bj.Q(), 2, 2, 6, snowman);
         this.a(snowman, afi.bj.Q(), 4, 2, 6, snowman);
         this.a(snowman, afi.aO.Q(), 2, 1, 4, snowman);
         this.a(snowman, afi.aB.Q(), 2, 2, 4, snowman);
         this.a(snowman, afi.f.Q(), 1, 1, 5, snowman);
         this.a(snowman, afi.ad.a(this.a(afi.ad, 3)), 2, 1, 5, snowman);
         this.a(snowman, afi.ad.a(this.a(afi.ad, 1)), 1, 1, 4, snowman);
         if (!this.b && snowman.b(new cj(this.a(5, 5), this.d(1), this.b(5, 5)))) {
            this.b = true;
            this.a(snowman, snowman, snowman, 5, 1, 5, a, 3 + snowman.nextInt(6));
         }

         for (int snowman = 6; snowman <= 8; snowman++) {
            if (this.a(snowman, snowman, 0, -1, snowman).c().t() == arm.a && this.a(snowman, snowman, -1, -1, snowman).c().t() != arm.a) {
               this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), snowman, 0, -1, snowman);
            }
         }

         for (int snowmanx = 0; snowmanx < 7; snowmanx++) {
            for (int snowmanxx = 0; snowmanxx < 10; snowmanxx++) {
               this.b(snowman, snowmanxx, 6, snowmanx, snowman);
               this.b(snowman, afi.e.Q(), snowmanxx, -1, snowmanx, snowman);
            }
         }

         this.a(snowman, snowman, 7, 1, 1, 1);
         return true;
      }

      @Override
      protected int c(int var1, int var2) {
         return 3;
      }
   }

   public static class k extends aqw.p {
      public aec a;
      public boolean b;
      public int c;
      public aqw.e d;
      public List<aqw.e> e;
      public List<aqt> f = Lists.newArrayList();
      public List<aqt> g = Lists.newArrayList();

      public k() {
      }

      public k(aec var1, int var2, Random var3, int var4, int var5, List<aqw.e> var6, int var7) {
         super(null, 0, snowman, snowman, snowman);
         this.a = snowman;
         this.e = snowman;
         this.c = snowman;
         ady snowman = snowman.a(new cj(snowman, 0, snowman), ady.ad);
         this.b = snowman == ady.r || snowman == ady.G;
         this.a(this.b);
      }

      public aec e() {
         return this.a;
      }
   }

   public static class l extends aqw.o {
      private int a;

      public l() {
      }

      public l(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
         this.a = Math.max(snowman.c(), snowman.e());
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Length", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.f("Length");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         boolean snowman = false;

         for (int snowmanx = snowman.nextInt(5); snowmanx < this.a - 8; snowmanx += 2 + snowman.nextInt(5)) {
            aqt snowmanxx = this.a((aqw.k)snowman, snowman, snowman, 0, snowmanx);
            if (snowmanxx != null) {
               snowmanx += Math.max(snowmanxx.l.c(), snowmanxx.l.e());
               snowman = true;
            }
         }

         for (int var7 = snowman.nextInt(5); var7 < this.a - 8; var7 += 2 + snowman.nextInt(5)) {
            aqt snowmanxx = this.b((aqw.k)snowman, snowman, snowman, 0, var7);
            if (snowmanxx != null) {
               var7 += Math.max(snowmanxx.l.c(), snowmanxx.l.e());
               snowman = true;
            }
         }

         if (snowman && snowman.nextInt(3) > 0 && this.m != null) {
            switch (this.m) {
               case c:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.a - 1, this.l.b, this.l.c, cq.e, this.d());
                  break;
               case d:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.a - 1, this.l.b, this.l.f - 2, cq.e, this.d());
                  break;
               case e:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.a, this.l.b, this.l.c - 1, cq.c, this.d());
                  break;
               case f:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.d - 2, this.l.b, this.l.c - 1, cq.c, this.d());
            }
         }

         if (snowman && snowman.nextInt(3) > 0 && this.m != null) {
            switch (this.m) {
               case c:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.d + 1, this.l.b, this.l.c, cq.f, this.d());
                  break;
               case d:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.d + 1, this.l.b, this.l.f - 2, cq.f, this.d());
                  break;
               case e:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.a, this.l.b, this.l.f + 1, cq.d, this.d());
                  break;
               case f:
                  aqw.e((aqw.k)snowman, snowman, snowman, this.l.d - 2, this.l.b, this.l.f + 1, cq.d, this.d());
            }
         }
      }

      public static aqe a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6) {
         for (int snowman = 7 * ns.a(snowman, 3, 5); snowman >= 7; snowman -= 7) {
            aqe snowmanx = aqe.a(snowman, snowman, snowman, 0, 0, 0, 3, 3, snowman, snowman);
            if (aqt.a(snowman, snowmanx) == null) {
               return snowmanx;
            }
         }

         return null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         alz snowman = this.a(afi.n.Q());
         alz snowmanx = this.a(afi.e.Q());

         for (int snowmanxx = this.l.a; snowmanxx <= this.l.d; snowmanxx++) {
            for (int snowmanxxx = this.l.c; snowmanxxx <= this.l.f; snowmanxxx++) {
               cj snowmanxxxx = new cj(snowmanxx, 64, snowmanxxx);
               if (snowman.b(snowmanxxxx)) {
                  snowmanxxxx = snowman.r(snowmanxxxx).b();
                  snowman.a(snowmanxxxx, snowman, 2);
                  snowman.a(snowmanxxxx.b(), snowmanx, 2);
               }
            }
         }

         return true;
      }
   }

   public static class m extends aqw.n {
      public m() {
      }

      public m(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(snowman, snowman);
         this.m = snowman;
         this.l = snowman;
      }

      public static aqw.m a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe snowman = aqe.a(snowman, snowman, snowman, 0, 0, 0, 9, 7, 12, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqw.m(snowman, snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 7 - 1, 0);
         }

         this.a(snowman, snowman, 1, 1, 1, 7, 4, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 2, 1, 6, 8, 4, 10, afi.a.Q(), afi.a.Q(), false);
         this.a(snowman, snowman, 2, 0, 5, 8, 0, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 0, 1, 7, 0, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 0, 0, 0, 3, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 8, 0, 0, 8, 3, 10, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 0, 0, 7, 2, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 0, 5, 2, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 2, 0, 6, 2, 3, 10, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 3, 0, 10, 7, 3, 10, afi.e.Q(), afi.e.Q(), false);
         this.a(snowman, snowman, 1, 2, 0, 7, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 1, 2, 5, 2, 3, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 4, 1, 8, 4, 1, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 4, 4, 3, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 0, 5, 2, 8, 5, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, afi.f.Q(), 0, 4, 2, snowman);
         this.a(snowman, afi.f.Q(), 0, 4, 3, snowman);
         this.a(snowman, afi.f.Q(), 8, 4, 2, snowman);
         this.a(snowman, afi.f.Q(), 8, 4, 3, snowman);
         this.a(snowman, afi.f.Q(), 8, 4, 4, snowman);
         int snowman = this.a(afi.ad, 3);
         int snowmanx = this.a(afi.ad, 2);

         for (int snowmanxx = -1; snowmanxx <= 2; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx <= 8; snowmanxxx++) {
               this.a(snowman, afi.ad.a(snowman), snowmanxxx, 4 + snowmanxx, snowmanxx, snowman);
               if ((snowmanxx > -1 || snowmanxxx <= 1) && (snowmanxx > 0 || snowmanxxx <= 3) && (snowmanxx > 1 || snowmanxxx <= 4 || snowmanxxx >= 6)) {
                  this.a(snowman, afi.ad.a(snowmanx), snowmanxxx, 4 + snowmanxx, 5 - snowmanxx, snowman);
               }
            }
         }

         this.a(snowman, snowman, 3, 4, 5, 3, 4, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 7, 4, 2, 7, 4, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 4, 5, 4, 4, 5, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 6, 5, 4, 6, 5, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(snowman, snowman, 5, 6, 3, 5, 6, 10, afi.f.Q(), afi.f.Q(), false);
         int snowmanxx = this.a(afi.ad, 0);

         for (int snowmanxxxx = 4; snowmanxxxx >= 1; snowmanxxxx--) {
            this.a(snowman, afi.f.Q(), snowmanxxxx, 2 + snowmanxxxx, 7 - snowmanxxxx, snowman);

            for (int snowmanxxxxx = 8 - snowmanxxxx; snowmanxxxxx <= 10; snowmanxxxxx++) {
               this.a(snowman, afi.ad.a(snowmanxx), snowmanxxxx, 2 + snowmanxxxx, snowmanxxxxx, snowman);
            }
         }

         int snowmanxxxx = this.a(afi.ad, 1);
         this.a(snowman, afi.f.Q(), 6, 6, 3, snowman);
         this.a(snowman, afi.f.Q(), 7, 5, 4, snowman);
         this.a(snowman, afi.ad.a(snowmanxxxx), 6, 6, 4, snowman);

         for (int snowmanxxxxx = 6; snowmanxxxxx <= 8; snowmanxxxxx++) {
            for (int snowmanxxxxxx = 5; snowmanxxxxxx <= 10; snowmanxxxxxx++) {
               this.a(snowman, afi.ad.a(snowmanxxxx), snowmanxxxxx, 12 - snowmanxxxxx, snowmanxxxxxx, snowman);
            }
         }

         this.a(snowman, afi.r.Q(), 0, 2, 1, snowman);
         this.a(snowman, afi.r.Q(), 0, 2, 4, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 0, 2, 3, snowman);
         this.a(snowman, afi.r.Q(), 4, 2, 0, snowman);
         this.a(snowman, afi.bj.Q(), 5, 2, 0, snowman);
         this.a(snowman, afi.r.Q(), 6, 2, 0, snowman);
         this.a(snowman, afi.r.Q(), 8, 2, 1, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 2, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 3, snowman);
         this.a(snowman, afi.r.Q(), 8, 2, 4, snowman);
         this.a(snowman, afi.f.Q(), 8, 2, 5, snowman);
         this.a(snowman, afi.r.Q(), 8, 2, 6, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 7, snowman);
         this.a(snowman, afi.bj.Q(), 8, 2, 8, snowman);
         this.a(snowman, afi.r.Q(), 8, 2, 9, snowman);
         this.a(snowman, afi.r.Q(), 2, 2, 6, snowman);
         this.a(snowman, afi.bj.Q(), 2, 2, 7, snowman);
         this.a(snowman, afi.bj.Q(), 2, 2, 8, snowman);
         this.a(snowman, afi.r.Q(), 2, 2, 9, snowman);
         this.a(snowman, afi.r.Q(), 4, 4, 10, snowman);
         this.a(snowman, afi.bj.Q(), 5, 4, 10, snowman);
         this.a(snowman, afi.r.Q(), 6, 4, 10, snowman);
         this.a(snowman, afi.f.Q(), 5, 5, 10, snowman);
         this.a(snowman, afi.a.Q(), 2, 1, 0, snowman);
         this.a(snowman, afi.a.Q(), 2, 2, 0, snowman);
         this.a(snowman, afi.aa.Q().a(akf.a, this.m), 2, 3, 1, snowman);
         this.a(snowman, snowman, snowman, 2, 1, 0, cq.b(this.a(afi.ao, 1)));
         this.a(snowman, snowman, 1, 0, -1, 3, 2, -1, afi.a.Q(), afi.a.Q(), false);
         if (this.a(snowman, 2, 0, -1, snowman).c().t() == arm.a && this.a(snowman, 2, -1, -1, snowman).c().t() != arm.a) {
            this.a(snowman, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, snowman);
         }

         for (int snowmanxxxxx = 0; snowmanxxxxx < 5; snowmanxxxxx++) {
            for (int snowmanxxxxxx = 0; snowmanxxxxxx < 9; snowmanxxxxxx++) {
               this.b(snowman, snowmanxxxxxx, 7, snowmanxxxxx, snowman);
               this.b(snowman, afi.e.Q(), snowmanxxxxxx, -1, snowmanxxxxx, snowman);
            }
         }

         for (int snowmanxxxxx = 5; snowmanxxxxx < 11; snowmanxxxxx++) {
            for (int snowmanxxxxxx = 2; snowmanxxxxxx < 9; snowmanxxxxxx++) {
               this.b(snowman, snowmanxxxxxx, 7, snowmanxxxxx, snowman);
               this.b(snowman, afi.e.Q(), snowmanxxxxxx, -1, snowmanxxxxx, snowman);
            }
         }

         this.a(snowman, snowman, 4, 1, 2, 2);
         return true;
      }
   }

   abstract static class n extends aqt {
      protected int h = -1;
      private int a;
      private boolean b;

      public n() {
      }

      protected n(aqw.k var1, int var2) {
         super(snowman);
         if (snowman != null) {
            this.b = snowman.b;
         }
      }

      @Override
      protected void a(dn var1) {
         snowman.a("HPos", this.h);
         snowman.a("VCount", this.a);
         snowman.a("Desert", this.b);
      }

      @Override
      protected void b(dn var1) {
         this.h = snowman.f("HPos");
         this.a = snowman.f("VCount");
         this.b = snowman.n("Desert");
      }

      protected aqt a(aqw.k var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqw.d(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, cq.e, this.d());
               case d:
                  return aqw.d(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, cq.e, this.d());
               case e:
                  return aqw.d(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, cq.c, this.d());
               case f:
                  return aqw.d(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, cq.c, this.d());
            }
         }

         return null;
      }

      protected aqt b(aqw.k var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqw.d(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, cq.f, this.d());
               case d:
                  return aqw.d(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, cq.f, this.d());
               case e:
                  return aqw.d(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, cq.d, this.d());
               case f:
                  return aqw.d(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, cq.d, this.d());
            }
         }

         return null;
      }

      protected int b(adm var1, aqe var2) {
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

         return snowmanx == 0 ? -1 : snowman / snowmanx;
      }

      protected static boolean a(aqe var0) {
         return snowman != null && snowman.b > 10;
      }

      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6) {
         if (this.a < snowman) {
            for (int snowman = this.a; snowman < snowman; snowman++) {
               int snowmanx = this.a(snowman + snowman, snowman);
               int snowmanxx = this.d(snowman);
               int snowmanxxx = this.b(snowman + snowman, snowman);
               if (!snowman.b(new cj(snowmanx, snowmanxx, snowmanxxx))) {
                  break;
               }

               this.a++;
               wi snowmanxxxx = new wi(snowman);
               snowmanxxxx.b(snowmanx + 0.5, snowmanxx, snowmanxxx + 0.5, 0.0F, 0.0F);
               snowmanxxxx.a(snowman.E(new cj(snowmanxxxx)), null);
               snowmanxxxx.r(this.c(snowman, snowmanxxxx.cl()));
               snowman.d(snowmanxxxx);
            }
         }
      }

      protected int c(int var1, int var2) {
         return snowman;
      }

      protected alz a(alz var1) {
         if (this.b) {
            if (snowman.c() == afi.r || snowman.c() == afi.s) {
               return afi.A.Q();
            }

            if (snowman.c() == afi.e) {
               return afi.A.a(aji.a.a.a());
            }

            if (snowman.c() == afi.f) {
               return afi.A.a(aji.a.c.a());
            }

            if (snowman.c() == afi.ad) {
               return afi.bO.Q().a(aju.a, snowman.b(aju.a));
            }

            if (snowman.c() == afi.aw) {
               return afi.bO.Q().a(aju.a, snowman.b(aju.a));
            }

            if (snowman.c() == afi.n) {
               return afi.A.Q();
            }
         }

         return snowman;
      }

      @Override
      protected void a(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
         alz snowman = this.a(snowman);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      @Override
      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9, alz var10, boolean var11) {
         alz snowman = this.a(snowman);
         alz snowmanx = this.a(snowman);
         super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowmanx, snowman);
      }

      @Override
      protected void b(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
         alz snowman = this.a(snowman);
         super.b(snowman, snowman, snowman, snowman, snowman, snowman);
      }

      protected void a(boolean var1) {
         this.b = snowman;
      }
   }

   public abstract static class o extends aqw.n {
      public o() {
      }

      protected o(aqw.k var1, int var2) {
         super(snowman, snowman);
      }
   }

   public static class p extends aqw.n {
      public p() {
      }

      public p(aqw.k var1, int var2, Random var3, int var4, int var5) {
         super(snowman, snowman);
         this.m = cq.c.a.a(snowman);
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(snowman, 64, snowman, snowman + 6 - 1, 78, snowman + 6 - 1);
               break;
            default:
               this.l = new aqe(snowman, 64, snowman, snowman + 6 - 1, 78, snowman + 6 - 1);
         }
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         aqw.e((aqw.k)snowman, snowman, snowman, this.l.a - 1, this.l.e - 4, this.l.c + 1, cq.e, this.d());
         aqw.e((aqw.k)snowman, snowman, snowman, this.l.d + 1, this.l.e - 4, this.l.c + 1, cq.f, this.d());
         aqw.e((aqw.k)snowman, snowman, snowman, this.l.a + 1, this.l.e - 4, this.l.c - 1, cq.c, this.d());
         aqw.e((aqw.k)snowman, snowman, snowman, this.l.a + 1, this.l.e - 4, this.l.f + 1, cq.d, this.d());
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(snowman, snowman);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 3, 0);
         }

         this.a(snowman, snowman, 1, 0, 1, 4, 12, 4, afi.e.Q(), afi.i.Q(), false);
         this.a(snowman, afi.a.Q(), 2, 12, 2, snowman);
         this.a(snowman, afi.a.Q(), 3, 12, 2, snowman);
         this.a(snowman, afi.a.Q(), 2, 12, 3, snowman);
         this.a(snowman, afi.a.Q(), 3, 12, 3, snowman);
         this.a(snowman, afi.aO.Q(), 1, 13, 1, snowman);
         this.a(snowman, afi.aO.Q(), 1, 14, 1, snowman);
         this.a(snowman, afi.aO.Q(), 4, 13, 1, snowman);
         this.a(snowman, afi.aO.Q(), 4, 14, 1, snowman);
         this.a(snowman, afi.aO.Q(), 1, 13, 4, snowman);
         this.a(snowman, afi.aO.Q(), 1, 14, 4, snowman);
         this.a(snowman, afi.aO.Q(), 4, 13, 4, snowman);
         this.a(snowman, afi.aO.Q(), 4, 14, 4, snowman);
         this.a(snowman, snowman, 1, 15, 1, 4, 15, 4, afi.e.Q(), afi.e.Q(), false);

         for (int snowman = 0; snowman <= 5; snowman++) {
            for (int snowmanx = 0; snowmanx <= 5; snowmanx++) {
               if (snowmanx == 0 || snowmanx == 5 || snowman == 0 || snowman == 5) {
                  this.a(snowman, afi.n.Q(), snowmanx, 11, snowman, snowman);
                  this.b(snowman, snowmanx, 12, snowman, snowman);
               }
            }
         }

         return true;
      }
   }
}
