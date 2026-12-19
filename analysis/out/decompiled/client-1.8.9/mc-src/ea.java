import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class ea extends eb {
   private String b;

   public ea() {
      this.b = "";
   }

   public ea(String var1) {
      this.b = ☃;
      if (☃ == null) {
         throw new IllegalArgumentException("Empty string not allowed");
      }
   }

   @Override
   void a(DataOutput var1) throws IOException {
      ☃.writeUTF(this.b);
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      ☃.a(288L);
      this.b = ☃.readUTF();
      ☃.a(16 * this.b.length());
   }

   @Override
   public byte a() {
      return 8;
   }

   @Override
   public String toString() {
      return "\"" + this.b.replace("\"", "\\\"") + "\"";
   }

   @Override
   public eb b() {
      return new ea(this.b);
   }

   @Override
   public boolean c_() {
      return this.b.isEmpty();
   }

   @Override
   public boolean equals(Object var1) {
      if (!super.equals(☃)) {
         return false;
      } else {
         ea ☃ = (ea)☃;
         return this.b == null && ☃.b == null || this.b != null && this.b.equals(☃.b);
      }
   }

   @Override
   public int hashCode() {
      return super.hashCode() ^ this.b.hashCode();
   }

   @Override
   public String a_() {
      return this.b;
   }
}
