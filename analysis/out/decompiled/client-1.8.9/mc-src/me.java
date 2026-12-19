import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class me extends mb<GameProfile, mf> {
   public me(File var1) {
      super(☃);
   }

   @Override
   protected ma<GameProfile> a(JsonObject var1) {
      return new mf(☃);
   }

   @Override
   public String[] a() {
      String[] ☃ = new String[this.e().size()];
      int ☃x = 0;

      for (mf ☃xx : this.e().values()) {
         ☃[☃x++] = ☃xx.f().getName();
      }

      return ☃;
   }

   protected String b(GameProfile var1) {
      return ☃.getId().toString();
   }

   public GameProfile a(String var1) {
      for (mf ☃ : this.e().values()) {
         if (☃.equalsIgnoreCase(☃.f().getName())) {
            return ☃.f();
         }
      }

      return null;
   }
}
