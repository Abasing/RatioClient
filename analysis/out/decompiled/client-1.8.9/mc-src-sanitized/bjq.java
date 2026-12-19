public class bjq extends bjo<ts> {
   private static final jy a = new jy("textures/entity/cat/black.png");
   private static final jy e = new jy("textures/entity/cat/ocelot.png");
   private static final jy j = new jy("textures/entity/cat/red.png");
   private static final jy k = new jy("textures/entity/cat/siamese.png");

   public bjq(biu var1, bbo var2, float var3) {
      super(snowman, snowman, snowman);
   }

   protected jy a(ts var1) {
      switch (snowman.ct()) {
         case 0:
         default:
            return e;
         case 1:
            return a;
         case 2:
            return j;
         case 3:
            return k;
      }
   }

   protected void a(ts var1, float var2) {
      super.a(snowman, snowman);
      if (snowman.cl()) {
         bfl.a(0.8F, 0.8F, 0.8F);
      }
   }
}
