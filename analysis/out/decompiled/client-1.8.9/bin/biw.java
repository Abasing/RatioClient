import net.badlion.client.Wrapper;
import net.optifine.CustomColors;

public class biw extends biv<pp> {
   private static final jy a = new jy("textures/entity/experience_orb.png");

   public biw(biu var1) {
      super(var1);
      this.c = 0.15F;
      this.d = 0.75F;
   }

   public void a(pp var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      bfl.b((float)var2, (float)var4, (float)var6);
      this.c(var1);
      int var10 = var1.l();
      float var11 = (var10 % 4 * 16 + 0) / 64.0F;
      float var12 = (var10 % 4 * 16 + 16) / 64.0F;
      float var13 = (var10 / 4 * 16 + 0) / 64.0F;
      float var14 = (var10 / 4 * 16 + 16) / 64.0F;
      float var15 = 1.0F;
      float var16 = 0.5F;
      float var17 = 0.25F;
      int var18 = var1.b(var9);
      int var19 = var18 % 65536;
      int var20 = var18 / 65536;
      bqs.a(bqs.r, var19 / 1.0F, var20 / 1.0F);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      float var21 = 255.0F;
      float var22 = (var1.a + var9) / 2.0F;
      if (Config.isCustomColors()) {
         var22 = CustomColors.getXpOrbTimer(var22);
      }

      var20 = (int)((ns.a(var22 + 0.0F) + 1.0F) * 0.5F * 255.0F);
      short var23 = 255;
      int var24 = (int)((ns.a(var22 + (float) (Math.PI * 4.0 / 3.0)) + 1.0F) * 0.1F * 255.0F);
      bfl.b(180.0F - this.b.e, 0.0F, 1.0F, 0.0F);
      bfl.b(-this.b.f, 1.0F, 0.0F, 0.0F);
      float var25 = 0.3F;
      bfl.a(0.3F, 0.3F, 0.3F);
      bfx var26 = bfx.a();
      bfd var27 = var26.c();
      var27.a(7, bms.l);
      int var28 = var20;
      int var29 = 255;
      int var30 = var24;
      if (Config.isCustomColors()) {
         int var31 = CustomColors.getXpOrbColor(var22);
         if (var31 >= 0) {
            var28 = var31 >> 16 & 0xFF;
            var29 = var31 >> 8 & 0xFF;
            var30 = var31 >> 0 & 0xFF;
         }
      }

      int var37 = 128;
      int var32 = Wrapper.getInstance().getActiveModProfile().getPackTweaks().eh(var37 << 24 | var28 << 16 | var29 << 8 | var30);
      var37 = var32 >> 24 & 0xFF;
      var28 = var32 >> 16 & 0xFF;
      var29 = var32 >> 8 & 0xFF;
      var30 = var32 & 0xFF;
      var27.b((double)(0.0F - var16), (double)(0.0F - var17), 0.0).a((double)var11, (double)var14).b(var28, var29, var30, var37).c(0.0F, 1.0F, 0.0F).d();
      var27.b((double)(var15 - var16), (double)(0.0F - var17), 0.0).a((double)var12, (double)var14).b(var28, var29, var30, var37).c(0.0F, 1.0F, 0.0F).d();
      var27.b((double)(var15 - var16), (double)(1.0F - var17), 0.0).a((double)var12, (double)var13).b(var28, var29, var30, var37).c(0.0F, 1.0F, 0.0F).d();
      var27.b((double)(0.0F - var16), (double)(1.0F - var17), 0.0).a((double)var11, (double)var13).b(var28, var29, var30, var37).c(0.0F, 1.0F, 0.0F).d();
      var26.b();
      bfl.k();
      bfl.C();
      bfl.F();
      super.a(var1, var2, var4, var6, var8, var9);
   }

   protected jy a(pp var1) {
      return a;
   }
}
