import java.util.Random;

public class acg extends aci {
   protected acg(int var1, jy var2, int var3) {
      super(☃, ☃, ☃, acj.j);
      this.c("durability");
   }

   @Override
   public int a(int var1) {
      return 5 + (☃ - 1) * 8;
   }

   @Override
   public int b(int var1) {
      return super.a(☃) + 50;
   }

   @Override
   public int b() {
      return 3;
   }

   @Override
   public boolean a(zx var1) {
      return ☃.e() ? true : super.a(☃);
   }

   public static boolean a(zx var0, int var1, Random var2) {
      return ☃.b() instanceof yj && ☃.nextFloat() < 0.6F ? false : ☃.nextInt(☃ + 1) > 0;
   }
}
