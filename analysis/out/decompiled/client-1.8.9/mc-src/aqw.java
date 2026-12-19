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
      List<aqw.e> ☃ = Lists.newArrayList();
      ☃.add(new aqw.e(aqw.g.class, 4, ns.a(☃, 2 + ☃, 4 + ☃ * 2)));
      ☃.add(new aqw.e(aqw.i.class, 20, ns.a(☃, 0 + ☃, 1 + ☃)));
      ☃.add(new aqw.e(aqw.a.class, 20, ns.a(☃, 0 + ☃, 2 + ☃)));
      ☃.add(new aqw.e(aqw.h.class, 3, ns.a(☃, 2 + ☃, 5 + ☃ * 3)));
      ☃.add(new aqw.e(aqw.f.class, 15, ns.a(☃, 0 + ☃, 2 + ☃)));
      ☃.add(new aqw.e(aqw.b.class, 3, ns.a(☃, 1 + ☃, 4 + ☃)));
      ☃.add(new aqw.e(aqw.c.class, 3, ns.a(☃, 2 + ☃, 4 + ☃ * 2)));
      ☃.add(new aqw.e(aqw.j.class, 15, ns.a(☃, 0, 1 + ☃)));
      ☃.add(new aqw.e(aqw.m.class, 8, ns.a(☃, 0 + ☃, 3 + ☃ * 2)));
      Iterator<aqw.e> ☃x = ☃.iterator();

      while (☃x.hasNext()) {
         if (☃x.next().d == 0) {
            ☃x.remove();
         }
      }

      return ☃;
   }

   private static int a(List<aqw.e> var0) {
      boolean ☃ = false;
      int ☃x = 0;

      for (aqw.e ☃xx : ☃) {
         if (☃xx.d > 0 && ☃xx.c < ☃xx.d) {
            ☃ = true;
         }

         ☃x += ☃xx.b;
      }

      return ☃ ? ☃x : -1;
   }

   private static aqw.n a(aqw.k var0, aqw.e var1, List<aqt> var2, Random var3, int var4, int var5, int var6, cq var7, int var8) {
      Class<? extends aqw.n> ☃ = ☃.a;
      aqw.n ☃x = null;
      if (☃ == aqw.g.class) {
         ☃x = aqw.g.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.i.class) {
         ☃x = aqw.i.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.a.class) {
         ☃x = aqw.a.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.h.class) {
         ☃x = aqw.h.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.f.class) {
         ☃x = aqw.f.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.b.class) {
         ☃x = aqw.b.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.c.class) {
         ☃x = aqw.c.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.j.class) {
         ☃x = aqw.j.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqw.m.class) {
         ☃x = aqw.m.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }

      return ☃x;
   }

   private static aqw.n c(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      int ☃ = a(☃.e);
      if (☃ <= 0) {
         return null;
      } else {
         int ☃x = 0;

         while (☃x < 5) {
            ☃x++;
            int ☃xx = ☃.nextInt(☃);

            for (aqw.e ☃xxx : ☃.e) {
               ☃xx -= ☃xxx.b;
               if (☃xx < 0) {
                  if (!☃xxx.a(☃) || ☃xxx == ☃.d && ☃.e.size() > 1) {
                     break;
                  }

                  aqw.n ☃xxxx = a(☃, ☃xxx, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
                  if (☃xxxx != null) {
                     ☃xxx.c++;
                     ☃.d = ☃xxx;
                     if (!☃xxx.a()) {
                        ☃.e.remove(☃xxx);
                     }

                     return ☃xxxx;
                  }
               }
            }
         }

         aqe ☃xx = aqw.d.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         return ☃xx != null ? new aqw.d(☃, ☃, ☃, ☃xx, ☃) : null;
      }
   }

   private static aqt d(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (☃ > 50) {
         return null;
      } else if (Math.abs(☃ - ☃.c().a) <= 112 && Math.abs(☃ - ☃.c().c) <= 112) {
         aqt ☃ = c(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃ + 1);
         if (☃ != null) {
            int ☃x = (☃.l.a + ☃.l.d) / 2;
            int ☃xx = (☃.l.c + ☃.l.f) / 2;
            int ☃xxx = ☃.l.d - ☃.l.a;
            int ☃xxxx = ☃.l.f - ☃.l.c;
            int ☃xxxxx = ☃xxx > ☃xxxx ? ☃xxx : ☃xxxx;
            if (☃.e().a(☃x, ☃xx, ☃xxxxx / 2 + 4, aqv.d)) {
               ☃.add(☃);
               ☃.f.add(☃);
               return ☃;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static aqt e(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (☃ > 3 + ☃.c) {
         return null;
      } else if (Math.abs(☃ - ☃.c().a) <= 112 && Math.abs(☃ - ☃.c().c) <= 112) {
         aqe ☃ = aqw.l.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         if (☃ != null && ☃.b > 10) {
            aqt ☃x = new aqw.l(☃, ☃, ☃, ☃, ☃);
            int ☃xx = (☃x.l.a + ☃x.l.d) / 2;
            int ☃xxx = (☃x.l.c + ☃x.l.f) / 2;
            int ☃xxxx = ☃x.l.d - ☃x.l.a;
            int ☃xxxxx = ☃x.l.f - ☃x.l.c;
            int ☃xxxxxx = ☃xxxx > ☃xxxxx ? ☃xxxx : ☃xxxxx;
            if (☃.e().a(☃xx, ☃xxx, ☃xxxxxx / 2 + 4, aqv.d)) {
               ☃.add(☃x);
               ☃.g.add(☃x);
               return ☃x;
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
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
      }

      public static aqw.a a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 9, 9, 6, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.a(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 9 - 1, 0);
         }

         this.a(☃, ☃, 1, 1, 1, 7, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 8, 0, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 5, 0, 8, 5, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 6, 1, 8, 6, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 7, 2, 8, 7, 3, afi.e.Q(), afi.e.Q(), false);
         int ☃ = this.a(afi.ad, 3);
         int ☃x = this.a(afi.ad, 2);

         for (int ☃xx = -1; ☃xx <= 2; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx <= 8; ☃xxx++) {
               this.a(☃, afi.ad.a(☃), ☃xxx, 6 + ☃xx, ☃xx, ☃);
               this.a(☃, afi.ad.a(☃x), ☃xxx, 6 + ☃xx, 5 - ☃xx, ☃);
            }
         }

         this.a(☃, ☃, 0, 1, 0, 0, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 1, 5, 8, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 8, 1, 0, 8, 1, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 2, 1, 0, 7, 1, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 0, 4, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 2, 5, 0, 4, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 8, 2, 5, 8, 4, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 8, 2, 0, 8, 4, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 2, 1, 0, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 2, 5, 7, 4, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 8, 2, 1, 8, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 2, 0, 7, 4, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, afi.bj.Q(), 4, 2, 0, ☃);
         this.a(☃, afi.bj.Q(), 5, 2, 0, ☃);
         this.a(☃, afi.bj.Q(), 6, 2, 0, ☃);
         this.a(☃, afi.bj.Q(), 4, 3, 0, ☃);
         this.a(☃, afi.bj.Q(), 5, 3, 0, ☃);
         this.a(☃, afi.bj.Q(), 6, 3, 0, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 3, ☃);
         this.a(☃, afi.bj.Q(), 0, 3, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 3, 3, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 3, ☃);
         this.a(☃, afi.bj.Q(), 8, 3, 2, ☃);
         this.a(☃, afi.bj.Q(), 8, 3, 3, ☃);
         this.a(☃, afi.bj.Q(), 2, 2, 5, ☃);
         this.a(☃, afi.bj.Q(), 3, 2, 5, ☃);
         this.a(☃, afi.bj.Q(), 5, 2, 5, ☃);
         this.a(☃, afi.bj.Q(), 6, 2, 5, ☃);
         this.a(☃, ☃, 1, 4, 1, 7, 4, 1, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 4, 4, 7, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 3, 4, 7, 3, 4, afi.X.Q(), afi.X.Q(), false);
         this.a(☃, afi.f.Q(), 7, 1, 4, ☃);
         this.a(☃, afi.ad.a(this.a(afi.ad, 0)), 7, 1, 3, ☃);
         int ☃xx = this.a(afi.ad, 3);
         this.a(☃, afi.ad.a(☃xx), 6, 1, 4, ☃);
         this.a(☃, afi.ad.a(☃xx), 5, 1, 4, ☃);
         this.a(☃, afi.ad.a(☃xx), 4, 1, 4, ☃);
         this.a(☃, afi.ad.a(☃xx), 3, 1, 4, ☃);
         this.a(☃, afi.aO.Q(), 6, 1, 3, ☃);
         this.a(☃, afi.aB.Q(), 6, 2, 3, ☃);
         this.a(☃, afi.aO.Q(), 4, 1, 3, ☃);
         this.a(☃, afi.aB.Q(), 4, 2, 3, ☃);
         this.a(☃, afi.ai.Q(), 7, 1, 1, ☃);
         this.a(☃, afi.a.Q(), 1, 1, 0, ☃);
         this.a(☃, afi.a.Q(), 1, 2, 0, ☃);
         this.a(☃, ☃, ☃, 1, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(☃, 1, 0, -1, ☃).c().t() == arm.a && this.a(☃, 1, -1, -1, ☃).c().t() != arm.a) {
            this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 1, 0, -1, ☃);
         }

         for (int ☃xxx = 0; ☃xxx < 6; ☃xxx++) {
            for (int ☃xxxx = 0; ☃xxxx < 9; ☃xxxx++) {
               this.b(☃, ☃xxxx, 9, ☃xxx, ☃);
               this.b(☃, afi.e.Q(), ☃xxxx, -1, ☃xxx, ☃);
            }
         }

         this.a(☃, ☃, 2, 1, 2, 1);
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
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
         this.a = this.a(☃);
         this.b = this.a(☃);
         this.c = this.a(☃);
         this.d = this.a(☃);
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("CA", afh.c.b(this.a));
         ☃.a("CB", afh.c.b(this.b));
         ☃.a("CC", afh.c.b(this.c));
         ☃.a("CD", afh.c.b(this.d));
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = afh.c(☃.f("CA"));
         this.b = afh.c(☃.f("CB"));
         this.c = afh.c(☃.f("CC"));
         this.d = afh.c(☃.f("CD"));
      }

      private afh a(Random var1) {
         switch (☃.nextInt(5)) {
            case 0:
               return afi.cb;
            case 1:
               return afi.cc;
            default:
               return afi.aj;
         }
      }

      public static aqw.b a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 13, 4, 9, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.b(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 4 - 1, 0);
         }

         this.a(☃, ☃, 0, 1, 0, 12, 4, 8, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 1, 0, 1, 2, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(☃, ☃, 4, 0, 1, 5, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(☃, ☃, 7, 0, 1, 8, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(☃, ☃, 10, 0, 1, 11, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 0, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 6, 0, 0, 6, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 12, 0, 0, 12, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 1, 0, 0, 11, 0, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 1, 0, 8, 11, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 3, 0, 1, 3, 0, 7, afi.j.Q(), afi.j.Q(), false);
         this.a(☃, ☃, 9, 0, 1, 9, 0, 7, afi.j.Q(), afi.j.Q(), false);

         for (int ☃ = 1; ☃ <= 7; ☃++) {
            this.a(☃, this.a.a(ns.a(☃, 2, 7)), 1, 1, ☃, ☃);
            this.a(☃, this.a.a(ns.a(☃, 2, 7)), 2, 1, ☃, ☃);
            this.a(☃, this.b.a(ns.a(☃, 2, 7)), 4, 1, ☃, ☃);
            this.a(☃, this.b.a(ns.a(☃, 2, 7)), 5, 1, ☃, ☃);
            this.a(☃, this.c.a(ns.a(☃, 2, 7)), 7, 1, ☃, ☃);
            this.a(☃, this.c.a(ns.a(☃, 2, 7)), 8, 1, ☃, ☃);
            this.a(☃, this.d.a(ns.a(☃, 2, 7)), 10, 1, ☃, ☃);
            this.a(☃, this.d.a(ns.a(☃, 2, 7)), 11, 1, ☃, ☃);
         }

         for (int ☃ = 0; ☃ < 9; ☃++) {
            for (int ☃x = 0; ☃x < 13; ☃x++) {
               this.b(☃, ☃x, 4, ☃, ☃);
               this.b(☃, afi.d.Q(), ☃x, -1, ☃, ☃);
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
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
         this.a = this.a(☃);
         this.b = this.a(☃);
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("CA", afh.c.b(this.a));
         ☃.a("CB", afh.c.b(this.b));
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = afh.c(☃.f("CA"));
         this.b = afh.c(☃.f("CB"));
      }

      private afh a(Random var1) {
         switch (☃.nextInt(5)) {
            case 0:
               return afi.cb;
            case 1:
               return afi.cc;
            default:
               return afi.aj;
         }
      }

      public static aqw.c a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 7, 4, 9, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.c(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 4 - 1, 0);
         }

         this.a(☃, ☃, 0, 1, 0, 6, 4, 8, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 1, 0, 1, 2, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(☃, ☃, 4, 0, 1, 5, 0, 7, afi.ak.Q(), afi.ak.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 0, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 6, 0, 0, 6, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 1, 0, 0, 5, 0, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 1, 0, 8, 5, 0, 8, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 3, 0, 1, 3, 0, 7, afi.j.Q(), afi.j.Q(), false);

         for (int ☃ = 1; ☃ <= 7; ☃++) {
            this.a(☃, this.a.a(ns.a(☃, 2, 7)), 1, 1, ☃, ☃);
            this.a(☃, this.a.a(ns.a(☃, 2, 7)), 2, 1, ☃, ☃);
            this.a(☃, this.b.a(ns.a(☃, 2, 7)), 4, 1, ☃, ☃);
            this.a(☃, this.b.a(ns.a(☃, 2, 7)), 5, 1, ☃, ☃);
         }

         for (int ☃ = 0; ☃ < 9; ☃++) {
            for (int ☃x = 0; ☃x < 7; ☃x++) {
               this.b(☃, ☃x, 4, ☃, ☃);
               this.b(☃, afi.d.Q(), ☃x, -1, ☃, ☃);
            }
         }

         return true;
      }
   }

   public static class d extends aqw.n {
      public d() {
      }

      public d(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
      }

      public static aqe a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 3, 4, 2, ☃);
         return aqt.a(☃, ☃) != null ? null : ☃;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 4 - 1, 0);
         }

         this.a(☃, ☃, 0, 0, 0, 2, 3, 1, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, afi.aO.Q(), 1, 0, 0, ☃);
         this.a(☃, afi.aO.Q(), 1, 1, 0, ☃);
         this.a(☃, afi.aO.Q(), 1, 2, 0, ☃);
         this.a(☃, afi.L.a(zd.a.b()), 1, 3, 0, ☃);
         boolean ☃ = this.m == cq.f || this.m == cq.c;
         this.a(☃, afi.aa.Q().a(akf.a, this.m.e()), ☃ ? 2 : 0, 3, 0, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m), 1, 3, 1, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m.f()), ☃ ? 0 : 2, 3, 0, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m.d()), 1, 3, -1, ☃);
         return true;
      }
   }

   public static class e {
      public Class<? extends aqw.n> a;
      public final int b;
      public int c;
      public int d;

      public e(Class<? extends aqw.n> var1, int var2, int var3) {
         this.a = ☃;
         this.b = ☃;
         this.d = ☃;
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
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
      }

      public static aqw.f a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 9, 7, 11, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.f(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 7 - 1, 0);
         }

         this.a(☃, ☃, 1, 1, 1, 7, 4, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 2, 1, 6, 8, 4, 10, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 2, 0, 6, 8, 0, 10, afi.d.Q(), afi.d.Q(), false);
         this.a(☃, afi.e.Q(), 6, 0, 6, ☃);
         this.a(☃, ☃, 2, 1, 6, 2, 1, 10, afi.aO.Q(), afi.aO.Q(), false);
         this.a(☃, ☃, 8, 1, 6, 8, 1, 10, afi.aO.Q(), afi.aO.Q(), false);
         this.a(☃, ☃, 3, 1, 10, 7, 1, 10, afi.aO.Q(), afi.aO.Q(), false);
         this.a(☃, ☃, 1, 0, 1, 7, 0, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 0, 3, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 8, 0, 0, 8, 3, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 0, 0, 7, 1, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 0, 5, 7, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 2, 0, 7, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 2, 5, 7, 3, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 4, 1, 8, 4, 1, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 4, 4, 8, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 5, 2, 8, 5, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, afi.f.Q(), 0, 4, 2, ☃);
         this.a(☃, afi.f.Q(), 0, 4, 3, ☃);
         this.a(☃, afi.f.Q(), 8, 4, 2, ☃);
         this.a(☃, afi.f.Q(), 8, 4, 3, ☃);
         int ☃ = this.a(afi.ad, 3);
         int ☃x = this.a(afi.ad, 2);

         for (int ☃xx = -1; ☃xx <= 2; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx <= 8; ☃xxx++) {
               this.a(☃, afi.ad.a(☃), ☃xxx, 4 + ☃xx, ☃xx, ☃);
               this.a(☃, afi.ad.a(☃x), ☃xxx, 4 + ☃xx, 5 - ☃xx, ☃);
            }
         }

         this.a(☃, afi.r.Q(), 0, 2, 1, ☃);
         this.a(☃, afi.r.Q(), 0, 2, 4, ☃);
         this.a(☃, afi.r.Q(), 8, 2, 1, ☃);
         this.a(☃, afi.r.Q(), 8, 2, 4, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 3, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 3, ☃);
         this.a(☃, afi.bj.Q(), 2, 2, 5, ☃);
         this.a(☃, afi.bj.Q(), 3, 2, 5, ☃);
         this.a(☃, afi.bj.Q(), 5, 2, 0, ☃);
         this.a(☃, afi.bj.Q(), 6, 2, 5, ☃);
         this.a(☃, afi.aO.Q(), 2, 1, 3, ☃);
         this.a(☃, afi.aB.Q(), 2, 2, 3, ☃);
         this.a(☃, afi.f.Q(), 1, 1, 4, ☃);
         this.a(☃, afi.ad.a(this.a(afi.ad, 3)), 2, 1, 4, ☃);
         this.a(☃, afi.ad.a(this.a(afi.ad, 1)), 1, 1, 3, ☃);
         this.a(☃, ☃, 5, 0, 1, 7, 0, 3, afi.T.Q(), afi.T.Q(), false);
         this.a(☃, afi.T.Q(), 6, 1, 1, ☃);
         this.a(☃, afi.T.Q(), 6, 1, 2, ☃);
         this.a(☃, afi.a.Q(), 2, 1, 0, ☃);
         this.a(☃, afi.a.Q(), 2, 2, 0, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m), 2, 3, 1, ☃);
         this.a(☃, ☃, ☃, 2, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(☃, 2, 0, -1, ☃).c().t() == arm.a && this.a(☃, 2, -1, -1, ☃).c().t() != arm.a) {
            this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, ☃);
         }

         this.a(☃, afi.a.Q(), 6, 1, 5, ☃);
         this.a(☃, afi.a.Q(), 6, 2, 5, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m.d()), 6, 3, 4, ☃);
         this.a(☃, ☃, ☃, 6, 1, 5, cq.b(this.a(afi.ao, 1)));

         for (int ☃xx = 0; ☃xx < 5; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx < 9; ☃xxx++) {
               this.b(☃, ☃xxx, 7, ☃xx, ☃);
               this.b(☃, afi.e.Q(), ☃xxx, -1, ☃xx, ☃);
            }
         }

         this.a(☃, ☃, 4, 1, 2, 2);
         return true;
      }

      @Override
      protected int c(int var1, int var2) {
         return ☃ == 0 ? 4 : super.c(☃, ☃);
      }
   }

   public static class g extends aqw.n {
      private boolean a;

      public g() {
      }

      public g(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
         this.a = ☃.nextBoolean();
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Terrace", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.n("Terrace");
      }

      public static aqw.g a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 5, 6, 5, ☃);
         return aqt.a(☃, ☃) != null ? null : new aqw.g(☃, ☃, ☃, ☃, ☃);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 6 - 1, 0);
         }

         this.a(☃, ☃, 0, 0, 0, 4, 0, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 4, 0, 4, 4, 4, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 1, 4, 1, 3, 4, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, afi.e.Q(), 0, 1, 0, ☃);
         this.a(☃, afi.e.Q(), 0, 2, 0, ☃);
         this.a(☃, afi.e.Q(), 0, 3, 0, ☃);
         this.a(☃, afi.e.Q(), 4, 1, 0, ☃);
         this.a(☃, afi.e.Q(), 4, 2, 0, ☃);
         this.a(☃, afi.e.Q(), 4, 3, 0, ☃);
         this.a(☃, afi.e.Q(), 0, 1, 4, ☃);
         this.a(☃, afi.e.Q(), 0, 2, 4, ☃);
         this.a(☃, afi.e.Q(), 0, 3, 4, ☃);
         this.a(☃, afi.e.Q(), 4, 1, 4, ☃);
         this.a(☃, afi.e.Q(), 4, 2, 4, ☃);
         this.a(☃, afi.e.Q(), 4, 3, 4, ☃);
         this.a(☃, ☃, 0, 1, 1, 0, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 4, 1, 1, 4, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 1, 4, 3, 3, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, afi.bj.Q(), 0, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 2, 2, 4, ☃);
         this.a(☃, afi.bj.Q(), 4, 2, 2, ☃);
         this.a(☃, afi.f.Q(), 1, 1, 0, ☃);
         this.a(☃, afi.f.Q(), 1, 2, 0, ☃);
         this.a(☃, afi.f.Q(), 1, 3, 0, ☃);
         this.a(☃, afi.f.Q(), 2, 3, 0, ☃);
         this.a(☃, afi.f.Q(), 3, 3, 0, ☃);
         this.a(☃, afi.f.Q(), 3, 2, 0, ☃);
         this.a(☃, afi.f.Q(), 3, 1, 0, ☃);
         if (this.a(☃, 2, 0, -1, ☃).c().t() == arm.a && this.a(☃, 2, -1, -1, ☃).c().t() != arm.a) {
            this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, ☃);
         }

         this.a(☃, ☃, 1, 1, 1, 3, 3, 3, afi.a.Q(), afi.a.Q(), false);
         if (this.a) {
            this.a(☃, afi.aO.Q(), 0, 5, 0, ☃);
            this.a(☃, afi.aO.Q(), 1, 5, 0, ☃);
            this.a(☃, afi.aO.Q(), 2, 5, 0, ☃);
            this.a(☃, afi.aO.Q(), 3, 5, 0, ☃);
            this.a(☃, afi.aO.Q(), 4, 5, 0, ☃);
            this.a(☃, afi.aO.Q(), 0, 5, 4, ☃);
            this.a(☃, afi.aO.Q(), 1, 5, 4, ☃);
            this.a(☃, afi.aO.Q(), 2, 5, 4, ☃);
            this.a(☃, afi.aO.Q(), 3, 5, 4, ☃);
            this.a(☃, afi.aO.Q(), 4, 5, 4, ☃);
            this.a(☃, afi.aO.Q(), 4, 5, 1, ☃);
            this.a(☃, afi.aO.Q(), 4, 5, 2, ☃);
            this.a(☃, afi.aO.Q(), 4, 5, 3, ☃);
            this.a(☃, afi.aO.Q(), 0, 5, 1, ☃);
            this.a(☃, afi.aO.Q(), 0, 5, 2, ☃);
            this.a(☃, afi.aO.Q(), 0, 5, 3, ☃);
         }

         if (this.a) {
            int ☃ = this.a(afi.au, 3);
            this.a(☃, afi.au.a(☃), 3, 1, 3, ☃);
            this.a(☃, afi.au.a(☃), 3, 2, 3, ☃);
            this.a(☃, afi.au.a(☃), 3, 3, 3, ☃);
            this.a(☃, afi.au.a(☃), 3, 4, 3, ☃);
         }

         this.a(☃, afi.aa.Q().a(akf.a, this.m), 2, 3, 1, ☃);

         for (int ☃ = 0; ☃ < 5; ☃++) {
            for (int ☃x = 0; ☃x < 5; ☃x++) {
               this.b(☃, ☃x, 6, ☃, ☃);
               this.b(☃, afi.e.Q(), ☃x, -1, ☃, ☃);
            }
         }

         this.a(☃, ☃, 1, 1, 2, 1);
         return true;
      }
   }

   public static class h extends aqw.n {
      private boolean a;
      private int b;

      public h() {
      }

      public h(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
         this.a = ☃.nextBoolean();
         this.b = ☃.nextInt(3);
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("T", this.b);
         ☃.a("C", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.b = ☃.f("T");
         this.a = ☃.n("C");
      }

      public static aqw.h a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 4, 6, 5, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.h(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 6 - 1, 0);
         }

         this.a(☃, ☃, 1, 1, 1, 3, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 3, 0, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 0, 1, 2, 0, 3, afi.d.Q(), afi.d.Q(), false);
         if (this.a) {
            this.a(☃, ☃, 1, 4, 1, 2, 4, 3, afi.r.Q(), afi.r.Q(), false);
         } else {
            this.a(☃, ☃, 1, 5, 1, 2, 5, 3, afi.r.Q(), afi.r.Q(), false);
         }

         this.a(☃, afi.r.Q(), 1, 4, 0, ☃);
         this.a(☃, afi.r.Q(), 2, 4, 0, ☃);
         this.a(☃, afi.r.Q(), 1, 4, 4, ☃);
         this.a(☃, afi.r.Q(), 2, 4, 4, ☃);
         this.a(☃, afi.r.Q(), 0, 4, 1, ☃);
         this.a(☃, afi.r.Q(), 0, 4, 2, ☃);
         this.a(☃, afi.r.Q(), 0, 4, 3, ☃);
         this.a(☃, afi.r.Q(), 3, 4, 1, ☃);
         this.a(☃, afi.r.Q(), 3, 4, 2, ☃);
         this.a(☃, afi.r.Q(), 3, 4, 3, ☃);
         this.a(☃, ☃, 0, 1, 0, 0, 3, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 3, 1, 0, 3, 3, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 0, 1, 4, 0, 3, 4, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 3, 1, 4, 3, 3, 4, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 0, 1, 1, 0, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 3, 1, 1, 3, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 1, 0, 2, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 1, 4, 2, 3, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, afi.bj.Q(), 0, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 3, 2, 2, ☃);
         if (this.b > 0) {
            this.a(☃, afi.aO.Q(), this.b, 1, 3, ☃);
            this.a(☃, afi.aB.Q(), this.b, 2, 3, ☃);
         }

         this.a(☃, afi.a.Q(), 1, 1, 0, ☃);
         this.a(☃, afi.a.Q(), 1, 2, 0, ☃);
         this.a(☃, ☃, ☃, 1, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(☃, 1, 0, -1, ☃).c().t() == arm.a && this.a(☃, 1, -1, -1, ☃).c().t() != arm.a) {
            this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 1, 0, -1, ☃);
         }

         for (int ☃ = 0; ☃ < 5; ☃++) {
            for (int ☃x = 0; ☃x < 4; ☃x++) {
               this.b(☃, ☃x, 6, ☃, ☃);
               this.b(☃, afi.e.Q(), ☃x, -1, ☃, ☃);
            }
         }

         this.a(☃, ☃, 1, 1, 2, 1);
         return true;
      }
   }

   public static class i extends aqw.n {
      public i() {
      }

      public i(aqw.k var1, int var2, Random var3, aqe var4, cq var5) {
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
      }

      public static aqw.i a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 5, 12, 9, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.i(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 12 - 1, 0);
         }

         this.a(☃, ☃, 1, 1, 1, 3, 3, 7, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 1, 5, 1, 3, 9, 3, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 1, 0, 0, 3, 0, 8, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 1, 0, 3, 10, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 1, 1, 0, 10, 3, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 4, 1, 1, 4, 10, 3, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 0, 4, 0, 4, 7, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 4, 0, 4, 4, 4, 7, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 1, 8, 3, 4, 8, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 5, 4, 3, 10, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 5, 5, 3, 5, 7, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 9, 0, 4, 9, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 4, 0, 4, 4, 4, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, afi.e.Q(), 0, 11, 2, ☃);
         this.a(☃, afi.e.Q(), 4, 11, 2, ☃);
         this.a(☃, afi.e.Q(), 2, 11, 0, ☃);
         this.a(☃, afi.e.Q(), 2, 11, 4, ☃);
         this.a(☃, afi.e.Q(), 1, 1, 6, ☃);
         this.a(☃, afi.e.Q(), 1, 1, 7, ☃);
         this.a(☃, afi.e.Q(), 2, 1, 7, ☃);
         this.a(☃, afi.e.Q(), 3, 1, 6, ☃);
         this.a(☃, afi.e.Q(), 3, 1, 7, ☃);
         this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 1, 1, 5, ☃);
         this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 2, 1, 6, ☃);
         this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 3, 1, 5, ☃);
         this.a(☃, afi.aw.a(this.a(afi.aw, 1)), 1, 2, 7, ☃);
         this.a(☃, afi.aw.a(this.a(afi.aw, 0)), 3, 2, 7, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 3, 2, ☃);
         this.a(☃, afi.bj.Q(), 4, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 4, 3, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 6, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 7, 2, ☃);
         this.a(☃, afi.bj.Q(), 4, 6, 2, ☃);
         this.a(☃, afi.bj.Q(), 4, 7, 2, ☃);
         this.a(☃, afi.bj.Q(), 2, 6, 0, ☃);
         this.a(☃, afi.bj.Q(), 2, 7, 0, ☃);
         this.a(☃, afi.bj.Q(), 2, 6, 4, ☃);
         this.a(☃, afi.bj.Q(), 2, 7, 4, ☃);
         this.a(☃, afi.bj.Q(), 0, 3, 6, ☃);
         this.a(☃, afi.bj.Q(), 4, 3, 6, ☃);
         this.a(☃, afi.bj.Q(), 2, 3, 8, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m.d()), 2, 4, 7, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m.e()), 1, 4, 6, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m.f()), 3, 4, 6, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m), 2, 4, 5, ☃);
         int ☃ = this.a(afi.au, 4);

         for (int ☃x = 1; ☃x <= 9; ☃x++) {
            this.a(☃, afi.au.a(☃), 3, ☃x, 3, ☃);
         }

         this.a(☃, afi.a.Q(), 2, 1, 0, ☃);
         this.a(☃, afi.a.Q(), 2, 2, 0, ☃);
         this.a(☃, ☃, ☃, 2, 1, 0, cq.b(this.a(afi.ao, 1)));
         if (this.a(☃, 2, 0, -1, ☃).c().t() == arm.a && this.a(☃, 2, -1, -1, ☃).c().t() != arm.a) {
            this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, ☃);
         }

         for (int ☃x = 0; ☃x < 9; ☃x++) {
            for (int ☃xx = 0; ☃xx < 5; ☃xx++) {
               this.b(☃, ☃xx, 12, ☃x, ☃);
               this.b(☃, afi.e.Q(), ☃xx, -1, ☃x, ☃);
            }
         }

         this.a(☃, ☃, 2, 1, 2, 1);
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
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
      }

      public static aqw.j a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 10, 6, 7, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.j(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Chest", this.b);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.b = ☃.n("Chest");
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 6 - 1, 0);
         }

         this.a(☃, ☃, 0, 1, 0, 9, 4, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 9, 0, 6, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 4, 0, 9, 4, 6, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 0, 5, 0, 9, 5, 6, afi.U.Q(), afi.U.Q(), false);
         this.a(☃, ☃, 1, 5, 1, 8, 5, 5, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 1, 1, 0, 2, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 1, 0, 0, 4, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 3, 1, 0, 3, 4, 0, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, ☃, 0, 1, 6, 0, 4, 6, afi.r.Q(), afi.r.Q(), false);
         this.a(☃, afi.f.Q(), 3, 3, 1, ☃);
         this.a(☃, ☃, 3, 1, 2, 3, 3, 2, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 4, 1, 3, 5, 3, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 1, 1, 0, 3, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 1, 6, 5, 3, 6, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 5, 1, 0, 5, 3, 0, afi.aO.Q(), afi.aO.Q(), false);
         this.a(☃, ☃, 9, 1, 0, 9, 3, 0, afi.aO.Q(), afi.aO.Q(), false);
         this.a(☃, ☃, 6, 1, 4, 9, 4, 6, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, afi.k.Q(), 7, 1, 5, ☃);
         this.a(☃, afi.k.Q(), 8, 1, 5, ☃);
         this.a(☃, afi.bi.Q(), 9, 2, 5, ☃);
         this.a(☃, afi.bi.Q(), 9, 2, 4, ☃);
         this.a(☃, ☃, 7, 2, 4, 8, 2, 5, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, afi.e.Q(), 6, 1, 3, ☃);
         this.a(☃, afi.al.Q(), 6, 2, 3, ☃);
         this.a(☃, afi.al.Q(), 6, 3, 3, ☃);
         this.a(☃, afi.T.Q(), 8, 1, 1, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 4, ☃);
         this.a(☃, afi.bj.Q(), 2, 2, 6, ☃);
         this.a(☃, afi.bj.Q(), 4, 2, 6, ☃);
         this.a(☃, afi.aO.Q(), 2, 1, 4, ☃);
         this.a(☃, afi.aB.Q(), 2, 2, 4, ☃);
         this.a(☃, afi.f.Q(), 1, 1, 5, ☃);
         this.a(☃, afi.ad.a(this.a(afi.ad, 3)), 2, 1, 5, ☃);
         this.a(☃, afi.ad.a(this.a(afi.ad, 1)), 1, 1, 4, ☃);
         if (!this.b && ☃.b(new cj(this.a(5, 5), this.d(1), this.b(5, 5)))) {
            this.b = true;
            this.a(☃, ☃, ☃, 5, 1, 5, a, 3 + ☃.nextInt(6));
         }

         for (int ☃ = 6; ☃ <= 8; ☃++) {
            if (this.a(☃, ☃, 0, -1, ☃).c().t() == arm.a && this.a(☃, ☃, -1, -1, ☃).c().t() != arm.a) {
               this.a(☃, afi.aw.a(this.a(afi.aw, 3)), ☃, 0, -1, ☃);
            }
         }

         for (int ☃x = 0; ☃x < 7; ☃x++) {
            for (int ☃xx = 0; ☃xx < 10; ☃xx++) {
               this.b(☃, ☃xx, 6, ☃x, ☃);
               this.b(☃, afi.e.Q(), ☃xx, -1, ☃x, ☃);
            }
         }

         this.a(☃, ☃, 7, 1, 1, 1);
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
         super(null, 0, ☃, ☃, ☃);
         this.a = ☃;
         this.e = ☃;
         this.c = ☃;
         ady ☃ = ☃.a(new cj(☃, 0, ☃), ady.ad);
         this.b = ☃ == ady.r || ☃ == ady.G;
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
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
         this.a = Math.max(☃.c(), ☃.e());
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Length", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.f("Length");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         boolean ☃ = false;

         for (int ☃x = ☃.nextInt(5); ☃x < this.a - 8; ☃x += 2 + ☃.nextInt(5)) {
            aqt ☃xx = this.a((aqw.k)☃, ☃, ☃, 0, ☃x);
            if (☃xx != null) {
               ☃x += Math.max(☃xx.l.c(), ☃xx.l.e());
               ☃ = true;
            }
         }

         for (int var7 = ☃.nextInt(5); var7 < this.a - 8; var7 += 2 + ☃.nextInt(5)) {
            aqt ☃xx = this.b((aqw.k)☃, ☃, ☃, 0, var7);
            if (☃xx != null) {
               var7 += Math.max(☃xx.l.c(), ☃xx.l.e());
               ☃ = true;
            }
         }

         if (☃ && ☃.nextInt(3) > 0 && this.m != null) {
            switch (this.m) {
               case c:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.a - 1, this.l.b, this.l.c, cq.e, this.d());
                  break;
               case d:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.a - 1, this.l.b, this.l.f - 2, cq.e, this.d());
                  break;
               case e:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.a, this.l.b, this.l.c - 1, cq.c, this.d());
                  break;
               case f:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.d - 2, this.l.b, this.l.c - 1, cq.c, this.d());
            }
         }

         if (☃ && ☃.nextInt(3) > 0 && this.m != null) {
            switch (this.m) {
               case c:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.d + 1, this.l.b, this.l.c, cq.f, this.d());
                  break;
               case d:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.d + 1, this.l.b, this.l.f - 2, cq.f, this.d());
                  break;
               case e:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.a, this.l.b, this.l.f + 1, cq.d, this.d());
                  break;
               case f:
                  aqw.e((aqw.k)☃, ☃, ☃, this.l.d - 2, this.l.b, this.l.f + 1, cq.d, this.d());
            }
         }
      }

      public static aqe a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6) {
         for (int ☃ = 7 * ns.a(☃, 3, 5); ☃ >= 7; ☃ -= 7) {
            aqe ☃x = aqe.a(☃, ☃, ☃, 0, 0, 0, 3, 3, ☃, ☃);
            if (aqt.a(☃, ☃x) == null) {
               return ☃x;
            }
         }

         return null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         alz ☃ = this.a(afi.n.Q());
         alz ☃x = this.a(afi.e.Q());

         for (int ☃xx = this.l.a; ☃xx <= this.l.d; ☃xx++) {
            for (int ☃xxx = this.l.c; ☃xxx <= this.l.f; ☃xxx++) {
               cj ☃xxxx = new cj(☃xx, 64, ☃xxx);
               if (☃.b(☃xxxx)) {
                  ☃xxxx = ☃.r(☃xxxx).b();
                  ☃.a(☃xxxx, ☃, 2);
                  ☃.a(☃xxxx.b(), ☃x, 2);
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
         super(☃, ☃);
         this.m = ☃;
         this.l = ☃;
      }

      public static aqw.m a(aqw.k var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
         aqe ☃ = aqe.a(☃, ☃, ☃, 0, 0, 0, 9, 7, 12, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqw.m(☃, ☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 7 - 1, 0);
         }

         this.a(☃, ☃, 1, 1, 1, 7, 4, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 2, 1, 6, 8, 4, 10, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 2, 0, 5, 8, 0, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 0, 1, 7, 0, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 0, 3, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 8, 0, 0, 8, 3, 10, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 0, 0, 7, 2, 0, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 0, 5, 2, 1, 5, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 2, 0, 6, 2, 3, 10, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 3, 0, 10, 7, 3, 10, afi.e.Q(), afi.e.Q(), false);
         this.a(☃, ☃, 1, 2, 0, 7, 3, 0, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 1, 2, 5, 2, 3, 5, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 4, 1, 8, 4, 1, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 4, 4, 3, 4, 4, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 0, 5, 2, 8, 5, 3, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, afi.f.Q(), 0, 4, 2, ☃);
         this.a(☃, afi.f.Q(), 0, 4, 3, ☃);
         this.a(☃, afi.f.Q(), 8, 4, 2, ☃);
         this.a(☃, afi.f.Q(), 8, 4, 3, ☃);
         this.a(☃, afi.f.Q(), 8, 4, 4, ☃);
         int ☃ = this.a(afi.ad, 3);
         int ☃x = this.a(afi.ad, 2);

         for (int ☃xx = -1; ☃xx <= 2; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx <= 8; ☃xxx++) {
               this.a(☃, afi.ad.a(☃), ☃xxx, 4 + ☃xx, ☃xx, ☃);
               if ((☃xx > -1 || ☃xxx <= 1) && (☃xx > 0 || ☃xxx <= 3) && (☃xx > 1 || ☃xxx <= 4 || ☃xxx >= 6)) {
                  this.a(☃, afi.ad.a(☃x), ☃xxx, 4 + ☃xx, 5 - ☃xx, ☃);
               }
            }
         }

         this.a(☃, ☃, 3, 4, 5, 3, 4, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 7, 4, 2, 7, 4, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 4, 5, 4, 4, 5, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 6, 5, 4, 6, 5, 10, afi.f.Q(), afi.f.Q(), false);
         this.a(☃, ☃, 5, 6, 3, 5, 6, 10, afi.f.Q(), afi.f.Q(), false);
         int ☃xx = this.a(afi.ad, 0);

         for (int ☃xxxx = 4; ☃xxxx >= 1; ☃xxxx--) {
            this.a(☃, afi.f.Q(), ☃xxxx, 2 + ☃xxxx, 7 - ☃xxxx, ☃);

            for (int ☃xxxxx = 8 - ☃xxxx; ☃xxxxx <= 10; ☃xxxxx++) {
               this.a(☃, afi.ad.a(☃xx), ☃xxxx, 2 + ☃xxxx, ☃xxxxx, ☃);
            }
         }

         int ☃xxxx = this.a(afi.ad, 1);
         this.a(☃, afi.f.Q(), 6, 6, 3, ☃);
         this.a(☃, afi.f.Q(), 7, 5, 4, ☃);
         this.a(☃, afi.ad.a(☃xxxx), 6, 6, 4, ☃);

         for (int ☃xxxxx = 6; ☃xxxxx <= 8; ☃xxxxx++) {
            for (int ☃xxxxxx = 5; ☃xxxxxx <= 10; ☃xxxxxx++) {
               this.a(☃, afi.ad.a(☃xxxx), ☃xxxxx, 12 - ☃xxxxx, ☃xxxxxx, ☃);
            }
         }

         this.a(☃, afi.r.Q(), 0, 2, 1, ☃);
         this.a(☃, afi.r.Q(), 0, 2, 4, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 0, 2, 3, ☃);
         this.a(☃, afi.r.Q(), 4, 2, 0, ☃);
         this.a(☃, afi.bj.Q(), 5, 2, 0, ☃);
         this.a(☃, afi.r.Q(), 6, 2, 0, ☃);
         this.a(☃, afi.r.Q(), 8, 2, 1, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 2, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 3, ☃);
         this.a(☃, afi.r.Q(), 8, 2, 4, ☃);
         this.a(☃, afi.f.Q(), 8, 2, 5, ☃);
         this.a(☃, afi.r.Q(), 8, 2, 6, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 7, ☃);
         this.a(☃, afi.bj.Q(), 8, 2, 8, ☃);
         this.a(☃, afi.r.Q(), 8, 2, 9, ☃);
         this.a(☃, afi.r.Q(), 2, 2, 6, ☃);
         this.a(☃, afi.bj.Q(), 2, 2, 7, ☃);
         this.a(☃, afi.bj.Q(), 2, 2, 8, ☃);
         this.a(☃, afi.r.Q(), 2, 2, 9, ☃);
         this.a(☃, afi.r.Q(), 4, 4, 10, ☃);
         this.a(☃, afi.bj.Q(), 5, 4, 10, ☃);
         this.a(☃, afi.r.Q(), 6, 4, 10, ☃);
         this.a(☃, afi.f.Q(), 5, 5, 10, ☃);
         this.a(☃, afi.a.Q(), 2, 1, 0, ☃);
         this.a(☃, afi.a.Q(), 2, 2, 0, ☃);
         this.a(☃, afi.aa.Q().a(akf.a, this.m), 2, 3, 1, ☃);
         this.a(☃, ☃, ☃, 2, 1, 0, cq.b(this.a(afi.ao, 1)));
         this.a(☃, ☃, 1, 0, -1, 3, 2, -1, afi.a.Q(), afi.a.Q(), false);
         if (this.a(☃, 2, 0, -1, ☃).c().t() == arm.a && this.a(☃, 2, -1, -1, ☃).c().t() != arm.a) {
            this.a(☃, afi.aw.a(this.a(afi.aw, 3)), 2, 0, -1, ☃);
         }

         for (int ☃xxxxx = 0; ☃xxxxx < 5; ☃xxxxx++) {
            for (int ☃xxxxxx = 0; ☃xxxxxx < 9; ☃xxxxxx++) {
               this.b(☃, ☃xxxxxx, 7, ☃xxxxx, ☃);
               this.b(☃, afi.e.Q(), ☃xxxxxx, -1, ☃xxxxx, ☃);
            }
         }

         for (int ☃xxxxx = 5; ☃xxxxx < 11; ☃xxxxx++) {
            for (int ☃xxxxxx = 2; ☃xxxxxx < 9; ☃xxxxxx++) {
               this.b(☃, ☃xxxxxx, 7, ☃xxxxx, ☃);
               this.b(☃, afi.e.Q(), ☃xxxxxx, -1, ☃xxxxx, ☃);
            }
         }

         this.a(☃, ☃, 4, 1, 2, 2);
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
         super(☃);
         if (☃ != null) {
            this.b = ☃.b;
         }
      }

      @Override
      protected void a(dn var1) {
         ☃.a("HPos", this.h);
         ☃.a("VCount", this.a);
         ☃.a("Desert", this.b);
      }

      @Override
      protected void b(dn var1) {
         this.h = ☃.f("HPos");
         this.a = ☃.f("VCount");
         this.b = ☃.n("Desert");
      }

      protected aqt a(aqw.k var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqw.d(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, cq.e, this.d());
               case d:
                  return aqw.d(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, cq.e, this.d());
               case e:
                  return aqw.d(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, cq.c, this.d());
               case f:
                  return aqw.d(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, cq.c, this.d());
            }
         }

         return null;
      }

      protected aqt b(aqw.k var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqw.d(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, cq.f, this.d());
               case d:
                  return aqw.d(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, cq.f, this.d());
               case e:
                  return aqw.d(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, cq.d, this.d());
               case f:
                  return aqw.d(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, cq.d, this.d());
            }
         }

         return null;
      }

      protected int b(adm var1, aqe var2) {
         int ☃ = 0;
         int ☃x = 0;
         cj.a ☃xx = new cj.a();

         for (int ☃xxx = this.l.c; ☃xxx <= this.l.f; ☃xxx++) {
            for (int ☃xxxx = this.l.a; ☃xxxx <= this.l.d; ☃xxxx++) {
               ☃xx.c(☃xxxx, 64, ☃xxx);
               if (☃.b(☃xx)) {
                  ☃ += Math.max(☃.r(☃xx).o(), ☃.t.i());
                  ☃x++;
               }
            }
         }

         return ☃x == 0 ? -1 : ☃ / ☃x;
      }

      protected static boolean a(aqe var0) {
         return ☃ != null && ☃.b > 10;
      }

      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6) {
         if (this.a < ☃) {
            for (int ☃ = this.a; ☃ < ☃; ☃++) {
               int ☃x = this.a(☃ + ☃, ☃);
               int ☃xx = this.d(☃);
               int ☃xxx = this.b(☃ + ☃, ☃);
               if (!☃.b(new cj(☃x, ☃xx, ☃xxx))) {
                  break;
               }

               this.a++;
               wi ☃xxxx = new wi(☃);
               ☃xxxx.b(☃x + 0.5, ☃xx, ☃xxx + 0.5, 0.0F, 0.0F);
               ☃xxxx.a(☃.E(new cj(☃xxxx)), null);
               ☃xxxx.r(this.c(☃, ☃xxxx.cl()));
               ☃.d(☃xxxx);
            }
         }
      }

      protected int c(int var1, int var2) {
         return ☃;
      }

      protected alz a(alz var1) {
         if (this.b) {
            if (☃.c() == afi.r || ☃.c() == afi.s) {
               return afi.A.Q();
            }

            if (☃.c() == afi.e) {
               return afi.A.a(aji.a.a.a());
            }

            if (☃.c() == afi.f) {
               return afi.A.a(aji.a.c.a());
            }

            if (☃.c() == afi.ad) {
               return afi.bO.Q().a(aju.a, ☃.b(aju.a));
            }

            if (☃.c() == afi.aw) {
               return afi.bO.Q().a(aju.a, ☃.b(aju.a));
            }

            if (☃.c() == afi.n) {
               return afi.A.Q();
            }
         }

         return ☃;
      }

      @Override
      protected void a(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
         alz ☃ = this.a(☃);
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }

      @Override
      protected void a(adm var1, aqe var2, int var3, int var4, int var5, int var6, int var7, int var8, alz var9, alz var10, boolean var11) {
         alz ☃ = this.a(☃);
         alz ☃x = this.a(☃);
         super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃x, ☃);
      }

      @Override
      protected void b(adm var1, alz var2, int var3, int var4, int var5, aqe var6) {
         alz ☃ = this.a(☃);
         super.b(☃, ☃, ☃, ☃, ☃, ☃);
      }

      protected void a(boolean var1) {
         this.b = ☃;
      }
   }

   public abstract static class o extends aqw.n {
      public o() {
      }

      protected o(aqw.k var1, int var2) {
         super(☃, ☃);
      }
   }

   public static class p extends aqw.n {
      public p() {
      }

      public p(aqw.k var1, int var2, Random var3, int var4, int var5) {
         super(☃, ☃);
         this.m = cq.c.a.a(☃);
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(☃, 64, ☃, ☃ + 6 - 1, 78, ☃ + 6 - 1);
               break;
            default:
               this.l = new aqe(☃, 64, ☃, ☃ + 6 - 1, 78, ☃ + 6 - 1);
         }
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         aqw.e((aqw.k)☃, ☃, ☃, this.l.a - 1, this.l.e - 4, this.l.c + 1, cq.e, this.d());
         aqw.e((aqw.k)☃, ☃, ☃, this.l.d + 1, this.l.e - 4, this.l.c + 1, cq.f, this.d());
         aqw.e((aqw.k)☃, ☃, ☃, this.l.a + 1, this.l.e - 4, this.l.c - 1, cq.c, this.d());
         aqw.e((aqw.k)☃, ☃, ☃, this.l.a + 1, this.l.e - 4, this.l.f + 1, cq.d, this.d());
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.h < 0) {
            this.h = this.b(☃, ☃);
            if (this.h < 0) {
               return true;
            }

            this.l.a(0, this.h - this.l.e + 3, 0);
         }

         this.a(☃, ☃, 1, 0, 1, 4, 12, 4, afi.e.Q(), afi.i.Q(), false);
         this.a(☃, afi.a.Q(), 2, 12, 2, ☃);
         this.a(☃, afi.a.Q(), 3, 12, 2, ☃);
         this.a(☃, afi.a.Q(), 2, 12, 3, ☃);
         this.a(☃, afi.a.Q(), 3, 12, 3, ☃);
         this.a(☃, afi.aO.Q(), 1, 13, 1, ☃);
         this.a(☃, afi.aO.Q(), 1, 14, 1, ☃);
         this.a(☃, afi.aO.Q(), 4, 13, 1, ☃);
         this.a(☃, afi.aO.Q(), 4, 14, 1, ☃);
         this.a(☃, afi.aO.Q(), 1, 13, 4, ☃);
         this.a(☃, afi.aO.Q(), 1, 14, 4, ☃);
         this.a(☃, afi.aO.Q(), 4, 13, 4, ☃);
         this.a(☃, afi.aO.Q(), 4, 14, 4, ☃);
         this.a(☃, ☃, 1, 15, 1, 4, 15, 4, afi.e.Q(), afi.e.Q(), false);

         for (int ☃ = 0; ☃ <= 5; ☃++) {
            for (int ☃x = 0; ☃x <= 5; ☃x++) {
               if (☃x == 0 || ☃x == 5 || ☃ == 0 || ☃ == 5) {
                  this.a(☃, afi.n.Q(), ☃x, 11, ☃, ☃);
                  this.b(☃, ☃x, 12, ☃, ☃);
               }
            }
         }

         return true;
      }
   }
}
