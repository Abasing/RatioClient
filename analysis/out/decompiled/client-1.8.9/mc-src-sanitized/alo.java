import com.google.common.collect.Iterables;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import net.minecraft.server.MinecraftServer;

public class alo extends akw {
   private int a;
   private int f;
   private GameProfile g = null;

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("SkullType", (byte)(this.a & 0xFF));
      snowman.a("Rot", (byte)(this.f & 0xFF));
      if (this.g != null) {
         dn snowman = new dn();
         dy.a(snowman, this.g);
         snowman.a("Owner", snowman);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.a = snowman.d("SkullType");
      this.f = snowman.d("Rot");
      if (this.a == 3) {
         if (snowman.b("Owner", 10)) {
            this.g = dy.a(snowman.m("Owner"));
         } else if (snowman.b("ExtraType", 8)) {
            String snowman = snowman.j("ExtraType");
            if (!nx.b(snowman)) {
               this.g = new GameProfile(null, snowman);
               this.e();
            }
         }
      }
   }

   public GameProfile b() {
      return this.g;
   }

   @Override
   public ff y_() {
      dn snowman = new dn();
      this.b(snowman);
      return new ft(this.c, 4, snowman);
   }

   public void a(int var1) {
      this.a = snowman;
      this.g = null;
   }

   public void a(GameProfile var1) {
      this.a = 3;
      this.g = snowman;
      this.e();
   }

   private void e() {
      this.g = b(this.g);
      this.p_();
   }

   public static GameProfile b(GameProfile var0) {
      if (snowman != null && !nx.b(snowman.getName())) {
         if (snowman.isComplete() && snowman.getProperties().containsKey("textures")) {
            return snowman;
         } else if (MinecraftServer.N() == null) {
            return snowman;
         } else {
            GameProfile snowman = MinecraftServer.N().aF().a(snowman.getName());
            if (snowman == null) {
               return snowman;
            } else {
               Property snowmanx = (Property)Iterables.getFirst(snowman.getProperties().get("textures"), null);
               if (snowmanx == null) {
                  snowman = MinecraftServer.N().aD().fillProfileProperties(snowman, true);
               }

               return snowman;
            }
         }
      } else {
         return snowman;
      }
   }

   public int c() {
      return this.a;
   }

   public int d() {
      return this.f;
   }

   public void b(int var1) {
      this.f = snowman;
   }
}
