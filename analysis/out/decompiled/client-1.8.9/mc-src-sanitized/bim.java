public class bim extends bjo<tn> {
   private static final jy a = new jy("textures/entity/chicken.png");

   public bim(biu var1, bbo var2, float var3) {
      super(snowman, snowman, snowman);
   }

   protected jy a(tn var1) {
      return a;
   }

   protected float a(tn var1, float var2) {
      float snowman = snowman.bq + (snowman.bm - snowman.bq) * snowman;
      float snowmanx = snowman.bp + (snowman.bo - snowman.bp) * snowman;
      return (ns.a(snowman) + 1.0F) * snowmanx;
   }
}
