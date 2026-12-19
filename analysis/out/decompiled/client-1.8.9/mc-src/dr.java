import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class dr extends eb.a {
   private float b;

   dr() {
   }

   public dr(float var1) {
      this.b = ☃;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      ☃.writeFloat(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(96L);
      this.b = ☃.readFloat();
   }

   @Override
   public byte a() {
      return 5;
   }

   @Override
   public String toString() {
      return "" + this.b + "f";
   }

   @Override
   public eb b() {
      return new dr(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(☃)) {
         dr ☃ = (dr)☃;
         return this.b == ☃.b;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ Float.floatToIntBits(this.b);
   }

   @Override
   public long c() {
      return (long)this.b;
   }

   @Override
   public int d() {
      return ns.d(this.b);
   }

   @Override
   public short e() {
      return (short)(ns.d(this.b) & 65535);
   }

   @Override
   public byte f() {
      return (byte)(ns.d(this.b) & 0xFF);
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
