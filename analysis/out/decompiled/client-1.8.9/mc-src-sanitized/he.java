import java.io.IOException;

public class he implements ff<fj> {
   private int a;
   private oj b;
   private adp.a c;
   private adr d;

   public he() {
   }

   public he(int var1, oj var2, adr var3, adp.a var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readInt();
      this.b = oj.a(snowman.readUnsignedByte());
      this.c = adp.a.a(snowman.readUnsignedByte());
      this.d = adr.a(snowman.c(16));
      if (this.d == null) {
         this.d = adr.b;
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.a);
      snowman.writeByte(this.b.a());
      snowman.writeByte(this.c.a());
      snowman.a(this.d.a());
   }

   public int a() {
      return this.a;
   }

   public oj b() {
      return this.b;
   }

   public adp.a c() {
      return this.c;
   }

   public adr d() {
      return this.d;
   }
}
