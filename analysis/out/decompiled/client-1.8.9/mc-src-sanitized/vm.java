public class vm extends wc {
   public vm(adm var1) {
      super(snowman);
      this.a(0.7F, 0.5F);
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(12.0);
   }

   @Override
   public boolean r(pk var1) {
      if (super.r(snowman)) {
         if (snowman instanceof pr) {
            int snowman = 0;
            if (this.o.aa() == oj.c) {
               snowman = 7;
            } else if (this.o.aa() == oj.d) {
               snowman = 15;
            }

            if (snowman > 0) {
               ((pr)snowman).c(new pf(pe.u.H, snowman * 20, 0));
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public pu a(ok var1, pu var2) {
      return snowman;
   }

   @Override
   public float aS() {
      return 0.45F;
   }
}
