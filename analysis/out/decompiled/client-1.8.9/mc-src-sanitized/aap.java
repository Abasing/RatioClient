public class aap extends zw {
   public aap() {
      this.c(1);
      this.d(238);
      this.a(yz.i);
   }

   @Override
   public boolean a(zx var1, adm var2, afh var3, cj var4, pr var5) {
      if (snowman.t() != arm.j && snowman != afi.G && snowman != afi.H && snowman != afi.bn && snowman != afi.bS && snowman != afi.L) {
         return super.a(snowman, snowman, snowman, snowman, snowman);
      } else {
         snowman.a(1, snowman);
         return true;
      }
   }

   @Override
   public boolean b(afh var1) {
      return snowman == afi.G || snowman == afi.af || snowman == afi.bS;
   }

   @Override
   public float a(zx var1, afh var2) {
      if (snowman == afi.G || snowman.t() == arm.j) {
         return 15.0F;
      } else {
         return snowman == afi.L ? 5.0F : super.a(snowman, snowman);
      }
   }
}
