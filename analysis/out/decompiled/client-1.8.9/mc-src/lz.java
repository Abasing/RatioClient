import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class lz extends ma<GameProfile> {
   private final int a;
   private final boolean b;

   public lz(GameProfile var1, int var2, boolean var3) {
      super(☃);
      this.a = ☃;
      this.b = ☃;
   }

   public lz(JsonObject var1) {
      super(b(☃), ☃);
      this.a = ☃.has("level") ? ☃.get("level").getAsInt() : 0;
      this.b = ☃.has("bypassesPlayerLimit") && ☃.get("bypassesPlayerLimit").getAsBoolean();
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
         ☃.addProperty("uuid", this.f().getId() == null ? "" : this.f().getId().toString());
         ☃.addProperty("name", this.f().getName());
         super.a(☃);
         ☃.addProperty("level", this.a);
         ☃.addProperty("bypassesPlayerLimit", this.b);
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
