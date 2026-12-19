public class acb extends aci {
   public acb(int var1, jy var2, int var3) {
      super(snowman, snowman, snowman, acj.k);
      this.c("arrowDamage");
   }

   @Override
   public int a(int var1) {
      return 1 + (snowman - 1) * 10;
   }

   @Override
   public int b(int var1) {
      return this.a(snowman) + 15;
   }

   @Override
   public int b() {
      return 5;
   }
}
