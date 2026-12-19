import java.io.IOException;

public class hw implements ff<fj> {
   private adm a;
   private cj b;
   private eu[] c;

   public hw() {
   }

   public hw(adm var1, cj var2, eu[] var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = new eu[]{snowman[0], snowman[1], snowman[2], snowman[3]};
   }

   @Override
   public void a(em var1) throws IOException {
      this.b = snowman.c();
      this.c = new eu[4];

      for (int snowman = 0; snowman < 4; snowman++) {
         this.c[snowman] = snowman.d();
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.b);

      for (int snowman = 0; snowman < 4; snowman++) {
         snowman.a(this.c[snowman]);
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public cj a() {
      return this.b;
   }

   public eu[] b() {
      return this.c;
   }
}
