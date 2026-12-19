import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class dq extends eb {
   dq() {
   }

   @Override
   void a(DataInput var1, int var2, dw var3) throws IOException {
      snowman.a(64L);
   }

   @Override
   void a(DataOutput var1) throws IOException {
   }

   @Override
   public byte a() {
      return 0;
   }

   @Override
   public String toString() {
      return "END";
   }

   @Override
   public eb b() {
      return new dq();
   }
}
