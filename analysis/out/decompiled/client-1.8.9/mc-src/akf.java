import com.google.common.base.Predicate;
import java.util.Random;

public class akf extends afh {
   public static final aml a = aml.a("facing", new Predicate<cq>() {
      public boolean a(cq var1) {
         return ☃ != cq.a;
      }
   });

   protected akf() {
      super(arm.q);
      this.j(this.M.b().a(a, cq.b));
      this.a(true);
      this.a(yz.c);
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

   private boolean e(adm var1, cj var2) {
      if (adm.a(☃, ☃)) {
         return true;
      } else {
         afh ☃ = ☃.p(☃).c();
         return ☃ instanceof agt || ☃ == afi.w || ☃ == afi.bZ || ☃ == afi.cG;
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq ☃ : a.c()) {
         if (this.a(☃, ☃, ☃)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(adm var1, cj var2, cq var3) {
      cj ☃ = ☃.a(☃.d());
      boolean ☃x = ☃.k().c();
      return ☃x && ☃.d(☃, true) || ☃.equals(cq.b) && this.e(☃, ☃);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      if (this.a(☃, ☃, ☃)) {
         return this.Q().a(a, ☃);
      } else {
         for (cq ☃ : cq.c.a) {
            if (☃.d(☃.a(☃.d()), true)) {
               return this.Q().a(a, ☃);
            }
         }

         return this.Q();
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.f(☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(☃, ☃, ☃);
   }

   protected boolean e(adm var1, cj var2, alz var3) {
      if (!this.f(☃, ☃, ☃)) {
         return true;
      } else {
         cq ☃ = ☃.b(a);
         cq.a ☃x = ☃.k();
         cq ☃xx = ☃.d();
         boolean ☃xxx = false;
         if (☃x.c() && !☃.d(☃.a(☃xx), true)) {
            ☃xxx = true;
         } else if (☃x.b() && !this.e(☃, ☃.a(☃xx))) {
            ☃xxx = true;
         }

         if (☃xxx) {
            this.b(☃, ☃, ☃, 0);
            ☃.g(☃);
            return true;
         } else {
            return false;
         }
      }
   }

   protected boolean f(adm var1, cj var2, alz var3) {
      if (☃.c() == this && this.a(☃, ☃, ☃.b(a))) {
         return true;
      } else {
         if (☃.p(☃).c() == this) {
            this.b(☃, ☃, ☃, 0);
            ☃.g(☃);
         }

         return false;
      }
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      cq ☃ = ☃.p(☃).b(a);
      float ☃x = 0.15F;
      if (☃ == cq.f) {
         this.a(0.0F, 0.2F, 0.5F - ☃x, ☃x * 2.0F, 0.8F, 0.5F + ☃x);
      } else if (☃ == cq.e) {
         this.a(1.0F - ☃x * 2.0F, 0.2F, 0.5F - ☃x, 1.0F, 0.8F, 0.5F + ☃x);
      } else if (☃ == cq.d) {
         this.a(0.5F - ☃x, 0.2F, 0.0F, 0.5F + ☃x, 0.8F, ☃x * 2.0F);
      } else if (☃ == cq.c) {
         this.a(0.5F - ☃x, 0.2F, 1.0F - ☃x * 2.0F, 0.5F + ☃x, 0.8F, 1.0F);
      } else {
         ☃x = 0.1F;
         this.a(0.5F - ☃x, 0.0F, 0.5F - ☃x, 0.5F + ☃x, 0.6F, 0.5F + ☃x);
      }

      return super.a(☃, ☃, ☃, ☃);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      cq ☃ = ☃.b(a);
      double ☃x = ☃.n() + 0.5;
      double ☃xx = ☃.o() + 0.7;
      double ☃xxx = ☃.p() + 0.5;
      double ☃xxxx = 0.22;
      double ☃xxxxx = 0.27;
      if (☃.k().c()) {
         cq ☃xxxxxx = ☃.d();
         ☃.a(cy.l, ☃x + ☃xxxxx * ☃xxxxxx.g(), ☃xx + ☃xxxx, ☃xxx + ☃xxxxx * ☃xxxxxx.i(), 0.0, 0.0, 0.0);
         ☃.a(cy.A, ☃x + ☃xxxxx * ☃xxxxxx.g(), ☃xx + ☃xxxx, ☃xxx + ☃xxxxx * ☃xxxxxx.i(), 0.0, 0.0, 0.0);
      } else {
         ☃.a(cy.l, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
         ☃.a(cy.A, ☃x, ☃xx, ☃xxx, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      alz ☃ = this.Q();
      switch (☃) {
         case 1:
            ☃ = ☃.a(a, cq.f);
            break;
         case 2:
            ☃ = ☃.a(a, cq.e);
            break;
         case 3:
            ☃ = ☃.a(a, cq.d);
            break;
         case 4:
            ☃ = ☃.a(a, cq.c);
            break;
         case 5:
         default:
            ☃ = ☃.a(a, cq.b);
      }

      return ☃;
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      switch ((cq)☃.b(a)) {
         case f:
            ☃ |= 1;
            break;
         case e:
            ☃ |= 2;
            break;
         case d:
            ☃ |= 3;
            break;
         case c:
            ☃ |= 4;
            break;
         case a:
         case b:
         default:
            ☃ |= 5;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
