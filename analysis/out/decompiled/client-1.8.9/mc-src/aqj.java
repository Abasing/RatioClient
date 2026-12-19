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
      Class<? extends aqj.m> ☃ = ☃.a;
      aqj.m ☃x = null;
      if (☃ == aqj.c.class) {
         ☃x = aqj.c.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.a.class) {
         ☃x = aqj.a.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.o.class) {
         ☃x = aqj.o.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.p.class) {
         ☃x = aqj.p.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.l.class) {
         ☃x = aqj.l.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.f.class) {
         ☃x = aqj.f.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.i.class) {
         ☃x = aqj.i.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.j.class) {
         ☃x = aqj.j.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.h.class) {
         ☃x = aqj.h.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.d.class) {
         ☃x = aqj.d.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.e.class) {
         ☃x = aqj.e.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.g.class) {
         ☃x = aqj.g.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqj.k.class) {
         ☃x = aqj.k.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }

      return ☃x;
   }

   public static class a extends aqj.m {
      public a() {
      }

      public a(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      protected a(Random var1, int var2, int var3) {
         super(0);
         this.m = cq.c.a.a(☃);
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(☃, 64, ☃, ☃ + 19 - 1, 73, ☃ + 19 - 1);
               break;
            default:
               this.l = new aqe(☃, 64, ☃, ☃ + 19 - 1, 73, ☃ + 19 - 1);
         }
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 8, 3, false);
         this.b((aqj.q)☃, ☃, ☃, 3, 8, false);
         this.c((aqj.q)☃, ☃, ☃, 3, 8, false);
      }

      public static aqj.a a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -8, -3, 0, 19, 10, 19, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.a(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 7, 3, 0, 11, 4, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 3, 7, 18, 4, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 8, 5, 0, 10, 7, 18, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 5, 8, 18, 7, 10, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 7, 5, 0, 7, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 7, 5, 11, 7, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 11, 5, 0, 11, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 11, 5, 11, 11, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 5, 7, 7, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 11, 5, 7, 18, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 5, 11, 7, 5, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 11, 5, 11, 18, 5, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 7, 2, 0, 11, 2, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 7, 2, 13, 11, 2, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 7, 0, 0, 11, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 7, 0, 15, 11, 1, 18, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 7; ☃ <= 11; ☃++) {
            for (int ☃x = 0; ☃x <= 2; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
               this.b(☃, afi.by.Q(), ☃, -1, 18 - ☃x, ☃);
            }
         }

         this.a(☃, ☃, 0, 2, 7, 5, 2, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 13, 2, 7, 18, 2, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 0, 7, 3, 1, 11, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 15, 0, 7, 18, 1, 11, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 0; ☃ <= 2; ☃++) {
            for (int ☃x = 7; ☃x <= 11; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
               this.b(☃, afi.by.Q(), 18 - ☃, -1, ☃x, ☃);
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
         super(☃);
         this.m = ☃;
         this.l = ☃;
         this.b = ☃.nextInt();
      }

      public static aqj.b a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -3, 0, 5, 10, 8, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.b(☃, ☃, ☃, ☃) : null;
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.b = ☃.f("Seed");
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Seed", this.b);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         Random ☃ = new Random(this.b);

         for (int ☃x = 0; ☃x <= 4; ☃x++) {
            for (int ☃xx = 3; ☃xx <= 4; ☃xx++) {
               int ☃xxx = ☃.nextInt(8);
               this.a(☃, ☃, ☃x, ☃xx, 0, ☃x, ☃xx, ☃xxx, afi.by.Q(), afi.by.Q(), false);
            }
         }

         int ☃x = ☃.nextInt(8);
         this.a(☃, ☃, 0, 5, 0, 0, 5, ☃x, afi.by.Q(), afi.by.Q(), false);
         ☃x = ☃.nextInt(8);
         this.a(☃, ☃, 4, 5, 0, 4, 5, ☃x, afi.by.Q(), afi.by.Q(), false);

         for (int ☃xx = 0; ☃xx <= 4; ☃xx++) {
            int ☃xxx = ☃.nextInt(5);
            this.a(☃, ☃, ☃xx, 2, 0, ☃xx, 2, ☃xxx, afi.by.Q(), afi.by.Q(), false);
         }

         for (int ☃xx = 0; ☃xx <= 4; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx <= 1; ☃xxx++) {
               int ☃xxxx = ☃.nextInt(3);
               this.a(☃, ☃, ☃xx, ☃xxx, 0, ☃xx, ☃xxx, ☃xxxx, afi.by.Q(), afi.by.Q(), false);
            }
         }

         return true;
      }
   }

   public static class c extends aqj.m {
      public c() {
      }

      public c(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 1, 3, false);
      }

      public static aqj.c a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -3, 0, 5, 10, 19, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.c(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 3, 0, 4, 4, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 5, 0, 3, 7, 18, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 5, 0, 0, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 5, 0, 4, 5, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 4, 2, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 13, 4, 2, 18, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 0, 0, 4, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 0, 15, 4, 1, 18, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 0; ☃ <= 4; ☃++) {
            for (int ☃x = 0; ☃x <= 2; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
               this.b(☃, afi.by.Q(), ☃, -1, 18 - ☃x, ☃);
            }
         }

         this.a(☃, ☃, 0, 1, 1, 0, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 3, 4, 0, 4, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 3, 14, 0, 4, 14, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 1, 17, 0, 4, 17, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 1, 1, 4, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 3, 4, 4, 4, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 3, 14, 4, 4, 14, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 1, 17, 4, 4, 17, afi.bz.Q(), afi.bz.Q(), false);
         return true;
      }
   }

   public static class d extends aqj.m {
      public d() {
      }

      public d(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 1, 0, true);
      }

      public static aqj.d a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -7, 0, 5, 14, 10, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.d(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         int ☃ = this.a(afi.bA, 2);

         for (int ☃x = 0; ☃x <= 9; ☃x++) {
            int ☃xx = Math.max(1, 7 - ☃x);
            int ☃xxx = Math.min(Math.max(☃xx + 5, 14 - ☃x), 13);
            int ☃xxxx = ☃x;
            this.a(☃, ☃, 0, 0, ☃x, 4, ☃xx, ☃x, afi.by.Q(), afi.by.Q(), false);
            this.a(☃, ☃, 1, ☃xx + 1, ☃x, 3, ☃xxx - 1, ☃x, afi.a.Q(), afi.a.Q(), false);
            if (☃x <= 6) {
               this.a(☃, afi.bA.a(☃), 1, ☃xx + 1, ☃x, ☃);
               this.a(☃, afi.bA.a(☃), 2, ☃xx + 1, ☃x, ☃);
               this.a(☃, afi.bA.a(☃), 3, ☃xx + 1, ☃x, ☃);
            }

            this.a(☃, ☃, 0, ☃xxx, ☃x, 4, ☃xxx, ☃x, afi.by.Q(), afi.by.Q(), false);
            this.a(☃, ☃, 0, ☃xx + 1, ☃x, 0, ☃xxx - 1, ☃x, afi.by.Q(), afi.by.Q(), false);
            this.a(☃, ☃, 4, ☃xx + 1, ☃x, 4, ☃xxx - 1, ☃x, afi.by.Q(), afi.by.Q(), false);
            if ((☃x & 1) == 0) {
               this.a(☃, ☃, 0, ☃xx + 2, ☃x, 0, ☃xx + 3, ☃x, afi.bz.Q(), afi.bz.Q(), false);
               this.a(☃, ☃, 4, ☃xx + 2, ☃x, 4, ☃xx + 3, ☃x, afi.bz.Q(), afi.bz.Q(), false);
            }

            for (int ☃xxxxx = 0; ☃xxxxx <= 4; ☃xxxxx++) {
               this.b(☃, afi.by.Q(), ☃xxxxx, -1, ☃xxxx, ☃);
            }
         }

         return true;
      }
   }

   public static class e extends aqj.m {
      public e() {
      }

      public e(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int ☃ = 1;
         if (this.m == cq.e || this.m == cq.c) {
            ☃ = 5;
         }

         this.b((aqj.q)☃, ☃, ☃, 0, ☃, ☃.nextInt(8) > 0);
         this.c((aqj.q)☃, ☃, ☃, 0, ☃, ☃.nextInt(8) > 0);
      }

      public static aqj.e a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -3, 0, 0, 9, 7, 9, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.e(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 8, 1, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 8, 5, 8, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 6, 0, 8, 6, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 2, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 2, 0, 8, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 3, 0, 1, 4, 0, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 7, 3, 0, 7, 4, 0, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 2, 4, 8, 2, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 1, 4, 2, 2, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 6, 1, 4, 7, 2, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 3, 8, 8, 3, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 3, 6, 0, 3, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 8, 3, 6, 8, 3, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 3, 4, 0, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 8, 3, 4, 8, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 3, 5, 2, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 3, 5, 7, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 4, 5, 1, 5, 5, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 7, 4, 5, 7, 5, 5, afi.bz.Q(), afi.bz.Q(), false);

         for (int ☃ = 0; ☃ <= 5; ☃++) {
            for (int ☃x = 0; ☃x <= 8; ☃x++) {
               this.b(☃, afi.by.Q(), ☃x, -1, ☃, ☃);
            }
         }

         return true;
      }
   }

   public static class f extends aqj.m {
      public f() {
      }

      public f(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 5, 3, true);
      }

      public static aqj.f a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -5, -3, 0, 13, 14, 13, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.f(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 3, 0, 12, 4, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 5, 0, 12, 13, 12, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 5, 0, 1, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 11, 5, 0, 12, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 11, 4, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 8, 5, 11, 10, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 9, 11, 7, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 0, 4, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 8, 5, 0, 10, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 9, 0, 7, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 11, 2, 10, 12, 10, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 8, 0, 7, 8, 0, afi.bz.Q(), afi.bz.Q(), false);

         for (int ☃ = 1; ☃ <= 11; ☃ += 2) {
            this.a(☃, ☃, ☃, 10, 0, ☃, 11, 0, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, ☃, 10, 12, ☃, 11, 12, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, 0, 10, ☃, 0, 11, ☃, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, 12, 10, ☃, 12, 11, ☃, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, afi.by.Q(), ☃, 13, 0, ☃);
            this.a(☃, afi.by.Q(), ☃, 13, 12, ☃);
            this.a(☃, afi.by.Q(), 0, 13, ☃, ☃);
            this.a(☃, afi.by.Q(), 12, 13, ☃, ☃);
            this.a(☃, afi.bz.Q(), ☃ + 1, 13, 0, ☃);
            this.a(☃, afi.bz.Q(), ☃ + 1, 13, 12, ☃);
            this.a(☃, afi.bz.Q(), 0, 13, ☃ + 1, ☃);
            this.a(☃, afi.bz.Q(), 12, 13, ☃ + 1, ☃);
         }

         this.a(☃, afi.bz.Q(), 0, 13, 0, ☃);
         this.a(☃, afi.bz.Q(), 0, 13, 12, ☃);
         this.a(☃, afi.bz.Q(), 0, 13, 0, ☃);
         this.a(☃, afi.bz.Q(), 12, 13, 0, ☃);

         for (int ☃ = 3; ☃ <= 9; ☃ += 2) {
            this.a(☃, ☃, 1, 7, ☃, 1, 8, ☃, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, 11, 7, ☃, 11, 8, ☃, afi.bz.Q(), afi.bz.Q(), false);
         }

         this.a(☃, ☃, 4, 2, 0, 8, 2, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 4, 12, 2, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 0, 0, 8, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 0, 9, 8, 1, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 0, 4, 3, 1, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 9, 0, 4, 12, 1, 8, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 4; ☃ <= 8; ☃++) {
            for (int ☃x = 0; ☃x <= 2; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
               this.b(☃, afi.by.Q(), ☃, -1, 12 - ☃x, ☃);
            }
         }

         for (int ☃ = 0; ☃ <= 2; ☃++) {
            for (int ☃x = 4; ☃x <= 8; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
               this.b(☃, afi.by.Q(), 12 - ☃, -1, ☃x, ☃);
            }
         }

         this.a(☃, ☃, 5, 5, 5, 7, 5, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 1, 6, 6, 4, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, afi.by.Q(), 6, 0, 6, ☃);
         this.a(☃, afi.k.Q(), 6, 5, 6, ☃);
         cj ☃ = new cj(this.a(6, 6), this.d(5), this.b(6, 6));
         if (☃.b(☃)) {
            ☃.a(afi.k, ☃, ☃);
         }

         return true;
      }
   }

   public static class g extends aqj.m {
      public g() {
      }

      public g(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 1, 0, true);
         this.b((aqj.q)☃, ☃, ☃, 0, 1, true);
         this.c((aqj.q)☃, ☃, ☃, 0, 1, true);
      }

      public static aqj.g a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, 0, 0, 5, 7, 5, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.g(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 0, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 2, 0, 4, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 4, 0, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 2, 4, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 0; ☃ <= 4; ☃++) {
            for (int ☃x = 0; ☃x <= 4; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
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
         super(☃);
         this.m = ☃;
         this.l = ☃;
         this.b = ☃.nextInt(3) == 0;
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.b = ☃.n("Chest");
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Chest", this.b);
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.b((aqj.q)☃, ☃, ☃, 0, 1, true);
      }

      public static aqj.h a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, 0, 0, 5, 7, 5, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.h(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 4, 2, 0, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 3, 1, 4, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 3, 3, 4, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 0, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 4, 3, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 3, 4, 1, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 3, 3, 4, 3, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         if (this.b && ☃.b(new cj(this.a(3, 3), this.d(2), this.b(3, 3)))) {
            this.b = false;
            this.a(☃, ☃, ☃, 3, 2, 3, a, 2 + ☃.nextInt(4));
         }

         this.a(☃, ☃, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 0; ☃ <= 4; ☃++) {
            for (int ☃x = 0; ☃x <= 4; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
            }
         }

         return true;
      }
   }

   public static class i extends aqj.m {
      public i() {
      }

      public i(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 1, 0, true);
      }

      public static aqj.i a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, 0, 0, 5, 7, 5, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.i(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 0, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 2, 0, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 3, 1, 0, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 3, 3, 0, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 3, 1, 4, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 3, 3, 4, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 0; ☃ <= 4; ☃++) {
            for (int ☃x = 0; ☃x <= 4; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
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
         super(☃);
         this.m = ☃;
         this.l = ☃;
         this.b = ☃.nextInt(3) == 0;
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.b = ☃.n("Chest");
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Chest", this.b);
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.c((aqj.q)☃, ☃, ☃, 0, 1, true);
      }

      public static aqj.j a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, 0, 0, 5, 7, 5, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.j(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 4, 1, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 4, 5, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 0, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 3, 1, 0, 4, 1, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 3, 3, 0, 4, 3, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 4, 2, 0, 4, 5, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 2, 4, 4, 5, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 3, 4, 1, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 3, 3, 4, 3, 4, 4, afi.bz.Q(), afi.by.Q(), false);
         if (this.b && ☃.b(new cj(this.a(1, 3), this.d(2), this.b(1, 3)))) {
            this.b = false;
            this.a(☃, ☃, ☃, 1, 2, 3, a, 2 + ☃.nextInt(4));
         }

         this.a(☃, ☃, 0, 6, 0, 4, 6, 4, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 0; ☃ <= 4; ☃++) {
            for (int ☃x = 0; ☃x <= 4; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
            }
         }

         return true;
      }
   }

   public static class k extends aqj.m {
      public k() {
      }

      public k(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 5, 3, true);
         this.a((aqj.q)☃, ☃, ☃, 5, 11, true);
      }

      public static aqj.k a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -5, -3, 0, 13, 14, 13, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.k(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 3, 0, 12, 4, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 5, 0, 12, 13, 12, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 5, 0, 1, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 11, 5, 0, 12, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 11, 4, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 8, 5, 11, 10, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 9, 11, 7, 12, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 0, 4, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 8, 5, 0, 10, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 9, 0, 7, 12, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 11, 2, 10, 12, 10, afi.by.Q(), afi.by.Q(), false);

         for (int ☃ = 1; ☃ <= 11; ☃ += 2) {
            this.a(☃, ☃, ☃, 10, 0, ☃, 11, 0, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, ☃, 10, 12, ☃, 11, 12, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, 0, 10, ☃, 0, 11, ☃, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, 12, 10, ☃, 12, 11, ☃, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, afi.by.Q(), ☃, 13, 0, ☃);
            this.a(☃, afi.by.Q(), ☃, 13, 12, ☃);
            this.a(☃, afi.by.Q(), 0, 13, ☃, ☃);
            this.a(☃, afi.by.Q(), 12, 13, ☃, ☃);
            this.a(☃, afi.bz.Q(), ☃ + 1, 13, 0, ☃);
            this.a(☃, afi.bz.Q(), ☃ + 1, 13, 12, ☃);
            this.a(☃, afi.bz.Q(), 0, 13, ☃ + 1, ☃);
            this.a(☃, afi.bz.Q(), 12, 13, ☃ + 1, ☃);
         }

         this.a(☃, afi.bz.Q(), 0, 13, 0, ☃);
         this.a(☃, afi.bz.Q(), 0, 13, 12, ☃);
         this.a(☃, afi.bz.Q(), 0, 13, 0, ☃);
         this.a(☃, afi.bz.Q(), 12, 13, 0, ☃);

         for (int ☃ = 3; ☃ <= 9; ☃ += 2) {
            this.a(☃, ☃, 1, 7, ☃, 1, 8, ☃, afi.bz.Q(), afi.bz.Q(), false);
            this.a(☃, ☃, 11, 7, ☃, 11, 8, ☃, afi.bz.Q(), afi.bz.Q(), false);
         }

         int ☃ = this.a(afi.bA, 3);

         for (int ☃x = 0; ☃x <= 6; ☃x++) {
            int ☃xx = ☃x + 4;

            for (int ☃xxx = 5; ☃xxx <= 7; ☃xxx++) {
               this.a(☃, afi.bA.a(☃), ☃xxx, 5 + ☃x, ☃xx, ☃);
            }

            if (☃xx >= 5 && ☃xx <= 8) {
               this.a(☃, ☃, 5, 5, ☃xx, 7, ☃x + 4, ☃xx, afi.by.Q(), afi.by.Q(), false);
            } else if (☃xx >= 9 && ☃xx <= 10) {
               this.a(☃, ☃, 5, 8, ☃xx, 7, ☃x + 4, ☃xx, afi.by.Q(), afi.by.Q(), false);
            }

            if (☃x >= 1) {
               this.a(☃, ☃, 5, 6 + ☃x, ☃xx, 7, 9 + ☃x, ☃xx, afi.a.Q(), afi.a.Q(), false);
            }
         }

         for (int ☃x = 5; ☃x <= 7; ☃x++) {
            this.a(☃, afi.bA.a(☃), ☃x, 12, 11, ☃);
         }

         this.a(☃, ☃, 5, 6, 7, 5, 7, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 7, 6, 7, 7, 7, 7, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 5, 13, 12, 7, 13, 12, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 2, 5, 2, 3, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 9, 3, 5, 10, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 4, 2, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 9, 5, 2, 10, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 9, 5, 9, 10, 5, 10, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 10, 5, 4, 10, 5, 8, afi.by.Q(), afi.by.Q(), false);
         int ☃x = this.a(afi.bA, 0);
         int ☃xx = this.a(afi.bA, 1);
         this.a(☃, afi.bA.a(☃xx), 4, 5, 2, ☃);
         this.a(☃, afi.bA.a(☃xx), 4, 5, 3, ☃);
         this.a(☃, afi.bA.a(☃xx), 4, 5, 9, ☃);
         this.a(☃, afi.bA.a(☃xx), 4, 5, 10, ☃);
         this.a(☃, afi.bA.a(☃x), 8, 5, 2, ☃);
         this.a(☃, afi.bA.a(☃x), 8, 5, 3, ☃);
         this.a(☃, afi.bA.a(☃x), 8, 5, 9, ☃);
         this.a(☃, afi.bA.a(☃x), 8, 5, 10, ☃);
         this.a(☃, ☃, 3, 4, 4, 4, 4, 8, afi.aW.Q(), afi.aW.Q(), false);
         this.a(☃, ☃, 8, 4, 4, 9, 4, 8, afi.aW.Q(), afi.aW.Q(), false);
         this.a(☃, ☃, 3, 5, 4, 4, 5, 8, afi.bB.Q(), afi.bB.Q(), false);
         this.a(☃, ☃, 8, 5, 4, 9, 5, 8, afi.bB.Q(), afi.bB.Q(), false);
         this.a(☃, ☃, 4, 2, 0, 8, 2, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 4, 12, 2, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 0, 0, 8, 1, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 4, 0, 9, 8, 1, 12, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 0, 4, 3, 1, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 9, 0, 4, 12, 1, 8, afi.by.Q(), afi.by.Q(), false);

         for (int ☃xxx = 4; ☃xxx <= 8; ☃xxx++) {
            for (int ☃xxxx = 0; ☃xxxx <= 2; ☃xxxx++) {
               this.b(☃, afi.by.Q(), ☃xxx, -1, ☃xxxx, ☃);
               this.b(☃, afi.by.Q(), ☃xxx, -1, 12 - ☃xxxx, ☃);
            }
         }

         for (int ☃xxx = 0; ☃xxx <= 2; ☃xxx++) {
            for (int ☃xxxx = 4; ☃xxxx <= 8; ☃xxxx++) {
               this.b(☃, afi.by.Q(), ☃xxx, -1, ☃xxxx, ☃);
               this.b(☃, afi.by.Q(), 12 - ☃xxx, -1, ☃xxxx, ☃);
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
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.b = ☃.n("Mob");
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Mob", this.b);
      }

      public static aqj.l a(List<aqt> var0, Random var1, int var2, int var3, int var4, int var5, cq var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -2, 0, 0, 7, 8, 9, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.l(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 2, 0, 6, 7, 7, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 1, 0, 0, 5, 1, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 2, 1, 5, 2, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 3, 2, 5, 3, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 4, 3, 5, 4, 7, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 2, 0, 1, 4, 2, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 2, 0, 5, 4, 2, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 5, 2, 1, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 5, 2, 5, 5, 3, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 5, 3, 0, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 5, 3, 6, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 5, 8, 5, 5, 8, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, afi.bz.Q(), 1, 6, 3, ☃);
         this.a(☃, afi.bz.Q(), 5, 6, 3, ☃);
         this.a(☃, ☃, 0, 6, 3, 0, 6, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 6, 6, 3, 6, 6, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 1, 6, 8, 5, 7, 8, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 2, 8, 8, 4, 8, 8, afi.bz.Q(), afi.bz.Q(), false);
         if (!this.b) {
            cj ☃ = new cj(this.a(3, 5), this.d(5), this.b(3, 5));
            if (☃.b(☃)) {
               this.b = true;
               ☃.a(☃, afi.ac.Q(), 2);
               akw ☃x = ☃.s(☃);
               if (☃x instanceof all) {
                  ((all)☃x).b().a("Blaze");
               }
            }
         }

         for (int ☃ = 0; ☃ <= 6; ☃++) {
            for (int ☃x = 0; ☃x <= 6; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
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
         super(☃);
      }

      @Override
      protected void b(dn var1) {
      }

      @Override
      protected void a(dn var1) {
      }

      private int a(List<aqj.n> var1) {
         boolean ☃ = false;
         int ☃x = 0;

         for (aqj.n ☃xx : ☃) {
            if (☃xx.d > 0 && ☃xx.c < ☃xx.d) {
               ☃ = true;
            }

            ☃x += ☃xx.b;
         }

         return ☃ ? ☃x : -1;
      }

      private aqj.m a(aqj.q var1, List<aqj.n> var2, List<aqt> var3, Random var4, int var5, int var6, int var7, cq var8, int var9) {
         int ☃ = this.a(☃);
         boolean ☃x = ☃ > 0 && ☃ <= 30;
         int ☃xx = 0;

         while (☃xx < 5 && ☃x) {
            ☃xx++;
            int ☃xxx = ☃.nextInt(☃);

            for (aqj.n ☃xxxx : ☃) {
               ☃xxx -= ☃xxxx.b;
               if (☃xxx < 0) {
                  if (!☃xxxx.a(☃) || ☃xxxx == ☃.b && !☃xxxx.e) {
                     break;
                  }

                  aqj.m ☃xxxxx = aqj.b(☃xxxx, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
                  if (☃xxxxx != null) {
                     ☃xxxx.c++;
                     ☃.b = ☃xxxx;
                     if (!☃xxxx.a()) {
                        ☃.remove(☃xxxx);
                     }

                     return ☃xxxxx;
                  }
               }
            }
         }

         return aqj.b.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }

      private aqt a(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, int var6, cq var7, int var8, boolean var9) {
         if (Math.abs(☃ - ☃.c().a) <= 112 && Math.abs(☃ - ☃.c().c) <= 112) {
            List<aqj.n> ☃ = ☃.c;
            if (☃) {
               ☃ = ☃.d;
            }

            aqt ☃x = this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃ + 1);
            if (☃x != null) {
               ☃.add(☃x);
               ☃.e.add(☃x);
            }

            return ☃x;
         } else {
            return aqj.b.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
         }
      }

      protected aqt a(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, boolean var6) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return this.a(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, this.m, this.d(), ☃);
               case d:
                  return this.a(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, this.m, this.d(), ☃);
               case e:
                  return this.a(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, this.m, this.d(), ☃);
               case f:
                  return this.a(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, this.m, this.d(), ☃);
            }
         }

         return null;
      }

      protected aqt b(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, boolean var6) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return this.a(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, cq.e, this.d(), ☃);
               case d:
                  return this.a(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, cq.e, this.d(), ☃);
               case e:
                  return this.a(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, cq.c, this.d(), ☃);
               case f:
                  return this.a(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, cq.c, this.d(), ☃);
            }
         }

         return null;
      }

      protected aqt c(aqj.q var1, List<aqt> var2, Random var3, int var4, int var5, boolean var6) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return this.a(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, cq.f, this.d(), ☃);
               case d:
                  return this.a(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, cq.f, this.d(), ☃);
               case e:
                  return this.a(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, cq.d, this.d(), ☃);
               case f:
                  return this.a(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, cq.d, this.d(), ☃);
            }
         }

         return null;
      }

      protected static boolean a(aqe var0) {
         return ☃ != null && ☃.b > 10;
      }
   }

   static class n {
      public Class<? extends aqj.m> a;
      public final int b;
      public int c;
      public int d;
      public boolean e;

      public n(Class<? extends aqj.m> var1, int var2, int var3, boolean var4) {
         this.a = ☃;
         this.b = ☃;
         this.d = ☃;
         this.e = ☃;
      }

      public n(Class<? extends aqj.m> var1, int var2, int var3) {
         this(☃, ☃, ☃, false);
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
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqj.q)☃, ☃, ☃, 2, 0, false);
         this.b((aqj.q)☃, ☃, ☃, 0, 2, false);
         this.c((aqj.q)☃, ☃, ☃, 0, 2, false);
      }

      public static aqj.o a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -2, 0, 0, 7, 9, 7, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.o(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 6, 1, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 6, 7, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 1, 6, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 6, 1, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 2, 0, 6, 6, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 2, 6, 6, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 0, 6, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 5, 0, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 2, 0, 6, 6, 1, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 2, 5, 6, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 6, 0, 4, 6, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 0, 4, 5, 0, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 2, 6, 6, 4, 6, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 6, 4, 5, 6, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 0, 6, 2, 0, 6, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 5, 2, 0, 5, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 6, 6, 2, 6, 6, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 5, 2, 6, 5, 4, afi.bz.Q(), afi.bz.Q(), false);

         for (int ☃ = 0; ☃ <= 6; ☃++) {
            for (int ☃x = 0; ☃x <= 6; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
            }
         }

         return true;
      }
   }

   public static class p extends aqj.m {
      public p() {
      }

      public p(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.c((aqj.q)☃, ☃, ☃, 6, 2, false);
      }

      public static aqj.p a(List<aqt> var0, Random var1, int var2, int var3, int var4, int var5, cq var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -2, 0, 0, 7, 11, 7, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqj.p(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 6, 1, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 6, 10, 6, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 0, 2, 0, 1, 8, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 5, 2, 0, 6, 8, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 2, 1, 0, 8, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 2, 1, 6, 8, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 2, 6, 5, 8, 6, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 0, 3, 2, 0, 5, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 6, 3, 2, 6, 5, 2, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, ☃, 6, 3, 4, 6, 5, 4, afi.bz.Q(), afi.bz.Q(), false);
         this.a(☃, afi.by.Q(), 5, 2, 5, ☃);
         this.a(☃, ☃, 4, 2, 5, 4, 3, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 3, 2, 5, 3, 4, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 2, 5, 2, 5, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 2, 5, 1, 6, 5, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 1, 7, 1, 5, 7, 4, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 6, 8, 2, 6, 8, 4, afi.a.Q(), afi.a.Q(), false);
         this.a(☃, ☃, 2, 6, 0, 4, 8, 0, afi.by.Q(), afi.by.Q(), false);
         this.a(☃, ☃, 2, 5, 0, 4, 5, 0, afi.bz.Q(), afi.bz.Q(), false);

         for (int ☃ = 0; ☃ <= 6; ☃++) {
            for (int ☃x = 0; ☃x <= 6; ☃x++) {
               this.b(☃, afi.by.Q(), ☃, -1, ☃x, ☃);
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
         super(☃, ☃, ☃);
         this.c = Lists.newArrayList();

         for (aqj.n ☃ : aqj.a) {
            ☃.c = 0;
            this.c.add(☃);
         }

         this.d = Lists.newArrayList();

         for (aqj.n ☃ : aqj.b) {
            ☃.c = 0;
            this.d.add(☃);
         }
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
      }
   }
}
