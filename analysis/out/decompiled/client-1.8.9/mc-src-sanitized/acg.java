import java.util.Random;

public class acg extends aci {
   protected acg(int var1, jy var2, int var3) {
      super(snowman, snowman, snowman, acj.j);
      this.c("durability");
   }

   @Override
   public int a(int var1) {
      return 5 + (snowman - 1) * 8;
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
      return snowman.e() ? true : super.a(snowman);
   }

   public static boolean a(zx var0, int var1, Random var2) {
      return snowman.b() instanceof yj && snowman.nextFloat() < 0.6F ? false : snowman.nextInt(snowman + 1) > 0;
   }
}
