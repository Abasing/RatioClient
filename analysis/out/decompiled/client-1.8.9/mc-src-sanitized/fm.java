import java.io.IOException;

public class fm implements ff<fj> {
   private int a;
   private int b;
   private int c;
   private int d;
   private int e;

   public fm() {
   }

   public fm(pk var1) {
      this.a = snowman.F();
      this.b = ns.c(snowman.s * 32.0);
      this.c = ns.c(snowman.t * 32.0);
      this.d = ns.c(snowman.u * 32.0);
      if (snowman instanceof uv) {
         this.e = 1;
      }
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.e = snowman.readByte();
      this.b = snowman.readInt();
      this.c = snowman.readInt();
      this.d = snowman.readInt();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.writeByte(this.e);
      snowman.writeInt(this.b);
      snowman.writeInt(this.c);
      snowman.writeInt(this.d);
   }

   public void a(fj var1) {
      snowman.a(this);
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
