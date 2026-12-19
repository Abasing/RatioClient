import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;

public class dl extends eb {
   private byte[] b;

   dl() {
   }

   public dl(byte[] var1) {
      this.b = snowman;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      snowman.writeInt(this.b.length);
      snowman.write(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      snowman.a(192L);
      int snowman = snowman.readInt();
      snowman.a(8 * snowman);
      this.b = new byte[snowman];
      snowman.readFully(this.b);
   }

   @Override
   public byte a() {
      return 7;
   }

   @Override
   public String toString() {
      return "[" + this.b.length + " bytes]";
   }

   @Override
   public eb b() {
      byte[] snowman = new byte[this.b.length];
      System.arraycopy(this.b, 0, snowman, 0, this.b.length);
      return new dl(snowman);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(snowman) ? Arrays.equals(this.b, ((dl)snowman).b) : false;
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Arrays.hashCode(this.b);
   }

   public byte[] c() {
      return this.b;
   }
}
