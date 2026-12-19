import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class dp extends eb.a {
   private double b;

   dp() {
   }

   public dp(double var1) {
      this.b = ☃;
   }

   @Override
   void a(DataOutput var1) throws IOException {
      ☃.writeDouble(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(128L);
      this.b = ☃.readDouble();
   }

   @Override
   public byte a() {
      return 6;
   }

   @Override
   public String toString() {
      return "" + this.b + "d";
   }

   @Override
   public eb b() {
      return new dp(this.b);
   }

   @Override
   public boolean equals(Object var1) {
      if (super.equals(☃)) {
         dp ☃ = (dp)☃;
         return this.b == ☃.b;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      long ☃ = Double.doubleToLongBits(this.b);
      return super.hashCode() ^ (int)(☃ ^ ☃ >>> 32);
   }

   @Override
   public long c() {
      return (long)Math.floor(this.b);
   }

   @Override
   public int d() {
      return ns.c(this.b);
   }

   @Override
   public short e() {
      return (short)(ns.c(this.b) & 65535);
   }

   @Override
   public byte f() {
      return (byte)(ns.c(this.b) & 0xFF);
   }

   @Override
   public double g() {
      return this.b;
   }

   @Override
   public float h() {
      return (float)this.b;
   }
}
