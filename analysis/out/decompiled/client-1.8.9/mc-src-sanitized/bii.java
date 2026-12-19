public class bii extends bjo<tk> {
   private static final jy a = new jy("textures/entity/bat.png");

   public bii(biu var1) {
      super(snowman, new bav(), 0.25F);
   }

   protected jy a(tk var1) {
      return a;
   }

   protected void a(tk var1, float var2) {
      bfl.a(0.35F, 0.35F, 0.35F);
   }

   protected void a(tk var1, float var2, float var3, float var4) {
      if (!snowman.n()) {
         bfl.b(0.0F, ns.b(snowman * 0.3F) * 0.1F, 0.0F);
      } else {
         bfl.b(0.0F, -0.1F, 0.0F);
      }

      super.a(snowman, snowman, snowman, snowman);
   }
}
