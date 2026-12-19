import java.io.IOException;

public class ft implements ff<fj> {
   private cj a;
   private int b;
   private dn c;

   public ft() {
   }

   public ft(cj var1, int var2, dn var3) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c();
      this.b = snowman.readUnsignedByte();
      this.c = snowman.h();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeByte((byte)this.b);
      snowman.a(this.c);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public cj a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public dn c() {
      return this.c;
   }
}
