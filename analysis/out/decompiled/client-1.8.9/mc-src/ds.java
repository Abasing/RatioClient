import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;

public class ds extends eb {
   private int[] b;

   ds() {
   }

   public ds(int[] var1) {
      this.b = ☃;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      ☃.writeInt(this.b.length);

      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         ☃.writeInt(this.b[☃]);
      }
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(192L);
      int ☃ = ☃.readInt();
      ☃.a(32 * ☃);
      this.b = new int[☃];

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.b[☃x] = ☃.readInt();
      }
   }

   @Override
   public byte a() {
      return 11;
   }

   @Override
   public String toString() {
      String ☃ = "[";

      for (int ☃x : this.b) {
         ☃ = ☃ + ☃x + ",";
      }

      return ☃ + "]";
   }

   @Override
   public eb b() {
      int[] ☃ = new int[this.b.length];
      System.arraycopy(this.b, 0, ☃, 0, this.b.length);
      return new ds(☃);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(☃) ? Arrays.equals(this.b, ((ds)☃).b) : false;
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Arrays.hashCode(this.b);
   }

   public int[] c() {
      return this.b;
   }
}
