import java.util.Random;

public class bis extends bjo<vo> {
   private static final jy a = new jy("textures/entity/enderman/enderman.png");
   private bbd e;
   private Random j = new Random();

   public bis(biu var1) {
      super(☃, new bbd(0.0F), 0.5F);
      this.e = (bbd)super.f;
      this.a(new bkw(this));
      this.a(new bkq(this));
   }

   public void a(vo var1, double var2, double var4, double var6, float var8, float var9) {
      this.e.a = ☃.cm().c().t() != arm.a;
      this.e.b = ☃.co();
      if (☃.co()) {
         double ☃ = 0.02;
         ☃ += this.j.nextGaussian() * ☃;
         ☃ += this.j.nextGaussian() * ☃;
      }

      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(vo var1) {
      return a;
   }
}
