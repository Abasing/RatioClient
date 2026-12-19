public class aan extends zs {
   private afh b;
   private afh c;

   public aan(int var1, float var2, afh var3, afh var4) {
      super(snowman, snowman, false);
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (snowman != cq.b) {
         return false;
      } else if (!snowman.a(snowman.a(snowman), snowman, snowman)) {
         return false;
      } else if (snowman.p(snowman).c() == this.c && snowman.d(snowman.a())) {
         snowman.a(snowman.a(), this.b.Q());
         snowman.b--;
         return true;
      } else {
         return false;
      }
   }
}
