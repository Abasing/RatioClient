import java.util.Random;

public class us extends oa.a {
   private final zx b;
   private float c;
   private boolean d;

   public us(zx var1, int var2) {
      super(☃);
      this.b = ☃;
   }

   public zx a(Random var1) {
      zx ☃ = this.b.k();
      if (this.c > 0.0F) {
         int ☃x = (int)(this.c * this.b.j());
         int ☃xx = ☃.j() - ☃.nextInt(☃.nextInt(☃x) + 1);
         if (☃xx > ☃x) {
            ☃xx = ☃x;
         }

         if (☃xx < 1) {
            ☃xx = 1;
         }

         ☃.b(☃xx);
      }

      if (this.d) {
         ack.a(☃, ☃, 30);
      }

      return ☃;
   }

   public us a(float var1) {
      this.c = ☃;
      return this;
   }

   public us a() {
      this.d = true;
      return this;
   }
}
