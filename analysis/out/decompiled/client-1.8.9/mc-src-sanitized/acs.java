import java.util.Random;

public class acs extends aci {
   public acs(int var1, jy var2, int var3) {
      super(snowman, snowman, snowman, acj.e);
      this.c("thorns");
   }

   @Override
   public int a(int var1) {
      return 10 + 20 * (snowman - 1);
   }

   @Override
   public int b(int var1) {
      return super.a(snowman) + 50;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public boolean a(zx var1) {
      return snowman.b() instanceof yj ? true : super.a(snowman);
   }

   @Override
   public void b(pr var1, pk var2, int var3) {
      Random snowman = snowman.bc();
      zx snowmanx = ack.a(aci.j, snowman);
      if (a(snowman, snowman)) {
         if (snowman != null) {
            snowman.a(ow.a((pk)snowman), (float)b(snowman, snowman));
            snowman.a("damage.thorns", 0.5F, 1.0F);
         }

         if (snowmanx != null) {
            snowmanx.a(3, snowman);
         }
      } else if (snowmanx != null) {
         snowmanx.a(1, snowman);
      }
   }

   public static boolean a(int var0, Random var1) {
      return snowman <= 0 ? false : snowman.nextFloat() < 0.15F * snowman;
   }

   public static int b(int var0, Random var1) {
      return snowman > 10 ? snowman - 10 : 1 + snowman.nextInt(4);
   }
}
