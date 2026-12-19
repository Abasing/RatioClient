public class zm extends zw {
   public zm() {
      this.a(yz.f);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman.D) {
         return true;
      } else {
         snowman = snowman.a(snowman);
         if (!snowman.a(snowman, snowman, snowman)) {
            return false;
         } else {
            if (snowman.p(snowman).c().t() == arm.a) {
               snowman.a(snowman.n() + 0.5, snowman.o() + 0.5, snowman.p() + 0.5, "item.fireCharge.use", 1.0F, (g.nextFloat() - g.nextFloat()) * 0.2F + 1.0F);
               snowman.a(snowman, afi.ab.Q());
            }

            if (!snowman.bA.d) {
               snowman.b--;
            }

            return true;
         }
      }
   }
}
