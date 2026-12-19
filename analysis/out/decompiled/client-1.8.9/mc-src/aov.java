import java.util.Random;

public class aov extends apv {
   private final alz a;
   private final alz b;

   public aov(alz var1, alz var2) {
      super(false);
      this.b = ☃;
      this.a = ☃;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      afh ☃;
      while (((☃ = ☃.p(☃).c()).t() == arm.a || ☃.t() == arm.j) && ☃.o() > 0) {
         ☃ = ☃.b();
      }

      afh ☃x = ☃.p(☃).c();
      if (☃x == afi.d || ☃x == afi.c) {
         ☃ = ☃.a();
         this.a(☃, ☃, this.b);

         for (int ☃xx = ☃.o(); ☃xx <= ☃.o() + 2; ☃xx++) {
            int ☃xxx = ☃xx - ☃.o();
            int ☃xxxx = 2 - ☃xxx;

            for (int ☃xxxxx = ☃.n() - ☃xxxx; ☃xxxxx <= ☃.n() + ☃xxxx; ☃xxxxx++) {
               int ☃xxxxxx = ☃xxxxx - ☃.n();

               for (int ☃xxxxxxx = ☃.p() - ☃xxxx; ☃xxxxxxx <= ☃.p() + ☃xxxx; ☃xxxxxxx++) {
                  int ☃xxxxxxxx = ☃xxxxxxx - ☃.p();
                  if (Math.abs(☃xxxxxx) != ☃xxxx || Math.abs(☃xxxxxxxx) != ☃xxxx || ☃.nextInt(2) != 0) {
                     cj ☃xxxxxxxxx = new cj(☃xxxxx, ☃xx, ☃xxxxxxx);
                     if (!☃.p(☃xxxxxxxxx).c().o()) {
                        this.a(☃, ☃xxxxxxxxx, this.a);
                     }
                  }
               }
            }
         }
      }

      return true;
   }
}
