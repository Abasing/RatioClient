public class aar extends zw {
   public aar() {
      this.h = 16;
      this.a(yz.c);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman == cq.a) {
         return false;
      } else if (!snowman.p(snowman).c().t().a()) {
         return false;
      } else {
         snowman = snowman.a(snowman);
         if (!snowman.a(snowman, snowman, snowman)) {
            return false;
         } else if (!afi.an.d(snowman, snowman)) {
            return false;
         } else if (snowman.D) {
            return true;
         } else {
            if (snowman == cq.b) {
               int snowman = ns.c((snowman.y + 180.0F) * 16.0F / 360.0F + 0.5) & 15;
               snowman.a(snowman, afi.an.Q().a(ajv.a, snowman), 3);
            } else {
               snowman.a(snowman, afi.ax.Q().a(akm.a, snowman), 3);
            }

            snowman.b--;
            akw snowman = snowman.s(snowman);
            if (snowman instanceof aln && !yo.a(snowman, snowman, snowman, snowman)) {
               snowman.a((aln)snowman);
            }

            return true;
         }
      }
   }
}
