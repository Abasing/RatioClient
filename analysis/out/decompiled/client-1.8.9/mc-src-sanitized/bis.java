import java.util.Random;

public class bis extends bjo<vo> {
   private static final jy a = new jy("textures/entity/enderman/enderman.png");
   private bbd e;
   private Random j = new Random();

   public bis(biu var1) {
      super(snowman, new bbd(0.0F), 0.5F);
      this.e = (bbd)super.f;
      this.a(new bkw(this));
      this.a(new bkq(this));
   }

   public void a(vo var1, double var2, double var4, double var6, float var8, float var9) {
      this.e.a = snowman.cm().c().t() != arm.a;
      this.e.b = snowman.co();
      if (snowman.co()) {
         double snowman = 0.02;
         snowman += this.j.nextGaussian() * snowman;
         snowman += this.j.nextGaussian() * snowman;
      }

      super.a(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   protected jy a(vo var1) {
      return a;
   }
}
