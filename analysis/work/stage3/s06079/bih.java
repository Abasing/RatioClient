package mc;
import net.badlion.a.db;
import net.badlion.clientcommon.hooks.l;
import org.lwjgl.opengl.GL11;

public class bih extends biv<wq> {
   private static final jy a = new jy("textures/entity/arrow.png");

   public bih(biu var1) {
      super(var1);
   }

   public void a(wq var1, double var2, double var4, double var6, float var8, float var9) {
      if (!var1.i || !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideGroundArrows().isTrue()) {
         boolean var10 = var1.customCosmetic != null
            && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isTrue();
         if (!var10) {
            this.c(var1);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.E();
         bfl.b((float)var2, (float)var4, (float)var6);
         bfl.b(var1.A + (var1.y - var1.A) * var9 - 90.0F, 0.0F, 1.0F, 0.0F);
         bfl.b(var1.B + (var1.z - var1.B) * var9, 0.0F, 0.0F, 1.0F);
         bfx var11 = bfx.a();
         bfd var12 = var11.c();
         byte var13 = 0;
         float var14 = 0.0F;
         float var15 = 0.5F;
         float var16 = (0 + var13 * 10) / 32.0F;
         float var17 = (5 + var13 * 10) / 32.0F;
         float var18 = 0.0F;
         float var19 = 0.15625F;
         float var20 = (5 + var13 * 10) / 32.0F;
         float var21 = (10 + var13 * 10) / 32.0F;
         float var22 = 0.05625F;
         bfl.B();
         float var23 = var1.b - var9;
         if (var23 > 0.0F) {
            float var24 = -ns.a(var23 * 3.0F) * var23;
            bfl.b(var24, 0.0F, 0.0F, 1.0F);
         }

         bfl.b(45.0F, 1.0F, 0.0F, 0.0F);
         bfl.a(var22, var22, var22);
         bfl.b(-4.0F, 0.0F, 0.0F);
         if (var10) {
            db.getInstance().eY().bsA().aq(var1.customCosmetic);
         } else {
            GL11.glNormal3f(var22, 0.0F, 0.0F);
            var12.a(7, bms.g);
            var12.b(-7.0, -2.0, -2.0).a((double)var18, (double)var20).d();
            var12.b(-7.0, -2.0, 2.0).a((double)var19, (double)var20).d();
            var12.b(-7.0, 2.0, 2.0).a((double)var19, (double)var21).d();
            var12.b(-7.0, 2.0, -2.0).a((double)var18, (double)var21).d();
            var11.b();
            GL11.glNormal3f(-var22, 0.0F, 0.0F);
            var12.a(7, bms.g);
            var12.b(-7.0, 2.0, -2.0).a((double)var18, (double)var20).d();
            var12.b(-7.0, 2.0, 2.0).a((double)var19, (double)var20).d();
            var12.b(-7.0, -2.0, 2.0).a((double)var19, (double)var21).d();
            var12.b(-7.0, -2.0, -2.0).a((double)var18, (double)var21).d();
            var11.b();

            for (int var25 = 0; var25 < 4; var25++) {
               bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
               GL11.glNormal3f(0.0F, 0.0F, var22);
               var12.a(7, bms.g);
               var12.b(-8.0, -2.0, 0.0).a((double)var14, (double)var16).d();
               var12.b(8.0, -2.0, 0.0).a((double)var15, (double)var16).d();
               var12.b(8.0, 2.0, 0.0).a((double)var15, (double)var17).d();
               var12.b(-8.0, 2.0, 0.0).a((double)var14, (double)var17).d();
               var11.b();
            }
         }

         if (var1.c instanceof wn) {
            aui var26 = var1.e(var9);
            l.a(((wn)var1.c).getBadlionEntity(), (float)var26.a, (float)var26.b, (float)var26.c);
         }

         bfl.C();
         bfl.F();
         super.a(var1, var2, var4, var6, var8, var9);
      }
   }

   protected jy a(wq var1) {
      return a;
   }
}
