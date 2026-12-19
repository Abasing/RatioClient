package net.minecraft.realms;

public class RealmsButton {
   protected static final jy WIDGETS_LOCATION = new jy("textures/gui/widgets.png");
   private awp proxy;

   public RealmsButton(int var1, int var2, int var3, String var4) {
      this.proxy = new awp(this, snowman, snowman, snowman, snowman);
   }

   public RealmsButton(int var1, int var2, int var3, int var4, int var5, String var6) {
      this.proxy = new awp(this, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public avs getProxy() {
      return this.proxy;
   }

   public int id() {
      return this.proxy.c();
   }

   public boolean active() {
      return this.proxy.d();
   }

   public void active(boolean var1) {
      this.proxy.b(snowman);
   }

   public void msg(String var1) {
      this.proxy.a(snowman);
   }

   public int getWidth() {
      return this.proxy.b();
   }

   public int getHeight() {
      return this.proxy.g();
   }

   public int y() {
      return this.proxy.e();
   }

   public void render(int var1, int var2) {
      this.proxy.a(ave.A(), snowman, snowman);
   }

   public void clicked(int var1, int var2) {
   }

   public void released(int var1, int var2) {
   }

   public void blit(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.proxy.b(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public void renderBg(int var1, int var2) {
   }

   public int getYImage(boolean var1) {
      return this.proxy.c(snowman);
   }
}
