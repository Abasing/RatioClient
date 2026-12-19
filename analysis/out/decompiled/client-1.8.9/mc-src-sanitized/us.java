import java.util.Random;

public class us extends oa.a {
   private final zx b;
   private float c;
   private boolean d;

   public us(zx var1, int var2) {
      super(snowman);
      this.b = snowman;
   }

   public zx a(Random var1) {
      zx snowman = this.b.k();
      if (this.c > 0.0F) {
         int snowmanx = (int)(this.c * this.b.j());
         int snowmanxx = snowman.j() - snowman.nextInt(snowman.nextInt(snowmanx) + 1);
         if (snowmanxx > snowmanx) {
            snowmanxx = snowmanx;
         }

         if (snowmanxx < 1) {
            snowmanxx = 1;
         }

         snowman.b(snowmanxx);
      }

      if (this.d) {
         ack.a(snowman, snowman, 30);
      }

      return snowman;
   }

   public us a(float var1) {
      this.c = snowman;
      return this;
   }

   public us a() {
      this.d = true;
      return this;
   }
}
