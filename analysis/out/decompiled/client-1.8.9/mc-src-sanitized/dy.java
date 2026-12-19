import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.UUID;

public final class dy {
   public static GameProfile a(dn var0) {
      String snowman = null;
      String snowmanx = null;
      if (snowman.b("Name", 8)) {
         snowman = snowman.j("Name");
      }

      if (snowman.b("Id", 8)) {
         snowmanx = snowman.j("Id");
      }

      if (nx.b(snowman) && nx.b(snowmanx)) {
         return null;
      } else {
         UUID snowmanxx;
         try {
            snowmanxx = UUID.fromString(snowmanx);
         } catch (Throwable var12) {
            snowmanxx = null;
         }

         GameProfile snowmanxxx = new GameProfile(snowmanxx, snowman);
         if (snowman.b("Properties", 10)) {
            dn snowmanxxxx = snowman.m("Properties");

            for (String snowmanxxxxx : snowmanxxxx.c()) {
               du snowmanxxxxxx = snowmanxxxx.c(snowmanxxxxx, 10);

               for (int snowmanxxxxxxx = 0; snowmanxxxxxxx < snowmanxxxxxx.c(); snowmanxxxxxxx++) {
                  dn snowmanxxxxxxxx = snowmanxxxxxx.b(snowmanxxxxxxx);
                  String snowmanxxxxxxxxx = snowmanxxxxxxxx.j("Value");
                  if (snowmanxxxxxxxx.b("Signature", 8)) {
                     snowmanxxx.getProperties().put(snowmanxxxxx, new Property(snowmanxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxx.j("Signature")));
                  } else {
                     snowmanxxx.getProperties().put(snowmanxxxxx, new Property(snowmanxxxxx, snowmanxxxxxxxxx));
                  }
               }
            }
         }

         return snowmanxxx;
      }
   }

   public static dn a(dn var0, GameProfile var1) {
      if (!nx.b(snowman.getName())) {
         snowman.a("Name", snowman.getName());
      }

      if (snowman.getId() != null) {
         snowman.a("Id", snowman.getId().toString());
      }

      if (!snowman.getProperties().isEmpty()) {
         dn snowman = new dn();

         for (String snowmanx : snowman.getProperties().keySet()) {
            du snowmanxx = new du();

            for (Property snowmanxxx : snowman.getProperties().get(snowmanx)) {
               dn snowmanxxxx = new dn();
               snowmanxxxx.a("Value", snowmanxxx.getValue());
               if (snowmanxxx.hasSignature()) {
                  snowmanxxxx.a("Signature", snowmanxxx.getSignature());
               }

               snowmanxx.a(snowmanxxxx);
            }

            snowman.a(snowmanx, snowmanxx);
         }

         snowman.a("Properties", snowman);
      }

      return snowman;
   }

   public static boolean a(eb var0, eb var1, boolean var2) {
      if (snowman == snowman) {
         return true;
      } else if (snowman == null) {
         return true;
      } else if (snowman == null) {
         return false;
      } else if (!snowman.getClass().equals(snowman.getClass())) {
         return false;
      } else if (snowman instanceof dn) {
         dn snowman = (dn)snowman;
         dn snowmanx = (dn)snowman;

         for (String snowmanxx : snowman.c()) {
            eb snowmanxxx = snowman.a(snowmanxx);
            if (!a(snowmanxxx, snowmanx.a(snowmanxx), snowman)) {
               return false;
            }
         }

         return true;
      } else if (snowman instanceof du && snowman) {
         du snowman = (du)snowman;
         du snowmanx = (du)snowman;
         if (snowman.c() == 0) {
            return snowmanx.c() == 0;
         } else {
            for (int snowmanxxx = 0; snowmanxxx < snowman.c(); snowmanxxx++) {
               eb snowmanxxxx = snowman.g(snowmanxxx);
               boolean snowmanxxxxx = false;

               for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanx.c(); snowmanxxxxxx++) {
                  if (a(snowmanxxxx, snowmanx.g(snowmanxxxxxx), snowman)) {
                     snowmanxxxxx = true;
                     break;
                  }
               }

               if (!snowmanxxxxx) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return snowman.equals(snowman);
      }
   }
}
