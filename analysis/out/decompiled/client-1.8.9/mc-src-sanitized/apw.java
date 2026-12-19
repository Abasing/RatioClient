import java.util.Random;

public class apw extends aot {
   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (snowman.o() < 128) {
         if (snowman.d(snowman)) {
            for (cq snowman : cq.c.a.a()) {
               if (afi.bn.b(snowman, snowman, snowman)) {
                  alz snowmanx = afi.bn.Q().a(akk.b, snowman == cq.c).a(akk.N, snowman == cq.f).a(akk.O, snowman == cq.d).a(akk.P, snowman == cq.e);
                  snowman.a(snowman, snowmanx, 2);
                  break;
               }
            }
         } else {
            snowman = snowman.a(snowman.nextInt(4) - snowman.nextInt(4), 0, snowman.nextInt(4) - snowman.nextInt(4));
         }

         snowman = snowman.a();
      }

      return true;
   }
}
