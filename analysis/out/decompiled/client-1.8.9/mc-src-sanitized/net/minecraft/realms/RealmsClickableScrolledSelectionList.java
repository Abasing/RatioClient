package net.minecraft.realms;

public class RealmsClickableScrolledSelectionList {
   private final awq proxy;

   public RealmsClickableScrolledSelectionList(int var1, int var2, int var3, int var4, int var5) {
      this.proxy = new awq(this, snowman, snowman, snowman, snowman, snowman);
   }

   public void render(int var1, int var2, float var3) {
      this.proxy.a(snowman, snowman, snowman);
   }

   public int width() {
      return this.proxy.e();
   }

   public int ym() {
      return this.proxy.f();
   }

   public int xm() {
      return this.proxy.g();
   }

   protected void renderItem(int var1, int var2, int var3, int var4, Tezzelator var5, int var6, int var7) {
   }

   public void renderItem(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.renderItem(snowman, snowman, snowman, snowman, Tezzelator.instance, snowman, snowman);
   }

   public int getItemCount() {
      return 0;
   }

   public void selectItem(int var1, boolean var2, int var3, int var4) {
   }

   public boolean isSelectedItem(int var1) {
      return false;
   }

   public void renderBackground() {
   }

   public int getMaxPosition() {
      return 0;
   }

   public int getScrollbarPosition() {
      return this.proxy.e() / 2 + 124;
   }

   public void mouseEvent() {
      this.proxy.p();
   }

   public void customMouseEvent(int var1, int var2, int var3, float var4, int var5) {
   }

   public void scroll(int var1) {
      this.proxy.h(snowman);
   }

   public int getScroll() {
      return this.proxy.n();
   }

   protected void renderList(int var1, int var2, int var3, int var4) {
   }

   public void itemClicked(int var1, int var2, int var3, int var4, int var5) {
   }

   public void renderSelected(int var1, int var2, int var3, Tezzelator var4) {
   }

   public void setLeftPos(int var1) {
      this.proxy.i(snowman);
   }
}
