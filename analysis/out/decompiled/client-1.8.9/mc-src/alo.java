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
      super.b(☃);
      ☃.a("SkullType", (byte)(this.a & 0xFF));
      ☃.a("Rot", (byte)(this.f & 0xFF));
      if (this.g != null) {
         dn ☃ = new dn();
         dy.a(☃, this.g);
         ☃.a("Owner", ☃);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.a = ☃.d("SkullType");
      this.f = ☃.d("Rot");
      if (this.a == 3) {
         if (☃.b("Owner", 10)) {
            this.g = dy.a(☃.m("Owner"));
         } else if (☃.b("ExtraType", 8)) {
            String ☃ = ☃.j("ExtraType");
            if (!nx.b(☃)) {
               this.g = new GameProfile(null, ☃);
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
      dn ☃ = new dn();
      this.b(☃);
      return new ft(this.c, 4, ☃);
   }

   public void a(int var1) {
      this.a = ☃;
      this.g = null;
   }

   public void a(GameProfile var1) {
      this.a = 3;
      this.g = ☃;
      this.e();
   }

   private void e() {
      this.g = b(this.g);
      this.p_();
   }

   public static GameProfile b(GameProfile var0) {
      if (☃ != null && !nx.b(☃.getName())) {
         if (☃.isComplete() && ☃.getProperties().containsKey("textures")) {
            return ☃;
         } else if (MinecraftServer.N() == null) {
            return ☃;
         } else {
            GameProfile ☃ = MinecraftServer.N().aF().a(☃.getName());
            if (☃ == null) {
               return ☃;
            } else {
               Property ☃x = (Property)Iterables.getFirst(☃.getProperties().get("textures"), null);
               if (☃x == null) {
                  ☃ = MinecraftServer.N().aD().fillProfileProperties(☃, true);
               }

               return ☃;
            }
         }
      } else {
         return ☃;
      }
   }

   public int c() {
      return this.a;
   }

   public int d() {
      return this.f;
   }

   public void b(int var1) {
      this.f = ☃;
   }
}
