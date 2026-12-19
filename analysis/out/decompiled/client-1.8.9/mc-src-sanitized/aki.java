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
      return snowman.a(P, c(snowman, snowman, snowman, cq.c)).a(Q, c(snowman, snowman, snowman, cq.f)).a(R, c(snowman, snowman, snowman, cq.d)).a(S, c(snowman, snowman, snowman, cq.e));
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
      boolean snowman = snowman.b(b);
      boolean snowmanx = !adm.a(snowman, snowman.b());
      if (snowman != snowmanx) {
         this.b(snowman, snowman, snowman, 0);
         snowman.g(snowman);
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      alz snowman = snowman.p(snowman);
      boolean snowmanx = snowman.b(N);
      boolean snowmanxx = snowman.b(b);
      if (!snowmanxx) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.09375F, 1.0F);
      } else if (!snowmanx) {
         this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
      } else {
         this.a(0.0F, 0.0625F, 0.0F, 1.0F, 0.15625F, 1.0F);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      snowman = snowman.a(b, !adm.a(snowman, snowman.b()));
      snowman.a(snowman, snowman, 3);
      this.e(snowman, snowman, snowman);
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      this.e(snowman, snowman, snowman.a(a, true));
   }

   @Override
   public void a(adm var1, cj var2, alz var3, wn var4) {
      if (!snowman.D) {
         if (snowman.bZ() != null && snowman.bZ().b() == zy.be) {
            snowman.a(snowman, snowman.a(O, true), 4);
         }
      }
   }

   private void e(adm var1, cj var2, alz var3) {
      for (cq snowman : new cq[]{cq.d, cq.e}) {
         for (int snowmanx = 1; snowmanx < 42; snowmanx++) {
            cj snowmanxx = snowman.a(snowman, snowmanx);
            alz snowmanxxx = snowman.p(snowmanxx);
            if (snowmanxxx.c() == afi.bR) {
               if (snowmanxxx.b(akj.a) == snowman.d()) {
                  afi.bR.a(snowman, snowmanxx, snowmanxxx, false, true, snowmanx, snowman);
               }
               break;
            }

            if (snowmanxxx.c() != afi.bS) {
               break;
            }
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!snowman.D) {
         if (!snowman.b(a)) {
            this.e(snowman, snowman);
         }
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, Random var4) {
   }

   @Override
   public void b(adm var1, cj var2, alz var3, Random var4) {
      if (!snowman.D) {
         if (snowman.p(snowman).b(a)) {
            this.e(snowman, snowman);
         }
      }
   }

   private void e(adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      boolean snowmanx = snowman.b(a);
      boolean snowmanxx = false;
      List<? extends pk> snowmanxxx = snowman.b(null, new aug(snowman.n() + this.B, snowman.o() + this.C, snowman.p() + this.D, snowman.n() + this.E, snowman.o() + this.F, snowman.p() + this.G));
      if (!snowmanxxx.isEmpty()) {
         for (pk snowmanxxxx : snowmanxxx) {
            if (!snowmanxxxx.aI()) {
               snowmanxx = true;
               break;
            }
         }
      }

      if (snowmanxx != snowmanx) {
         snowman = snowman.a(a, snowmanxx);
         snowman.a(snowman, snowman, 3);
         this.e(snowman, snowman, snowman);
      }

      if (snowmanxx) {
         snowman.a(snowman, this, this.a(snowman));
      }
   }

   public static boolean c(adq var0, cj var1, alz var2, cq var3) {
      cj snowman = snowman.a(snowman);
      alz snowmanx = snowman.p(snowman);
      afh snowmanxx = snowmanx.c();
      if (snowmanxx == afi.bR) {
         cq snowmanxxx = snowman.d();
         return snowmanx.b(akj.a) == snowmanxxx;
      } else if (snowmanxx == afi.bS) {
         boolean snowmanxxx = snowman.b(b);
         boolean snowmanxxxx = snowmanx.b(b);
         return snowmanxxx == snowmanxxxx;
      } else {
         return false;
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (snowman & 1) > 0).a(b, (snowman & 2) > 0).a(N, (snowman & 4) > 0).a(O, (snowman & 8) > 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      if (snowman.b(a)) {
         snowman |= 1;
      }

      if (snowman.b(b)) {
         snowman |= 2;
      }

      if (snowman.b(N)) {
         snowman |= 4;
      }

      if (snowman.b(O)) {
         snowman |= 8;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a, b, N, O, P, Q, S, R);
   }
}
