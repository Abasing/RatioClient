public class bky implements blb<pr> {
   private final bjl<?> a;

   public bky(bjl<?> var1) {
      this.a = snowman;
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      zx snowman = snowman.bA();
      if (snowman != null) {
         bfl.E();
         if (this.a.b().r) {
            float snowmanx = 0.5F;
            bfl.b(0.0F, 0.625F, 0.0F);
            bfl.b(-20.0F, -1.0F, 0.0F, 0.0F);
            bfl.a(snowmanx, snowmanx, snowmanx);
         }

         ((bbj)this.a.b()).a(0.0625F);
         bfl.b(-0.0625F, 0.4375F, 0.0625F);
         if (snowman instanceof wn && ((wn)snowman).bG != null) {
            snowman = new zx(zy.aR, 0);
         }

         zw snowmanx = snowman.b();
         ave snowmanxx = ave.A();
         if (snowmanx instanceof yo && afh.a(snowmanx).b() == 2) {
            bfl.b(0.0F, 0.1875F, -0.3125F);
            bfl.b(20.0F, 1.0F, 0.0F, 0.0F);
            bfl.b(45.0F, 0.0F, 1.0F, 0.0F);
            float snowmanxxx = 0.375F;
            bfl.a(-snowmanxxx, -snowmanxxx, snowmanxxx);
         }

         if (snowman.av()) {
            bfl.b(0.0F, 0.203125F, 0.0F);
         }

         snowmanxx.ah().a(snowman, snowman, bgr.b.b);
         bfl.F();
      }
   }

   @Override
   public boolean b() {
      return false;
   }
}
