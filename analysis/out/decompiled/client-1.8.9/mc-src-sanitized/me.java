import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class me extends mb<GameProfile, mf> {
   public me(File var1) {
      super(snowman);
   }

   @Override
   protected ma<GameProfile> a(JsonObject var1) {
      return new mf(snowman);
   }

   @Override
   public String[] a() {
      String[] snowman = new String[this.e().size()];
      int snowmanx = 0;

      for (mf snowmanxx : this.e().values()) {
         snowman[snowmanx++] = snowmanxx.f().getName();
      }

      return snowman;
   }

   protected String b(GameProfile var1) {
      return snowman.getId().toString();
   }

   public GameProfile a(String var1) {
      for (mf snowman : this.e().values()) {
         if (snowman.equalsIgnoreCase(snowman.f().getName())) {
            return snowman.f();
         }
      }

      return null;
   }
}
