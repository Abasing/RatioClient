import java.util.List;

public class akn extends afm {
   protected akn() {
      float ☃ = 0.5F;
      float ☃x = 0.015625F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, ☃x, 0.5F + ☃);
      this.a(yz.c);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      if (☃ == null || !(☃ instanceof ux)) {
         super.a(☃, ☃, ☃, ☃, ☃, ☃);
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return new aug(☃.n() + this.B, ☃.o() + this.C, ☃.p() + this.D, ☃.n() + this.E, ☃.o() + this.F, ☃.p() + this.G);
   }

   @Override
   public int H() {
      return 7455580;
   }

   @Override
   public int h(alz var1) {
      return 7455580;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return 2129968;
   }

   @Override
   protected boolean c(afh var1) {
      return ☃ == afi.j;
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      if (☃.o() >= 0 && ☃.o() < 256) {
         alz ☃ = ☃.p(☃.b());
         return ☃.c().t() == arm.h && ☃.b(ahv.b) == 0;
      } else {
         return false;
      }
   }

   @Override
   public int c(alz var1) {
      return 0;
   }
}
