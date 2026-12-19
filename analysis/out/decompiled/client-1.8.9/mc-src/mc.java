import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.io.File;

public class mc extends mb<GameProfile, md> {
   public mc(File var1) {
      super(☃);
   }

   @Override
   protected ma<GameProfile> a(JsonObject var1) {
      return new md(☃);
   }

   public boolean a(GameProfile var1) {
      return this.d(☃);
   }

   @Override
   public String[] a() {
      String[] ☃ = new String[this.e().size()];
      int ☃x = 0;

      for (md ☃xx : this.e().values()) {
         ☃[☃x++] = ☃xx.f().getName();
      }

      return ☃;
   }

   protected String b(GameProfile var1) {
      return ☃.getId().toString();
   }

   public GameProfile a(String var1) {
      for (md ☃ : this.e().values()) {
         if (☃.equalsIgnoreCase(☃.f().getName())) {
            return ☃.f();
         }
      }

      return null;
   }
}
