package mc;
import net.badlion.a.aCN;
import net.badlion.clientcommon.util.W;

public class avp {
   public static final jy b = new jy("textures/gui/options_background.png");
   public static final jy c = new jy("textures/gui/container/stats_icons.png");
   public static final jy d = new jy("textures/gui/icons.png");
   protected float e;

   public boolean isButtonOccludedByOtherGui(int var1, int var2) {
      return false;
   }

   protected void a(int var1, int var2, int var3, int var4) {
      if (var2 < var1) {
         int var5 = var1;
         var1 = var2;
         var2 = var5;
      }

      a(var1, var3, var2 + 1, var3 + 1, var4);
   }

   protected void b(int var1, int var2, int var3, int var4) {
      if (var3 < var2) {
         int var5 = var2;
         var2 = var3;
         var3 = var5;
      }

      a(var1, var2 + 1, var1 + 1, var3, var4);
   }

   public static void a(int var0, int var1, int var2, int var3, int var4) {
      if (var0 < var2) {
         int var5 = var0;
         var0 = var2;
         var2 = var5;
      }

      if (var1 < var3) {
         int var11 = var1;
         var1 = var3;
         var3 = var11;
      }

      float var12 = (var4 >> 24 & 0xFF) / 255.0F;
      float var6 = (var4 >> 16 & 0xFF) / 255.0F;
      float var7 = (var4 >> 8 & 0xFF) / 255.0F;
      float var8 = (var4 & 0xFF) / 255.0F;
      bfx var9 = bfx.a();
      bfd var10 = var9.c();
      bfl.l();
      bfl.x();
      bfl.a(770, 771, 1, 0);
      bfl.c(var6, var7, var8, var12);
      var10.a(7, bms.e);
      var10.b((double)var0, (double)var3, 0.0).d();
      var10.b((double)var2, (double)var3, 0.0).d();
      var10.b((double)var2, (double)var1, 0.0).d();
      var10.b((double)var0, (double)var1, 0.0).d();
      var9.b();
      bfl.w();
      bfl.k();
   }

   public static void drawChromaRect(float var0, float var1, float var2, float var3, aCN var4) {
      int var5;
      int var6;
      int var7;
      int var8;
      if (var4.bqU() == aCN.a.GRADIENT) {
         var5 = var4.a(aCN.b.TOP_LEFT, var0, var1, var2 - var0, var3 - var1);
         var6 = var4.a(aCN.b.TOP_RIGHT, var0, var1, var2 - var0, var3 - var1);
         var7 = var4.a(aCN.b.BOTTOM_RIGHT, var0, var1, var2 - var0, var3 - var1);
         var8 = var4.a(aCN.b.BOTTOM_LEFT, var0, var1, var2 - var0, var3 - var1);
      } else {
         var5 = W.a(var4.brd(), var0, var1);
         var6 = W.a(var4.brd(), var2, var1);
         var7 = W.a(var4.brd(), var2, var3);
         var8 = W.a(var4.brd(), var0, var3);
      }

      float var9 = (var5 >> 24 & 0xFF) / 255.0F * var4.getAlpha();
      float var10 = (var5 >> 16 & 0xFF) / 255.0F;
      float var11 = (var5 >> 8 & 0xFF) / 255.0F;
      float var12 = (var5 & 0xFF) / 255.0F;
      float var13 = (var6 >> 24 & 0xFF) / 255.0F * var4.getAlpha();
      float var14 = (var6 >> 16 & 0xFF) / 255.0F;
      float var15 = (var6 >> 8 & 0xFF) / 255.0F;
      float var16 = (var6 & 0xFF) / 255.0F;
      float var17 = (var7 >> 24 & 0xFF) / 255.0F * var4.getAlpha();
      float var18 = (var7 >> 16 & 0xFF) / 255.0F;
      float var19 = (var7 >> 8 & 0xFF) / 255.0F;
      float var20 = (var7 & 0xFF) / 255.0F;
      float var21 = (var8 >> 24 & 0xFF) / 255.0F * var4.getAlpha();
      float var22 = (var8 >> 16 & 0xFF) / 255.0F;
      float var23 = (var8 >> 8 & 0xFF) / 255.0F;
      float var24 = (var8 & 0xFF) / 255.0F;
      bfl.x();
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.j(7425);
      bfx var25 = bfx.a();
      bfd var26 = var25.c();
      var26.a(7, bms.f);
      var26.b((double)var2, (double)var1, 0.0).a(var14, var15, var16, var13).d();
      var26.b((double)var0, (double)var1, 0.0).a(var10, var11, var12, var9).d();
      var26.b((double)var0, (double)var3, 0.0).a(var22, var23, var24, var21).d();
      var26.b((double)var2, (double)var3, 0.0).a(var18, var19, var20, var17).d();
      var25.b();
      bfl.j(7424);
      bfl.k();
      bfl.w();
   }

   protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = (var5 >> 24 & 0xFF) / 255.0F;
      float var8 = (var5 >> 16 & 0xFF) / 255.0F;
      float var9 = (var5 >> 8 & 0xFF) / 255.0F;
      float var10 = (var5 & 0xFF) / 255.0F;
      float var11 = (var6 >> 24 & 0xFF) / 255.0F;
      float var12 = (var6 >> 16 & 0xFF) / 255.0F;
      float var13 = (var6 >> 8 & 0xFF) / 255.0F;
      float var14 = (var6 & 0xFF) / 255.0F;
      bfl.x();
      bfl.l();
      bfl.c();
      bfl.a(770, 771, 1, 0);
      bfl.j(7425);
      bfx var15 = bfx.a();
      bfd var16 = var15.c();
      var16.a(7, bms.f);
      var16.b((double)var3, (double)var2, (double)this.e).a(var8, var9, var10, var7).d();
      var16.b((double)var1, (double)var2, (double)this.e).a(var8, var9, var10, var7).d();
      var16.b((double)var1, (double)var4, (double)this.e).a(var12, var13, var14, var11).d();
      var16.b((double)var3, (double)var4, (double)this.e).a(var12, var13, var14, var11).d();
      var15.b();
      bfl.j(7424);
      bfl.k();
      bfl.d();
      bfl.w();
   }

   public void a(avn var1, String var2, int var3, int var4, int var5) {
      var1.a(var2, (float)(var3 - var1.a(var2) / 2), (float)var4, var5);
   }

   public void c(avn var1, String var2, int var3, int var4, int var5) {
      var1.a(var2, (float)var3, (float)var4, var5);
   }

   public void b(int var1, int var2, int var3, int var4, int var5, int var6) {
      float var7 = 0.00390625F;
      float var8 = 0.00390625F;
      bfx var9 = bfx.a();
      bfd var10 = var9.c();
      var10.a(7, bms.g);
      var10.b((double)(var1 + 0), (double)(var2 + var6), (double)this.e).a((double)((var3 + 0) * var7), (double)((var4 + var6) * var8)).d();
      var10.b((double)(var1 + var5), (double)(var2 + var6), (double)this.e).a((double)((var3 + var5) * var7), (double)((var4 + var6) * var8)).d();
      var10.b((double)(var1 + var5), (double)(var2 + 0), (double)this.e).a((double)((var3 + var5) * var7), (double)((var4 + 0) * var8)).d();
      var10.b((double)(var1 + 0), (double)(var2 + 0), (double)this.e).a((double)((var3 + 0) * var7), (double)((var4 + 0) * var8)).d();
      var9.b();
   }

   public void a(float var1, float var2, int var3, int var4, int var5, int var6) {
      float var7 = 0.00390625F;
      float var8 = 0.00390625F;
      bfx var9 = bfx.a();
      bfd var10 = var9.c();
      var10.a(7, bms.g);
      var10.b((double)(var1 + 0.0F), (double)(var2 + var6), (double)this.e).a((double)((var3 + 0) * var7), (double)((var4 + var6) * var8)).d();
      var10.b((double)(var1 + var5), (double)(var2 + var6), (double)this.e).a((double)((var3 + var5) * var7), (double)((var4 + var6) * var8)).d();
      var10.b((double)(var1 + var5), (double)(var2 + 0.0F), (double)this.e).a((double)((var3 + var5) * var7), (double)((var4 + 0) * var8)).d();
      var10.b((double)(var1 + 0.0F), (double)(var2 + 0.0F), (double)this.e).a((double)((var3 + 0) * var7), (double)((var4 + 0) * var8)).d();
      var9.b();
   }

   public void a(int var1, int var2, bmi var3, int var4, int var5) {
      bfx var6 = bfx.a();
      bfd var7 = var6.c();
      var7.a(7, bms.g);
      var7.b((double)(var1 + 0), (double)(var2 + var5), (double)this.e).a((double)var3.e(), (double)var3.h()).d();
      var7.b((double)(var1 + var4), (double)(var2 + var5), (double)this.e).a((double)var3.f(), (double)var3.h()).d();
      var7.b((double)(var1 + var4), (double)(var2 + 0), (double)this.e).a((double)var3.f(), (double)var3.g()).d();
      var7.b((double)(var1 + 0), (double)(var2 + 0), (double)this.e).a((double)var3.e(), (double)var3.g()).d();
      var6.b();
   }

   public static void a(int var0, int var1, float var2, float var3, int var4, int var5, float var6, float var7) {
      float var8 = 1.0F / var6;
      float var9 = 1.0F / var7;
      bfx var10 = bfx.a();
      bfd var11 = var10.c();
      var11.a(7, bms.g);
      var11.b((double)var0, (double)(var1 + var5), 0.0).a((double)(var2 * var8), (double)((var3 + var5) * var9)).d();
      var11.b((double)(var0 + var4), (double)(var1 + var5), 0.0).a((double)((var2 + var4) * var8), (double)((var3 + var5) * var9)).d();
      var11.b((double)(var0 + var4), (double)var1, 0.0).a((double)((var2 + var4) * var8), (double)(var3 * var9)).d();
      var11.b((double)var0, (double)var1, 0.0).a((double)(var2 * var8), (double)(var3 * var9)).d();
      var10.b();
   }

   public static void a(int var0, int var1, float var2, float var3, int var4, int var5, int var6, int var7, float var8, float var9) {
      drawScaledCustomSizeModalRect(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public static void drawScaledCustomSizeModalRect(
      double var0, double var2, float var4, float var5, double var6, double var8, double var10, double var12, float var14, float var15
   ) {
      float var16 = 1.0F / var14;
      float var17 = 1.0F / var15;
      bfx var18 = bfx.a();
      bfd var19 = var18.c();
      var19.a(7, bms.g);
      var19.b(var0, var2 + var12, 0.0).a((double)(var4 * var16), (double)((var5 + (float)var8) * var17)).d();
      var19.b(var0 + var10, var2 + var12, 0.0).a((double)((var4 + (float)var6) * var16), (double)((var5 + (float)var8) * var17)).d();
      var19.b(var0 + var10, var2, 0.0).a((double)((var4 + (float)var6) * var16), (double)(var5 * var17)).d();
      var19.b(var0, var2, 0.0).a((double)(var4 * var16), (double)(var5 * var17)).d();
      var18.b();
   }
}
