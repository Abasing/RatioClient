import net.badlion.a.db;
import net.optifine.shaders.Shaders;
import org.lwjgl.opengl.GL11;

public class bjg extends biv<uo> {
   private static final jy a = new jy("textures/map/map_background.png");
   private final ave e = ave.A();
   private final bov f = new bov("item_frame", "normal");
   private final bov g = new bov("item_frame", "map");
   private bjh h;
   private static double itemRenderDistanceSq = 4096.0;

   public bjg(biu var1, bjh var2) {
      super(var1);
      this.h = var2;
   }

   public void a(uo var1, double var2, double var4, double var6, float var8, float var9) {
      if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideItemFrames().isTrue()) {
         this.a(var1, var2 + var1.b.g() * 0.3F, var4 - 0.25, var6 + var1.b.i() * 0.3F);
      } else {
         bfl.E();
         cj var10 = var1.n();
         double var11 = var10.n() - var1.s + var2;
         double var13 = var10.o() - var1.t + var4;
         double var15 = var10.p() - var1.u + var6;
         bfl.b(var11 + 0.5, var13 + 0.5, var15 + 0.5);
         bfl.b(180.0F - var1.y, 0.0F, 1.0F, 0.0F);
         this.b.a.a(bmh.g);
         bgd var17 = this.e.ae();
         bou var18 = var17.a().b();
         boq var19;
         if (var1.o() != null && var1.o().b() == zy.bd) {
            var19 = var18.a(this.g);
         } else {
            var19 = var18.a(this.f);
         }

         bfl.E();
         bfl.b(-0.5F, -0.5F, -0.5F);
         if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().isTrue() || var1.o() == null || var1.o().b() != zy.bd) {
            var17.b().a(var19, 1.0F, 1.0F, 1.0F, 1.0F);
         }

         bfl.F();
         bfl.b(0.0F, 0.0F, 0.4375F);
         this.b(var1);
         bfl.F();
         this.a(var1, var2 + var1.b.g() * 0.3F, var4 - 0.25, var6 + var1.b.i() * 0.3F);
      }
   }

   protected jy a(uo var1) {
      return null;
   }

   private void b(uo var1) {
      zx var2 = var1.o();
      if (var2 != null) {
         if (!this.isRenderItem(var1)) {
            return;
         }

         if (!Config.zoomMode) {
            bew var3 = this.e.h;
            double var4 = var1.e(var3.s, var3.t, var3.u);
            if (var4 > 4096.0) {
               return;
            }
         }

         uz var12 = new uz(var1.o, 0.0, 0.0, 0.0, var2);
         zw var13 = var12.l().b();
         var12.l().b = 1;
         var12.a = 0.0F;
         bfl.E();
         bfl.f();
         int var5 = var1.p();
         if (var13 instanceof aab) {
            var5 = var5 % 4 * 2;
         }

         bfl.b(var5 * 360.0F / 8.0F, 0.0F, 0.0F, 1.0F);
         if (var13 instanceof aab) {
            this.b.a.a(a);
            bfl.b(180.0F, 0.0F, 0.0F, 1.0F);
            float var14 = 0.0078125F;
            bfl.a(var14, var14, var14);
            bfl.b(-64.0F, -64.0F, 0.0F);
            atg var15 = zy.bd.a(var12.l(), var1.o);
            bfl.b(0.0F, 0.0F, -1.0F);
            if (var15 != null) {
               this.e.o.k().a(var15, true);
            }
         } else {
            bmi var6 = null;
            if (var13 == zy.aQ) {
               var6 = this.e.T().a(bmp.l);
               this.e.P().a(bmh.g);
               if (var6 instanceof bmp) {
                  bmp var7 = (bmp)var6;
                  double var8 = var7.j;
                  double var10 = var7.k;
                  var7.j = 0.0;
                  var7.k = 0.0;
                  var7.a(var1.o, var1.s, var1.u, ns.g(180 + var1.b.b() * 90), false, true);
                  var7.j = var8;
                  var7.k = var10;
               } else {
                  var6 = null;
               }
            }

            bfl.a(0.5F, 0.5F, 0.5F);
            if (!this.h.a(var12.l()) || var13 instanceof aat) {
               bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            }

            bfl.a();
            avc.b();
            this.h.a(var12.l(), bgr.b.g);
            avc.a();
            bfl.b();
            if (var6 != null && var6.k() > 0) {
               var6.j();
            }
         }

         bfl.e();
         bfl.F();
      }
   }

   protected void a(uo var1, double var2, double var4, double var6) {
      if (ave.v() && var1.o() != null && var1.o().s() && this.b.d == var1) {
         float var8 = 1.6F;
         float var9 = 0.016666668F * var8;
         double var10 = var1.h(this.b.c);
         float var12 = var1.av() ? 32.0F : 64.0F;
         if (var10 < var12 * var12) {
            String var13 = var1.o().q();
            if (var1.av()) {
               avn var14 = this.c();
               bfl.E();
               bfl.b((float)var2 + 0.0F, (float)var4 + var1.K + 0.5F, (float)var6);
               GL11.glNormal3f(0.0F, 1.0F, 0.0F);
               bfl.b(-this.b.e, 0.0F, 1.0F, 0.0F);
               bfl.b(this.b.f, 1.0F, 0.0F, 0.0F);
               bfl.a(-var9, -var9, var9);
               bfl.f();
               bfl.b(0.0F, 0.25F / var9, 0.0F);
               bfl.a(false);
               bfl.l();
               bfl.b(770, 771);
               bfx var15 = bfx.a();
               bfd var16 = var15.c();
               int var17 = var14.a(var13) / 2;
               bfl.x();
               var16.a(7, bms.f);
               var16.b((double)(-var17 - 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               var16.b((double)(-var17 - 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               var16.b((double)(var17 + 1), 8.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               var16.b((double)(var17 + 1), -1.0, 0.0).a(0.0F, 0.0F, 0.0F, 0.25F).d();
               var15.b();
               bfl.w();
               bfl.a(true);
               var14.a(var13, -var14.a(var13) / 2, 0, 553648127);
               bfl.e();
               bfl.k();
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.F();
            } else {
               this.a(var1, var13, var2, var4, var6, 64);
            }
         }
      }
   }

   private boolean isRenderItem(uo var1) {
      if (Shaders.isShadowPass) {
         return false;
      } else {
         if (!Config.zoomMode) {
            pk var2 = this.e.ac();
            double var3 = var1.e(var2.s, var2.t, var2.u);
            if (var3 > itemRenderDistanceSq) {
               return false;
            }
         }

         return true;
      }
   }

   public static void updateItemRenderDistance() {
      ave var0 = Config.getMinecraft();
      double var1 = Config.limit(var0.t.aI, 1.0F, 120.0F);
      double var3 = Math.max(6.0 * var0.e / var1, 16.0);
      itemRenderDistanceSq = var3 * var3;
   }
}
