import java.util.Random;

public class aed extends ady {
   public aed(int var1) {
      super(snowman);
      this.au.clear();
      this.ak = afi.m.Q();
      this.al = afi.m.Q();
      this.as.A = -999;
      this.as.D = 2;
      this.as.F = 50;
      this.as.G = 10;
      this.au.clear();
   }

   @Override
   public void a(adm var1, Random var2, cj var3) {
      super.a(snowman, snowman, snowman);
      if (snowman.nextInt(1000) == 0) {
         int snowman = snowman.nextInt(16) + 8;
         int snowmanx = snowman.nextInt(16) + 8;
         cj snowmanxx = snowman.m(snowman.a(snowman, 0, snowmanx)).a();
         new aor().b(snowman, snowman, snowmanxx);
      }
   }
}
