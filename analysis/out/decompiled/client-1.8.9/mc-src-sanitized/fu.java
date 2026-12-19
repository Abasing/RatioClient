import java.io.IOException;

public class fu implements ff<fj> {
   private cj a;
   private int b;
   private int c;
   private afh d;

   public fu() {
   }

   public fu(cj var1, afh var2, int var3, int var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c();
      this.b = snowman.readUnsignedByte();
      this.c = snowman.readUnsignedByte();
      this.d = afh.c(snowman.e() & 4095);
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeByte(this.b);
      snowman.writeByte(this.c);
      snowman.b(afh.a(this.d) & 4095);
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

   public int c() {
      return this.c;
   }

   public afh d() {
      return this.d;
   }
}
