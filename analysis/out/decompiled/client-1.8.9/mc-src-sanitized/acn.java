public class acn extends aci {
   protected acn(int var1, jy var2, int var3, acj var4) {
      super(snowman, snowman, snowman, snowman);
      this.c("fishingSpeed");
   }

   @Override
   public int a(int var1) {
      return 15 + (snowman - 1) * 9;
   }

   @Override
   public int b(int var1) {
      return super.a(snowman) + 50;
   }

   @Override
   public int b() {
      return 3;
   }
}
