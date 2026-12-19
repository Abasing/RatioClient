import java.io.IOException;

public class hw implements ff<fj> {
   private adm a;
   private cj b;
   private eu[] c;

   public hw() {
   }

   public hw(adm var1, cj var2, eu[] var3) {
      this.a = ☃;
      this.b = ☃;
      this.c = new eu[]{☃[0], ☃[1], ☃[2], ☃[3]};
   }

   @Override
   public void a(em var1) throws IOException {
      this.b = ☃.c();
      this.c = new eu[4];

      for (int ☃ = 0; ☃ < 4; ☃++) {
         this.c[☃] = ☃.d();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.b);

      for (int ☃ = 0; ☃ < 4; ☃++) {
         ☃.a(this.c[☃]);
      }
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public cj a() {
      return this.b;
   }

   public eu[] b() {
      return this.c;
   }
}
