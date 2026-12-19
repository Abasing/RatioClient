import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;

public class agv extends afh {
   public static final amn a = amn.a("age", 0, 15);
   public static final amk b = amk.a("flip");
   public static final amk N = amk.a("alt");
   public static final amk O = amk.a("north");
   public static final amk P = amk.a("east");
   public static final amk Q = amk.a("south");
   public static final amk R = amk.a("west");
   public static final amn S = amn.a("upper", 0, 2);
   private final Map<afh, Integer> T = Maps.newIdentityHashMap();
   private final Map<afh, Integer> U = Maps.newIdentityHashMap();

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      int snowman = snowman.n();
      int snowmanx = snowman.o();
      int snowmanxx = snowman.p();
      if (!adm.a(snowman, snowman.b()) && !afi.ab.e(snowman, snowman.b())) {
         boolean snowmanxxx = (snowman + snowmanx + snowmanxx & 1) == 1;
         boolean snowmanxxxx = (snowman / 2 + snowmanx / 2 + snowmanxx / 2 & 1) == 1;
         int snowmanxxxxx = 0;
         if (this.e(snowman, snowman.a())) {
            snowmanxxxxx = snowmanxxx ? 1 : 2;
         }

         return snowman.a(O, this.e(snowman, snowman.c())).a(P, this.e(snowman, snowman.f())).a(Q, this.e(snowman, snowman.d())).a(R, this.e(snowman, snowman.e())).a(S, snowmanxxxxx).a(b, snowmanxxxx).a(N, snowmanxxx);
      } else {
         return this.Q();
      }
   }

   protected agv() {
      super(arm.o);
      this.j(this.M.b().a(a, 0).a(b, false).a(N, false).a(O, false).a(P, false).a(Q, false).a(R, false).a(S, 0));
      this.a(true);
   }

   public static void l() {
      afi.ab.a(afi.f, 5, 20);
      afi.ab.a(afi.bL, 5, 20);
      afi.ab.a(afi.bM, 5, 20);
      afi.ab.a(afi.bo, 5, 20);
      afi.ab.a(afi.bp, 5, 20);
      afi.ab.a(afi.bq, 5, 20);
      afi.ab.a(afi.br, 5, 20);
      afi.ab.a(afi.bs, 5, 20);
      afi.ab.a(afi.bt, 5, 20);
      afi.ab.a(afi.aO, 5, 20);
      afi.ab.a(afi.aP, 5, 20);
      afi.ab.a(afi.aQ, 5, 20);
      afi.ab.a(afi.aR, 5, 20);
      afi.ab.a(afi.aS, 5, 20);
      afi.ab.a(afi.aT, 5, 20);
      afi.ab.a(afi.ad, 5, 20);
      afi.ab.a(afi.bV, 5, 20);
      afi.ab.a(afi.bU, 5, 20);
      afi.ab.a(afi.bW, 5, 20);
      afi.ab.a(afi.r, 5, 5);
      afi.ab.a(afi.s, 5, 5);
      afi.ab.a(afi.t, 30, 60);
      afi.ab.a(afi.u, 30, 60);
      afi.ab.a(afi.X, 30, 20);
      afi.ab.a(afi.W, 15, 100);
      afi.ab.a(afi.H, 60, 100);
      afi.ab.a(afi.cF, 60, 100);
      afi.ab.a(afi.N, 60, 100);
      afi.ab.a(afi.O, 60, 100);
      afi.ab.a(afi.I, 60, 100);
      afi.ab.a(afi.L, 30, 60);
      afi.ab.a(afi.bn, 15, 100);
      afi.ab.a(afi.cA, 5, 5);
      afi.ab.a(afi.cx, 60, 20);
      afi.ab.a(afi.cy, 60, 20);
   }

   public void a(afh var1, int var2, int var3) {
      this.T.put(snowman, snowman);
      this.U.put(snowman, snowman);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   @Override
   public int a(adm var1) {
      return 30;
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.Q().b("doFireTick")) {
         if (!this.d(snowman, snowman)) {
            snowman.g(snowman);
         }

         afh snowman = snowman.p(snowman.b()).c();
         boolean snowmanx = snowman == afi.aV;
         if (snowman.t instanceof anp && snowman == afi.h) {
            snowmanx = true;
         }

         if (!snowmanx && snowman.S() && this.e(snowman, snowman)) {
            snowman.g(snowman);
         } else {
            int snowmanxx = snowman.b(a);
            if (snowmanxx < 15) {
               snowman = snowman.a(a, snowmanxx + snowman.nextInt(3) / 2);
               snowman.a(snowman, snowman, 4);
            }

            snowman.a(snowman, this, this.a(snowman) + snowman.nextInt(10));
            if (!snowmanx) {
               if (!this.f(snowman, snowman)) {
                  if (!adm.a(snowman, snowman.b()) || snowmanxx > 3) {
                     snowman.g(snowman);
                  }

                  return;
               }

               if (!this.e((adq)snowman, snowman.b()) && snowmanxx == 15 && snowman.nextInt(4) == 0) {
                  snowman.g(snowman);
                  return;
               }
            }

            boolean snowmanxxx = snowman.D(snowman);
            int snowmanxxxx = 0;
            if (snowmanxxx) {
               snowmanxxxx = -50;
            }

            this.a(snowman, snowman.f(), 300 + snowmanxxxx, snowman, snowmanxx);
            this.a(snowman, snowman.e(), 300 + snowmanxxxx, snowman, snowmanxx);
            this.a(snowman, snowman.b(), 250 + snowmanxxxx, snowman, snowmanxx);
            this.a(snowman, snowman.a(), 250 + snowmanxxxx, snowman, snowmanxx);
            this.a(snowman, snowman.c(), 300 + snowmanxxxx, snowman, snowmanxx);
            this.a(snowman, snowman.d(), 300 + snowmanxxxx, snowman, snowmanxx);

            for (int snowmanxxxxx = -1; snowmanxxxxx <= 1; snowmanxxxxx++) {
               for (int snowmanxxxxxx = -1; snowmanxxxxxx <= 1; snowmanxxxxxx++) {
                  for (int snowmanxxxxxxx = -1; snowmanxxxxxxx <= 4; snowmanxxxxxxx++) {
                     if (snowmanxxxxx != 0 || snowmanxxxxxxx != 0 || snowmanxxxxxx != 0) {
                        int snowmanxxxxxxxx = 100;
                        if (snowmanxxxxxxx > 1) {
                           snowmanxxxxxxxx += (snowmanxxxxxxx - 1) * 100;
                        }

                        cj snowmanxxxxxxxxx = snowman.a(snowmanxxxxx, snowmanxxxxxxx, snowmanxxxxxx);
                        int snowmanxxxxxxxxxx = this.m(snowman, snowmanxxxxxxxxx);
                        if (snowmanxxxxxxxxxx > 0) {
                           int snowmanxxxxxxxxxxx = (snowmanxxxxxxxxxx + 40 + snowman.aa().a() * 7) / (snowmanxx + 30);
                           if (snowmanxxx) {
                              snowmanxxxxxxxxxxx /= 2;
                           }

                           if (snowmanxxxxxxxxxxx > 0 && snowman.nextInt(snowmanxxxxxxxx) <= snowmanxxxxxxxxxxx && (!snowman.S() || !this.e(snowman, snowmanxxxxxxxxx))) {
                              int snowmanxxxxxxxxxxxx = snowmanxx + snowman.nextInt(5) / 4;
                              if (snowmanxxxxxxxxxxxx > 15) {
                                 snowmanxxxxxxxxxxxx = 15;
                              }

                              snowman.a(snowmanxxxxxxxxx, snowman.a(a, snowmanxxxxxxxxxxxx), 3);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   protected boolean e(adm var1, cj var2) {
      return snowman.C(snowman) || snowman.C(snowman.e()) || snowman.C(snowman.f()) || snowman.C(snowman.c()) || snowman.C(snowman.d());
   }

   @Override
   public boolean N() {
      return false;
   }

   private int c(afh var1) {
      Integer snowman = this.U.get(snowman);
      return snowman == null ? 0 : snowman;
   }

   private int d(afh var1) {
      Integer snowman = this.T.get(snowman);
      return snowman == null ? 0 : snowman;
   }

   private void a(adm var1, cj var2, int var3, Random var4, int var5) {
      int snowman = this.c(snowman.p(snowman).c());
      if (snowman.nextInt(snowman) < snowman) {
         alz snowmanx = snowman.p(snowman);
         if (snowman.nextInt(snowman + 10) < 5 && !snowman.C(snowman)) {
            int snowmanxx = snowman + snowman.nextInt(5) / 4;
            if (snowmanxx > 15) {
               snowmanxx = 15;
            }

            snowman.a(snowman, this.Q().a(a, snowmanxx), 3);
         } else {
            snowman.g(snowman);
         }

         if (snowmanx.c() == afi.W) {
            afi.W.d(snowman, snowman, snowmanx.a(ake.a, true));
         }
      }
   }

   private boolean f(adm var1, cj var2) {
      for (cq snowman : cq.values()) {
         if (this.e((adq)snowman, snowman.a(snowman))) {
            return true;
         }
      }

      return false;
   }

   private int m(adm var1, cj var2) {
      if (!snowman.d(snowman)) {
         return 0;
      } else {
         int snowman = 0;

         for (cq snowmanx : cq.values()) {
            snowman = Math.max(this.d(snowman.p(snowman.a(snowmanx)).c()), snowman);
         }

         return snowman;
      }
   }

   @Override
   public boolean A() {
      return false;
   }

   public boolean e(adq var1, cj var2) {
      return this.d(snowman.p(snowman).c()) > 0;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return adm.a(snowman, snowman.b()) || this.f(snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!adm.a(snowman, snowman.b()) && !this.f(snowman, snowman)) {
         snowman.g(snowman);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (snowman.t.q() > 0 || !afi.aY.e(snowman, snowman)) {
         if (!adm.a(snowman, snowman.b()) && !this.f(snowman, snowman)) {
            snowman.g(snowman);
         } else {
            snowman.a(snowman, this, this.a(snowman) + snowman.s.nextInt(10));
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (snowman.nextInt(24) == 0) {
         snowman.a(snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F, "fire.fire", 1.0F + snowman.nextFloat(), snowman.nextFloat() * 0.7F + 0.3F, false);
      }

      if (!adm.a(snowman, snowman.b()) && !afi.ab.e((adq)snowman, snowman.b())) {
         if (afi.ab.e((adq)snowman, snowman.e())) {
            for (int snowman = 0; snowman < 2; snowman++) {
               double snowmanx = snowman.n() + snowman.nextDouble() * 0.1F;
               double snowmanxx = snowman.o() + snowman.nextDouble();
               double snowmanxxx = snowman.p() + snowman.nextDouble();
               snowman.a(cy.m, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)snowman, snowman.f())) {
            for (int snowman = 0; snowman < 2; snowman++) {
               double snowmanx = snowman.n() + 1 - snowman.nextDouble() * 0.1F;
               double snowmanxx = snowman.o() + snowman.nextDouble();
               double snowmanxxx = snowman.p() + snowman.nextDouble();
               snowman.a(cy.m, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)snowman, snowman.c())) {
            for (int snowman = 0; snowman < 2; snowman++) {
               double snowmanx = snowman.n() + snowman.nextDouble();
               double snowmanxx = snowman.o() + snowman.nextDouble();
               double snowmanxxx = snowman.p() + snowman.nextDouble() * 0.1F;
               snowman.a(cy.m, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)snowman, snowman.d())) {
            for (int snowman = 0; snowman < 2; snowman++) {
               double snowmanx = snowman.n() + snowman.nextDouble();
               double snowmanxx = snowman.o() + snowman.nextDouble();
               double snowmanxxx = snowman.p() + 1 - snowman.nextDouble() * 0.1F;
               snowman.a(cy.m, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)snowman, snowman.a())) {
            for (int snowman = 0; snowman < 2; snowman++) {
               double snowmanx = snowman.n() + snowman.nextDouble();
               double snowmanxx = snowman.o() + 1 - snowman.nextDouble() * 0.1F;
               double snowmanxxx = snowman.p() + snowman.nextDouble();
               snowman.a(cy.m, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
            }
         }
      } else {
         for (int snowman = 0; snowman < 3; snowman++) {
            double snowmanx = snowman.n() + snowman.nextDouble();
            double snowmanxx = snowman.o() + snowman.nextDouble() * 0.5 + 0.5;
            double snowmanxxx = snowman.p() + snowman.nextDouble();
            snowman.a(cy.m, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   public arn g(alz var1) {
      return arn.f;
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a, O, P, Q, R, S, b, N);
   }
}
