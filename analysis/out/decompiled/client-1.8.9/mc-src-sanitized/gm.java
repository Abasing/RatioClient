import java.io.IOException;

public class gm implements ff<fj> {
   public static final String[] a = new String[]{"tile.bed.notValid"};
   private int b;
   private float c;

   public gm() {
   }

   public gm(int var1, float var2) {
      this.b = snowman;
      this.c = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      this.b = snowman.readUnsignedByte();
      this.c = snowman.readFloat();
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.writeByte(this.b);
      snowman.writeFloat(this.c);
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   public int a() {
      return this.b;
   }

   public float b() {
      return this.c;
   }
}
