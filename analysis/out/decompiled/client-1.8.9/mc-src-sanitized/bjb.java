public class bjb extends bjo<vs> {
   private static final jy a = new jy("textures/entity/zombie/zombie.png");
   private float e;

   public bjb(biu var1, bbo var2, float var3, float var4) {
      super(snowman, snowman, snowman * snowman);
      this.e = snowman;
      this.a(new bky(this));
      this.a(new bkx(this) {
         @Override
         protected void a() {
            this.c = new bcn(0.5F, true);
            this.d = new bcn(1.0F, true);
         }
      });
   }

   @Override
   public void C_() {
      bfl.b(0.0F, 0.1875F, 0.0F);
   }

   protected void a(vs var1, float var2) {
      bfl.a(this.e, this.e, this.e);
   }

   protected jy a(vs var1) {
      return a;
   }
}
