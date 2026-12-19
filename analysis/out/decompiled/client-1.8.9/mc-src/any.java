import java.util.Random;

public class any {
   protected int a = 8;
   protected Random b = new Random();
   protected adm c;

   public void a(amv var1, adm var2, int var3, int var4, ans var5) {
      int ☃ = this.a;
      this.c = ☃;
      this.b.setSeed(☃.J());
      long ☃x = this.b.nextLong();
      long ☃xx = this.b.nextLong();

      for (int ☃xxx = ☃ - ☃; ☃xxx <= ☃ + ☃; ☃xxx++) {
         for (int ☃xxxx = ☃ - ☃; ☃xxxx <= ☃ + ☃; ☃xxxx++) {
            long ☃xxxxx = ☃xxx * ☃x;
            long ☃xxxxxx = ☃xxxx * ☃xx;
            this.b.setSeed(☃xxxxx ^ ☃xxxxxx ^ ☃.J());
            this.a(☃, ☃xxx, ☃xxxx, ☃, ☃, ☃);
         }
      }
   }

   protected void a(adm var1, int var2, int var3, int var4, int var5, ans var6) {
   }
}
