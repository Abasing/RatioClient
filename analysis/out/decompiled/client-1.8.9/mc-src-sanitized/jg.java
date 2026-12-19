import com.mojang.authlib.GameProfile;
import java.io.IOException;
import java.util.UUID;

public class jg implements ff<jf> {
   private GameProfile a;

   public jg() {
   }

   public jg(GameProfile var1) {
      this.a = snowman;
   }

   @Override
   public void a(em var1) throws IOException {
      String snowman = snowman.c(36);
      String snowmanx = snowman.c(16);
      UUID snowmanxx = UUID.fromString(snowman);
      this.a = new GameProfile(snowmanxx, snowmanx);
   }

   @Override
   public void b(em var1) throws IOException {
      UUID snowman = this.a.getId();
      snowman.a(snowman == null ? "" : snowman.toString());
      snowman.a(this.a.getName());
   }

   public void a(jf var1) {
      snowman.a(this);
   }

   public GameProfile a() {
      return this.a;
   }
}
