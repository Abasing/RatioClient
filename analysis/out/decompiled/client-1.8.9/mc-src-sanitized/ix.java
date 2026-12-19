import java.io.IOException;

public class ix implements ff<ic> {
   private cj a;
   private eu[] b;

   public ix() {
   }

   public ix(cj var1, eu[] var2) {
      this.a = snowman;
      this.b = new eu[]{snowman[0], snowman[1], snowman[2], snowman[3]};
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c();
      this.b = new eu[4];

      for (int snowman = 0; snowman < 4; snowman++) {
         String snowmanx = snowman.c(384);
         eu snowmanxx = eu.a.a(snowmanx);
         this.b[snowman] = snowmanxx;
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);

      for (int snowman = 0; snowman < 4; snowman++) {
         eu snowmanx = this.b[snowman];
         String snowmanxx = eu.a.a(snowmanx);
         snowman.a(snowmanxx);
      }
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   public cj a() {
      return this.a;
   }

   public eu[] b() {
      return this.b;
   }
}
