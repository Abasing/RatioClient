import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.Date;
import java.util.UUID;

public class md extends ls<GameProfile> {
   public md(GameProfile var1) {
      this(snowman, null, null, null, null);
   }

   public md(GameProfile var1, Date var2, String var3, Date var4, String var5) {
      super(snowman, snowman, snowman, snowman, snowman);
   }

   public md(JsonObject var1) {
      super(b(snowman), snowman);
   }

   @Override
   protected void a(JsonObject var1) {
      if (this.f() != null) {
         snowman.addProperty("uuid", this.f().getId() == null ? "" : this.f().getId().toString());
         snowman.addProperty("name", this.f().getName());
         super.a(snowman);
      }
   }

   private static GameProfile b(JsonObject var0) {
      if (snowman.has("uuid") && snowman.has("name")) {
         String snowman = snowman.get("uuid").getAsString();

         UUID snowmanx;
         try {
            snowmanx = UUID.fromString(snowman);
         } catch (Throwable var4) {
            return null;
         }

         return new GameProfile(snowmanx, snowman.get("name").getAsString());
      } else {
         return null;
      }
   }
}
