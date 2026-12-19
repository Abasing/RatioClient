import java.util.Random;

public class ahb extends afc {
   public static final aml a = aml.a("facing", cq.c.a);
   private final boolean b;
   private static boolean N;

   protected ahb(boolean var1) {
      super(arm.e);
      this.j(this.M.b().a(a, cq.c));
      this.b = snowman;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.al);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(snowman, snowman, snowman);
   }

   private void e(adm var1, cj var2, alz var3) {
      if (!snowman.D) {
         afh snowman = snowman.p(snowman.c()).c();
         afh snowmanx = snowman.p(snowman.d()).c();
         afh snowmanxx = snowman.p(snowman.e()).c();
         afh snowmanxxx = snowman.p(snowman.f()).c();
         cq snowmanxxxx = snowman.b(a);
         if (snowmanxxxx == cq.c && snowman.o() && !snowmanx.o()) {
            snowmanxxxx = cq.d;
         } else if (snowmanxxxx == cq.d && snowmanx.o() && !snowman.o()) {
            snowmanxxxx = cq.c;
         } else if (snowmanxxxx == cq.e && snowmanxx.o() && !snowmanxxx.o()) {
            snowmanxxxx = cq.f;
         } else if (snowmanxxxx == cq.f && snowmanxxx.o() && !snowmanxx.o()) {
            snowmanxxxx = cq.e;
         }

         snowman.a(snowman, snowman.a(a, snowmanxxxx), 2);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (this.b) {
         cq snowman = snowman.b(a);
         double snowmanx = snowman.n() + 0.5;
         double snowmanxx = snowman.o() + snowman.nextDouble() * 6.0 / 16.0;
         double snowmanxxx = snowman.p() + 0.5;
         double snowmanxxxx = 0.52;
         double snowmanxxxxx = snowman.nextDouble() * 0.6 - 0.3;
         switch (snowman) {
            case e:
               snowman.a(cy.l, snowmanx - snowmanxxxx, snowmanxx, snowmanxxx + snowmanxxxxx, 0.0, 0.0, 0.0);
               snowman.a(cy.A, snowmanx - snowmanxxxx, snowmanxx, snowmanxxx + snowmanxxxxx, 0.0, 0.0, 0.0);
               break;
            case f:
               snowman.a(cy.l, snowmanx + snowmanxxxx, snowmanxx, snowmanxxx + snowmanxxxxx, 0.0, 0.0, 0.0);
               snowman.a(cy.A, snowmanx + snowmanxxxx, snowmanxx, snowmanxxx + snowmanxxxxx, 0.0, 0.0, 0.0);
               break;
            case c:
               snowman.a(cy.l, snowmanx + snowmanxxxxx, snowmanxx, snowmanxxx - snowmanxxxx, 0.0, 0.0, 0.0);
               snowman.a(cy.A, snowmanx + snowmanxxxxx, snowmanxx, snowmanxxx - snowmanxxxx, 0.0, 0.0, 0.0);
               break;
            case d:
               snowman.a(cy.l, snowmanx + snowmanxxxxx, snowmanxx, snowmanxxx + snowmanxxxx, 0.0, 0.0, 0.0);
               snowman.a(cy.A, snowmanx + snowmanxxxxx, snowmanxx, snowmanxxx + snowmanxxxx, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alh) {
            snowman.a((og)((alh)snowman));
            snowman.b(na.Y);
         }

         return true;
      }
   }

   public static void a(boolean var0, adm var1, cj var2) {
      alz snowman = snowman.p(snowman);
      akw snowmanx = snowman.s(snowman);
      N = true;
      if (snowman) {
         snowman.a(snowman, afi.am.Q().a(a, snowman.b(a)), 3);
         snowman.a(snowman, afi.am.Q().a(a, snowman.b(a)), 3);
      } else {
         snowman.a(snowman, afi.al.Q().a(a, snowman.b(a)), 3);
         snowman.a(snowman, afi.al.Q().a(a, snowman.b(a)), 3);
      }

      N = false;
      if (snowmanx != null) {
         snowmanx.D();
         snowman.a(snowman, snowmanx);
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alh();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, snowman.aP().d());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      snowman.a(snowman, snowman.a(a, snowman.aP().d()), 2);
      if (snowman.s()) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alh) {
            ((alh)snowman).a(snowman.q());
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (!N) {
         akw snowman = snowman.s(snowman);
         if (snowman instanceof alh) {
            oi.a(snowman, snowman, (alh)snowman);
            snowman.e(snowman, this);
         }
      }

      super.b(snowman, snowman, snowman);
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return xi.a(snowman.s(snowman));
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.al);
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public alz b(alz var1) {
      return this.Q().a(a, cq.d);
   }

   @Override
   public alz a(int var1) {
      cq snowman = cq.a(snowman);
      if (snowman.k() == cq.a.b) {
         snowman = cq.c;
      }

      return this.Q().a(a, snowman);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
