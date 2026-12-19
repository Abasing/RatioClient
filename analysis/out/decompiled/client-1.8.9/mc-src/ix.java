import java.io.IOException;

public class ix implements ff<ic> {
   private cj a;
   private eu[] b;

   public ix() {
   }

   public ix(cj var1, eu[] var2) {
      this.a = ☃;
      this.b = new eu[]{☃[0], ☃[1], ☃[2], ☃[3]};
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.c();
      this.b = new eu[4];

      for (int ☃ = 0; ☃ < 4; ☃++) {
         String ☃x = ☃.c(384);
         eu ☃xx = eu.a.a(☃x);
         this.b[☃] = ☃xx;
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);

      for (int ☃ = 0; ☃ < 4; ☃++) {
         eu ☃x = this.b[☃];
         String ☃xx = eu.a.a(☃x);
         ☃.a(☃xx);
      }
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   public cj a() {
      return this.a;
   }

   public eu[] b() {
      return this.b;
   }
}
