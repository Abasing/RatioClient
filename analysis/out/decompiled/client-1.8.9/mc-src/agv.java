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
      int ☃ = ☃.n();
      int ☃x = ☃.o();
      int ☃xx = ☃.p();
      if (!adm.a(☃, ☃.b()) && !afi.ab.e(☃, ☃.b())) {
         boolean ☃xxx = (☃ + ☃x + ☃xx & 1) == 1;
         boolean ☃xxxx = (☃ / 2 + ☃x / 2 + ☃xx / 2 & 1) == 1;
         int ☃xxxxx = 0;
         if (this.e(☃, ☃.a())) {
            ☃xxxxx = ☃xxx ? 1 : 2;
         }

         return ☃.a(O, this.e(☃, ☃.c())).a(P, this.e(☃, ☃.f())).a(Q, this.e(☃, ☃.d())).a(R, this.e(☃, ☃.e())).a(S, ☃xxxxx).a(b, ☃xxxx).a(N, ☃xxx);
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
      this.T.put(☃, ☃);
      this.U.put(☃, ☃);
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
      if (☃.Q().b("doFireTick")) {
         if (!this.d(☃, ☃)) {
            ☃.g(☃);
         }

         afh ☃ = ☃.p(☃.b()).c();
         boolean ☃x = ☃ == afi.aV;
         if (☃.t instanceof anp && ☃ == afi.h) {
            ☃x = true;
         }

         if (!☃x && ☃.S() && this.e(☃, ☃)) {
            ☃.g(☃);
         } else {
            int ☃xx = ☃.b(a);
            if (☃xx < 15) {
               ☃ = ☃.a(a, ☃xx + ☃.nextInt(3) / 2);
               ☃.a(☃, ☃, 4);
            }

            ☃.a(☃, this, this.a(☃) + ☃.nextInt(10));
            if (!☃x) {
               if (!this.f(☃, ☃)) {
                  if (!adm.a(☃, ☃.b()) || ☃xx > 3) {
                     ☃.g(☃);
                  }

                  return;
               }

               if (!this.e((adq)☃, ☃.b()) && ☃xx == 15 && ☃.nextInt(4) == 0) {
                  ☃.g(☃);
                  return;
               }
            }

            boolean ☃xxx = ☃.D(☃);
            int ☃xxxx = 0;
            if (☃xxx) {
               ☃xxxx = -50;
            }

            this.a(☃, ☃.f(), 300 + ☃xxxx, ☃, ☃xx);
            this.a(☃, ☃.e(), 300 + ☃xxxx, ☃, ☃xx);
            this.a(☃, ☃.b(), 250 + ☃xxxx, ☃, ☃xx);
            this.a(☃, ☃.a(), 250 + ☃xxxx, ☃, ☃xx);
            this.a(☃, ☃.c(), 300 + ☃xxxx, ☃, ☃xx);
            this.a(☃, ☃.d(), 300 + ☃xxxx, ☃, ☃xx);

            for (int ☃xxxxx = -1; ☃xxxxx <= 1; ☃xxxxx++) {
               for (int ☃xxxxxx = -1; ☃xxxxxx <= 1; ☃xxxxxx++) {
                  for (int ☃xxxxxxx = -1; ☃xxxxxxx <= 4; ☃xxxxxxx++) {
                     if (☃xxxxx != 0 || ☃xxxxxxx != 0 || ☃xxxxxx != 0) {
                        int ☃xxxxxxxx = 100;
                        if (☃xxxxxxx > 1) {
                           ☃xxxxxxxx += (☃xxxxxxx - 1) * 100;
                        }

                        cj ☃xxxxxxxxx = ☃.a(☃xxxxx, ☃xxxxxxx, ☃xxxxxx);
                        int ☃xxxxxxxxxx = this.m(☃, ☃xxxxxxxxx);
                        if (☃xxxxxxxxxx > 0) {
                           int ☃xxxxxxxxxxx = (☃xxxxxxxxxx + 40 + ☃.aa().a() * 7) / (☃xx + 30);
                           if (☃xxx) {
                              ☃xxxxxxxxxxx /= 2;
                           }

                           if (☃xxxxxxxxxxx > 0 && ☃.nextInt(☃xxxxxxxx) <= ☃xxxxxxxxxxx && (!☃.S() || !this.e(☃, ☃xxxxxxxxx))) {
                              int ☃xxxxxxxxxxxx = ☃xx + ☃.nextInt(5) / 4;
                              if (☃xxxxxxxxxxxx > 15) {
                                 ☃xxxxxxxxxxxx = 15;
                              }

                              ☃.a(☃xxxxxxxxx, ☃.a(a, ☃xxxxxxxxxxxx), 3);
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
      return ☃.C(☃) || ☃.C(☃.e()) || ☃.C(☃.f()) || ☃.C(☃.c()) || ☃.C(☃.d());
   }

   @Override
   public boolean N() {
      return false;
   }

   private int c(afh var1) {
      Integer ☃ = this.U.get(☃);
      return ☃ == null ? 0 : ☃;
   }

   private int d(afh var1) {
      Integer ☃ = this.T.get(☃);
      return ☃ == null ? 0 : ☃;
   }

   private void a(adm var1, cj var2, int var3, Random var4, int var5) {
      int ☃ = this.c(☃.p(☃).c());
      if (☃.nextInt(☃) < ☃) {
         alz ☃x = ☃.p(☃);
         if (☃.nextInt(☃ + 10) < 5 && !☃.C(☃)) {
            int ☃xx = ☃ + ☃.nextInt(5) / 4;
            if (☃xx > 15) {
               ☃xx = 15;
            }

            ☃.a(☃, this.Q().a(a, ☃xx), 3);
         } else {
            ☃.g(☃);
         }

         if (☃x.c() == afi.W) {
            afi.W.d(☃, ☃, ☃x.a(ake.a, true));
         }
      }
   }

   private boolean f(adm var1, cj var2) {
      for (cq ☃ : cq.values()) {
         if (this.e((adq)☃, ☃.a(☃))) {
            return true;
         }
      }

      return false;
   }

   private int m(adm var1, cj var2) {
      if (!☃.d(☃)) {
         return 0;
      } else {
         int ☃ = 0;

         for (cq ☃x : cq.values()) {
            ☃ = Math.max(this.d(☃.p(☃.a(☃x)).c()), ☃);
         }

         return ☃;
      }
   }

   @Override
   public boolean A() {
      return false;
   }

   public boolean e(adq var1, cj var2) {
      return this.d(☃.p(☃).c()) > 0;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return adm.a(☃, ☃.b()) || this.f(☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!adm.a(☃, ☃.b()) && !this.f(☃, ☃)) {
         ☃.g(☃);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      if (☃.t.q() > 0 || !afi.aY.e(☃, ☃)) {
         if (!adm.a(☃, ☃.b()) && !this.f(☃, ☃)) {
            ☃.g(☃);
         } else {
            ☃.a(☃, this, this.a(☃) + ☃.s.nextInt(10));
         }
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (☃.nextInt(24) == 0) {
         ☃.a(☃.n() + 0.5F, ☃.o() + 0.5F, ☃.p() + 0.5F, "fire.fire", 1.0F + ☃.nextFloat(), ☃.nextFloat() * 0.7F + 0.3F, false);
      }

      if (!adm.a(☃, ☃.b()) && !afi.ab.e((adq)☃, ☃.b())) {
         if (afi.ab.e((adq)☃, ☃.e())) {
            for (int ☃ = 0; ☃ < 2; ☃++) {
               double ☃x = ☃.n() + ☃.nextDouble() * 0.1F;
               double ☃xx = ☃.o() + ☃.nextDouble();
               double ☃xxx = ☃.p() + ☃.nextDouble();
               ☃.a(cy.m, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)☃, ☃.f())) {
            for (int ☃ = 0; ☃ < 2; ☃++) {
               double ☃x = ☃.n() + 1 - ☃.nextDouble() * 0.1F;
               double ☃xx = ☃.o() + ☃.nextDouble();
               double ☃xxx = ☃.p() + ☃.nextDouble();
               ☃.a(cy.m, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)☃, ☃.c())) {
            for (int ☃ = 0; ☃ < 2; ☃++) {
               double ☃x = ☃.n() + ☃.nextDouble();
               double ☃xx = ☃.o() + ☃.nextDouble();
               double ☃xxx = ☃.p() + ☃.nextDouble() * 0.1F;
               ☃.a(cy.m, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)☃, ☃.d())) {
            for (int ☃ = 0; ☃ < 2; ☃++) {
               double ☃x = ☃.n() + ☃.nextDouble();
               double ☃xx = ☃.o() + ☃.nextDouble();
               double ☃xxx = ☃.p() + 1 - ☃.nextDouble() * 0.1F;
               ☃.a(cy.m, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
            }
         }

         if (afi.ab.e((adq)☃, ☃.a())) {
            for (int ☃ = 0; ☃ < 2; ☃++) {
               double ☃x = ☃.n() + ☃.nextDouble();
               double ☃xx = ☃.o() + 1 - ☃.nextDouble() * 0.1F;
               double ☃xxx = ☃.p() + ☃.nextDouble();
               ☃.a(cy.m, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
            }
         }
      } else {
         for (int ☃ = 0; ☃ < 3; ☃++) {
            double ☃x = ☃.n() + ☃.nextDouble();
            double ☃xx = ☃.o() + ☃.nextDouble() * 0.5 + 0.5;
            double ☃xxx = ☃.p() + ☃.nextDouble();
            ☃.a(cy.m, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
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
      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a, O, P, Q, R, S, b, N);
   }
}
