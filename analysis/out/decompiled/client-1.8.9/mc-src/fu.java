import java.io.IOException;

public class fu implements ff<fj> {
   private cj a;
   private int b;
   private int c;
   private afh d;

   public fu() {
   }

   public fu(cj var1, afh var2, int var3, int var4) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.c();
      this.b = ☃.readUnsignedByte();
      this.c = ☃.readUnsignedByte();
      this.d = afh.c(☃.e() & 4095);
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.a(this.a);
      ☃.writeByte(this.b);
      ☃.writeByte(this.c);
      ☃.b(afh.a(this.d) & 4095);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public cj a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public afh d() {
      return this.d;
   }
}
