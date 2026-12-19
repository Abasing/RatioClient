import java.io.IOException;

public class fs implements ff<fj> {
   private int a;
   private cj b;
   private int c;

   public fs() {
   }

   public fs(int var1, cj var2, int var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.b = snowman.c();
      this.c = snowman.readUnsignedByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.a(this.b);
      snowman.writeByte(this.c);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.a;
   }

   public cj b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }
}
