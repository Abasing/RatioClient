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
            return super.a(snowman) && snowman > 4;
         }
      },
      new aqp.f(aqp.g.class, 20, 1) {
         @Override
         public boolean a(int var1) {
            return super.a(snowman) && snowman > 5;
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

      for (aqp.f snowman : b) {
         snowman.c = 0;
         c.add(snowman);
      }

      d = null;
   }

   private static boolean d() {
      boolean snowman = false;
      a = 0;

      for (aqp.f snowmanx : c) {
         if (snowmanx.d > 0 && snowmanx.c < snowmanx.d) {
            snowman = true;
         }

         a = a + snowmanx.b;
      }

      return snowman;
   }

   private static aqp.p a(Class<? extends aqp.p> var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      aqp.p snowman = null;
      if (snowman == aqp.n.class) {
         snowman = aqp.n.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.h.class) {
         snowman = aqp.h.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.d.class) {
         snowman = aqp.d.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.i.class) {
         snowman = aqp.i.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.j.class) {
         snowman = aqp.j.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.o.class) {
         snowman = aqp.o.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.l.class) {
         snowman = aqp.l.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.c.class) {
         snowman = aqp.c.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.a.class) {
         snowman = aqp.a.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.e.class) {
         snowman = aqp.e.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      } else if (snowman == aqp.g.class) {
         snowman = aqp.g.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }

      return snowman;
   }

   private static aqp.p b(aqp.m var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (!d()) {
         return null;
      } else {
         if (d != null) {
            aqp.p snowman = a(d, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
            d = null;
            if (snowman != null) {
               return snowman;
            }
         }

         int snowman = 0;

         while (snowman < 5) {
            snowman++;
            int snowmanx = snowman.nextInt(a);

            for (aqp.f snowmanxx : c) {
               snowmanx -= snowmanxx.b;
               if (snowmanx < 0) {
                  if (!snowmanxx.a(snowman) || snowmanxx == snowman.a) {
                     break;
                  }

                  aqp.p snowmanxxx = a(snowmanxx.a, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
                  if (snowmanxxx != null) {
                     snowmanxx.c++;
                     snowman.a = snowmanxx;
                     if (!snowmanxx.a()) {
                        c.remove(snowmanxx);
                     }

                     return snowmanxxx;
                  }
               }
            }
         }

         aqe snowmanx = aqp.b.a(snowman, snowman, snowman, snowman, snowman, snowman);
         return snowmanx != null && snowmanx.b > 1 ? new aqp.b(snowman, snowman, snowmanx, snowman) : null;
      }
   }

   private static aqt c(aqp.m var0, List<aqt> var1, Random var2, int var3, int var4, int var5, cq var6, int var7) {
      if (snowman > 50) {
         return null;
      } else if (Math.abs(snowman - snowman.c().a) <= 112 && Math.abs(snowman - snowman.c().c) <= 112) {
         aqt snowman = b(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman + 1);
         if (snowman != null) {
            snowman.add(snowman);
            snowman.c.add(snowman);
         }

         return snowman;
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
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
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
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)snowman, snowman, snowman, 1, 1);
      }

      public static aqp.a a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -1, 0, 5, 5, 7, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.a(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 4, 4, 6, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 1, 1, 0);
            this.a(snowman, snowman, snowman, aqp.p.a.a, 1, 1, 6);
            this.a(snowman, snowman, 3, 1, 2, 3, 1, 4, afi.bf.Q(), afi.bf.Q(), false);
            this.a(snowman, afi.U.a(akb.a.f.a()), 3, 1, 1, snowman);
            this.a(snowman, afi.U.a(akb.a.f.a()), 3, 1, 5, snowman);
            this.a(snowman, afi.U.a(akb.a.f.a()), 3, 2, 2, snowman);
            this.a(snowman, afi.U.a(akb.a.f.a()), 3, 2, 4, snowman);

            for (int snowman = 2; snowman <= 4; snowman++) {
               this.a(snowman, afi.U.a(akb.a.f.a()), 2, 1, snowman, snowman);
            }

            if (!this.b && snowman.b(new cj(this.a(3, 3), this.d(2), this.b(3, 3)))) {
               this.b = true;
               this.a(snowman, snowman, snowman, 3, 2, 3, ob.a(a, zy.cd.b(snowman)), 2 + snowman.nextInt(2));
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
         super(snowman);
         this.m = snowman;
         this.l = snowman;
         this.a = snowman != cq.c && snowman != cq.d ? snowman.c() : snowman.e();
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Steps", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.f("Steps");
      }

      public static aqe a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5) {
         int snowman = 3;
         aqe snowmanx = aqe.a(snowman, snowman, snowman, -1, -1, 0, 5, 5, 4, snowman);
         aqt snowmanxx = aqt.a(snowman, snowmanx);
         if (snowmanxx == null) {
            return null;
         } else {
            if (snowmanxx.c().b == snowmanx.b) {
               for (int snowmanxxx = 3; snowmanxxx >= 1; snowmanxxx--) {
                  snowmanx = aqe.a(snowman, snowman, snowman, -1, -1, 0, 5, 5, snowmanxxx - 1, snowman);
                  if (!snowmanxx.c().a(snowmanx)) {
                     return aqe.a(snowman, snowman, snowman, -1, -1, 0, 5, 5, snowmanxxx, snowman);
                  }
               }
            }

            return null;
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            for (int snowman = 0; snowman < this.a; snowman++) {
               this.a(snowman, afi.bf.Q(), 0, 0, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 1, 0, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 2, 0, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 3, 0, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 4, 0, snowman, snowman);

               for (int snowmanx = 1; snowmanx <= 3; snowmanx++) {
                  this.a(snowman, afi.bf.Q(), 0, snowmanx, snowman, snowman);
                  this.a(snowman, afi.a.Q(), 1, snowmanx, snowman, snowman);
                  this.a(snowman, afi.a.Q(), 2, snowmanx, snowman, snowman);
                  this.a(snowman, afi.a.Q(), 3, snowmanx, snowman, snowman);
                  this.a(snowman, afi.bf.Q(), 4, snowmanx, snowman, snowman);
               }

               this.a(snowman, afi.bf.Q(), 0, 4, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 1, 4, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 2, 4, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 3, 4, snowman, snowman);
               this.a(snowman, afi.bf.Q(), 4, 4, snowman, snowman);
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
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
         this.a = snowman.nextBoolean();
         this.b = snowman.nextBoolean();
         this.c = snowman.nextBoolean();
         this.e = snowman.nextInt(3) > 0;
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("leftLow", this.a);
         snowman.a("leftHigh", this.b);
         snowman.a("rightLow", this.c);
         snowman.a("rightHigh", this.e);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.n("leftLow");
         this.b = snowman.n("leftHigh");
         this.c = snowman.n("rightLow");
         this.e = snowman.n("rightHigh");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         int snowman = 3;
         int snowmanx = 5;
         if (this.m == cq.e || this.m == cq.c) {
            snowman = 8 - snowman;
            snowmanx = 8 - snowmanx;
         }

         this.a((aqp.m)snowman, snowman, snowman, 5, 1);
         if (this.a) {
            this.b((aqp.m)snowman, snowman, snowman, snowman, 1);
         }

         if (this.b) {
            this.b((aqp.m)snowman, snowman, snowman, snowmanx, 7);
         }

         if (this.c) {
            this.c((aqp.m)snowman, snowman, snowman, snowman, 1);
         }

         if (this.e) {
            this.c((aqp.m)snowman, snowman, snowman, snowmanx, 7);
         }
      }

      public static aqp.c a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -4, -3, 0, 10, 9, 11, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.c(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 9, 8, 10, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 4, 3, 0);
            if (this.a) {
               this.a(snowman, snowman, 0, 3, 1, 0, 5, 3, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.c) {
               this.a(snowman, snowman, 9, 3, 1, 9, 5, 3, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.b) {
               this.a(snowman, snowman, 0, 5, 7, 0, 7, 9, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.e) {
               this.a(snowman, snowman, 9, 5, 7, 9, 7, 9, afi.a.Q(), afi.a.Q(), false);
            }

            this.a(snowman, snowman, 5, 1, 10, 7, 3, 10, afi.a.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, 1, 2, 1, 8, 2, 6, false, snowman, aqp.e);
            this.a(snowman, snowman, 4, 1, 5, 4, 4, 9, false, snowman, aqp.e);
            this.a(snowman, snowman, 8, 1, 5, 8, 4, 9, false, snowman, aqp.e);
            this.a(snowman, snowman, 1, 4, 7, 3, 4, 9, false, snowman, aqp.e);
            this.a(snowman, snowman, 1, 3, 5, 3, 3, 6, false, snowman, aqp.e);
            this.a(snowman, snowman, 1, 3, 4, 3, 3, 4, afi.U.Q(), afi.U.Q(), false);
            this.a(snowman, snowman, 1, 4, 6, 3, 4, 6, afi.U.Q(), afi.U.Q(), false);
            this.a(snowman, snowman, 5, 1, 7, 7, 1, 8, false, snowman, aqp.e);
            this.a(snowman, snowman, 5, 1, 9, 7, 1, 9, afi.U.Q(), afi.U.Q(), false);
            this.a(snowman, snowman, 5, 2, 7, 7, 2, 7, afi.U.Q(), afi.U.Q(), false);
            this.a(snowman, snowman, 4, 5, 7, 4, 5, 9, afi.U.Q(), afi.U.Q(), false);
            this.a(snowman, snowman, 8, 5, 7, 8, 5, 9, afi.U.Q(), afi.U.Q(), false);
            this.a(snowman, snowman, 5, 5, 7, 7, 5, 9, afi.T.Q(), afi.T.Q(), false);
            this.a(snowman, afi.aa.Q(), 6, 5, 6, snowman);
            return true;
         }
      }
   }

   public static class d extends aqp.p {
      public d() {
      }

      public d(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (this.m != cq.c && this.m != cq.f) {
            this.c((aqp.m)snowman, snowman, snowman, 1, 1);
         } else {
            this.b((aqp.m)snowman, snowman, snowman, 1, 1);
         }
      }

      public static aqp.d a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -1, 0, 5, 5, 5, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.d(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 4, 4, 4, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 1, 1, 0);
            if (this.m != cq.c && this.m != cq.f) {
               this.a(snowman, snowman, 4, 1, 1, 4, 3, 3, afi.a.Q(), afi.a.Q(), false);
            } else {
               this.a(snowman, snowman, 0, 1, 1, 0, 3, 3, afi.a.Q(), afi.a.Q(), false);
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
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
         this.b = snowman.d() > 6;
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Tall", this.b);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.b = snowman.n("Tall");
      }

      public static aqp.e a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -4, -1, 0, 14, 11, 15, snowman);
         if (!a(snowman) || aqt.a(snowman, snowman) != null) {
            snowman = aqe.a(snowman, snowman, snowman, -4, -1, 0, 14, 6, 15, snowman);
            if (!a(snowman) || aqt.a(snowman, snowman) != null) {
               return null;
            }
         }

         return new aqp.e(snowman, snowman, snowman, snowman);
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            int snowman = 11;
            if (!this.b) {
               snowman = 6;
            }

            this.a(snowman, snowman, 0, 0, 0, 13, snowman - 1, 14, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 4, 1, 0);
            this.a(snowman, snowman, snowman, 0.07F, 2, 1, 1, 11, 4, 13, afi.G.Q(), afi.G.Q(), false);
            int snowmanx = 1;
            int snowmanxx = 12;

            for (int snowmanxxx = 1; snowmanxxx <= 13; snowmanxxx++) {
               if ((snowmanxxx - 1) % 4 == 0) {
                  this.a(snowman, snowman, 1, 1, snowmanxxx, 1, 4, snowmanxxx, afi.f.Q(), afi.f.Q(), false);
                  this.a(snowman, snowman, 12, 1, snowmanxxx, 12, 4, snowmanxxx, afi.f.Q(), afi.f.Q(), false);
                  this.a(snowman, afi.aa.Q(), 2, 3, snowmanxxx, snowman);
                  this.a(snowman, afi.aa.Q(), 11, 3, snowmanxxx, snowman);
                  if (this.b) {
                     this.a(snowman, snowman, 1, 6, snowmanxxx, 1, 9, snowmanxxx, afi.f.Q(), afi.f.Q(), false);
                     this.a(snowman, snowman, 12, 6, snowmanxxx, 12, 9, snowmanxxx, afi.f.Q(), afi.f.Q(), false);
                  }
               } else {
                  this.a(snowman, snowman, 1, 1, snowmanxxx, 1, 4, snowmanxxx, afi.X.Q(), afi.X.Q(), false);
                  this.a(snowman, snowman, 12, 1, snowmanxxx, 12, 4, snowmanxxx, afi.X.Q(), afi.X.Q(), false);
                  if (this.b) {
                     this.a(snowman, snowman, 1, 6, snowmanxxx, 1, 9, snowmanxxx, afi.X.Q(), afi.X.Q(), false);
                     this.a(snowman, snowman, 12, 6, snowmanxxx, 12, 9, snowmanxxx, afi.X.Q(), afi.X.Q(), false);
                  }
               }
            }

            for (int snowmanxxxx = 3; snowmanxxxx < 12; snowmanxxxx += 2) {
               this.a(snowman, snowman, 3, 1, snowmanxxxx, 4, 3, snowmanxxxx, afi.X.Q(), afi.X.Q(), false);
               this.a(snowman, snowman, 6, 1, snowmanxxxx, 7, 3, snowmanxxxx, afi.X.Q(), afi.X.Q(), false);
               this.a(snowman, snowman, 9, 1, snowmanxxxx, 10, 3, snowmanxxxx, afi.X.Q(), afi.X.Q(), false);
            }

            if (this.b) {
               this.a(snowman, snowman, 1, 5, 1, 3, 5, 13, afi.f.Q(), afi.f.Q(), false);
               this.a(snowman, snowman, 10, 5, 1, 12, 5, 13, afi.f.Q(), afi.f.Q(), false);
               this.a(snowman, snowman, 4, 5, 1, 9, 5, 2, afi.f.Q(), afi.f.Q(), false);
               this.a(snowman, snowman, 4, 5, 12, 9, 5, 13, afi.f.Q(), afi.f.Q(), false);
               this.a(snowman, afi.f.Q(), 9, 5, 11, snowman);
               this.a(snowman, afi.f.Q(), 8, 5, 11, snowman);
               this.a(snowman, afi.f.Q(), 9, 5, 10, snowman);
               this.a(snowman, snowman, 3, 6, 2, 3, 6, 12, afi.aO.Q(), afi.aO.Q(), false);
               this.a(snowman, snowman, 10, 6, 2, 10, 6, 10, afi.aO.Q(), afi.aO.Q(), false);
               this.a(snowman, snowman, 4, 6, 2, 9, 6, 2, afi.aO.Q(), afi.aO.Q(), false);
               this.a(snowman, snowman, 4, 6, 12, 8, 6, 12, afi.aO.Q(), afi.aO.Q(), false);
               this.a(snowman, afi.aO.Q(), 9, 6, 11, snowman);
               this.a(snowman, afi.aO.Q(), 8, 6, 11, snowman);
               this.a(snowman, afi.aO.Q(), 9, 6, 10, snowman);
               int snowmanxxxx = this.a(afi.au, 3);
               this.a(snowman, afi.au.a(snowmanxxxx), 10, 1, 13, snowman);
               this.a(snowman, afi.au.a(snowmanxxxx), 10, 2, 13, snowman);
               this.a(snowman, afi.au.a(snowmanxxxx), 10, 3, 13, snowman);
               this.a(snowman, afi.au.a(snowmanxxxx), 10, 4, 13, snowman);
               this.a(snowman, afi.au.a(snowmanxxxx), 10, 5, 13, snowman);
               this.a(snowman, afi.au.a(snowmanxxxx), 10, 6, 13, snowman);
               this.a(snowman, afi.au.a(snowmanxxxx), 10, 7, 13, snowman);
               int snowmanxxxxx = 7;
               int snowmanxxxxxx = 7;
               this.a(snowman, afi.aO.Q(), snowmanxxxxx - 1, 9, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx, 9, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx - 1, 8, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx, 8, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx - 1, 7, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx, 7, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx - 2, 7, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx + 1, 7, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx - 1, 7, snowmanxxxxxx - 1, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx - 1, 7, snowmanxxxxxx + 1, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx, 7, snowmanxxxxxx - 1, snowman);
               this.a(snowman, afi.aO.Q(), snowmanxxxxx, 7, snowmanxxxxxx + 1, snowman);
               this.a(snowman, afi.aa.Q(), snowmanxxxxx - 2, 8, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aa.Q(), snowmanxxxxx + 1, 8, snowmanxxxxxx, snowman);
               this.a(snowman, afi.aa.Q(), snowmanxxxxx - 1, 8, snowmanxxxxxx - 1, snowman);
               this.a(snowman, afi.aa.Q(), snowmanxxxxx - 1, 8, snowmanxxxxxx + 1, snowman);
               this.a(snowman, afi.aa.Q(), snowmanxxxxx, 8, snowmanxxxxxx - 1, snowman);
               this.a(snowman, afi.aa.Q(), snowmanxxxxx, 8, snowmanxxxxxx + 1, snowman);
            }

            this.a(snowman, snowman, snowman, 3, 3, 5, ob.a(a, zy.cd.a(snowman, 1, 5, 2)), 1 + snowman.nextInt(4));
            if (this.b) {
               this.a(snowman, afi.a.Q(), 12, 9, 1, snowman);
               this.a(snowman, snowman, snowman, 12, 8, 1, ob.a(a, zy.cd.a(snowman, 1, 5, 2)), 1 + snowman.nextInt(4));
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

   public static class g extends aqp.p {
      private boolean a;

      public g() {
      }

      public g(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.l = snowman;
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Mob", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.n("Mob");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (snowman != null) {
            ((aqp.m)snowman).b = this;
         }
      }

      public static aqp.g a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -4, -1, 0, 11, 8, 16, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.g(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         this.a(snowman, snowman, 0, 0, 0, 10, 7, 15, false, snowman, aqp.e);
         this.a(snowman, snowman, snowman, aqp.p.a.c, 4, 1, 0);
         int snowman = 6;
         this.a(snowman, snowman, 1, snowman, 1, 1, snowman, 14, false, snowman, aqp.e);
         this.a(snowman, snowman, 9, snowman, 1, 9, snowman, 14, false, snowman, aqp.e);
         this.a(snowman, snowman, 2, snowman, 1, 8, snowman, 2, false, snowman, aqp.e);
         this.a(snowman, snowman, 2, snowman, 14, 8, snowman, 14, false, snowman, aqp.e);
         this.a(snowman, snowman, 1, 1, 1, 2, 1, 4, false, snowman, aqp.e);
         this.a(snowman, snowman, 8, 1, 1, 9, 1, 4, false, snowman, aqp.e);
         this.a(snowman, snowman, 1, 1, 1, 1, 1, 3, afi.k.Q(), afi.k.Q(), false);
         this.a(snowman, snowman, 9, 1, 1, 9, 1, 3, afi.k.Q(), afi.k.Q(), false);
         this.a(snowman, snowman, 3, 1, 8, 7, 1, 12, false, snowman, aqp.e);
         this.a(snowman, snowman, 4, 1, 9, 6, 1, 11, afi.k.Q(), afi.k.Q(), false);

         for (int snowmanx = 3; snowmanx < 14; snowmanx += 2) {
            this.a(snowman, snowman, 0, 3, snowmanx, 0, 4, snowmanx, afi.bi.Q(), afi.bi.Q(), false);
            this.a(snowman, snowman, 10, 3, snowmanx, 10, 4, snowmanx, afi.bi.Q(), afi.bi.Q(), false);
         }

         for (int snowmanx = 2; snowmanx < 9; snowmanx += 2) {
            this.a(snowman, snowman, snowmanx, 3, 15, snowmanx, 4, 15, afi.bi.Q(), afi.bi.Q(), false);
         }

         int snowmanx = this.a(afi.bv, 3);
         this.a(snowman, snowman, 4, 1, 5, 6, 1, 7, false, snowman, aqp.e);
         this.a(snowman, snowman, 4, 2, 6, 6, 2, 7, false, snowman, aqp.e);
         this.a(snowman, snowman, 4, 3, 7, 6, 3, 7, false, snowman, aqp.e);

         for (int snowmanxx = 4; snowmanxx <= 6; snowmanxx++) {
            this.a(snowman, afi.bv.a(snowmanx), snowmanxx, 1, 4, snowman);
            this.a(snowman, afi.bv.a(snowmanx), snowmanxx, 2, 5, snowman);
            this.a(snowman, afi.bv.a(snowmanx), snowmanxx, 3, 6, snowman);
         }

         int snowmanxx = cq.c.b();
         int snowmanxxx = cq.d.b();
         int snowmanxxxx = cq.f.b();
         int snowmanxxxxx = cq.e.b();
         if (this.m != null) {
            switch (this.m) {
               case d:
                  snowmanxx = cq.d.b();
                  snowmanxxx = cq.c.b();
                  break;
               case e:
                  snowmanxx = cq.e.b();
                  snowmanxxx = cq.f.b();
                  snowmanxxxx = cq.d.b();
                  snowmanxxxxx = cq.c.b();
                  break;
               case f:
                  snowmanxx = cq.f.b();
                  snowmanxxx = cq.e.b();
                  snowmanxxxx = cq.d.b();
                  snowmanxxxxx = cq.c.b();
            }
         }

         this.a(snowman, afi.bG.a(snowmanxx).a(ago.b, snowman.nextFloat() > 0.9F), 4, 3, 8, snowman);
         this.a(snowman, afi.bG.a(snowmanxx).a(ago.b, snowman.nextFloat() > 0.9F), 5, 3, 8, snowman);
         this.a(snowman, afi.bG.a(snowmanxx).a(ago.b, snowman.nextFloat() > 0.9F), 6, 3, 8, snowman);
         this.a(snowman, afi.bG.a(snowmanxxx).a(ago.b, snowman.nextFloat() > 0.9F), 4, 3, 12, snowman);
         this.a(snowman, afi.bG.a(snowmanxxx).a(ago.b, snowman.nextFloat() > 0.9F), 5, 3, 12, snowman);
         this.a(snowman, afi.bG.a(snowmanxxx).a(ago.b, snowman.nextFloat() > 0.9F), 6, 3, 12, snowman);
         this.a(snowman, afi.bG.a(snowmanxxxx).a(ago.b, snowman.nextFloat() > 0.9F), 3, 3, 9, snowman);
         this.a(snowman, afi.bG.a(snowmanxxxx).a(ago.b, snowman.nextFloat() > 0.9F), 3, 3, 10, snowman);
         this.a(snowman, afi.bG.a(snowmanxxxx).a(ago.b, snowman.nextFloat() > 0.9F), 3, 3, 11, snowman);
         this.a(snowman, afi.bG.a(snowmanxxxxx).a(ago.b, snowman.nextFloat() > 0.9F), 7, 3, 9, snowman);
         this.a(snowman, afi.bG.a(snowmanxxxxx).a(ago.b, snowman.nextFloat() > 0.9F), 7, 3, 10, snowman);
         this.a(snowman, afi.bG.a(snowmanxxxxx).a(ago.b, snowman.nextFloat() > 0.9F), 7, 3, 11, snowman);
         if (!this.a) {
            snowman = this.d(3);
            cj snowmanxxxxxx = new cj(this.a(5, 6), snowman, this.b(5, 6));
            if (snowman.b(snowmanxxxxxx)) {
               this.a = true;
               snowman.a(snowmanxxxxxx, afi.ac.Q(), 2);
               akw snowmanxxxxxxx = snowman.s(snowmanxxxxxx);
               if (snowmanxxxxxxx instanceof all) {
                  ((all)snowmanxxxxxxx).b().a("Silverfish");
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
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)snowman, snowman, snowman, 1, 1);
      }

      public static aqp.h a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -1, 0, 9, 5, 11, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.h(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 8, 4, 10, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 1, 1, 0);
            this.a(snowman, snowman, 1, 1, 10, 3, 3, 10, afi.a.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, 4, 1, 1, 4, 3, 1, false, snowman, aqp.e);
            this.a(snowman, snowman, 4, 1, 3, 4, 3, 3, false, snowman, aqp.e);
            this.a(snowman, snowman, 4, 1, 7, 4, 3, 7, false, snowman, aqp.e);
            this.a(snowman, snowman, 4, 1, 9, 4, 3, 9, false, snowman, aqp.e);
            this.a(snowman, snowman, 4, 1, 4, 4, 3, 6, afi.bi.Q(), afi.bi.Q(), false);
            this.a(snowman, snowman, 5, 1, 5, 7, 3, 5, afi.bi.Q(), afi.bi.Q(), false);
            this.a(snowman, afi.bi.Q(), 4, 3, 2, snowman);
            this.a(snowman, afi.bi.Q(), 4, 3, 8, snowman);
            this.a(snowman, afi.aA.a(this.a(afi.aA, 3)), 4, 1, 2, snowman);
            this.a(snowman, afi.aA.a(this.a(afi.aA, 3) + 8), 4, 2, 2, snowman);
            this.a(snowman, afi.aA.a(this.a(afi.aA, 3)), 4, 1, 8, snowman);
            this.a(snowman, afi.aA.a(this.a(afi.aA, 3) + 8), 4, 2, 8, snowman);
            return true;
         }
      }
   }

   public static class i extends aqp.d {
      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (this.m != cq.c && this.m != cq.f) {
            this.b((aqp.m)snowman, snowman, snowman, 1, 1);
         } else {
            this.c((aqp.m)snowman, snowman, snowman, 1, 1);
         }
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 4, 4, 4, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 1, 1, 0);
            if (this.m != cq.c && this.m != cq.f) {
               this.a(snowman, snowman, 0, 1, 1, 0, 3, 3, afi.a.Q(), afi.a.Q(), false);
            } else {
               this.a(snowman, snowman, 4, 1, 1, 4, 3, 3, afi.a.Q(), afi.a.Q(), false);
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
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
         this.a = snowman.nextInt(5);
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Type", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.f("Type");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)snowman, snowman, snowman, 4, 1);
         this.b((aqp.m)snowman, snowman, snowman, 1, 4);
         this.c((aqp.m)snowman, snowman, snowman, 1, 4);
      }

      public static aqp.j a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -4, -1, 0, 11, 7, 11, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.j(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 10, 6, 10, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 4, 1, 0);
            this.a(snowman, snowman, 4, 1, 10, 6, 3, 10, afi.a.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, 0, 1, 4, 0, 3, 6, afi.a.Q(), afi.a.Q(), false);
            this.a(snowman, snowman, 10, 1, 4, 10, 3, 6, afi.a.Q(), afi.a.Q(), false);
            switch (this.a) {
               case 0:
                  this.a(snowman, afi.bf.Q(), 5, 1, 5, snowman);
                  this.a(snowman, afi.bf.Q(), 5, 2, 5, snowman);
                  this.a(snowman, afi.bf.Q(), 5, 3, 5, snowman);
                  this.a(snowman, afi.aa.Q(), 4, 3, 5, snowman);
                  this.a(snowman, afi.aa.Q(), 6, 3, 5, snowman);
                  this.a(snowman, afi.aa.Q(), 5, 3, 4, snowman);
                  this.a(snowman, afi.aa.Q(), 5, 3, 6, snowman);
                  this.a(snowman, afi.U.Q(), 4, 1, 4, snowman);
                  this.a(snowman, afi.U.Q(), 4, 1, 5, snowman);
                  this.a(snowman, afi.U.Q(), 4, 1, 6, snowman);
                  this.a(snowman, afi.U.Q(), 6, 1, 4, snowman);
                  this.a(snowman, afi.U.Q(), 6, 1, 5, snowman);
                  this.a(snowman, afi.U.Q(), 6, 1, 6, snowman);
                  this.a(snowman, afi.U.Q(), 5, 1, 4, snowman);
                  this.a(snowman, afi.U.Q(), 5, 1, 6, snowman);
                  break;
               case 1:
                  for (int snowman = 0; snowman < 5; snowman++) {
                     this.a(snowman, afi.bf.Q(), 3, 1, 3 + snowman, snowman);
                     this.a(snowman, afi.bf.Q(), 7, 1, 3 + snowman, snowman);
                     this.a(snowman, afi.bf.Q(), 3 + snowman, 1, 3, snowman);
                     this.a(snowman, afi.bf.Q(), 3 + snowman, 1, 7, snowman);
                  }

                  this.a(snowman, afi.bf.Q(), 5, 1, 5, snowman);
                  this.a(snowman, afi.bf.Q(), 5, 2, 5, snowman);
                  this.a(snowman, afi.bf.Q(), 5, 3, 5, snowman);
                  this.a(snowman, afi.i.Q(), 5, 4, 5, snowman);
                  break;
               case 2:
                  for (int snowman = 1; snowman <= 9; snowman++) {
                     this.a(snowman, afi.e.Q(), 1, 3, snowman, snowman);
                     this.a(snowman, afi.e.Q(), 9, 3, snowman, snowman);
                  }

                  for (int snowman = 1; snowman <= 9; snowman++) {
                     this.a(snowman, afi.e.Q(), snowman, 3, 1, snowman);
                     this.a(snowman, afi.e.Q(), snowman, 3, 9, snowman);
                  }

                  this.a(snowman, afi.e.Q(), 5, 1, 4, snowman);
                  this.a(snowman, afi.e.Q(), 5, 1, 6, snowman);
                  this.a(snowman, afi.e.Q(), 5, 3, 4, snowman);
                  this.a(snowman, afi.e.Q(), 5, 3, 6, snowman);
                  this.a(snowman, afi.e.Q(), 4, 1, 5, snowman);
                  this.a(snowman, afi.e.Q(), 6, 1, 5, snowman);
                  this.a(snowman, afi.e.Q(), 4, 3, 5, snowman);
                  this.a(snowman, afi.e.Q(), 6, 3, 5, snowman);

                  for (int snowman = 1; snowman <= 3; snowman++) {
                     this.a(snowman, afi.e.Q(), 4, snowman, 4, snowman);
                     this.a(snowman, afi.e.Q(), 6, snowman, 4, snowman);
                     this.a(snowman, afi.e.Q(), 4, snowman, 6, snowman);
                     this.a(snowman, afi.e.Q(), 6, snowman, 6, snowman);
                  }

                  this.a(snowman, afi.aa.Q(), 5, 3, 5, snowman);

                  for (int snowman = 2; snowman <= 8; snowman++) {
                     this.a(snowman, afi.f.Q(), 2, 3, snowman, snowman);
                     this.a(snowman, afi.f.Q(), 3, 3, snowman, snowman);
                     if (snowman <= 3 || snowman >= 7) {
                        this.a(snowman, afi.f.Q(), 4, 3, snowman, snowman);
                        this.a(snowman, afi.f.Q(), 5, 3, snowman, snowman);
                        this.a(snowman, afi.f.Q(), 6, 3, snowman, snowman);
                     }

                     this.a(snowman, afi.f.Q(), 7, 3, snowman, snowman);
                     this.a(snowman, afi.f.Q(), 8, 3, snowman, snowman);
                  }

                  this.a(snowman, afi.au.a(this.a(afi.au, cq.e.a())), 9, 1, 3, snowman);
                  this.a(snowman, afi.au.a(this.a(afi.au, cq.e.a())), 9, 2, 3, snowman);
                  this.a(snowman, afi.au.a(this.a(afi.au, cq.e.a())), 9, 3, 3, snowman);
                  this.a(snowman, snowman, snowman, 3, 4, 8, ob.a(b, zy.cd.b(snowman)), 1 + snowman.nextInt(4));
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
         if (snowman) {
            float snowman = snowman.nextFloat();
            if (snowman < 0.2F) {
               this.a = afi.bf.a(ajz.O);
            } else if (snowman < 0.5F) {
               this.a = afi.bf.a(ajz.N);
            } else if (snowman < 0.55F) {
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
         super(snowman);
         this.a = true;
         this.m = cq.c.a.a(snowman);
         this.d = aqp.p.a.a;
         switch (this.m) {
            case c:
            case d:
               this.l = new aqe(snowman, 64, snowman, snowman + 5 - 1, 74, snowman + 5 - 1);
               break;
            default:
               this.l = new aqe(snowman, 64, snowman, snowman + 5 - 1, 74, snowman + 5 - 1);
         }
      }

      public l(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.a = false;
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Source", this.a);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.n("Source");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         if (this.a) {
            aqp.d = aqp.c.class;
         }

         this.a((aqp.m)snowman, snowman, snowman, 1, 1);
      }

      public static aqp.l a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -7, 0, 5, 11, 5, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.l(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 4, 10, 4, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 1, 7, 0);
            this.a(snowman, snowman, snowman, aqp.p.a.a, 1, 1, 4);
            this.a(snowman, afi.bf.Q(), 2, 6, 1, snowman);
            this.a(snowman, afi.bf.Q(), 1, 5, 1, snowman);
            this.a(snowman, afi.U.a(akb.a.a.a()), 1, 6, 1, snowman);
            this.a(snowman, afi.bf.Q(), 1, 5, 2, snowman);
            this.a(snowman, afi.bf.Q(), 1, 4, 3, snowman);
            this.a(snowman, afi.U.a(akb.a.a.a()), 1, 5, 3, snowman);
            this.a(snowman, afi.bf.Q(), 2, 4, 3, snowman);
            this.a(snowman, afi.bf.Q(), 3, 3, 3, snowman);
            this.a(snowman, afi.U.a(akb.a.a.a()), 3, 4, 3, snowman);
            this.a(snowman, afi.bf.Q(), 3, 3, 2, snowman);
            this.a(snowman, afi.bf.Q(), 3, 2, 1, snowman);
            this.a(snowman, afi.U.a(akb.a.a.a()), 3, 3, 1, snowman);
            this.a(snowman, afi.bf.Q(), 2, 2, 1, snowman);
            this.a(snowman, afi.bf.Q(), 1, 1, 1, snowman);
            this.a(snowman, afi.U.a(akb.a.a.a()), 1, 2, 1, snowman);
            this.a(snowman, afi.bf.Q(), 1, 1, 2, snowman);
            this.a(snowman, afi.U.a(akb.a.a.a()), 1, 1, 3, snowman);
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
         super(0, snowman, snowman, snowman);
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
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
         this.a = snowman.nextInt(2) == 0;
         this.b = snowman.nextInt(2) == 0;
      }

      @Override
      protected void a(dn var1) {
         super.a(snowman);
         snowman.a("Left", this.a);
         snowman.a("Right", this.b);
      }

      @Override
      protected void b(dn var1) {
         super.b(snowman);
         this.a = snowman.n("Left");
         this.b = snowman.n("Right");
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)snowman, snowman, snowman, 1, 1);
         if (this.a) {
            this.b((aqp.m)snowman, snowman, snowman, 1, 2);
         }

         if (this.b) {
            this.c((aqp.m)snowman, snowman, snowman, 1, 2);
         }
      }

      public static aqp.n a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -1, 0, 5, 5, 7, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.n(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 4, 4, 6, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 1, 1, 0);
            this.a(snowman, snowman, snowman, aqp.p.a.a, 1, 1, 6);
            this.a(snowman, snowman, snowman, 0.1F, 1, 2, 1, afi.aa.Q());
            this.a(snowman, snowman, snowman, 0.1F, 3, 2, 1, afi.aa.Q());
            this.a(snowman, snowman, snowman, 0.1F, 1, 2, 5, afi.aa.Q());
            this.a(snowman, snowman, snowman, 0.1F, 3, 2, 5, afi.aa.Q());
            if (this.a) {
               this.a(snowman, snowman, 0, 1, 2, 0, 3, 4, afi.a.Q(), afi.a.Q(), false);
            }

            if (this.b) {
               this.a(snowman, snowman, 4, 1, 2, 4, 3, 4, afi.a.Q(), afi.a.Q(), false);
            }

            return true;
         }
      }
   }

   public static class o extends aqp.p {
      public o() {
      }

      public o(int var1, Random var2, aqe var3, cq var4) {
         super(snowman);
         this.m = snowman;
         this.d = this.a(snowman);
         this.l = snowman;
      }

      @Override
      public void a(aqt var1, List<aqt> var2, Random var3) {
         this.a((aqp.m)snowman, snowman, snowman, 1, 1);
      }

      public static aqp.o a(List<aqt> var0, Random var1, int var2, int var3, int var4, cq var5, int var6) {
         aqe snowman = aqe.a(snowman, snowman, snowman, -1, -7, 0, 5, 11, 8, snowman);
         return a(snowman) && aqt.a(snowman, snowman) == null ? new aqp.o(snowman, snowman, snowman, snowman) : null;
      }

      @Override
      public boolean a(adm var1, Random var2, aqe var3) {
         if (this.a(snowman, snowman)) {
            return false;
         } else {
            this.a(snowman, snowman, 0, 0, 0, 4, 10, 7, true, snowman, aqp.e);
            this.a(snowman, snowman, snowman, this.d, 1, 7, 0);
            this.a(snowman, snowman, snowman, aqp.p.a.a, 1, 1, 7);
            int snowman = this.a(afi.aw, 2);

            for (int snowmanx = 0; snowmanx < 6; snowmanx++) {
               this.a(snowman, afi.aw.a(snowman), 1, 6 - snowmanx, 1 + snowmanx, snowman);
               this.a(snowman, afi.aw.a(snowman), 2, 6 - snowmanx, 1 + snowmanx, snowman);
               this.a(snowman, afi.aw.a(snowman), 3, 6 - snowmanx, 1 + snowmanx, snowman);
               if (snowmanx < 5) {
                  this.a(snowman, afi.bf.Q(), 1, 5 - snowmanx, 1 + snowmanx, snowman);
                  this.a(snowman, afi.bf.Q(), 2, 5 - snowmanx, 1 + snowmanx, snowman);
                  this.a(snowman, afi.bf.Q(), 3, 5 - snowmanx, 1 + snowmanx, snowman);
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
         super(snowman);
      }

      @Override
      protected void a(dn var1) {
         snowman.a("EntryDoor", this.d.name());
      }

      @Override
      protected void b(dn var1) {
         this.d = aqp.p.a.valueOf(snowman.j("EntryDoor"));
      }

      protected void a(adm var1, Random var2, aqe var3, aqp.p.a var4, int var5, int var6, int var7) {
         switch (snowman) {
            case a:
            default:
               this.a(snowman, snowman, snowman, snowman, snowman, snowman + 3 - 1, snowman + 3 - 1, snowman, afi.a.Q(), afi.a.Q(), false);
               break;
            case b:
               this.a(snowman, afi.bf.Q(), snowman, snowman, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman, snowman + 1, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 1, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 2, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 2, snowman + 1, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 2, snowman, snowman, snowman);
               this.a(snowman, afi.ao.Q(), snowman + 1, snowman, snowman, snowman);
               this.a(snowman, afi.ao.a(8), snowman + 1, snowman + 1, snowman, snowman);
               break;
            case c:
               this.a(snowman, afi.a.Q(), snowman + 1, snowman, snowman, snowman);
               this.a(snowman, afi.a.Q(), snowman + 1, snowman + 1, snowman, snowman);
               this.a(snowman, afi.bi.Q(), snowman, snowman, snowman, snowman);
               this.a(snowman, afi.bi.Q(), snowman, snowman + 1, snowman, snowman);
               this.a(snowman, afi.bi.Q(), snowman, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bi.Q(), snowman + 1, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bi.Q(), snowman + 2, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bi.Q(), snowman + 2, snowman + 1, snowman, snowman);
               this.a(snowman, afi.bi.Q(), snowman + 2, snowman, snowman, snowman);
               break;
            case d:
               this.a(snowman, afi.bf.Q(), snowman, snowman, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman, snowman + 1, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 1, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 2, snowman + 2, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 2, snowman + 1, snowman, snowman);
               this.a(snowman, afi.bf.Q(), snowman + 2, snowman, snowman, snowman);
               this.a(snowman, afi.aA.Q(), snowman + 1, snowman, snowman, snowman);
               this.a(snowman, afi.aA.a(8), snowman + 1, snowman + 1, snowman, snowman);
               this.a(snowman, afi.aG.a(this.a(afi.aG, 4)), snowman + 2, snowman + 1, snowman + 1, snowman);
               this.a(snowman, afi.aG.a(this.a(afi.aG, 3)), snowman + 2, snowman + 1, snowman - 1, snowman);
         }
      }

      protected aqp.p.a a(Random var1) {
         int snowman = snowman.nextInt(5);
         switch (snowman) {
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
                  return aqp.c(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, this.m, this.d());
               case d:
                  return aqp.c(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, this.m, this.d());
               case e:
                  return aqp.c(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, this.m, this.d());
               case f:
                  return aqp.c(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, this.m, this.d());
            }
         }

         return null;
      }

      protected aqt b(aqp.m var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqp.c(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, cq.e, this.d());
               case d:
                  return aqp.c(snowman, snowman, snowman, this.l.a - 1, this.l.b + snowman, this.l.c + snowman, cq.e, this.d());
               case e:
                  return aqp.c(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, cq.c, this.d());
               case f:
                  return aqp.c(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.c - 1, cq.c, this.d());
            }
         }

         return null;
      }

      protected aqt c(aqp.m var1, List<aqt> var2, Random var3, int var4, int var5) {
         if (this.m != null) {
            switch (this.m) {
               case c:
                  return aqp.c(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, cq.f, this.d());
               case d:
                  return aqp.c(snowman, snowman, snowman, this.l.d + 1, this.l.b + snowman, this.l.c + snowman, cq.f, this.d());
               case e:
                  return aqp.c(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, cq.d, this.d());
               case f:
                  return aqp.c(snowman, snowman, snowman, this.l.a + snowman, this.l.b + snowman, this.l.f + 1, cq.d, this.d());
            }
         }

         return null;
      }

      protected static boolean a(aqe var0) {
         return snowman != null && snowman.b > 10;
      }

      public static enum a {
         a,
         b,
         c,
         d;
      }
   }
}
