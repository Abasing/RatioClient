import java.io.IOException;

public class hd implements ff<fj> {
   private String a;
   private String b;

   public hd() {
   }

   public hd(String var1, String var2) {
      this.a = snowman;
      this.b = snowman;
      if (snowman.length() > 40) {
         throw new IllegalArgumentException("Hash is too long (max 40, was " + snowman.length() + ")");
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(32767);
      this.b = snowman.c(40);
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.a(this.b);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public String a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }
}
