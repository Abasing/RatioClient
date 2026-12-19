import java.util.Random;

public class aou extends aot {
   private agw a;
   private alz b;

   public aou(agw var1, agw.a var2) {
      this.a(snowman, snowman);
   }

   public void a(agw var1, agw.a var2) {
      this.a = snowman;
      this.b = snowman.Q().a(snowman.n(), snowman);
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      for (int snowman = 0; snowman < 64; snowman++) {
         cj snowmanx = snowman.a(snowman.nextInt(8) - snowman.nextInt(8), snowman.nextInt(4) - snowman.nextInt(4), snowman.nextInt(8) - snowman.nextInt(8));
         if (snowman.d(snowmanx) && (!snowman.t.o() || snowmanx.o() < 255) && this.a.f(snowman, snowmanx, this.b)) {
            snowman.a(snowmanx, this.b, 2);
         }
      }

      return true;
   }
}
