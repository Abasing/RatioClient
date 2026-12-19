import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class aqp {
   private static final aqp.f[] b = new aqp.f[]{
      new aqp.f(aqp.n.class, 40, 0),
      new aqp.f(aqp.h.class, 5, 5),
      new aqp.f(aqp.d.class, 20, 0),
      new aqp.f(aqp.i.class, 20, 0),
      new aqp.f(aqp.j.class, 10, 6),
      new aqp.f(aqp.o.class, 5, 5),
      new aqp.f(aqp.l.class, 5, 5),
      new aqp.f(aqp.c.class, 5, 4),
      new aqp.f(aqp.a.class, 5, 4),
      new aqp.f(aqp.e.class, 10, 2) {
         @Override
         public boolean a(int var1) {
            return super.a(☃) && ☃ > 4;
         }
      },
      new aqp.f(aqp.g.class, 20, 1) {
         @Override
         public boolean a(int var1) {
            return super.a(☃) && ☃ > 5;
         }
      }
   };
   private static List<aqp.f> c;
   private static Class<? extends aqp.p> d;
   static int a;
   private static final aqp.k e = new aqp.k();

   public static void a() {
      aqr.a(aqp.a.class, "SHCC");
      aqr.a(aqp.b.class, "SHFC");
      aqr.a(aqp.c.class, "SH5C");
      aqr.a(aqp.d.class, "SHLT");
      aqr.a(aqp.e.class, "SHLi");
      aqr.a(aqp.g.class, "SHPR");
      aqr.a(aqp.h.class, "SHPH");
      aqr.a(aqp.i.class, "SHRT");
      aqr.a(aqp.j.class, "SHRC");
      aqr.a(aqp.l.class, "SHSD");
      aqr.a(aqp.m.class, "SHStart");
      aqr.a(aqp.n.class, "SHS");
      aqr.a(aqp.o.class, "SHSSD");
   }

   public static void b() {
      c = Lists.newArrayList();

      for (aqp.f ☃ : b) {
         ☃.c = 0;
         c.add(☃);
      }

      d = null;
   }

   private static boolean d() {
      boolean ☃ = false;
      a = 0;

      for (aqp.f ☃x : c) {
         if (☃x.d > 0 && ☃x.c < ☃x.d) {
            ☃ = true;
         }

         a = a + ☃x.b;
      }

      return ☃;
   }

   private static aqp.p a(Class<? extends aqp.p> var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      aqp.p ☃ = null;
      if (☃ == aqp.n.class) {
         ☃ = aqp.n.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.h.class) {
         ☃ = aqp.h.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.d.class) {
         ☃ = aqp.d.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.i.class) {
         ☃ = aqp.i.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.j.class) {
         ☃ = aqp.j.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.o.class) {
         ☃ = aqp.o.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.l.class) {
         ☃ = aqp.l.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.c.class) {
         ☃ = aqp.c.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.a.class) {
         ☃ = aqp.a.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.e.class) {
         ☃ = aqp.e.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      } else if (☃ == aqp.g.class) {
         ☃ = aqp.g.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }

      return ☃;
   }

   private static aqp.p b(aqp.m var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (!d()) {
         return null;
      } else {
         if (d != null) {
            aqp.p ☃ = a(d, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
            d = null;
            if (☃ != null) {
               return ☃;
            }
         }

         int ☃ = 0;

         while (☃ < 5) {
            ☃++;
            int ☃x = ☃.nextInt(a);

            for (aqp.f ☃xx : c) {
               ☃x -= ☃xx.b;
               if (☃x < 0) {
                  if (!☃xx.a(☃) || ☃xx == ☃.a) {
                     break;
                  }

                  aqp.p ☃xxx = a(☃xx.a, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
                  if (☃xxx != null) {
                     ☃xx.c++;
                     ☃.a = ☃xx;
                     if (!☃xx.a()) {
                        c.remove(☃xx);
                     }

                     return ☃xxx;
                  }
               }
            }
         }

         aqe ☃x = aqp.b.a(☃, ☃, ☃, ☃, ☃, ☃);
         return ☃x != null && ☃x.b > 1 ? new aqp.b(☃, ☃, ☃x, ☃) : null;
      }
   }

   private static aqt c(aqp.m var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (☃ > 50) {
         return null;
      } else if (Math.abs(☃ - ☃.c().a) <= 112 && Math.abs(☃ - ☃.c().c) <= 112) {
         aqt ☃ = b(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃ + 1);
         if (☃ != null) {
            ☃.add(☃);
            ☃.c.add(☃);
         }

         return ☃;
      } else {
         return null;
      }
   }

   public static class a extends aqp.p {
      private static final List<ob> a = Lists.newArrayList(
         new ob[]{
            new ob(zy.bu, 0, 1, 1, 10),
            new ob(zy.i, 0, 1, 3, 3),
            new ob(zy.j, 0, 1, 5, 10),
            new ob(zy.k, 0, 1, 3, 5),
            new ob(zy.aC, 0, 4, 9, 5),
            new ob(zy.P, 0, 1, 3, 15),
            new ob(zy.e, 0, 1, 3, 15),
            new ob(zy.b, 0, 1, 1, 5),
            new ob(zy.l, 0, 1, 1, 5),
            new ob(zy.Z, 0, 1, 1, 5),
            new ob(zy.Y, 0, 1, 1, 5),
            new ob(zy.aa, 0, 1, 1, 5),
            new ob(zy.ab, 0, 1, 1, 5),
            new ob(zy.ao, 0, 1, 1, 1),
            new ob(zy.aA, 0, 1, 1, 1),
            new ob(zy.ck, 0, 1, 1, 1),
            new ob(zy.cl, 0, 1, 1, 1),
            new ob(zy.cm, 0, 1, 1, 1)
         }
      );
      private boolean b;

      public a() {
      }

      public a(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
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
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)☃, ☃, ☃, 1, 1);
      }

      public static aqp.a a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -1, 0, 5, 5, 7, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.a(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 4, 4, 6, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 1, 1, 0);
            this.a(☃, ☃, ☃, aqp.p.a.a, 1, 1, 6);
            this.a(☃, ☃, 3, 1, 2, 3, 1, 4, afi.bf.Q(), afi.bf.Q(), false);
            this.a(☃, afi.U.a(akb.a.f.a()), 3, 1, 1, ☃);
            this.a(☃, afi.U.a(akb.a.f.a()), 3, 1, 5, ☃);
            this.a(☃, afi.U.a(akb.a.f.a()), 3, 2, 2, ☃);
            this.a(☃, afi.U.a(akb.a.f.a()), 3, 2, 4, ☃);

            for (int ☃ = 2; ☃ <= 4; ☃++) {
               this.a(☃, afi.U.a(akb.a.f.a()), 2, 1, ☃, ☃);
            }

            if (!this.b && ☃.b(new cj(this.a(3, 3), this.d(2), this.b(3, 3)))) {
               this.b = true;
               this.a(☃, ☃, ☃, 3, 2, 3, ob.a(a, zy.cd.b(☃)), 2 + ☃.nextInt(2));
            }

            return true;
         }
      }
   }

   public static class b extends aqp.p {
      private int a;

      public b() {
      }

      public b(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
         this.a = ☃ != cq.c && ☃ != cq.d ? ☃.c() : ☃.e();
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Steps", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.f("Steps");
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         int ☃ = 3;
         aqe ☃x = aqe.a(☃, ☃, ☃, -1, -1, 0, 5, 5, 4, ☃);
         aqt ☃xx = aqt.a(☃, ☃x);
         if (☃xx == null) {
            return null;
         } else {
            if (☃xx.c().b == ☃x.b) {
               for (int ☃xxx = 3; ☃xxx >= 1; ☃xxx--) {
                  ☃x = aqe.a(☃, ☃, ☃, -1, -1, 0, 5, 5, ☃xxx - 1, ☃);
                  if (!☃xx.c().a(☃x)) {
                     return aqe.a(☃, ☃, ☃, -1, -1, 0, 5, 5, ☃xxx, ☃);
                  }
               }
            }

            return null;
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            for (int ☃ = 0; ☃ < this.a; ☃++) {
               this.a(☃, afi.bf.Q(), 0, 0, ☃, ☃);
               this.a(☃, afi.bf.Q(), 1, 0, ☃, ☃);
               this.a(☃, afi.bf.Q(), 2, 0, ☃, ☃);
               this.a(☃, afi.bf.Q(), 3, 0, ☃, ☃);
               this.a(☃, afi.bf.Q(), 4, 0, ☃, ☃);

               for (int ☃x = 1; ☃x <= 3; ☃x++) {
                  this.a(☃, afi.bf.Q(), 0, ☃x, ☃, ☃);
                  this.a(☃, afi.a.Q(), 1, ☃x, ☃, ☃);
                  this.a(☃, afi.a.Q(), 2, ☃x, ☃, ☃);
                  this.a(☃, afi.a.Q(), 3, ☃x, ☃, ☃);
                  this.a(☃, afi.bf.Q(), 4, ☃x, ☃, ☃);
               }

               this.a(☃, afi.bf.Q(), 0, 4, ☃, ☃);
               this.a(☃, afi.bf.Q(), 1, 4, ☃, ☃);
               this.a(☃, afi.bf.Q(), 2, 4, ☃, ☃);
               this.a(☃, afi.bf.Q(), 3, 4, ☃, ☃);
               this.a(☃, afi.bf.Q(), 4, 4, ☃, ☃);
            }

            return true;
         }
      }
   }

   public static class c extends aqp.p {
      private boolean a;
      private boolean b;
      private boolean c;
      private boolean e;

      public c() {
      }

      public c(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
         this.a = ☃.nextBoolean();
         this.b = ☃.nextBoolean();
         this.c = ☃.nextBoolean();
         this.e = ☃.nextInt(3) > 0;
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("leftLow", this.a);
         ☃.a("leftHigh", this.b);
         ☃.a("rightLow", this.c);
         ☃.a("rightHigh", this.e);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.n("leftLow");
         this.b = ☃.n("leftHigh");
         this.c = ☃.n("rightLow");
         this.e = ☃.n("rightHigh");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int ☃ = 3;
         int ☃x = 5;
         if (this.m == cq.e || this.m == cq.c) {
            ☃ = 8 - ☃;
            ☃x = 8 - ☃x;
         }

         this.a((aqp.m)☃, ☃, ☃, 5, 1);
         if (this.a) {
            this.b((aqp.m)☃, ☃, ☃, ☃, 1);
         }

         if (this.b) {
            this.b((aqp.m)☃, ☃, ☃, ☃x, 7);
         }

         if (this.c) {
            this.c((aqp.m)☃, ☃, ☃, ☃, 1);
         }

         if (this.e) {
            this.c((aqp.m)☃, ☃, ☃, ☃x, 7);
         }
      }

      public static aqp.c a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -4, -3, 0, 10, 9, 11, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.c(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 9, 8, 10, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 4, 3, 0);
            if (this.a) {
               this.a(☃, ☃, 0, 3, 1, 0, 5, 3, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.c) {
               this.a(☃, ☃, 9, 3, 1, 9, 5, 3, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.b) {
               this.a(☃, ☃, 0, 5, 7, 0, 7, 9, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.e) {
               this.a(☃, ☃, 9, 5, 7, 9, 7, 9, afi.a.Q(), afi.a.Q(), false);
            }

            this.a(☃, ☃, 5, 1, 10, 7, 3, 10, afi.a.Q(), afi.a.Q(), false);
            this.a(☃, ☃, 1, 2, 1, 8, 2, 6, false, ☃, aqp.e);
            this.a(☃, ☃, 4, 1, 5, 4, 4, 9, false, ☃, aqp.e);
            this.a(☃, ☃, 8, 1, 5, 8, 4, 9, false, ☃, aqp.e);
            this.a(☃, ☃, 1, 4, 7, 3, 4, 9, false, ☃, aqp.e);
            this.a(☃, ☃, 1, 3, 5, 3, 3, 6, false, ☃, aqp.e);
            this.a(☃, ☃, 1, 3, 4, 3, 3, 4, afi.U.Q(), afi.U.Q(), false);
            this.a(☃, ☃, 1, 4, 6, 3, 4, 6, afi.U.Q(), afi.U.Q(), false);
            this.a(☃, ☃, 5, 1, 7, 7, 1, 8, false, ☃, aqp.e);
            this.a(☃, ☃, 5, 1, 9, 7, 1, 9, afi.U.Q(), afi.U.Q(), false);
            this.a(☃, ☃, 5, 2, 7, 7, 2, 7, afi.U.Q(), afi.U.Q(), false);
            this.a(☃, ☃, 4, 5, 7, 4, 5, 9, afi.U.Q(), afi.U.Q(), false);
            this.a(☃, ☃, 8, 5, 7, 8, 5, 9, afi.U.Q(), afi.U.Q(), false);
            this.a(☃, ☃, 5, 5, 7, 7, 5, 9, afi.T.Q(), afi.T.Q(), false);
            this.a(☃, afi.aa.Q(), 6, 5, 6, ☃);
            return true;
         }
      }
   }

   public static class d extends aqp.p {
      public d() {
      }

      public d(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (this.m != cq.c && this.m != cq.f) {
            this.c((aqp.m)☃, ☃, ☃, 1, 1);
         } else {
            this.b((aqp.m)☃, ☃, ☃, 1, 1);
         }
      }

      public static aqp.d a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -1, 0, 5, 5, 5, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.d(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 4, 4, 4, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 1, 1, 0);
            if (this.m != cq.c && this.m != cq.f) {
               this.a(☃, ☃, 4, 1, 1, 4, 3, 3, afi.a.Q(), afi.a.Q(), false);
            } else {
               this.a(☃, ☃, 0, 1, 1, 0, 3, 3, afi.a.Q(), afi.a.Q(), false);
            }

            return true;
         }
      }
   }

   public static class e extends aqp.p {
      private static final List<ob> a = Lists.newArrayList(
         new ob[]{new ob(zy.aL, 0, 1, 3, 20), new ob(zy.aK, 0, 2, 7, 20), new ob(zy.bV, 0, 1, 1, 1), new ob(zy.aQ, 0, 1, 1, 1)}
      );
      private boolean b;

      public e() {
      }

      public e(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
         this.b = ☃.d() > 6;
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Tall", this.b);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.b = ☃.n("Tall");
      }

      public static aqp.e a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -4, -1, 0, 14, 11, 15, ☃);
         if (!a(☃) || aqt.a(☃, ☃) != null) {
            ☃ = aqe.a(☃, ☃, ☃, -4, -1, 0, 14, 6, 15, ☃);
            if (!a(☃) || aqt.a(☃, ☃) != null) {
               return null;
            }
         }

         return new aqp.e(☃, ☃, ☃, ☃);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            int ☃ = 11;
            if (!this.b) {
               ☃ = 6;
            }

            this.a(☃, ☃, 0, 0, 0, 13, ☃ - 1, 14, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 4, 1, 0);
            this.a(☃, ☃, ☃, 0.07F, 2, 1, 1, 11, 4, 13, afi.G.Q(), afi.G.Q(), false);
            int ☃x = 1;
            int ☃xx = 12;

            for (int ☃xxx = 1; ☃xxx <= 13; ☃xxx++) {
               if ((☃xxx - 1) % 4 == 0) {
                  this.a(☃, ☃, 1, 1, ☃xxx, 1, 4, ☃xxx, afi.f.Q(), afi.f.Q(), false);
                  this.a(☃, ☃, 12, 1, ☃xxx, 12, 4, ☃xxx, afi.f.Q(), afi.f.Q(), false);
                  this.a(☃, afi.aa.Q(), 2, 3, ☃xxx, ☃);
                  this.a(☃, afi.aa.Q(), 11, 3, ☃xxx, ☃);
                  if (this.b) {
                     this.a(☃, ☃, 1, 6, ☃xxx, 1, 9, ☃xxx, afi.f.Q(), afi.f.Q(), false);
                     this.a(☃, ☃, 12, 6, ☃xxx, 12, 9, ☃xxx, afi.f.Q(), afi.f.Q(), false);
                  }
               } else {
                  this.a(☃, ☃, 1, 1, ☃xxx, 1, 4, ☃xxx, afi.X.Q(), afi.X.Q(), false);
                  this.a(☃, ☃, 12, 1, ☃xxx, 12, 4, ☃xxx, afi.X.Q(), afi.X.Q(), false);
                  if (this.b) {
                     this.a(☃, ☃, 1, 6, ☃xxx, 1, 9, ☃xxx, afi.X.Q(), afi.X.Q(), false);
                     this.a(☃, ☃, 12, 6, ☃xxx, 12, 9, ☃xxx, afi.X.Q(), afi.X.Q(), false);
                  }
               }
            }

            for (int ☃xxxx = 3; ☃xxxx < 12; ☃xxxx += 2) {
               this.a(☃, ☃, 3, 1, ☃xxxx, 4, 3, ☃xxxx, afi.X.Q(), afi.X.Q(), false);
               this.a(☃, ☃, 6, 1, ☃xxxx, 7, 3, ☃xxxx, afi.X.Q(), afi.X.Q(), false);
               this.a(☃, ☃, 9, 1, ☃xxxx, 10, 3, ☃xxxx, afi.X.Q(), afi.X.Q(), false);
            }

            if (this.b) {
               this.a(☃, ☃, 1, 5, 1, 3, 5, 13, afi.f.Q(), afi.f.Q(), false);
               this.a(☃, ☃, 10, 5, 1, 12, 5, 13, afi.f.Q(), afi.f.Q(), false);
               this.a(☃, ☃, 4, 5, 1, 9, 5, 2, afi.f.Q(), afi.f.Q(), false);
               this.a(☃, ☃, 4, 5, 12, 9, 5, 13, afi.f.Q(), afi.f.Q(), false);
               this.a(☃, afi.f.Q(), 9, 5, 11, ☃);
               this.a(☃, afi.f.Q(), 8, 5, 11, ☃);
               this.a(☃, afi.f.Q(), 9, 5, 10, ☃);
               this.a(☃, ☃, 3, 6, 2, 3, 6, 12, afi.aO.Q(), afi.aO.Q(), false);
               this.a(☃, ☃, 10, 6, 2, 10, 6, 10, afi.aO.Q(), afi.aO.Q(), false);
               this.a(☃, ☃, 4, 6, 2, 9, 6, 2, afi.aO.Q(), afi.aO.Q(), false);
               this.a(☃, ☃, 4, 6, 12, 8, 6, 12, afi.aO.Q(), afi.aO.Q(), false);
               this.a(☃, afi.aO.Q(), 9, 6, 11, ☃);
               this.a(☃, afi.aO.Q(), 8, 6, 11, ☃);
               this.a(☃, afi.aO.Q(), 9, 6, 10, ☃);
               int ☃xxxx = this.a(afi.au, 3);
               this.a(☃, afi.au.a(☃xxxx), 10, 1, 13, ☃);
               this.a(☃, afi.au.a(☃xxxx), 10, 2, 13, ☃);
               this.a(☃, afi.au.a(☃xxxx), 10, 3, 13, ☃);
               this.a(☃, afi.au.a(☃xxxx), 10, 4, 13, ☃);
               this.a(☃, afi.au.a(☃xxxx), 10, 5, 13, ☃);
               this.a(☃, afi.au.a(☃xxxx), 10, 6, 13, ☃);
               this.a(☃, afi.au.a(☃xxxx), 10, 7, 13, ☃);
               int ☃xxxxx = 7;
               int ☃xxxxxx = 7;
               this.a(☃, afi.aO.Q(), ☃xxxxx - 1, 9, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx, 9, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx - 1, 8, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx, 8, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx - 1, 7, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx, 7, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx - 2, 7, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx + 1, 7, ☃xxxxxx, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx - 1, 7, ☃xxxxxx - 1, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx - 1, 7, ☃xxxxxx + 1, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx, 7, ☃xxxxxx - 1, ☃);
               this.a(☃, afi.aO.Q(), ☃xxxxx, 7, ☃xxxxxx + 1, ☃);
               this.a(☃, afi.aa.Q(), ☃xxxxx - 2, 8, ☃xxxxxx, ☃);
               this.a(☃, afi.aa.Q(), ☃xxxxx + 1, 8, ☃xxxxxx, ☃);
               this.a(☃, afi.aa.Q(), ☃xxxxx - 1, 8, ☃xxxxxx - 1, ☃);
               this.a(☃, afi.aa.Q(), ☃xxxxx - 1, 8, ☃xxxxxx + 1, ☃);
               this.a(☃, afi.aa.Q(), ☃xxxxx, 8, ☃xxxxxx - 1, ☃);
               this.a(☃, afi.aa.Q(), ☃xxxxx, 8, ☃xxxxxx + 1, ☃);
            }

            this.a(☃, ☃, ☃, 3, 3, 5, ob.a(a, zy.cd.a(☃, 1, 5, 2)), 1 + ☃.nextInt(4));
            if (this.b) {
               this.a(☃, afi.a.Q(), 12, 9, 1, ☃);
               this.a(☃, ☃, ☃, 12, 8, 1, ob.a(a, zy.cd.a(☃, 1, 5, 2)), 1 + ☃.nextInt(4));
            }

            return true;
         }
      }
   }

   static class f {
      public Class<? extends aqp.p> a;
      public final int b;
      public int c;
      public int d;

      public f(Class<? extends aqp.p> var1, int var2, int var3) {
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

   public static class g extends aqp.p {
      private boolean a;

      public g() {
      }

      public g(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.l = ☃;
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Mob", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.n("Mob");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (☃ != null) {
            ((aqp.m)☃).b = this;
         }
      }

      public static aqp.g a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -4, -1, 0, 11, 8, 16, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.g(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(☃, ☃, 0, 0, 0, 10, 7, 15, false, ☃, aqp.e);
         this.a(☃, ☃, ☃, aqp.p.a.c, 4, 1, 0);
         int ☃ = 6;
         this.a(☃, ☃, 1, ☃, 1, 1, ☃, 14, false, ☃, aqp.e);
         this.a(☃, ☃, 9, ☃, 1, 9, ☃, 14, false, ☃, aqp.e);
         this.a(☃, ☃, 2, ☃, 1, 8, ☃, 2, false, ☃, aqp.e);
         this.a(☃, ☃, 2, ☃, 14, 8, ☃, 14, false, ☃, aqp.e);
         this.a(☃, ☃, 1, 1, 1, 2, 1, 4, false, ☃, aqp.e);
         this.a(☃, ☃, 8, 1, 1, 9, 1, 4, false, ☃, aqp.e);
         this.a(☃, ☃, 1, 1, 1, 1, 1, 3, afi.k.Q(), afi.k.Q(), false);
         this.a(☃, ☃, 9, 1, 1, 9, 1, 3, afi.k.Q(), afi.k.Q(), false);
         this.a(☃, ☃, 3, 1, 8, 7, 1, 12, false, ☃, aqp.e);
         this.a(☃, ☃, 4, 1, 9, 6, 1, 11, afi.k.Q(), afi.k.Q(), false);

         for (int ☃x = 3; ☃x < 14; ☃x += 2) {
            this.a(☃, ☃, 0, 3, ☃x, 0, 4, ☃x, afi.bi.Q(), afi.bi.Q(), false);
            this.a(☃, ☃, 10, 3, ☃x, 10, 4, ☃x, afi.bi.Q(), afi.bi.Q(), false);
         }

         for (int ☃x = 2; ☃x < 9; ☃x += 2) {
            this.a(☃, ☃, ☃x, 3, 15, ☃x, 4, 15, afi.bi.Q(), afi.bi.Q(), false);
         }

         int ☃x = this.a(afi.bv, 3);
         this.a(☃, ☃, 4, 1, 5, 6, 1, 7, false, ☃, aqp.e);
         this.a(☃, ☃, 4, 2, 6, 6, 2, 7, false, ☃, aqp.e);
         this.a(☃, ☃, 4, 3, 7, 6, 3, 7, false, ☃, aqp.e);

         for (int ☃xx = 4; ☃xx <= 6; ☃xx++) {
            this.a(☃, afi.bv.a(☃x), ☃xx, 1, 4, ☃);
            this.a(☃, afi.bv.a(☃x), ☃xx, 2, 5, ☃);
            this.a(☃, afi.bv.a(☃x), ☃xx, 3, 6, ☃);
         }

         int ☃xx = cq.c.b();
         int ☃xxx = cq.d.b();
         int ☃xxxx = cq.f.b();
         int ☃xxxxx = cq.e.b();
         if (this.m != null) {
            switch (this.m) {
               case d:
                  ☃xx = cq.d.b();
                  ☃xxx = cq.c.b();
                  break;
               case e:
                  ☃xx = cq.e.b();
                  ☃xxx = cq.f.b();
                  ☃xxxx = cq.d.b();
                  ☃xxxxx = cq.c.b();
                  break;
               case f:
                  ☃xx = cq.f.b();
                  ☃xxx = cq.e.b();
                  ☃xxxx = cq.d.b();
                  ☃xxxxx = cq.c.b();
            }
         }

         this.a(☃, afi.bG.a(☃xx).a(ago.b, ☃.nextFloat() > 0.9F), 4, 3, 8, ☃);
         this.a(☃, afi.bG.a(☃xx).a(ago.b, ☃.nextFloat() > 0.9F), 5, 3, 8, ☃);
         this.a(☃, afi.bG.a(☃xx).a(ago.b, ☃.nextFloat() > 0.9F), 6, 3, 8, ☃);
         this.a(☃, afi.bG.a(☃xxx).a(ago.b, ☃.nextFloat() > 0.9F), 4, 3, 12, ☃);
         this.a(☃, afi.bG.a(☃xxx).a(ago.b, ☃.nextFloat() > 0.9F), 5, 3, 12, ☃);
         this.a(☃, afi.bG.a(☃xxx).a(ago.b, ☃.nextFloat() > 0.9F), 6, 3, 12, ☃);
         this.a(☃, afi.bG.a(☃xxxx).a(ago.b, ☃.nextFloat() > 0.9F), 3, 3, 9, ☃);
         this.a(☃, afi.bG.a(☃xxxx).a(ago.b, ☃.nextFloat() > 0.9F), 3, 3, 10, ☃);
         this.a(☃, afi.bG.a(☃xxxx).a(ago.b, ☃.nextFloat() > 0.9F), 3, 3, 11, ☃);
         this.a(☃, afi.bG.a(☃xxxxx).a(ago.b, ☃.nextFloat() > 0.9F), 7, 3, 9, ☃);
         this.a(☃, afi.bG.a(☃xxxxx).a(ago.b, ☃.nextFloat() > 0.9F), 7, 3, 10, ☃);
         this.a(☃, afi.bG.a(☃xxxxx).a(ago.b, ☃.nextFloat() > 0.9F), 7, 3, 11, ☃);
         if (!this.a) {
            ☃ = this.d(3);
            cj ☃xxxxxx = new cj(this.a(5, 6), ☃, this.b(5, 6));
            if (☃.b(☃xxxxxx)) {
               this.a = true;
               ☃.a(☃xxxxxx, afi.ac.Q(), 2);
               akw ☃xxxxxxx = ☃.s(☃xxxxxx);
               if (☃xxxxxxx instanceof all) {
                  ((all)☃xxxxxxx).b().a("Silverfish");
               }
            }
         }

         return true;
      }
   }

   public static class h extends aqp.p {
      public h() {
      }

      public h(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)☃, ☃, ☃, 1, 1);
      }

      public static aqp.h a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -1, 0, 9, 5, 11, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.h(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 8, 4, 10, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 1, 1, 0);
            this.a(☃, ☃, 1, 1, 10, 3, 3, 10, afi.a.Q(), afi.a.Q(), false);
            this.a(☃, ☃, 4, 1, 1, 4, 3, 1, false, ☃, aqp.e);
            this.a(☃, ☃, 4, 1, 3, 4, 3, 3, false, ☃, aqp.e);
            this.a(☃, ☃, 4, 1, 7, 4, 3, 7, false, ☃, aqp.e);
            this.a(☃, ☃, 4, 1, 9, 4, 3, 9, false, ☃, aqp.e);
            this.a(☃, ☃, 4, 1, 4, 4, 3, 6, afi.bi.Q(), afi.bi.Q(), false);
            this.a(☃, ☃, 5, 1, 5, 7, 3, 5, afi.bi.Q(), afi.bi.Q(), false);
            this.a(☃, afi.bi.Q(), 4, 3, 2, ☃);
            this.a(☃, afi.bi.Q(), 4, 3, 8, ☃);
            this.a(☃, afi.aA.a(this.a(afi.aA, 3)), 4, 1, 2, ☃);
            this.a(☃, afi.aA.a(this.a(afi.aA, 3) + 8), 4, 2, 2, ☃);
            this.a(☃, afi.aA.a(this.a(afi.aA, 3)), 4, 1, 8, ☃);
            this.a(☃, afi.aA.a(this.a(afi.aA, 3) + 8), 4, 2, 8, ☃);
            return true;
         }
      }
   }

   public static class i extends aqp.d {
      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (this.m != cq.c && this.m != cq.f) {
            this.b((aqp.m)☃, ☃, ☃, 1, 1);
         } else {
            this.c((aqp.m)☃, ☃, ☃, 1, 1);
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 4, 4, 4, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 1, 1, 0);
            if (this.m != cq.c && this.m != cq.f) {
               this.a(☃, ☃, 0, 1, 1, 0, 3, 3, afi.a.Q(), afi.a.Q(), false);
            } else {
               this.a(☃, ☃, 4, 1, 1, 4, 3, 3, afi.a.Q(), afi.a.Q(), false);
            }

            return true;
         }
      }
   }

   public static class j extends aqp.p {
      private static final List<ob> b = Lists.newArrayList(
         new ob[]{
            new ob(zy.j, 0, 1, 5, 10),
            new ob(zy.k, 0, 1, 3, 5),
            new ob(zy.aC, 0, 4, 9, 5),
            new ob(zy.h, 0, 3, 8, 10),
            new ob(zy.P, 0, 1, 3, 15),
            new ob(zy.e, 0, 1, 3, 15),
            new ob(zy.b, 0, 1, 1, 1)
         }
      );
      protected int a;

      public j() {
      }

      public j(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
         this.a = ☃.nextInt(5);
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Type", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.f("Type");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)☃, ☃, ☃, 4, 1);
         this.b((aqp.m)☃, ☃, ☃, 1, 4);
         this.c((aqp.m)☃, ☃, ☃, 1, 4);
      }

      public static aqp.j a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -4, -1, 0, 11, 7, 11, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.j(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 10, 6, 10, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 4, 1, 0);
            this.a(☃, ☃, 4, 1, 10, 6, 3, 10, afi.a.Q(), afi.a.Q(), false);
            this.a(☃, ☃, 0, 1, 4, 0, 3, 6, afi.a.Q(), afi.a.Q(), false);
            this.a(☃, ☃, 10, 1, 4, 10, 3, 6, afi.a.Q(), afi.a.Q(), false);
            switch (this.a) {
               case 0:
                  this.a(☃, afi.bf.Q(), 5, 1, 5, ☃);
                  this.a(☃, afi.bf.Q(), 5, 2, 5, ☃);
                  this.a(☃, afi.bf.Q(), 5, 3, 5, ☃);
                  this.a(☃, afi.aa.Q(), 4, 3, 5, ☃);
                  this.a(☃, afi.aa.Q(), 6, 3, 5, ☃);
                  this.a(☃, afi.aa.Q(), 5, 3, 4, ☃);
                  this.a(☃, afi.aa.Q(), 5, 3, 6, ☃);
                  this.a(☃, afi.U.Q(), 4, 1, 4, ☃);
                  this.a(☃, afi.U.Q(), 4, 1, 5, ☃);
                  this.a(☃, afi.U.Q(), 4, 1, 6, ☃);
                  this.a(☃, afi.U.Q(), 6, 1, 4, ☃);
                  this.a(☃, afi.U.Q(), 6, 1, 5, ☃);
                  this.a(☃, afi.U.Q(), 6, 1, 6, ☃);
                  this.a(☃, afi.U.Q(), 5, 1, 4, ☃);
                  this.a(☃, afi.U.Q(), 5, 1, 6, ☃);
                  break;
               case 1:
                  for (int ☃ = 0; ☃ < 5; ☃++) {
                     this.a(☃, afi.bf.Q(), 3, 1, 3 + ☃, ☃);
                     this.a(☃, afi.bf.Q(), 7, 1, 3 + ☃, ☃);
                     this.a(☃, afi.bf.Q(), 3 + ☃, 1, 3, ☃);
                     this.a(☃, afi.bf.Q(), 3 + ☃, 1, 7, ☃);
                  }

                  this.a(☃, afi.bf.Q(), 5, 1, 5, ☃);
                  this.a(☃, afi.bf.Q(), 5, 2, 5, ☃);
                  this.a(☃, afi.bf.Q(), 5, 3, 5, ☃);
                  this.a(☃, afi.i.Q(), 5, 4, 5, ☃);
                  break;
               case 2:
                  for (int ☃ = 1; ☃ <= 9; ☃++) {
                     this.a(☃, afi.e.Q(), 1, 3, ☃, ☃);
                     this.a(☃, afi.e.Q(), 9, 3, ☃, ☃);
                  }

                  for (int ☃ = 1; ☃ <= 9; ☃++) {
                     this.a(☃, afi.e.Q(), ☃, 3, 1, ☃);
                     this.a(☃, afi.e.Q(), ☃, 3, 9, ☃);
                  }

                  this.a(☃, afi.e.Q(), 5, 1, 4, ☃);
                  this.a(☃, afi.e.Q(), 5, 1, 6, ☃);
                  this.a(☃, afi.e.Q(), 5, 3, 4, ☃);
                  this.a(☃, afi.e.Q(), 5, 3, 6, ☃);
                  this.a(☃, afi.e.Q(), 4, 1, 5, ☃);
                  this.a(☃, afi.e.Q(), 6, 1, 5, ☃);
                  this.a(☃, afi.e.Q(), 4, 3, 5, ☃);
                  this.a(☃, afi.e.Q(), 6, 3, 5, ☃);

                  for (int ☃ = 1; ☃ <= 3; ☃++) {
                     this.a(☃, afi.e.Q(), 4, ☃, 4, ☃);
                     this.a(☃, afi.e.Q(), 6, ☃, 4, ☃);
                     this.a(☃, afi.e.Q(), 4, ☃, 6, ☃);
                     this.a(☃, afi.e.Q(), 6, ☃, 6, ☃);
                  }

                  this.a(☃, afi.aa.Q(), 5, 3, 5, ☃);

                  for (int ☃ = 2; ☃ <= 8; ☃++) {
                     this.a(☃, afi.f.Q(), 2, 3, ☃, ☃);
                     this.a(☃, afi.f.Q(), 3, 3, ☃, ☃);
                     if (☃ <= 3 || ☃ >= 7) {
                        this.a(☃, afi.f.Q(), 4, 3, ☃, ☃);
                        this.a(☃, afi.f.Q(), 5, 3, ☃, ☃);
                        this.a(☃, afi.f.Q(), 6, 3, ☃, ☃);
                     }

                     this.a(☃, afi.f.Q(), 7, 3, ☃, ☃);
                     this.a(☃, afi.f.Q(), 8, 3, ☃, ☃);
                  }

                  this.a(☃, afi.au.a(this.a(afi.au, cq.e.a())), 9, 1, 3, ☃);
                  this.a(☃, afi.au.a(this.a(afi.au, cq.e.a())), 9, 2, 3, ☃);
                  this.a(☃, afi.au.a(this.a(afi.au, cq.e.a())), 9, 3, 3, ☃);
                  this.a(☃, ☃, ☃, 3, 4, 8, ob.a(b, zy.cd.b(☃)), 1 + ☃.nextInt(4));
            }

            return true;
         }
      }
   }

   static class k extends aqt.a {
      private k() {
      }

      @Override
      public void a(Random var1, int var2, int var3, int var4, boolean var5) {
         if (☃) {
            float ☃ = ☃.nextFloat();
            if (☃ < 0.2F) {
               this.a = afi.bf.a(ajz.O);
            } else if (☃ < 0.5F) {
               this.a = afi.bf.a(ajz.N);
            } else if (☃ < 0.55F) {
               this.a = afi.be.a(ahz.a.c.a());
            } else {
               this.a = afi.bf.Q();
            }
         } else {
            this.a = afi.a.Q();
         }
      }
   }

   public static class l extends aqp.p {
      private boolean a;

      public l() {
      }

      public l(int var1, Random var2, int var3, int var4) {
         super(☃);
         this.a = true;
         this.m = cq.c.a.a(☃);
         this.d = aqp.p.a.a;
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(☃, 64, ☃, ☃ + 5 - 1, 74, ☃ + 5 - 1);
               break;
            default:
               this.l = new aqe(☃, 64, ☃, ☃ + 5 - 1, 74, ☃ + 5 - 1);
         }
      }

      public l(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.a = false;
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Source", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.n("Source");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (this.a) {
            aqp.d = aqp.c.class;
         }

         this.a((aqp.m)☃, ☃, ☃, 1, 1);
      }

      public static aqp.l a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -7, 0, 5, 11, 5, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.l(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 4, 10, 4, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 1, 7, 0);
            this.a(☃, ☃, ☃, aqp.p.a.a, 1, 1, 4);
            this.a(☃, afi.bf.Q(), 2, 6, 1, ☃);
            this.a(☃, afi.bf.Q(), 1, 5, 1, ☃);
            this.a(☃, afi.U.a(akb.a.a.a()), 1, 6, 1, ☃);
            this.a(☃, afi.bf.Q(), 1, 5, 2, ☃);
            this.a(☃, afi.bf.Q(), 1, 4, 3, ☃);
            this.a(☃, afi.U.a(akb.a.a.a()), 1, 5, 3, ☃);
            this.a(☃, afi.bf.Q(), 2, 4, 3, ☃);
            this.a(☃, afi.bf.Q(), 3, 3, 3, ☃);
            this.a(☃, afi.U.a(akb.a.a.a()), 3, 4, 3, ☃);
            this.a(☃, afi.bf.Q(), 3, 3, 2, ☃);
            this.a(☃, afi.bf.Q(), 3, 2, 1, ☃);
            this.a(☃, afi.U.a(akb.a.a.a()), 3, 3, 1, ☃);
            this.a(☃, afi.bf.Q(), 2, 2, 1, ☃);
            this.a(☃, afi.bf.Q(), 1, 1, 1, ☃);
            this.a(☃, afi.U.a(akb.a.a.a()), 1, 2, 1, ☃);
            this.a(☃, afi.bf.Q(), 1, 1, 2, ☃);
            this.a(☃, afi.U.a(akb.a.a.a()), 1, 1, 3, ☃);
            return true;
         }
      }
   }

   public static class m extends aqp.l {
      public aqp.f a;
      public aqp.g b;
      public List<aqt> c = Lists.newArrayList();

      public m() {
      }

      public m(int var1, Random var2, int var3, int var4) {
         super(0, ☃, ☃, ☃);
      }

      @Override
      public cj a() {
         return this.b != null ? this.b.a() : super.a();
      }
   }

   public static class n extends aqp.p {
      private boolean a;
      private boolean b;

      public n() {
      }

      public n(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
         this.a = ☃.nextInt(2) == 0;
         this.b = ☃.nextInt(2) == 0;
      }

      @Override
      protected void a(dn var1) {
         super.a(☃);
         ☃.a("Left", this.a);
         ☃.a("Right", this.b);
      }

      @Override
      protected void b(dn var1) {
         super.b(☃);
         this.a = ☃.n("Left");
         this.b = ☃.n("Right");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)☃, ☃, ☃, 1, 1);
         if (this.a) {
            this.b((aqp.m)☃, ☃, ☃, 1, 2);
         }

         if (this.b) {
            this.c((aqp.m)☃, ☃, ☃, 1, 2);
         }
      }

      public static aqp.n a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -1, 0, 5, 5, 7, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.n(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 4, 4, 6, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 1, 1, 0);
            this.a(☃, ☃, ☃, aqp.p.a.a, 1, 1, 6);
            this.a(☃, ☃, ☃, 0.1F, 1, 2, 1, afi.aa.Q());
            this.a(☃, ☃, ☃, 0.1F, 3, 2, 1, afi.aa.Q());
            this.a(☃, ☃, ☃, 0.1F, 1, 2, 5, afi.aa.Q());
            this.a(☃, ☃, ☃, 0.1F, 3, 2, 5, afi.aa.Q());
            if (this.a) {
               this.a(☃, ☃, 0, 1, 2, 0, 3, 4, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.b) {
               this.a(☃, ☃, 4, 1, 2, 4, 3, 4, afi.a.Q(), afi.a.Q(), false);
            }

            return true;
         }
      }
   }

   public static class o extends aqp.p {
      public o() {
      }

      public o(int var1, Random var2, aqe var3, cq var4) {
         super(☃);
         this.m = ☃;
         this.d = this.a(☃);
         this.l = ☃;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)☃, ☃, ☃, 1, 1);
      }

      public static aqp.o a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe ☃ = aqe.a(☃, ☃, ☃, -1, -7, 0, 5, 11, 8, ☃);
         return a(☃) && aqt.a(☃, ☃) == null ? new aqp.o(☃, ☃, ☃, ☃) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(☃, ☃)) {
            return false;
         } else {
            this.a(☃, ☃, 0, 0, 0, 4, 10, 7, true, ☃, aqp.e);
            this.a(☃, ☃, ☃, this.d, 1, 7, 0);
            this.a(☃, ☃, ☃, aqp.p.a.a, 1, 1, 7);
            int ☃ = this.a(afi.aw, 2);

            for (int ☃x = 0; ☃x < 6; ☃x++) {
               this.a(☃, afi.aw.a(☃), 1, 6 - ☃x, 1 + ☃x, ☃);
               this.a(☃, afi.aw.a(☃), 2, 6 - ☃x, 1 + ☃x, ☃);
               this.a(☃, afi.aw.a(☃), 3, 6 - ☃x, 1 + ☃x, ☃);
               if (☃x < 5) {
                  this.a(☃, afi.bf.Q(), 1, 5 - ☃x, 1 + ☃x, ☃);
                  this.a(☃, afi.bf.Q(), 2, 5 - ☃x, 1 + ☃x, ☃);
                  this.a(☃, afi.bf.Q(), 3, 5 - ☃x, 1 + ☃x, ☃);
               }
            }

            return true;
         }
      }
   }

   abstract static class p extends aqt {
      protected aqp.p.a d = aqp.p.a.a;

      public p() {
      }

      protected p(int var1) {
         super(☃);
      }

      @Override
      protected void a(dn var1) {
         ☃.a("EntryDoor", this.d.name());
      }

      @Override
      protected void b(dn var1) {
         this.d = aqp.p.a.valueOf(☃.j("EntryDoor"));
      }

      protected void a(adm var1, Random var2, aqe var3, aqp.p.a var4, int var5, int var6, int var7) {
         switch (☃) {
            case a:
            default:
               this.a(☃, ☃, ☃, ☃, ☃, ☃ + 3 - 1, ☃ + 3 - 1, ☃, afi.a.Q(), afi.a.Q(), false);
               break;
            case b:
               this.a(☃, afi.bf.Q(), ☃, ☃, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃, ☃ + 1, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 1, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 2, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 2, ☃ + 1, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 2, ☃, ☃, ☃);
               this.a(☃, afi.ao.Q(), ☃ + 1, ☃, ☃, ☃);
               this.a(☃, afi.ao.a(8), ☃ + 1, ☃ + 1, ☃, ☃);
               break;
            case c:
               this.a(☃, afi.a.Q(), ☃ + 1, ☃, ☃, ☃);
               this.a(☃, afi.a.Q(), ☃ + 1, ☃ + 1, ☃, ☃);
               this.a(☃, afi.bi.Q(), ☃, ☃, ☃, ☃);
               this.a(☃, afi.bi.Q(), ☃, ☃ + 1, ☃, ☃);
               this.a(☃, afi.bi.Q(), ☃, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bi.Q(), ☃ + 1, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bi.Q(), ☃ + 2, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bi.Q(), ☃ + 2, ☃ + 1, ☃, ☃);
               this.a(☃, afi.bi.Q(), ☃ + 2, ☃, ☃, ☃);
               break;
            case d:
               this.a(☃, afi.bf.Q(), ☃, ☃, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃, ☃ + 1, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 1, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 2, ☃ + 2, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 2, ☃ + 1, ☃, ☃);
               this.a(☃, afi.bf.Q(), ☃ + 2, ☃, ☃, ☃);
               this.a(☃, afi.aA.Q(), ☃ + 1, ☃, ☃, ☃);
               this.a(☃, afi.aA.a(8), ☃ + 1, ☃ + 1, ☃, ☃);
               this.a(☃, afi.aG.a(this.a(afi.aG, 4)), ☃ + 2, ☃ + 1, ☃ + 1, ☃);
               this.a(☃, afi.aG.a(this.a(afi.aG, 3)), ☃ + 2, ☃ + 1, ☃ - 1, ☃);
         }
      }

      protected aqp.p.a a(Random var1) {
         int ☃ = ☃.nextInt(5);
         switch (☃) {
            case 0:
            case 1:
            default:
               return aqp.p.a.a;
            case 2:
               return aqp.p.a.b;
            case 3:
               return aqp.p.a.c;
            case 4:
               return aqp.p.a.d;
         }
      }

      protected aqt a(aqp.m var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqp.c(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, this.m, this.d());
               case d:
                  return aqp.c(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, this.m, this.d());
               case e:
                  return aqp.c(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, this.m, this.d());
               case f:
                  return aqp.c(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, this.m, this.d());
            }
         }

         return null;
      }

      protected aqt b(aqp.m var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqp.c(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, cq.e, this.d());
               case d:
                  return aqp.c(☃, ☃, ☃, this.l.a - 1, this.l.b + ☃, this.l.c + ☃, cq.e, this.d());
               case e:
                  return aqp.c(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, cq.c, this.d());
               case f:
                  return aqp.c(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.c - 1, cq.c, this.d());
            }
         }

         return null;
      }

      protected aqt c(aqp.m var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqp.c(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, cq.f, this.d());
               case d:
                  return aqp.c(☃, ☃, ☃, this.l.d + 1, this.l.b + ☃, this.l.c + ☃, cq.f, this.d());
               case e:
                  return aqp.c(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, cq.d, this.d());
               case f:
                  return aqp.c(☃, ☃, ☃, this.l.a + ☃, this.l.b + ☃, this.l.f + 1, cq.d, this.d());
            }
         }

         return null;
      }

      protected static boolean a(aqe var0) {
         return ☃ != null && ☃.b > 10;
      }

      public static enum a {
         a,
         b,
         c,
         d;
      }
   }
}
