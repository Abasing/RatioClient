import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;

public class dl extends eb {
   private byte[] b;

   dl() {
   }

   public dl(byte[] var1) {
      this.b = ☃;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      ☃.writeInt(this.b.length);
      ☃.write(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(192L);
      int ☃ = ☃.readInt();
      ☃.a(8 * ☃);
      this.b = new byte[☃];
      ☃.readFully(this.b);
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
      byte[] ☃ = new byte[this.b.length];
      System.arraycopy(this.b, 0, ☃, 0, this.b.length);
      return new dl(☃);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(☃) ? Arrays.equals(this.b, ((dl)☃).b) : false;
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Arrays.hashCode(this.b);
   }

   public byte[] c() {
      return this.b;
   }
}
