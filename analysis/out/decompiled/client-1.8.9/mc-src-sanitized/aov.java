import java.util.Random;

public class aov extends apv {
   private final alz a;
   private final alz b;

   public aov(alz var1, alz var2) {
      super(false);
      this.b = snowman;
      this.a = snowman;
   }

   @Override
   public boolean b(adm var1, Random var2, cj var3) {
      afh snowman;
      while (((snowman = snowman.p(snowman).c()).t() == arm.a || snowman.t() == arm.j) && snowman.o() > 0) {
         snowman = snowman.b();
      }

      afh snowmanx = snowman.p(snowman).c();
      if (snowmanx == afi.d || snowmanx == afi.c) {
         snowman = snowman.a();
         this.a(snowman, snowman, this.b);

         for (int snowmanxx = snowman.o(); snowmanxx <= snowman.o() + 2; snowmanxx++) {
            int snowmanxxx = snowmanxx - snowman.o();
            int snowmanxxxx = 2 - snowmanxxx;

            for (int snowmanxxxxx = snowman.n() - snowmanxxxx; snowmanxxxxx <= snowman.n() + snowmanxxxx; snowmanxxxxx++) {
               int snowmanxxxxxx = snowmanxxxxx - snowman.n();

               for (int snowmanxxxxxxx = snowman.p() - snowmanxxxx; snowmanxxxxxxx <= snowman.p() + snowmanxxxx; snowmanxxxxxxx++) {
                  int snowmanxxxxxxxx = snowmanxxxxxxx - snowman.p();
                  if (Math.abs(snowmanxxxxxx) != snowmanxxxx || Math.abs(snowmanxxxxxxxx) != snowmanxxxx || snowman.nextInt(2) != 0) {
                     cj snowmanxxxxxxxxx = new cj(snowmanxxxxx, snowmanxx, snowmanxxxxxxx);
                     if (!snowman.p(snowmanxxxxxxxxx).c().o()) {
                        this.a(snowman, snowmanxxxxxxxxx, this.a);
                     }
                  }
               }
            }
         }
      }

      return true;
   }
}
