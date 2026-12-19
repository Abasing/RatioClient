import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;

public class ds extends eb {
   private int[] b;

   ds() {
   }

   public ds(int[] var1) {
      this.b = snowman;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      snowman.writeInt(this.b.length);

      for (int snowman = 0; snowman < this.b.length; snowman++) {
         snowman.writeInt(this.b[snowman]);
      }
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      snowman.a(192L);
      int snowman = snowman.readInt();
      snowman.a(32 * snowman);
      this.b = new int[snowman];

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.b[snowmanx] = snowman.readInt();
      }
   }

   @Override
   public byte a() {
      return 11;
   }

   @Override
   public String toString() {
      String snowman = "[";

      for (int snowmanx : this.b) {
         snowman = snowman + snowmanx + ",";
      }

      return snowman + "]";
   }

   @Override
   public eb b() {
      int[] snowman = new int[this.b.length];
      System.arraycopy(this.b, 0, snowman, 0, this.b.length);
      return new ds(snowman);
   }

   @Override
   public boolean equals(Object var1) {
      return super.equals(snowman) ? Arrays.equals(this.b, ((ds)snowman).b) : false;
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Arrays.hashCode(this.b);
   }

   public int[] c() {
      return this.b;
   }
}
