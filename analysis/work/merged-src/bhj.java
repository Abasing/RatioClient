import java.util.List;
import net.badlion.a.aCN;
import net.badlion.a.aQu;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.h;
import net.optifine.CustomColors;
import net.optifine.shaders.Shaders;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class bhj extends bhd<aln> {
   private static final jy c = new jy("textures/entity/sign.png");
   private final bbx d = new bbx();
   private static double textRenderDistanceSq = 4096.0;
   private final aCN color = new aCN(-16777216);

   public void a(aln var1, double var2, double var4, double var6, float var8, int var9) {
      afh var10 = var1.w();
      aF.glPushMatrix();
      aF.identity(false);
      float var11 = 0.6666667F;
      if (var10 == afi.an) {
         aF.glTranslatef((float)var2 + 0.5F, (float)var4 + 0.75F * var11, (float)var6 + 0.5F);
         float var12 = var1.u() * 360 / 16.0F;
         aF.glRotatef(-var12, 0.0F, 1.0F, 0.0F);
         this.d.b.j = true;
      } else {
         int var26 = var1.u();
         float var13 = 0.0F;
         if (var26 == 2) {
            var13 = 180.0F;
         }

         if (var26 == 4) {
            var13 = 90.0F;
         }

         if (var26 == 5) {
            var13 = -90.0F;
         }

         aF.glTranslatef((float)var2 + 0.5F, (float)var4 + 0.75F * var11, (float)var6 + 0.5F);
         aF.glRotatef(-var13, 0.0F, 1.0F, 0.0F);
         aF.glTranslatef(0.0F, -0.3125F, -0.4375F);
         this.d.b.j = false;
      }

      if (var9 >= 0) {
         this.a(a[var9]);
         bfl.n(5890);
         bfl.E();
         bfl.a(4.0F, 2.0F, 1.0F);
         bfl.b(0.0625F, 0.0625F, 0.0625F);
         bfl.n(5888);
      } else {
         this.a(c);
      }

      bfl.B();
      bfl.E();
      bfl.a(var11, -var11, -var11);
      this.d.a();
      bfl.F();
      aln var27 = null;
      if (ave.A().m != null && ave.A().m instanceof aze) {
         aze var28 = (aze)ave.A().m;
         var27 = var28.a;
      }

      if (isRenderText(var1)) {
         boolean var29 = h.cCx;
         h.cCx = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations();

         try {
            avn var14 = this.c();
            float var15 = 0.015625F * var11;
            aF.glTranslatef(0.0F, 0.5F * var11, 0.07F * var11);
            aF.glScalef(var15, -var15, var15);
            GL11.glNormal3f(0.0F, 0.0F, -1.0F * var15);
            bfl.a(false);
            bfl.a(770, 771, 1, 0);
            int var16 = 0;
            if (Config.isCustomColors()) {
               var16 = CustomColors.getSignTextColor(var16);
            }

            if (var9 < 0) {
               for (int var17 = 0; var17 < var1.a.length; var17++) {
                  if (var1.a[var17] != null) {
                     eu var18 = var1.a[var17];
                     String var19 = var1.unformattedText[var17];
                     if (var19 == null) {
                        var19 = var18.c();
                        var1.unformattedText[var17] = var19;
                     }

                     boolean var20 = var19.isEmpty();
                     String var21 = var1.formattedText[var17];
                     if (var21 == null) {
                        List var22 = avu.a(var18, 90, var14, false, true);
                        var21 = var22 != null && var22.size() > 0 ? ((eu)var22.get(0)).d() : "";
                        var1.formattedText[var17] = var21;
                     }

                     if (var17 == var1.f) {
                        var21 = "> " + var21 + " <";
                        var14.a(var21, -var14.a(var21) / 2, var17 * 10 - var1.a.length * 5, var16);
                     } else if (!var20) {
                        if (!var1.equals(var27) && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
                           aCN var31 = this.color;
                           var16 |= -16777216;
                           if (var31.brc() != var16) {
                              var31.setColor(var16);
                           }

                           db.jn
                              .a(
                                 net.badlion.clientcommon.util.bk.b.SIGN,
                                 (MutableInt)var1.renderIdList.get(var17),
                                 new aQu(var1.a[var17]),
                                 -var14.a(var21) / 2,
                                 var17 * 10 - var1.a.length * 5,
                                 var31,
                                 false
                              );
                        } else {
                           var14.a(var21, -var14.a(var21) / 2, var17 * 10 - var1.a.length * 5, var16);
                        }
                     }
                  }
               }
            }
         } finally {
            h.cCx = var29;
         }
      }

      bfl.a(true);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      aF.glPopMatrix();
      if (var9 >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }

   private static boolean isRenderText(aln var0) {
      if (Shaders.isShadowPass) {
         return false;
      } else if (Config.getMinecraft().m instanceof aze) {
         return true;
      } else {
         if (!Config.zoomMode && var0.f < 0) {
            pk var1 = Config.getMinecraft().ac();
            double var2 = var0.a(var1.s, var1.t, var1.u);
            if (var2 > textRenderDistanceSq) {
               return false;
            }
         }

         return true;
      }
   }

   public static void updateTextRenderDistance() {
      ave var0 = Config.getMinecraft();
      double var1 = Config.limit(var0.t.aI, 1.0F, 120.0F);
      double var3 = Math.max(1.5 * var0.e / var1, 16.0);
      textRenderDistanceSq = var3 * var3;
   }
}
