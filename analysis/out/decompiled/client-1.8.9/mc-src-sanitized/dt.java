import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class dt extends eb.a {
   private int b;

   dt() {
   }

   public dt(int var1) {
      this.b = snowman;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      snowman.writeInt(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      snowman.a(96L);
      this.b = snowman.readInt();
   }

   @Override
   public byte a() {
      return 3;
   }

   @Override
   public String toString() {
      return "" + this.b;
   }

   @Override
   public eb b() {
      return new dt(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(snowman)) {
         dt snowman = (dt)snowman;
         return this.b == snowman.b;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.b;
   }

   @Override
   public long c() {
      return this.b;
   }

   @Override
   public int d() {
      return this.b;
   }

   @Override
   public short e() {
      return (short)(this.b & 65535);
   }

   @Override
   public byte f() {
      return (byte)(this.b & 0xFF);
   }

   @Override
   public double g() {
      return this.b;
   }

   @Override
   public float h() {
      return this.b;
   }
}
