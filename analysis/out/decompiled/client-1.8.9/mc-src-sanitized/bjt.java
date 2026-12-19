public class bjt extends bje<vw> {
   private static final jy j = new jy("textures/entity/zombie_pigman.png");

   public bjt(biu var1) {
      super(snowman, new bcn(), 0.5F, 1.0F);
      this.a(new bky(this));
      this.a(new bkx(this) {
         @Override
         protected void a() {
            this.c = new bcn(0.5F, true);
            this.d = new bcn(1.0F, true);
         }
      });
   }

   protected jy a(vw var1) {
      return j;
   }
}
