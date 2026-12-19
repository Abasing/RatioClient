import java.io.IOException;

public class fo implements ff<fj> {
   private int a;
   private cj b;
   private cq c;
   private String d;

   public fo() {
   }

   public fo(uq var1) {
      this.a = snowman.F();
      this.b = snowman.n();
      this.c = snowman.b;
      this.d = snowman.c.B;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.d = snowman.c(uq.a.A);
      this.b = snowman.c();
      this.c = cq.b(snowman.readUnsignedByte());
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.a(this.d);
      snowman.a(this.b);
      snowman.writeByte(this.c.b());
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

   public cq c() {
      return this.c;
   }

   public String d() {
      return this.d;
   }
}
