import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class ly extends mb<GameProfile, lz> {
   public ly(File var1) {
      super(☃);
   }

   @Override
   protected ma<GameProfile> a(JsonObject var1) {
      return new lz(☃);
   }

   @Override
   public String[] a() {
      String[] ☃ = new String[this.e().size()];
      int ☃x = 0;

      for (lz ☃xx : this.e().values()) {
         ☃[☃x++] = ☃xx.f().getName();
      }

      return ☃;
   }

   public boolean b(GameProfile var1) {
      lz ☃ = this.b(☃);
      return ☃ != null ? ☃.b() : false;
   }

   protected String c(GameProfile var1) {
      return ☃.getId().toString();
   }

   public GameProfile a(String var1) {
      for (lz ☃ : this.e().values()) {
         if (☃.equalsIgnoreCase(☃.f().getName())) {
            return ☃.f();
         }
      }

      return null;
   }
}
