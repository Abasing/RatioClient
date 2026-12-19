import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class ly extends mb<GameProfile, lz> {
   public ly(File var1) {
      super(snowman);
   }

   @Override
   protected ma<GameProfile> a(JsonObject var1) {
      return new lz(snowman);
   }

   @Override
   public String[] a() {
      String[] snowman = new String[this.e().size()];
      int snowmanx = 0;

      for (lz snowmanxx : this.e().values()) {
         snowman[snowmanx++] = snowmanxx.f().getName();
      }

      return snowman;
   }

   public boolean b(GameProfile var1) {
      lz snowman = this.b(snowman);
      return snowman != null ? snowman.b() : false;
   }

   protected String c(GameProfile var1) {
      return snowman.getId().toString();
   }

   public GameProfile a(String var1) {
      for (lz snowman : this.e().values()) {
         if (snowman.equalsIgnoreCase(snowman.f().getName())) {
            return snowman.f();
         }
      }

      return null;
   }
}
