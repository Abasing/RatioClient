package mc;
import java.util.List;
import java.util.Random;
import net.badlion.a.aDj;
import net.badlion.a.db;

public class bko implements blb<pr> {
   private final bjl a;

   public bko(bjl var1) {
      this.a = var1;
   }

   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideStuckArrows().isTrue()) {
         int var9 = var1.bv();
         if (var9 > 0) {
            wq var10 = new wq(var1.o, var1.s, var1.t, var1.u);
            List var11 = var1.getCosmeticRenderData().bug();
            int var12 = 0;
            int var13 = 0;
            Random var14 = new Random(var1.F());
            avc.a();

            for (int var15 = 0; var15 < var9; var15++) {
               if (var13 < var11.size()) {
                  aDj.a var16 = (aDj.a)var11.get(var13);
                  var10.customCosmetic = var16.CH();
                  if (++var12 == var16.getCount()) {
                     var13++;
                  }
               } else {
                  var10.customCosmetic = null;
               }

               bfl.E();
               bct var31 = this.a.b().a(var14);
               bcr var17 = var31.l.get(var14.nextInt(var31.l.size()));
               var31.c(0.0625F);
               float var18 = var14.nextFloat();
               float var19 = var14.nextFloat();
               float var20 = var14.nextFloat();
               float var21 = (var17.a + (var17.d - var17.a) * var18) / 16.0F;
               float var22 = (var17.b + (var17.e - var17.b) * var19) / 16.0F;
               float var23 = (var17.c + (var17.f - var17.c) * var20) / 16.0F;
               bfl.b(var21, var22, var23);
               var18 = var18 * 2.0F - 1.0F;
               var19 = var19 * 2.0F - 1.0F;
               var20 = var20 * 2.0F - 1.0F;
               var18 *= -1.0F;
               var19 *= -1.0F;
               var20 *= -1.0F;
               float var24 = ns.c(var18 * var18 + var20 * var20);
               var10.A = var10.y = (float)(Math.atan2(var18, var20) * 180.0 / Math.PI);
               var10.B = var10.z = (float)(Math.atan2(var19, var24) * 180.0 / Math.PI);
               double var25 = 0.0;
               double var27 = 0.0;
               double var29 = 0.0;
               this.a.d().a(var10, var25, var27, var29, 0.0F, var4);
               bfl.F();
            }

            avc.b();
         }
      }
   }

   public boolean b() {
      return false;
   }
}
