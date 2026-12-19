import com.google.common.base.Predicates;
import java.util.Random;

public class aor extends aot {
   private static final amh a = amh.a(afi.m).a(ajh.a, Predicates.equalTo(ajh.a.a));
   private final alz b = afi.U.Q().a(akb.N, akb.a.b).a(ahh.a, ahh.a.b);
   private final alz c = afi.A.Q();
   private final alz d = afi.i.Q();

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      while (☃.d(☃) && ☃.o() > 2) {
         ☃ = ☃.b();
      }

      if (!a.a(☃.p(☃))) {
         return false;
      } else {
         for (int ☃ = -2; ☃ <= 2; ☃++) {
            for (int ☃x = -2; ☃x <= 2; ☃x++) {
               if (☃.d(☃.a(☃, -1, ☃x)) && ☃.d(☃.a(☃, -2, ☃x))) {
                  return false;
               }
            }
         }

         for (int ☃ = -1; ☃ <= 0; ☃++) {
            for (int ☃xx = -2; ☃xx <= 2; ☃xx++) {
               for (int ☃xxx = -2; ☃xxx <= 2; ☃xxx++) {
                  ☃.a(☃.a(☃xx, ☃, ☃xxx), this.c, 2);
               }
            }
         }

         ☃.a(☃, this.d, 2);

         for (cq ☃ : cq.c.a) {
            ☃.a(☃.a(☃), this.d, 2);
         }

         for (int ☃ = -2; ☃ <= 2; ☃++) {
            for (int ☃xx = -2; ☃xx <= 2; ☃xx++) {
               if (☃ == -2 || ☃ == 2 || ☃xx == -2 || ☃xx == 2) {
                  ☃.a(☃.a(☃, 1, ☃xx), this.c, 2);
               }
            }
         }

         ☃.a(☃.a(2, 1, 0), this.b, 2);
         ☃.a(☃.a(-2, 1, 0), this.b, 2);
         ☃.a(☃.a(0, 1, 2), this.b, 2);
         ☃.a(☃.a(0, 1, -2), this.b, 2);

         for (int ☃ = -1; ☃ <= 1; ☃++) {
            for (int ☃xxx = -1; ☃xxx <= 1; ☃xxx++) {
               if (☃ == 0 && ☃xxx == 0) {
                  ☃.a(☃.a(☃, 4, ☃xxx), this.c, 2);
               } else {
                  ☃.a(☃.a(☃, 4, ☃xxx), this.b, 2);
               }
            }
         }

         for (int ☃ = 1; ☃ <= 3; ☃++) {
            ☃.a(☃.a(-1, ☃, -1), this.c, 2);
            ☃.a(☃.a(-1, ☃, 1), this.c, 2);
            ☃.a(☃.a(1, ☃, -1), this.c, 2);
            ☃.a(☃.a(1, ☃, 1), this.c, 2);
         }

         return true;
      }
   }
}
