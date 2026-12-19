import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.UUID;

public final class dy {
   public static GameProfile a(dn var0) {
      String ☃ = null;
      String ☃x = null;
      if (☃.b("Name", 8)) {
         ☃ = ☃.j("Name");
      }

      if (☃.b("Id", 8)) {
         ☃x = ☃.j("Id");
      }

      if (nx.b(☃) && nx.b(☃x)) {
         return null;
      } else {
         UUID ☃xx;
         try {
            ☃xx = UUID.fromString(☃x);
         } catch (Throwable var12) {
            ☃xx = null;
         }

         GameProfile ☃xxx = new GameProfile(☃xx, ☃);
         if (☃.b("Properties", 10)) {
            dn ☃xxxx = ☃.m("Properties");

            for (String ☃xxxxx : ☃xxxx.c()) {
               du ☃xxxxxx = ☃xxxx.c(☃xxxxx, 10);

               for (int ☃xxxxxxx = 0; ☃xxxxxxx < ☃xxxxxx.c(); ☃xxxxxxx++) {
                  dn ☃xxxxxxxx = ☃xxxxxx.b(☃xxxxxxx);
                  String ☃xxxxxxxxx = ☃xxxxxxxx.j("Value");
                  if (☃xxxxxxxx.b("Signature", 8)) {
                     ☃xxx.getProperties().put(☃xxxxx, new Property(☃xxxxx, ☃xxxxxxxxx, ☃xxxxxxxx.j("Signature")));
                  } else {
                     ☃xxx.getProperties().put(☃xxxxx, new Property(☃xxxxx, ☃xxxxxxxxx));
                  }
               }
            }
         }

         return ☃xxx;
      }
   }

   public static dn a(dn var0, GameProfile var1) {
      if (!nx.b(☃.getName())) {
         ☃.a("Name", ☃.getName());
      }

      if (☃.getId() != null) {
         ☃.a("Id", ☃.getId().toString());
      }

      if (!☃.getProperties().isEmpty()) {
         dn ☃ = new dn();

         for (String ☃x : ☃.getProperties().keySet()) {
            du ☃xx = new du();

            for (Property ☃xxx : ☃.getProperties().get(☃x)) {
               dn ☃xxxx = new dn();
               ☃xxxx.a("Value", ☃xxx.getValue());
               if (☃xxx.hasSignature()) {
                  ☃xxxx.a("Signature", ☃xxx.getSignature());
               }

               ☃xx.a(☃xxxx);
            }

            ☃.a(☃x, ☃xx);
         }

         ☃.a("Properties", ☃);
      }

      return ☃;
   }

   public static boolean a(eb var0, eb var1, boolean var2) {
      if (☃ == ☃) {
         return true;
      } else if (☃ == null) {
         return true;
      } else if (☃ == null) {
         return false;
      } else if (!☃.getClass().equals(☃.getClass())) {
         return false;
      } else if (☃ instanceof dn) {
         dn ☃ = (dn)☃;
         dn ☃x = (dn)☃;

         for (String ☃xx : ☃.c()) {
            eb ☃xxx = ☃.a(☃xx);
            if (!a(☃xxx, ☃x.a(☃xx), ☃)) {
               return false;
            }
         }

         return true;
      } else if (☃ instanceof du && ☃) {
         du ☃ = (du)☃;
         du ☃x = (du)☃;
         if (☃.c() == 0) {
            return ☃x.c() == 0;
         } else {
            for (int ☃xxx = 0; ☃xxx < ☃.c(); ☃xxx++) {
               eb ☃xxxx = ☃.g(☃xxx);
               boolean ☃xxxxx = false;

               for (int ☃xxxxxx = 0; ☃xxxxxx < ☃x.c(); ☃xxxxxx++) {
                  if (a(☃xxxx, ☃x.g(☃xxxxxx), ☃)) {
                     ☃xxxxx = true;
                     break;
                  }
               }

               if (!☃xxxxx) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return ☃.equals(☃);
      }
   }
}
