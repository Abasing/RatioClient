public class rj extends ri {
   private final wi e;

   public rj(wi var1) {
      super(snowman, wn.class, 8.0F);
      this.e = snowman;
   }

   @Override
   public boolean a() {
      if (this.e.co()) {
         this.b = this.e.v_();
         return true;
      } else {
         return false;
      }
   }
}
