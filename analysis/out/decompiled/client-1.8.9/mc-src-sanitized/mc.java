import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class mc extends mb<GameProfile, md> {
   public mc(File var1) {
      super(snowman);
   }

   @Override
   protected ma<GameProfile> a(JsonObject var1) {
      return new md(snowman);
   }

   public boolean a(GameProfile var1) {
      return this.d(snowman);
   }

   @Override
   public String[] a() {
      String[] snowman = new String[this.e().size()];
      int snowmanx = 0;

      for (md snowmanxx : this.e().values()) {
         snowman[snowmanx++] = snowmanxx.f().getName();
      }

      return snowman;
   }

   protected String b(GameProfile var1) {
      return snowman.getId().toString();
   }

   public GameProfile a(String var1) {
      for (md snowman : this.e().values()) {
         if (snowman.equalsIgnoreCase(snowman.f().getName())) {
            return snowman.f();
         }
      }

      return null;
   }
}
