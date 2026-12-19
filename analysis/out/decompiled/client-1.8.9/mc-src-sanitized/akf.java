import com.google.common.base.Predicate;
import java.util.Random;

public class akf extends afh {
   public static final aml a = aml.a("facing", new Predicate<cq>() {
      public boolean a(cq var1) {
         return snowman != cq.a;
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
      if (adm.a(snowman, snowman)) {
         return true;
      } else {
         afh snowman = snowman.p(snowman).c();
         return snowman instanceof agt || snowman == afi.w || snowman == afi.bZ || snowman == afi.cG;
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      for (cq snowman : a.c()) {
         if (this.a(snowman, snowman, snowman)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(adm var1, cj var2, cq var3) {
      cj snowman = snowman.a(snowman.d());
      boolean snowmanx = snowman.k().c();
      return snowmanx && snowman.d(snowman, true) || snowman.equals(cq.b) && this.e(snowman, snowman);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      if (this.a(snowman, snowman, snowman)) {
         return this.Q().a(a, snowman);
      } else {
         for (cq snowman : cq.c.a) {
            if (snowman.d(snowman.a(snowman.d()), true)) {
               return this.Q().a(a, snowman);
            }
         }

         return this.Q();
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.f(snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(snowman, snowman, snowman);
   }

   protected boolean e(adm var1, cj var2, alz var3) {
      if (!this.f(snowman, snowman, snowman)) {
         return true;
      } else {
         cq snowman = snowman.b(a);
         cq.a snowmanx = snowman.k();
         cq snowmanxx = snowman.d();
         boolean snowmanxxx = false;
         if (snowmanx.c() && !snowman.d(snowman.a(snowmanxx), true)) {
            snowmanxxx = true;
         } else if (snowmanx.b() && !this.e(snowman, snowman.a(snowmanxx))) {
            snowmanxxx = true;
         }

         if (snowmanxxx) {
            this.b(snowman, snowman, snowman, 0);
            snowman.g(snowman);
            return true;
         } else {
            return false;
         }
      }
   }

   protected boolean f(adm var1, cj var2, alz var3) {
      if (snowman.c() == this && this.a(snowman, snowman, snowman.b(a))) {
         return true;
      } else {
         if (snowman.p(snowman).c() == this) {
            this.b(snowman, snowman, snowman, 0);
            snowman.g(snowman);
         }

         return false;
      }
   }

   @Override
   public auh a(adm var1, cj var2, aui var3, aui var4) {
      cq snowman = snowman.p(snowman).b(a);
      float snowmanx = 0.15F;
      if (snowman == cq.f) {
         this.a(0.0F, 0.2F, 0.5F - snowmanx, snowmanx * 2.0F, 0.8F, 0.5F + snowmanx);
      } else if (snowman == cq.e) {
         this.a(1.0F - snowmanx * 2.0F, 0.2F, 0.5F - snowmanx, 1.0F, 0.8F, 0.5F + snowmanx);
      } else if (snowman == cq.d) {
         this.a(0.5F - snowmanx, 0.2F, 0.0F, 0.5F + snowmanx, 0.8F, snowmanx * 2.0F);
      } else if (snowman == cq.c) {
         this.a(0.5F - snowmanx, 0.2F, 1.0F - snowmanx * 2.0F, 0.5F + snowmanx, 0.8F, 1.0F);
      } else {
         snowmanx = 0.1F;
         this.a(0.5F - snowmanx, 0.0F, 0.5F - snowmanx, 0.5F + snowmanx, 0.6F, 0.5F + snowmanx);
      }

      return super.a(snowman, snowman, snowman, snowman);
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      cq snowman = snowman.b(a);
      double snowmanx = snowman.n() + 0.5;
      double snowmanxx = snowman.o() + 0.7;
      double snowmanxxx = snowman.p() + 0.5;
      double snowmanxxxx = 0.22;
      double snowmanxxxxx = 0.27;
      if (snowman.k().c()) {
         cq snowmanxxxxxx = snowman.d();
         snowman.a(cy.l, snowmanx + snowmanxxxxx * snowmanxxxxxx.g(), snowmanxx + snowmanxxxx, snowmanxxx + snowmanxxxxx * snowmanxxxxxx.i(), 0.0, 0.0, 0.0);
         snowman.a(cy.A, snowmanx + snowmanxxxxx * snowmanxxxxxx.g(), snowmanxx + snowmanxxxx, snowmanxxx + snowmanxxxxx * snowmanxxxxxx.i(), 0.0, 0.0, 0.0);
      } else {
         snowman.a(cy.l, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
         snowman.a(cy.A, snowmanx, snowmanxx, snowmanxxx, 0.0, 0.0, 0.0);
      }
   }

   @Override
   public adf m() {
      return adf.c;
   }

   @Override
   public alz a(int var1) {
      alz snowman = this.Q();
      switch (snowman) {
         case 1:
            snowman = snowman.a(a, cq.f);
            break;
         case 2:
            snowman = snowman.a(a, cq.e);
            break;
         case 3:
            snowman = snowman.a(a, cq.d);
            break;
         case 4:
            snowman = snowman.a(a, cq.c);
            break;
         case 5:
         default:
            snowman = snowman.a(a, cq.b);
      }

      return snowman;
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      switch ((cq)snowman.b(a)) {
         case f:
            snowman |= 1;
            break;
         case e:
            snowman |= 2;
            break;
         case d:
            snowman |= 3;
            break;
         case c:
            snowman |= 4;
            break;
         case a:
         case b:
         default:
            snowman |= 5;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
