import java.util.Random;

public class ajl extends afc {
   protected ajl() {
      super(arm.d);
      float snowman = 0.25F;
      float snowmanx = 1.0F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, snowmanx, 0.5F + snowman);
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public aug b(adm var1, cj var2) {
      this.a((adq)snowman, snowman);
      return super.b(snowman, snowman);
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return true;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean g() {
      return true;
   }

   @Override
   public akw a(adm var1, int var2) {
      return new aln();
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.ap;
   }

   @Override
   public zw c(adm var1, cj var2) {
      return zy.ap;
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         akw snowman = snowman.s(snowman);
         return snowman instanceof aln ? ((aln)snowman).b(snowman) : false;
      }
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return !this.e(snowman, snowman) && super.d(snowman, snowman);
   }
}
