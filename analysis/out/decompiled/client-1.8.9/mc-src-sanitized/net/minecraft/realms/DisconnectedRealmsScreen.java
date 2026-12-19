package net.minecraft.realms;

import java.util.List;

public class DisconnectedRealmsScreen extends RealmsScreen {
   private String title;
   private eu reason;
   private List<String> lines;
   private final RealmsScreen parent;
   private int textHeight;

   public DisconnectedRealmsScreen(RealmsScreen var1, String var2, eu var3) {
      this.parent = snowman;
      this.title = getLocalizedString(snowman);
      this.reason = snowman;
   }

   @Override
   public void init() {
      Realms.setConnectedToRealms(false);
      this.buttonsClear();
      this.lines = this.fontSplit(this.reason.d(), this.width() - 50);
      this.textHeight = this.lines.size() * this.fontLineHeight();
      this.buttonsAdd(newButton(0, this.width() / 2 - 100, this.height() / 2 + this.textHeight / 2 + this.fontLineHeight(), getLocalizedString("gui.back")));
   }

   @Override
   public void keyPressed(char var1, int var2) {
      if (snowman == 1) {
         Realms.setScreen(this.parent);
      }
   }

   @Override
   public void buttonClicked(RealmsButton var1) {
      if (snowman.id() == 0) {
         Realms.setScreen(this.parent);
      }
   }

   @Override
   public void render(int var1, int var2, float var3) {
      this.renderBackground();
      this.drawCenteredString(this.title, this.width() / 2, this.height() / 2 - this.textHeight / 2 - this.fontLineHeight() * 2, 11184810);
      int snowman = this.height() / 2 - this.textHeight / 2;
      if (this.lines != null) {
         for (String snowmanx : this.lines) {
            this.drawCenteredString(snowmanx, this.width() / 2, snowman, 16777215);
            snowman += this.fontLineHeight();
         }
      }

      super.render(snowman, snowman, snowman);
   }
}
