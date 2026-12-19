import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class lz extends ma<GameProfile> {
   private final int a;
   private final boolean b;

   public lz(GameProfile var1, int var2, boolean var3) {
      super(snowman);
      this.a = snowman;
      this.b = snowman;
   }

   public lz(JsonObject var1) {
      super(b(snowman), snowman);
      this.a = snowman.has("level") ? snowman.get("level").getAsInt() : 0;
      this.b = snowman.has("bypassesPlayerLimit") && snowman.get("bypassesPlayerLimit").getAsBoolean();
   }

   public int a() {
      return this.a;
   }

   public boolean b() {
      return this.b;
   }

   @Override
   protected void a(JsonObject var1) {
      if (this.f() != null) {
         snowman.addProperty("uuid", this.f().getId() == null ? "" : this.f().getId().toString());
         snowman.addProperty("name", this.f().getName());
         super.a(snowman);
         snowman.addProperty("level", this.a);
         snowman.addProperty("bypassesPlayerLimit", this.b);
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
