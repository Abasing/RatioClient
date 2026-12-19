package net.minecraft.realms;

public class RealmsEditBox {
   private final avw editBox;

   public RealmsEditBox(int var1, int var2, int var3, int var4, int var5) {
      this.editBox = new avw(☃, ave.A().k, ☃, ☃, ☃, ☃);
   }

   public String getValue() {
      return this.editBox.b();
   }

   public void tick() {
      this.editBox.a();
   }

   public void setFocus(boolean var1) {
      this.editBox.b(☃);
   }

   public void setValue(String var1) {
      this.editBox.a(☃);
   }

   public void keyPressed(char var1, int var2) {
      this.editBox.a(☃, ☃);
   }

   public boolean isFocused() {
      return this.editBox.m();
   }

   public void mouseClicked(int var1, int var2, int var3) {
      this.editBox.a(☃, ☃, ☃);
   }

   public void render() {
      this.editBox.g();
   }

   public void setMaxLength(int var1) {
      this.editBox.f(☃);
   }

   public void setIsEditable(boolean var1) {
      this.editBox.c(☃);
   }
}
