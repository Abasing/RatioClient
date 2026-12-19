public class aco extends aci {
   protected aco(int var1, jy var2, int var3) {
      super(snowman, snowman, snowman, acj.g);
      this.c("knockback");
   }

   @Override
   public int a(int var1) {
      return 5 + 20 * (snowman - 1);
   }

   @Override
   public int b(int var1) {
      return super.a(snowman) + 50;
   }

   @Override
   public int b() {
      return 2;
   }
}
