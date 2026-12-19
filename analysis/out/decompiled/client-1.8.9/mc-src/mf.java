import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class mf extends ma<GameProfile> {
   public mf(GameProfile var1) {
      super(☃);
   }

   public mf(JsonObject var1) {
      super(b(☃), ☃);
   }

   @Override
   protected void a(JsonObject var1) {
      if (this.f() != null) {
         ☃.addProperty("uuid", this.f().getId() == null ? "" : this.f().getId().toString());
         ☃.addProperty("name", this.f().getName());
         super.a(☃);
      }
   }

   private static GameProfile b(JsonObject var0) {
      if (☃.has("uuid") && ☃.has("name")) {
         String ☃ = ☃.get("uuid").getAsString();

         UUID ☃x;
         try {
            ☃x = UUID.fromString(☃);
         } catch (Throwable var4) {
            return null;
         }

         return new GameProfile(☃x, ☃.get("name").getAsString());
      } else {
         return null;
      }
   }
}
