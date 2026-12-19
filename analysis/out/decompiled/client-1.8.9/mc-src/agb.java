import java.util.Random;

public class agb extends afm {
   protected agb() {
      super(arm.l);
      float ☃ = 0.4F;
      this.a(0.5F - ☃, 0.0F, 0.5F - ☃, 0.5F + ☃, 0.8F, 0.5F + ☃);
   }

   @Override
   public arn g(alz var1) {
      return arn.o;
   }

   @Override
   protected boolean c(afh var1) {
      return ☃ == afi.m || ☃ == afi.cz || ☃ == afi.cu || ☃ == afi.d;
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
      if (!☃.D && ☃.bZ() != null && ☃.bZ().b() == zy.be) {
         ☃.b(na.ab[afh.a(this)]);
         a(☃, ☃, new zx(afi.I, 1, 0));
      } else {
         super.a(☃, ☃, ☃, ☃, ☃);
      }
   }
}
