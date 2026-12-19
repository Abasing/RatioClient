import java.io.IOException;

public class hq implements ff<fj> {
   private String a;
   private String b;
   private auu.a c;
   private int d;

   public hq() {
   }

   public hq(auk var1, int var2) {
      this.a = snowman.b();
      this.b = snowman.d();
      this.c = snowman.c().c();
      this.d = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.c(16);
      this.d = snowman.readByte();
      if (this.d == 0 || this.d == 2) {
         this.b = snowman.c(32);
         this.c = auu.a.a(snowman.c(16));
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.a(this.a);
      snowman.writeByte(this.d);
      if (this.d == 0 || this.d == 2) {
         snowman.a(this.b);
         snowman.a(this.c.a());
      }
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public String a() {
      return this.a;
   }

   public String b() {
      return this.b;
   }

   public int c() {
      return this.d;
   }

   public auu.a d() {
      return this.c;
   }
}
