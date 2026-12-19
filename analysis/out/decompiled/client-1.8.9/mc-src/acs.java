import java.util.Random;

public class acs extends aci {
   public acs(int var1, jy var2, int var3) {
      super(☃, ☃, ☃, acj.e);
      this.c("thorns");
   }

   @Override
   public int a(int var1) {
      return 10 + 20 * (☃ - 1);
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
      return ☃.b() instanceof yj ? true : super.a(☃);
   }

   @Override
   public void b(pr var1, pk var2, int var3) {
      Random ☃ = ☃.bc();
      zx ☃x = ack.a(aci.j, ☃);
      if (a(☃, ☃)) {
         if (☃ != null) {
            ☃.a(ow.a((pk)☃), (float)b(☃, ☃));
            ☃.a("damage.thorns", 0.5F, 1.0F);
         }

         if (☃x != null) {
            ☃x.a(3, ☃);
         }
      } else if (☃x != null) {
         ☃x.a(1, ☃);
      }
   }

   public static boolean a(int var0, Random var1) {
      return ☃ <= 0 ? false : ☃.nextFloat() < 0.15F * ☃;
   }

   public static int b(int var0, Random var1) {
      return ☃ > 10 ? ☃ - 10 : 1 + ☃.nextInt(4);
   }
}
