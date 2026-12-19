import java.io.IOException;

public class in implements ff<ic> {
   private int a;
   private in.a b;
   private aui c;

   public in() {
   }

   public in(pk var1, in.a var2) {
      this.a = snowman.F();
      this.b = snowman;
   }

   public in(pk var1, aui var2) {
      this(snowman, in.a.c);
      this.c = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.e();
      this.b = snowman.a(in.a.class);
      if (this.b == in.a.c) {
         this.c = new aui(snowman.readFloat(), snowman.readFloat(), snowman.readFloat());
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a);
      snowman.a(this.b);
      if (this.b == in.a.c) {
         snowman.writeFloat((float)this.c.a);
         snowman.writeFloat((float)this.c.b);
         snowman.writeFloat((float)this.c.c);
      }
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   public pk a(adm var1) {
      return snowman.a(this.a);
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
