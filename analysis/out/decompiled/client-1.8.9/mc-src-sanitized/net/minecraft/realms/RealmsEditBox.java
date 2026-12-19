package net.minecraft.realms;

public class RealmsEditBox {
   private final avw editBox;

   public RealmsEditBox(int var1, int var2, int var3, int var4, int var5) {
      this.editBox = new avw(snowman, ave.A().k, snowman, snowman, snowman, snowman);
   }

   public String getValue() {
      return this.editBox.b();
   }

   public void tick() {
      this.editBox.a();
   }

   public void setFocus(boolean var1) {
      this.editBox.b(snowman);
   }

   public void setValue(String var1) {
      this.editBox.a(snowman);
   }

   public void keyPressed(char var1, int var2) {
      this.editBox.a(snowman, snowman);
   }

   public boolean isFocused() {
      return this.editBox.m();
   }

   public void mouseClicked(int var1, int var2, int var3) {
      this.editBox.a(snowman, snowman, snowman);
   }

   public void render() {
      this.editBox.g();
   }

   public void setMaxLength(int var1) {
      this.editBox.f(snowman);
   }

   public void setIsEditable(boolean var1) {
      this.editBox.c(snowman);
   }
}
