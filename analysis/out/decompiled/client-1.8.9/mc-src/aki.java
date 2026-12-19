import java.util.List;
import java.util.Random;

public class aki extends afh {
   public static final amk a = amk.a("powered");
   public static final amk b = amk.a("suspended");
   public static final amk N = amk.a("attached");
   public static final amk O = amk.a("disarmed");
   public static final amk P = amk.a("north");
   public static final amk Q = amk.a("east");
   public static final amk R = amk.a("south");
   public static final amk S = amk.a("west");

   public aki() {
      super(arm.q);
      this.j(this.M.b().a(a, false).a(b, false).a(N, false).a(O, false).a(P, false).a(Q, false).a(R, false).a(S, false));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.15625F, 1.0F);
      this.a(true);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      return ☃.a(P, c(☃, ☃, ☃, cq.c)).a(Q, c(☃, ☃, ☃, cq.f)).a(R, c(☃, ☃, ☃, cq.d)).a(S, c(☃, ☃, ☃, cq.e));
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
   public adf m() {
      return adf.d;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.F;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.F;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      boolean ☃ = ☃.b(b);
      boolean ☃x = !adm.a(☃, ☃.b());
      if (☃ != ☃x) {
         this.b(☃, ☃, ☃, 0);
         ☃.g(☃);
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      alz ☃ = ☃.p(☃);
      boolean ☃x = ☃.b(N);
      boolean ☃xx = ☃.b(b);
      if (!☃xx) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.09375F, 1.0F);
      } else if (!☃x) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      } else {
         this.a(0.0F, 0.0625F, 0.0F, 1.0F, 0.15625F, 1.0F);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      ☃ = ☃.a(b, !adm.a(☃, ☃.b()));
      ☃.a(☃, ☃, 3);
      this.e(☃, ☃, ☃);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      this.e(☃, ☃, ☃.a(a, true));
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (!☃.D) {
         if (☃.bZ() != null && ☃.bZ().b() == zy.be) {
            ☃.a(☃, ☃.a(O, true), 4);
         }
      }
   }

   private void e(adm var1, cj var2, alz var3) {
      for (cq ☃ : new cq[]{cq.d, cq.e}) {
         for (int ☃x = 1; ☃x < 42; ☃x++) {
            cj ☃xx = ☃.a(☃, ☃x);
            alz ☃xxx = ☃.p(☃xx);
            if (☃xxx.c() == afi.bR) {
               if (☃xxx.b(akj.a) == ☃.d()) {
                  afi.bR.a(☃, ☃xx, ☃xxx, false, true, ☃x, ☃);
               }
               break;
            }

            if (☃xxx.c() != afi.bS) {
               break;
            }
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!☃.D) {
         if (!☃.b(a)) {
            this.e(☃, ☃);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!☃.D) {
         if (☃.p(☃).b(a)) {
            this.e(☃, ☃);
         }
      }
   }

   private void e(adm var1, cj var2) {
      alz ☃ = ☃.p(☃);
      boolean ☃x = ☃.b(a);
      boolean ☃xx = false;
      List<? extends pk> ☃xxx = ☃.b(null, new aug(☃.n() + this.B, ☃.o() + this.C, ☃.p() + this.D, ☃.n() + this.E, ☃.o() + this.F, ☃.p() + this.G));
      if (!☃xxx.isEmpty()) {
         for (pk ☃xxxx : ☃xxx) {
            if (!☃xxxx.aI()) {
               ☃xx = true;
               break;
            }
         }
      }

      if (☃xx != ☃x) {
         ☃ = ☃.a(a, ☃xx);
         ☃.a(☃, ☃, 3);
         this.e(☃, ☃, ☃);
      }

      if (☃xx) {
         ☃.a(☃, this, this.a(☃));
      }
   }

   public static boolean c(adq var0, cj var1, alz var2, cq var3) {
      cj ☃ = ☃.a(☃);
      alz ☃x = ☃.p(☃);
      afh ☃xx = ☃x.c();
      if (☃xx == afi.bR) {
         cq ☃xxx = ☃.d();
         return ☃x.b(akj.a) == ☃xxx;
      } else if (☃xx == afi.bS) {
         boolean ☃xxx = ☃.b(b);
         boolean ☃xxxx = ☃x.b(b);
         return ☃xxx == ☃xxxx;
      } else {
         return false;
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (☃ & 1) > 0).a(b, (☃ & 2) > 0).a(N, (☃ & 4) > 0).a(O, (☃ & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      if (☃.b(a)) {
         ☃ |= 1;
      }

      if (☃.b(b)) {
         ☃ |= 2;
      }

      if (☃.b(N)) {
         ☃ |= 4;
      }

      if (☃.b(O)) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O, P, Q, S, R);
   }
}
