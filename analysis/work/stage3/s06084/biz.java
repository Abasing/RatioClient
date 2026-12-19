package mc;
import net.badlion.a.aCN;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.l;
import net.badlion.clientcommon.mods.render.f;
import org.lwjgl.opengl.GL11;

public class biz extends biv<ur> {
   private static final jy a = new jy("textures/particle/particles.png");

   public biz(biu var1) {
      super(var1);
   }

   public void a(ur var1, double var2, double var4, double var6, float var8, float var9) {
      boolean var10 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()
         && Wrapper.getInstance().getActiveModProfile().getAnimations().bcZ().isTrue();
      int var11 = var10 ? -1 : 1;
      bfl.E();
      bfl.b((float)var2, (float)var4, (float)var6);
      bfl.B();
      bfl.a(0.5F, 0.5F, 0.5F);
      this.c(var1);
      bfx var12 = bfx.a();
      bfd var13 = var12.c();
      boolean var14 = true;
      byte var15 = 2;
      float var16 = 0.0625F;
      float var17 = 0.125F;
      float var18 = 0.125F;
      float var19 = 0.1875F;
      float var20 = 1.0F;
      float var21 = 0.5F;
      float var22 = 0.5F;
      bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
      var13.a(7, bms.j);
      var13.b(-0.5, -0.5, 0.0).a(0.0625, 0.1875).c(0.0F, 1.0F, 0.0F).d();
      var13.b(0.5, -0.5, 0.0).a(0.125, 0.1875).c(0.0F, 1.0F, 0.0F).d();
      var13.b(0.5, 0.5, 0.0).a(0.125, 0.125).c(0.0F, 1.0F, 0.0F).d();
      var13.b(-0.5, 0.5, 0.0).a(0.0625, 0.125).c(0.0F, 1.0F, 0.0F).d();
      var12.b();
      bfl.C();
      bfl.F();
      if (var1.b != null) {
         float var23 = var1.b.l(var9);
         float var24 = ns.a(ns.c(var23) * (float) Math.PI);
         f var26 = Wrapper.getInstance().getActiveModProfile().getAnimations();
         aui var25;
         if (var26.isEnabled() && var26.bcL().isTrue()) {
            var25 = new aui(var11 * -0.225, 0.01, 0.35);
         } else {
            var25 = new aui(var11 * -0.36, 0.03, 0.35);
         }

         var25 = var25.a(-(var1.b.B + (var1.b.z - var1.b.B) * var9) * (float) Math.PI / 180.0F);
         var25 = var25.b(-(var1.b.A + (var1.b.y - var1.b.A) * var9) * (float) Math.PI / 180.0F);
         var25 = var25.b(var24 * 0.5F);
         var25 = var25.a(-var24 * 0.7F);
         double var27 = var1.b.p + (var1.b.s - var1.b.p) * var9 + var25.a;
         double var29 = var1.b.q + (var1.b.t - var1.b.q) * var9 + var25.b;
         double var31 = var1.b.r + (var1.b.u - var1.b.r) * var9 + var25.c;
         double var33 = var1.b.aS();
         if (this.b.g != null && this.b.g.aB > 0 || var1.b != ave.A().h) {
            float var35 = (var1.b.aJ + (var1.b.aI - var1.b.aJ) * var9) * (float) Math.PI / 180.0F;
            double var36 = ns.a(var35);
            double var38 = ns.b(var35);
            double var40 = var11 * 0.35;
            double var42 = 0.8;
            var27 = var1.b.p + (var1.b.s - var1.b.p) * var9 - var38 * 0.35 - var36 * 0.8;
            var29 = var1.b.q + var33 + (var1.b.t - var1.b.q) * var9 - 0.45;
            var31 = var1.b.r + (var1.b.u - var1.b.r) * var9 - var36 * 0.35 + var38 * 0.8;
            var33 = var1.b.av() ? -0.1875 : 0.0;
         }

         double var55 = var1.p + (var1.s - var1.p) * var9;
         double var37 = var1.q + (var1.t - var1.q) * var9 + 0.25;
         double var39 = var1.r + (var1.u - var1.r) * var9;
         double var41 = (float)(var27 - var55);
         double var43 = (float)(var29 - var37) + var33;
         double var45 = (float)(var31 - var39);
         bfl.x();
         bfl.f();
         var13.a(3, bms.f);
         byte var47 = 16;
         GL11.glLineWidth(Wrapper.getInstance().getActiveModProfile().getPackTweaks().arn());
         aCN var48 = Wrapper.getInstance().getActiveModProfile().getPackTweaks().arm();
         var48.awq();

         for (int var49 = 0; var49 <= 16; var49++) {
            float var50 = var49 / 16.0F;
            var13.b(var2 + var41 * var50, var4 + var43 * (var50 * var50 + var50) * 0.5 + 0.25, var6 + var45 * var50)
               .a(var48.bqZ(), var48.bra(), var48.brb(), var48.getAlpha())
               .d();
         }

         var12.b();
         GL11.glLineWidth(1.0F);
         bfl.e();
         bfl.w();
         super.a(var1, var2, var4, var6, var8, var9);
         aui var56 = var1.e(var9);
         l.a(var1.b.getBadlionEntity(), (float)var56.a, (float)var56.b, (float)var56.c);
      }
   }

   protected jy a(ur var1) {
      return a;
   }
}
