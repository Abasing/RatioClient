import java.io.IOException;

public class hj implements ff<fj> {
   private int a;
   private String b;

   public hj() {
   }

   public hj(int var1, auk var2) {
      this.a = snowman;
      if (snowman == null) {
         this.b = "";
      } else {
         this.b = snowman.b();
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readByte();
      this.b = snowman.c(16);
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.a(this.b);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }
}
