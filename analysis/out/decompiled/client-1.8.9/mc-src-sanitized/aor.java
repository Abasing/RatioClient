import com.google.common.base.Predicates;
import java.util.Random;

public class aor extends aot {
   private static final amh a = amh.a(afi.m).a(ajh.a, Predicates.equalTo(ajh.a.a));
   private final alz b = afi.U.Q().a(akb.N, akb.a.b).a(ahh.a, ahh.a.b);
   private final alz c = afi.A.Q();
   private final alz d = afi.i.Q();

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (snowman.d(snowman) && snowman.o() > 2) {
         snowman = snowman.b();
      }

      if (!a.a(snowman.p(snowman))) {
         return false;
      } else {
         for (int snowman = -2; snowman <= 2; snowman++) {
            for (int snowmanx = -2; snowmanx <= 2; snowmanx++) {
               if (snowman.d(snowman.a(snowman, -1, snowmanx)) && snowman.d(snowman.a(snowman, -2, snowmanx))) {
                  return false;
               }
            }
         }

         for (int snowman = -1; snowman <= 0; snowman++) {
            for (int snowmanxx = -2; snowmanxx <= 2; snowmanxx++) {
               for (int snowmanxxx = -2; snowmanxxx <= 2; snowmanxxx++) {
                  snowman.a(snowman.a(snowmanxx, snowman, snowmanxxx), this.c, 2);
               }
            }
         }

         snowman.a(snowman, this.d, 2);

         for (cq snowman : cq.c.a) {
            snowman.a(snowman.a(snowman), this.d, 2);
         }

         for (int snowman = -2; snowman <= 2; snowman++) {
            for (int snowmanxx = -2; snowmanxx <= 2; snowmanxx++) {
               if (snowman == -2 || snowman == 2 || snowmanxx == -2 || snowmanxx == 2) {
                  snowman.a(snowman.a(snowman, 1, snowmanxx), this.c, 2);
               }
            }
         }

         snowman.a(snowman.a(2, 1, 0), this.b, 2);
         snowman.a(snowman.a(-2, 1, 0), this.b, 2);
         snowman.a(snowman.a(0, 1, 2), this.b, 2);
         snowman.a(snowman.a(0, 1, -2), this.b, 2);

         for (int snowman = -1; snowman <= 1; snowman++) {
            for (int snowmanxxx = -1; snowmanxxx <= 1; snowmanxxx++) {
               if (snowman == 0 && snowmanxxx == 0) {
                  snowman.a(snowman.a(snowman, 4, snowmanxxx), this.c, 2);
               } else {
                  snowman.a(snowman.a(snowman, 4, snowmanxxx), this.b, 2);
               }
            }
         }

         for (int snowman = 1; snowman <= 3; snowman++) {
            snowman.a(snowman.a(-1, snowman, -1), this.c, 2);
            snowman.a(snowman.a(-1, snowman, 1), this.c, 2);
            snowman.a(snowman.a(1, snowman, -1), this.c, 2);
            snowman.a(snowman.a(1, snowman, 1), this.c, 2);
         }

         return true;
      }
   }
}
