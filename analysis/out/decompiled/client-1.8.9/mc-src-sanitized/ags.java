import java.util.Random;

public class ags extends afh {
   public static final amn a = amn.a("moisture", 0, 7);

   protected ags() {
      super(arm.c);
      this.j(this.M.b().a(a, 0));
      this.a(true);
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 0.9375F, 1.0F);
      this.e(255);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return new aug(snowman.n(), snowman.o(), snowman.p(), snowman.n() + 1, snowman.o() + 1, snowman.p() + 1);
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
   public void b(adm var1, cj var2, alz var3, Random var4) {
      int snowman = snowman.b(a);
      if (!this.f(snowman, snowman) && !snowman.C(snowman.a())) {
         if (snowman > 0) {
            snowman.a(snowman, snowman.a(a, snowman - 1), 2);
         } else if (!this.e(snowman, snowman)) {
            snowman.a(snowman, afi.d.Q());
         }
      } else if (snowman < 7) {
         snowman.a(snowman, snowman.a(a, 7), 2);
      }
   }

   @Override
   public void a(adm var1, cj var2, pk var3, float var4) {
      if (snowman instanceof pr) {
         if (!snowman.D && snowman.s.nextFloat() < snowman - 0.5F) {
            if (!(snowman instanceof wn) && !snowman.Q().b("mobGriefing")) {
               return;
            }

            snowman.a(snowman, afi.d.Q());
         }

         super.a(snowman, snowman, snowman, snowman);
      }
   }

   private boolean e(adm var1, cj var2) {
      afh snowman = snowman.p(snowman.a()).c();
      return snowman instanceof afz || snowman instanceof ajx;
   }

   private boolean f(adm var1, cj var2) {
      for (cj.a snowman : cj.b(snowman.a(-4, 0, -4), snowman.a(4, 1, 4))) {
         if (snowman.p(snowman).c().t() == arm.h) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      super.a(snowman, snowman, snowman, snowman);
      if (snowman.p(snowman.a()).c().t().a()) {
         snowman.a(snowman, afi.d.Q());
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      switch (snowman) {
         case b:
            return true;
         case c:
         case d:
         case e:
         case f:
            afh snowman = snowman.p(snowman).c();
            return !snowman.c() && snowman != afi.ak;
         default:
            return super.a(snowman, snowman, snowman);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return afi.d.a(afi.d.Q().a(agf.a, agf.a.a), snowman, snowman);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.d);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, snowman & 7);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
