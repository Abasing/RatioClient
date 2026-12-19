import java.io.IOException;

public class gm implements ff<fj> {
   public static final String[] a = new String[]{"tile.bed.notValid"};
   private int b;
   private float c;

   public gm() {
   }

   public gm(int var1, float var2) {
      this.b = ☃;
      this.c = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      this.b = ☃.readUnsignedByte();
      this.c = ☃.readFloat();
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.writeByte(this.b);
      ☃.writeFloat(this.c);
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   public int a() {
      return this.b;
   }

   public float b() {
      return this.c;
   }
}
