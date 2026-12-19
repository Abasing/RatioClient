import java.util.Random;

public class ahf extends agr {
   @Override
   public zw a(alz var1, Random var2, int var3) {
      if (snowman > 3) {
         snowman = 3;
      }

      return snowman.nextInt(10 - snowman * 3) == 0 ? zy.ak : zw.a(this);
   }

   @Override
   public arn g(alz var1) {
      return arn.m;
   }
}
