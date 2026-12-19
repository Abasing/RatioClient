import java.util.List;

public class akn extends afm {
   protected akn() {
      float snowman = 0.5F;
      float snowmanx = 0.015625F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, snowmanx, 0.5F + snowman);
      this.a(yz.c);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
      if (snowman == null || !(snowman instanceof ux)) {
         super.a(snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return new aug(snowman.n() + this.B, snowman.o() + this.C, snowman.p() + this.D, snowman.n() + this.E, snowman.o() + this.F, snowman.p() + this.G);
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
      return snowman == afi.j;
   }

   @Override
   public boolean f(adm var1, cj var2, alz var3) {
      if (snowman.o() >= 0 && snowman.o() < 256) {
         alz snowman = snowman.p(snowman.b());
         return snowman.c().t() == arm.h && snowman.b(ahv.b) == 0;
      } else {
         return false;
      }
   }

   @Override
   public int c(alz var1) {
      return 0;
   }
}
