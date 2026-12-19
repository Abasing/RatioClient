import java.util.Random;

public class ahx extends afh {
   protected ahx() {
      super(arm.C, arn.u);
      this.a(yz.b);
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return zy.bf;
   }

   @Override
   public int a(Random var1) {
      return 3 + snowman.nextInt(5);
   }

   @Override
   public int a(int var1, Random var2) {
      return Math.min(9, this.a(snowman) + snowman.nextInt(1 + snowman));
   }
}
