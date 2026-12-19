import java.util.Random;

public class agb extends afm {
   protected agb() {
      super(arm.l);
      float snowman = 0.4F;
      this.a(0.5F - snowman, 0.0F, 0.5F - snowman, 0.5F + snowman, 0.8F, 0.5F + snowman);
   }

   @Override
   public arn g(alz var1) {
      return arn.o;
   }

   @Override
   protected boolean c(afh var1) {
      return snowman == afi.m || snowman == afi.cz || snowman == afi.cu || snowman == afi.d;
   }

   @Override
   public boolean a(adm var1, cj var2) {
      return true;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public void a(adm var1, wn var2, cj var3, alz var4, akw var5) {
      if (!snowman.D && snowman.bZ() != null && snowman.bZ().b() == zy.be) {
         snowman.b(na.ab[afh.a(this)]);
         a(snowman, snowman, new zx(afi.I, 1, 0));
      } else {
         super.a(snowman, snowman, snowman, snowman, snowman);
      }
   }
}
