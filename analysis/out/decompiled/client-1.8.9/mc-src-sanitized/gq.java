import java.io.IOException;

public class gq implements ff<fj> {
   private int a;
   private cj b;
   private int c;
   private boolean d;

   public gq() {
   }

   public gq(int var1, cj var2, int var3, boolean var4) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readInt();
      this.b = snowman.c();
      this.c = snowman.readInt();
      this.d = snowman.readBoolean();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeInt(this.a);
      snowman.a(this.b);
      snowman.writeInt(this.c);
      snowman.writeBoolean(this.d);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public boolean a() {
      return this.d;
   }

   public int b() {
      return this.a;
   }

   public int c() {
      return this.c;
   }

   public cj d() {
      return this.b;
   }
}
