import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class dz extends eb.a {
   private short b;

   public dz() {
   }

   public dz(short var1) {
      this.b = ☃;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      ☃.writeShort(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(80L);
      this.b = ☃.readShort();
   }

   @Override
   public byte a() {
      return 2;
   }

   @Override
   public String toString() {
      return "" + this.b + "s";
   }

   @Override
   public eb b() {
      return new dz(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(☃)) {
         dz ☃ = (dz)☃;
         return this.b == ☃.b;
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
      return (byte)(this.b & 255);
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
