import java.util.Random;

public class ahb extends afc {
   public static final aml a = aml.a("facing", cq.c.a);
   private final boolean b;
   private static boolean N;

   protected ahb(boolean var1) {
      super(arm.e);
      this.j(this.M.b().a(a, cq.c));
      this.b = ☃;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zw.a(afi.al);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(☃, ☃, ☃);
   }

   private void e(adm var1, cj var2, alz var3) {
      if (!☃.D) {
         afh ☃ = ☃.p(☃.c()).c();
         afh ☃x = ☃.p(☃.d()).c();
         afh ☃xx = ☃.p(☃.e()).c();
         afh ☃xxx = ☃.p(☃.f()).c();
         cq ☃xxxx = ☃.b(a);
         if (☃xxxx == cq.c && ☃.o() && !☃x.o()) {
            ☃xxxx = cq.d;
         } else if (☃xxxx == cq.d && ☃x.o() && !☃.o()) {
            ☃xxxx = cq.c;
         } else if (☃xxxx == cq.e && ☃xx.o() && !☃xxx.o()) {
            ☃xxxx = cq.f;
         } else if (☃xxxx == cq.f && ☃xxx.o() && !☃xx.o()) {
            ☃xxxx = cq.e;
         }

         ☃.a(☃, ☃.a(a, ☃xxxx), 2);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      if (this.b) {
         cq ☃ = ☃.b(a);
         double ☃x = ☃.n() + 0.5;
         double ☃xx = ☃.o() + ☃.nextDouble() * 6.0 / 16.0;
         double ☃xxx = ☃.p() + 0.5;
         double ☃xxxx = 0.52;
         double ☃xxxxx = ☃.nextDouble() * 0.6 - 0.3;
         switch (☃) {
            case e:
               ☃.a(cy.l, ☃x - ☃xxxx, ☃xx, ☃xxx + ☃xxxxx, 0.0, 0.0, 0.0);
               ☃.a(cy.A, ☃x - ☃xxxx, ☃xx, ☃xxx + ☃xxxxx, 0.0, 0.0, 0.0);
               break;
            case f:
               ☃.a(cy.l, ☃x + ☃xxxx, ☃xx, ☃xxx + ☃xxxxx, 0.0, 0.0, 0.0);
               ☃.a(cy.A, ☃x + ☃xxxx, ☃xx, ☃xxx + ☃xxxxx, 0.0, 0.0, 0.0);
               break;
            case c:
               ☃.a(cy.l, ☃x + ☃xxxxx, ☃xx, ☃xxx - ☃xxxx, 0.0, 0.0, 0.0);
               ☃.a(cy.A, ☃x + ☃xxxxx, ☃xx, ☃xxx - ☃xxxx, 0.0, 0.0, 0.0);
               break;
            case d:
               ☃.a(cy.l, ☃x + ☃xxxxx, ☃xx, ☃xxx + ☃xxxx, 0.0, 0.0, 0.0);
               ☃.a(cy.A, ☃x + ☃xxxxx, ☃xx, ☃xxx + ☃xxxx, 0.0, 0.0, 0.0);
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.D) {
         return true;
      } else {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alh) {
            ☃.a((og)((alh)☃));
            ☃.b(na.Y);
         }

         return true;
      }
   }

   public static void a(boolean var0, adm var1, cj var2) {
      alz ☃ = ☃.p(☃);
      akw ☃x = ☃.s(☃);
      N = true;
      if (☃) {
         ☃.a(☃, afi.am.Q().a(a, ☃.b(a)), 3);
         ☃.a(☃, afi.am.Q().a(a, ☃.b(a)), 3);
      } else {
         ☃.a(☃, afi.al.Q().a(a, ☃.b(a)), 3);
         ☃.a(☃, afi.al.Q().a(a, ☃.b(a)), 3);
      }

      N = false;
      if (☃x != null) {
         ☃x.D();
         ☃.a(☃, ☃x);
      }
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alh();
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(a, ☃.aP().d());
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pr var4, zx var5) {
      ☃.a(☃, ☃.a(a, ☃.aP().d()), 2);
      if (☃.s()) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alh) {
            ((alh)☃).a(☃.q());
         }
      }
   }

   @Override
   public void b(adm var1, cj var2, alz var3) {
      if (!N) {
         akw ☃ = ☃.s(☃);
         if (☃ instanceof alh) {
            oi.a(☃, ☃, (alh)☃);
            ☃.e(☃, this);
         }
      }

      super.b(☃, ☃, ☃);
   }

   @Override
   public boolean O() {
      return true;
   }

   @Override
   public int l(adm var1, cj var2) {
      return xi.a(☃.s(☃));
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
      cq ☃ = cq.a(☃);
      if (☃.k() == cq.a.b) {
         ☃ = cq.c;
      }

      return this.Q().a(a, ☃);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a).a();
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
