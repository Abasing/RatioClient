import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class dm extends eb.a {
   private byte b;

   dm() {
   }

   public dm(byte var1) {
      this.b = snowman;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      snowman.writeByte(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      snowman.a(72L);
      this.b = snowman.readByte();
   }

   @Override
   public byte a() {
      return 1;
   }

   @Override
   public String toString() {
      return "" + this.b + "b";
   }

   @Override
   public eb b() {
      return new dm(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(snowman)) {
         dm snowman = (dm)snowman;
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
      return this.b;
   }

   @Override
   public byte f() {
      return this.b;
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
