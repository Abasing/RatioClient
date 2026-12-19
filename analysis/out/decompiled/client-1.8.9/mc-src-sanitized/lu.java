import com.google.gson.JsonObject;
import java.io.File;
import java.net.SocketAddress;

public class lu extends mb<String, lv> {
   public lu(File var1) {
      super(snowman);
   }

   @Override
   protected ma<String> a(JsonObject var1) {
      return new lv(snowman);
   }

   public boolean a(SocketAddress var1) {
      String snowman = this.c(snowman);
      return this.d(snowman);
   }

   public lv b(SocketAddress var1) {
      String snowman = this.c(snowman);
      return this.b(snowman);
   }

   private String c(SocketAddress var1) {
      String snowman = snowman.toString();
      if (snowman.contains("/")) {
         snowman = snowman.substring(snowman.indexOf(47) + 1);
      }

      if (snowman.contains(":")) {
         snowman = snowman.substring(0, snowman.indexOf(58));
      }

      return snowman;
   }
}
