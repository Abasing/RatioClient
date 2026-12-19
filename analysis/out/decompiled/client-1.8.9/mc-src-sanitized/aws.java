import net.minecraft.realms.RealmsScrolledSelectionList;

public class aws extends awi {
   private final RealmsScrolledSelectionList u;

   public aws(RealmsScrolledSelectionList var1, int var2, int var3, int var4, int var5, int var6) {
      super(ave.A(), snowman, snowman, snowman, snowman, snowman);
      this.u = snowman;
   }

   @Override
   protected int b() {
      return this.u.getItemCount();
   }

   @Override
   protected void a(int var1, boolean var2, int var3, int var4) {
      this.u.selectItem(snowman, snowman, snowman, snowman);
   }

   @Override
   protected boolean a(int var1) {
      return this.u.isSelectedItem(snowman);
   }

   @Override
   protected void a() {
      this.u.renderBackground();
   }

   @Override
   protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.u.renderItem(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public int e() {
      return super.b;
   }

   public int f() {
      return super.j;
   }

   public int g() {
      return super.i;
   }

   @Override
   protected int k() {
      return this.u.getMaxPosition();
   }

   @Override
   protected int d() {
      return this.u.getScrollbarPosition();
   }

   @Override
   public void p() {
      super.p();
   }
}
