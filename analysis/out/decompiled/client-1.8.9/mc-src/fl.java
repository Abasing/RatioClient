import java.io.IOException;

public class fl implements ff<fj> {
   private int a;
   private int b;
   private int c;
   private int d;
   private int e;

   public fl() {
   }

   public fl(pp var1) {
      this.a = ☃.F();
      this.b = ns.c(☃.s * 32.0);
      this.c = ns.c(☃.t * 32.0);
      this.d = ns.c(☃.u * 32.0);
      this.e = ☃.j();
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.e();
      this.b = ☃.readInt();
      this.c = ☃.readInt();
      this.d = ☃.readInt();
      this.e = ☃.readShort();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.b(this.a);
      ☃.writeInt(this.b);
      ☃.writeInt(this.c);
      ☃.writeInt(this.d);
      ☃.writeShort(this.e);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }

   public int c() {
      return this.c;
   }

   public int d() {
      return this.d;
   }

   public int e() {
      return this.e;
   }
}
