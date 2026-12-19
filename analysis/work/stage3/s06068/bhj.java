package mc;
import java.util.List;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bk;
import net.badlion.clientcommon.util.h;
import org.lwjgl.opengl.GL11;

public class bhj extends bhd<aln> {
   private static final jy c = new jy("textures/entity/sign.png");
   private final bbx d = new bbx();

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
         int var25 = var1.u();
         float var13 = 0.0F;
         if (var25 == 2) {
            var13 = 180.0F;
         }

         if (var25 == 4) {
            var13 = 90.0F;
         }

         if (var25 == 5) {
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
      aln var26 = null;
      if (ave.A().m != null && ave.A().m instanceof aze) {
         aze var27 = (aze)ave.A().m;
         var26 = var27.a;
      }

      if (this.isSignWritten(var1) || var1.f != -1) {
         boolean var28 = h.cCx;
         h.cCx = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations();

         try {
            avn var14 = this.c();
            float var15 = 0.015625F * var11;
            aF.glTranslatef(0.0F, 0.5F * var11, 0.07F * var11);
            aF.glScalef(var15, -var15, var15);
            GL11.glNormal3f(0.0F, 0.0F, -1.0F * var15);
            bfl.a(false);
            bfl.a(770, 771, 1, 0);
            byte var16 = 0;
            if (var9 < 0) {
               for (int var17 = 0; var17 < var1.a.length; var17++) {
                  if (var1.a[var17] != null) {
                     eu var18 = var1.a[var17];
                     boolean var19 = var18.c().isEmpty();
                     List var20 = avu.a(var18, 90, var14, false, true);
                     String var21 = var20 != null && var20.size() > 0 ? ((eu)var20.get(0)).d() : "";
                     if (var17 == var1.f) {
                        var21 = "> " + var21 + " <";
                        var14.a(var21, -var14.a(var21) / 2, var17 * 10 - var1.a.length * 5, var16);
                     } else if (!var19) {
                        if (!var1.equals(var26) && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
                           db.jn.a(bk.b.SIGN, var1.renderIdList.get(var17), var21, -var14.a(var21) / 2, var17 * 10 - var1.a.length * 5, var16, false);
                        } else {
                           var14.a(var21, -var14.a(var21) / 2, var17 * 10 - var1.a.length * 5, var16);
                        }
                     }
                  }
               }
            }
         } finally {
            h.cCx = var28;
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

   public boolean isSignWritten(aln var1) {
      for (int var2 = 0; var2 < var1.a.length; var2++) {
         if (var1.a[var2] != null && !var1.a[var2].c().isEmpty()) {
            return true;
         }
      }

      return false;
   }
}
