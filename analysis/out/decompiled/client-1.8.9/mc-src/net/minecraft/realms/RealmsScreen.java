package net.minecraft.realms;

import com.mojang.util.UUIDTypeAdapter;
import java.util.List;

public class RealmsScreen {
   public static final int SKIN_HEAD_U = 8;
   public static final int SKIN_HEAD_V = 8;
   public static final int SKIN_HEAD_WIDTH = 8;
   public static final int SKIN_HEAD_HEIGHT = 8;
   public static final int SKIN_HAT_U = 40;
   public static final int SKIN_HAT_V = 8;
   public static final int SKIN_HAT_WIDTH = 8;
   public static final int SKIN_HAT_HEIGHT = 8;
   public static final int SKIN_TEX_WIDTH = 64;
   public static final int SKIN_TEX_HEIGHT = 64;
   protected ave minecraft;
   public int width;
   public int height;
   private awr proxy = new awr(this);

   public awr getProxy() {
      return this.proxy;
   }

   public void init() {
   }

   public void init(ave var1, int var2, int var3) {
   }

   public void drawCenteredString(String var1, int var2, int var3, int var4) {
      this.proxy.a(☃, ☃, ☃, ☃);
   }

   public void drawString(String var1, int var2, int var3, int var4) {
      this.drawString(☃, ☃, ☃, ☃, true);
   }

   public void drawString(String var1, int var2, int var3, int var4, boolean var5) {
      this.proxy.a(☃, ☃, ☃, ☃, false);
   }

   public void blit(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.proxy.b(☃, ☃, ☃, ☃, ☃, ☃);
   }

   public static void blit(int var0, int var1, float var2, float var3, int var4, int var5, int var6, int var7, float var8, float var9) {
      avp.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   public static void blit(int var0, int var1, float var2, float var3, int var4, int var5, float var6, float var7) {
      avp.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void fillGradient(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.proxy.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void renderBackground() {
      this.proxy.c();
   }

   public boolean isPauseScreen() {
      return this.proxy.d();
   }

   public void renderBackground(int var1) {
      this.proxy.b_(☃);
   }

   public void render(int var1, int var2, float var3) {
      for (int ☃ = 0; ☃ < this.proxy.j().size(); ☃++) {
         this.proxy.j().get(☃).render(☃, ☃);
      }
   }

   public void renderTooltip(zx var1, int var2, int var3) {
      this.proxy.a(☃, ☃, ☃);
   }

   public void renderTooltip(String var1, int var2, int var3) {
      this.proxy.a(☃, ☃, ☃);
   }

   public void renderTooltip(List<String> var1, int var2, int var3) {
      this.proxy.a(☃, ☃, ☃);
   }

   public static void bindFace(String var0, String var1) {
      jy ☃ = bet.c(☃);
      if (☃ == null) {
         ☃ = bmz.a(UUIDTypeAdapter.fromString(☃));
      }

      bet.a(☃, ☃);
      ave.A().P().a(☃);
   }

   public static void bind(String var0) {
      jy ☃ = new jy(☃);
      ave.A().P().a(☃);
   }

   public void tick() {
   }

   public int width() {
      return this.proxy.l;
   }

   public int height() {
      return this.proxy.m;
   }

   public int fontLineHeight() {
      return this.proxy.h();
   }

   public int fontWidth(String var1) {
      return this.proxy.c(☃);
   }

   public void fontDrawShadow(String var1, int var2, int var3, int var4) {
      this.proxy.b(☃, ☃, ☃, ☃);
   }

   public List<String> fontSplit(String var1, int var2) {
      return this.proxy.a(☃, ☃);
   }

   public void buttonClicked(RealmsButton var1) {
   }

   public static RealmsButton newButton(int var0, int var1, int var2, String var3) {
      return new RealmsButton(☃, ☃, ☃, ☃);
   }

   public static RealmsButton newButton(int var0, int var1, int var2, int var3, int var4, String var5) {
      return new RealmsButton(☃, ☃, ☃, ☃, ☃, ☃);
   }

   public void buttonsClear() {
      this.proxy.i();
   }

   public void buttonsAdd(RealmsButton var1) {
      this.proxy.a(☃);
   }

   public List<RealmsButton> buttons() {
      return this.proxy.j();
   }

   public void buttonsRemove(RealmsButton var1) {
      this.proxy.b(☃);
   }

   public RealmsEditBox newEditBox(int var1, int var2, int var3, int var4, int var5) {
      return new RealmsEditBox(☃, ☃, ☃, ☃, ☃);
   }

   public void mouseClicked(int var1, int var2, int var3) {
   }

   public void mouseEvent() {
   }

   public void keyboardEvent() {
   }

   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void mouseDragged(int var1, int var2, int var3, long var4) {
   }

   public void keyPressed(char var1, int var2) {
   }

   public void confirmResult(boolean var1, int var2) {
   }

   public static String getLocalizedString(String var0) {
      return bnq.a(☃);
   }

   public static String getLocalizedString(String var0, Object... var1) {
      return bnq.a(☃, ☃);
   }

   public RealmsAnvilLevelStorageSource getLevelStorageSource() {
      return new RealmsAnvilLevelStorageSource(ave.A().f());
   }

   public void removed() {
   }
}
