public class big extends bjl<um> {
   public static final jy a = new jy("textures/entity/armorstand/wood.png");

   public big(biu var1) {
      super(snowman, new bat(), 0.0F);
      bkx snowman = new bkx(this) {
         @Override
         protected void a() {
            this.c = new bas(0.5F);
            this.d = new bas(1.0F);
         }
      };
      this.a(snowman);
      this.a(new bky(this));
      this.a(new bks(this.a().e));
   }

   protected jy a(um var1) {
      return a;
   }

   public bat a() {
      return (bat)super.b();
   }

   protected void a(um var1, float var2, float var3, float var4) {
      bfl.b(180.0F - snowman, 0.0F, 1.0F, 0.0F);
   }

   protected boolean b(um var1) {
      return snowman.aN();
   }
}
