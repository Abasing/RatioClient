package mc;
import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class jg implements ff<jf> {
   private GameProfile a;
   private String payload;

   public jg() {
   }

   public jg(GameProfile var1) {
      this.a = var1;
   }

   public void a(em var1) {
      String var2 = var1.c(36);
      String var3 = var1.c(16);
      UUID var4 = UUID.fromString(var2);
      this.a = new GameProfile(var4, var3);
      if (var1.readableBytes() > 0) {
         this.payload = var1.c(2048);
      }
   }

   public void b(em var1) {
      UUID var2 = this.a.getId();
      var1.a(var2 == null ? "" : var2.toString());
      var1.a(this.a.getName());
   }

   public void a(jf var1) {
      var1.a(this);
   }

   public GameProfile a() {
      return this.a;
   }

   public String getPayload() {
      return this.payload;
   }
}
