import java.io.IOException;

public class in implements ff<ic> {
   private int a;
   private in.a b;
   private aui c;

   public in() {
   }

   public in(pk var1, in.a var2) {
      this.a = ☃.F();
      this.b = ☃;
   }

   public in(pk var1, aui var2) {
      this(☃, in.a.c);
      this.c = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = ☃.e();
      this.b = ☃.a(in.a.class);
      if (this.b == in.a.c) {
         this.c = new aui(☃.readFloat(), ☃.readFloat(), ☃.readFloat());
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.b(this.a);
      ☃.a(this.b);
      if (this.b == in.a.c) {
         ☃.writeFloat((float)this.c.a);
         ☃.writeFloat((float)this.c.b);
         ☃.writeFloat((float)this.c.c);
      }
   }

   public void a(ic var1) {
      ☃.a(this);
   }

   public pk a(adm var1) {
      return ☃.a(this.a);
   }

   public in.a a() {
      return this.b;
   }

   public aui b() {
      return this.c;
   }

   public static enum a {
      a,
      b,
      c;
   }
}
