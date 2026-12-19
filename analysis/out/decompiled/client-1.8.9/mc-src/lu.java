import com.google.gson.JsonObject;
import java.io.File;
import java.net.SocketAddress;

public class lu extends mb<String, lv> {
   public lu(File var1) {
      super(☃);
   }

   @Override
   protected ma<String> a(JsonObject var1) {
      return new lv(☃);
   }

   public boolean a(SocketAddress var1) {
      String ☃ = this.c(☃);
      return this.d(☃);
   }

   public lv b(SocketAddress var1) {
      String ☃ = this.c(☃);
      return this.b(☃);
   }

   private String c(SocketAddress var1) {
      String ☃ = ☃.toString();
      if (☃.contains("/")) {
         ☃ = ☃.substring(☃.indexOf(47) + 1);
      }

      if (☃.contains(":")) {
         ☃ = ☃.substring(0, ☃.indexOf(58));
      }

      return ☃;
   }
}
