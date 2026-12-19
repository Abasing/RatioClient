package mc;
public class bjx extends bje<wa> {
   private static final jy j = new jy("textures/entity/skeleton/skeleton.png");
   private static final jy k = new jy("textures/entity/skeleton/wither_skeleton.png");

   public bjx(biu var1) {
      super(var1, new bca(), 0.5F);
      this.a(new bjx$1(this, this));
   }

   protected void a(wa var1, float var2) {
      if (var1.cm() == 1) {
         bfl.a(1.2F, 1.2F, 1.2F);
      }
   }

   public void C_() {
      bfl.b(0.09375F, 0.1875F, 0.0F);
   }

   protected jy a(wa var1) {
      return var1.cm() == 1 ? k : j;
   }
}
