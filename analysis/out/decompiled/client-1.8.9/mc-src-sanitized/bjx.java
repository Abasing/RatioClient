public class bjx extends bje<wa> {
   private static final jy j = new jy("textures/entity/skeleton/skeleton.png");
   private static final jy k = new jy("textures/entity/skeleton/wither_skeleton.png");

   public bjx(biu var1) {
      super(snowman, new bca(), 0.5F);
      this.a(new bky(this));
      this.a(new bkx(this) {
         @Override
         protected void a() {
            this.c = new bca(0.5F, true);
            this.d = new bca(1.0F, true);
         }
      });
   }

   protected void a(wa var1, float var2) {
      if (snowman.cm() == 1) {
         bfl.a(1.2F, 1.2F, 1.2F);
      }
   }

   @Override
   public void C_() {
      bfl.b(0.09375F, 0.1875F, 0.0F);
   }

   protected jy a(wa var1) {
      return snowman.cm() == 1 ? k : j;
   }
}
