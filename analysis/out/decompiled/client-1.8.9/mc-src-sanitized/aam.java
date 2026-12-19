public class aam extends zw {
   public aam() {
      this.h = 1;
      this.a(yz.e);
   }

   @Override
   public boolean a(zx var1, wn var2, pr var3) {
      if (snowman instanceof tt) {
         tt snowman = (tt)snowman;
         if (!snowman.cl() && !snowman.j_()) {
            snowman.l(true);
            snowman.o.a(snowman, "mob.horse.leather", 0.5F, 1.0F);
            snowman.b--;
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean a(zx var1, pr var2, pr var3) {
      this.a(snowman, null, snowman);
      return true;
   }
}
