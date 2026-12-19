import java.util.Random;

public class any {
   protected int a = 8;
   protected Random b = new Random();
   protected adm c;

   public void a(amv var1, adm var2, int var3, int var4, ans var5) {
      int snowman = this.a;
      this.c = snowman;
      this.b.setSeed(snowman.J());
      long snowmanx = this.b.nextLong();
      long snowmanxx = this.b.nextLong();

      for (int snowmanxxx = snowman - snowman; snowmanxxx <= snowman + snowman; snowmanxxx++) {
         for (int snowmanxxxx = snowman - snowman; snowmanxxxx <= snowman + snowman; snowmanxxxx++) {
            long snowmanxxxxx = snowmanxxx * snowmanx;
            long snowmanxxxxxx = snowmanxxxx * snowmanxx;
            this.b.setSeed(snowmanxxxxx ^ snowmanxxxxxx ^ snowman.J());
            this.a(snowman, snowmanxxx, snowmanxxxx, snowman, snowman, snowman);
         }
      }
   }

   protected void a(adm var1, int var2, int var3, int var4, int var5, ans var6) {
   }
}
