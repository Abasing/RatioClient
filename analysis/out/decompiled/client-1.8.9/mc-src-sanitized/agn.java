import java.util.List;
import java.util.Random;

public class agn extends afc {
   protected agn(arm var1) {
      super(snowman);
      this.a(1.0F);
   }

   @Override
   public akw a(adm var1, int var2) {
      return new alp();
   }

   @Override
   public void a(adq var1, cj var2) {
      float snowman = 0.0625F;
      this.a(0.0F, 0.0F, 0.0F, 1.0F, snowman, 1.0F);
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return snowman == cq.a ? super.a(snowman, snowman, snowman) : false;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, aug var4, List<aug> var5, pk var6) {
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
   public int a(Random var1) {
      return 0;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (snowman.m == null && snowman.l == null && !snowman.D) {
         snowman.c(1);
      }
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      double snowman = snowman.n() + snowman.nextFloat();
      double snowmanx = snowman.o() + 0.8F;
      double snowmanxx = snowman.p() + snowman.nextFloat();
      double snowmanxxx = 0.0;
      double snowmanxxxx = 0.0;
      double snowmanxxxxx = 0.0;
      snowman.a(cy.l, snowman, snowmanx, snowmanxx, snowmanxxx, snowmanxxxx, snowmanxxxxx);
   }

   @Override
   public zw c(adm var1, cj var2) {
      return null;
   }

   @Override
   public arn g(alz var1) {
      return arn.E;
   }
}
