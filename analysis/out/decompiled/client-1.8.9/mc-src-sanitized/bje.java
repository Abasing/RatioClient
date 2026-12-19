public class bje<T extends ps> extends bjo<T> {
   private static final jy j = new jy("textures/entity/steve.png");
   protected bbj a;
   protected float e;

   public bje(biu var1, bbj var2, float var3) {
      this(snowman, snowman, snowman, 1.0F);
      this.a(new bky(this));
   }

   public bje(biu var1, bbj var2, float var3, float var4) {
      super(snowman, snowman, snowman);
      this.a = snowman;
      this.e = snowman;
      this.a(new bks(snowman.e));
   }

   protected jy a(T var1) {
      return j;
   }

   @Override
   public void C_() {
      bfl.b(0.0F, 0.1875F, 0.0F);
   }
}
