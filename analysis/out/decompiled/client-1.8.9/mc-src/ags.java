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
      return new aug(☃.n(), ☃.o(), ☃.p(), ☃.n() + 1, ☃.o() + 1, ☃.p() + 1);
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
      int ☃ = ☃.b(a);
      if (!this.f(☃, ☃) && !☃.C(☃.a())) {
         if (☃ > 0) {
            ☃.a(☃, ☃.a(a, ☃ - 1), 2);
         } else if (!this.e(☃, ☃)) {
            ☃.a(☃, afi.d.Q());
         }
      } else if (☃ < 7) {
         ☃.a(☃, ☃.a(a, 7), 2);
      }
   }

   @Override
   public void a(adm var1, cj var2, pk var3, float var4) {
      if (☃ instanceof pr) {
         if (!☃.D && ☃.s.nextFloat() < ☃ - 0.5F) {
            if (!(☃ instanceof wn) && !☃.Q().b("mobGriefing")) {
               return;
            }

            ☃.a(☃, afi.d.Q());
         }

         super.a(☃, ☃, ☃, ☃);
      }
   }

   private boolean e(adm var1, cj var2) {
      afh ☃ = ☃.p(☃.a()).c();
      return ☃ instanceof afz || ☃ instanceof ajx;
   }

   private boolean f(adm var1, cj var2) {
      for (cj.a ☃ : cj.b(☃.a(-4, 0, -4), ☃.a(4, 1, 4))) {
         if (☃.p(☃).c().t() == arm.h) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      super.a(☃, ☃, ☃, ☃);
      if (☃.p(☃.a()).c().t().a()) {
         ☃.a(☃, afi.d.Q());
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      switch (☃) {
         case b:
            return true;
         case c:
         case d:
         case e:
         case f:
            afh ☃ = ☃.p(☃).c();
            return !☃.c() && ☃ != afi.ak;
         default:
            return super.a(☃, ☃, ☃);
      }
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return afi.d.a(afi.d.Q().a(agf.a, agf.a.a), ☃, ☃);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zw.a(afi.d);
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, ☃ & 7);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a);
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
