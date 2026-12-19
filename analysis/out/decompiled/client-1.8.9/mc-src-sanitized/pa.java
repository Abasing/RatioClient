public class pa extends pe {
   protected pa(int var1, jy var2, boolean var3, int var4) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(pr var1, qf var2, int var3) {
      snowman.m(snowman.bN() - 4 * (snowman + 1));
      super.a(snowman, snowman, snowman);
   }

   @Override
   public void b(pr var1, qf var2, int var3) {
      snowman.m(snowman.bN() + 4 * (snowman + 1));
      super.b(snowman, snowman, snowman);
   }
}
