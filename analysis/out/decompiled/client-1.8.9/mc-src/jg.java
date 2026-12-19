import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.util.UUID;

public class jg implements ff<jf> {
   private GameProfile a;

   public jg() {
   }

   public jg(GameProfile var1) {
      this.a = ☃;
   }

   @Override
   public void a(em var1) throws IOException {
      String ☃ = ☃.c(36);
      String ☃x = ☃.c(16);
      UUID ☃xx = UUID.fromString(☃);
      this.a = new GameProfile(☃xx, ☃x);
   }

   @Override
   public void b(em var1) throws IOException {
      UUID ☃ = this.a.getId();
      ☃.a(☃ == null ? "" : ☃.toString());
      ☃.a(this.a.getName());
   }

   public void a(jf var1) {
      ☃.a(this);
   }

   public GameProfile a() {
      return this.a;
   }
}
