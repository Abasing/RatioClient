import java.io.IOException;

public class ij implements ff<ic> {
   private int a;
   private int b;

   public ij() {
   }

   public ij(int var1, int var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public void a(ic var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      this.a = snowman.readByte();
      this.b = snowman.readByte();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.a);
      snowman.writeByte(this.b);
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.b;
   }
}
