package mc;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class dy {
   private static final Logger LOGGER = LogManager.getLogger(dy.class);

   public static GameProfile a(dn var0) {
      String var1 = null;
      String var2 = null;
      if (var0.b("Name", 8)) {
         var1 = var0.j("Name");
      }

      if (var0.b("Id", 8)) {
         var2 = var0.j("Id");
      }

      if (nx.b(var1) && nx.b(var2)) {
         return null;
      } else {
         UUID var3;
         try {
            var3 = UUID.fromString(var2);
         } catch (Throwable var12) {
            var3 = null;
         }

         try {
            GameProfile var4 = new GameProfile(var3, var1);
            if (var0.b("Properties", 10)) {
               dn var5 = var0.m("Properties");

               for (String var7 : var5.c()) {
                  du var8 = var5.c(var7, 10);

                  for (int var9 = 0; var9 < var8.c(); var9++) {
                     dn var10 = var8.b(var9);
                     String var11 = var10.j("Value");
                     if (var10.b("Signature", 8)) {
                        var4.getProperties().put(var7, new Property(var7, var11, var10.j("Signature")));
                     } else {
                        var4.getProperties().put(var7, new Property(var7, var11));
                     }
                  }
               }
            }

            return var4;
         } catch (Throwable var13) {
            LOGGER.error("Failed to get a GameProfile from NBT: {} {} ", var0, var13);
            return null;
         }
      }
   }

   public static dn a(dn var0, GameProfile var1) {
      if (!nx.b(var1.getName())) {
         var0.a("Name", var1.getName());
      }

      if (var1.getId() != null) {
         var0.a("Id", var1.getId().toString());
      }

      if (!var1.getProperties().isEmpty()) {
         dn var2 = new dn();

         for (String var4 : var1.getProperties().keySet()) {
            du var5 = new du();

            for (Property var7 : var1.getProperties().get(var4)) {
               dn var8 = new dn();
               var8.a("Value", var7.getValue());
               if (var7.hasSignature()) {
                  var8.a("Signature", var7.getSignature());
               }

               var5.a(var8);
            }

            var2.a(var4, var5);
         }

         var0.a("Properties", var2);
      }

      return var0;
   }

   public static boolean a(eb var0, eb var1, boolean var2) {
      if (var0 == var1) {
         return true;
      } else if (var0 == null) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (!var0.getClass().equals(var1.getClass())) {
         return false;
      } else if (var0 instanceof dn) {
         dn var9 = (dn)var0;
         dn var10 = (dn)var1;

         for (String var12 : var9.c()) {
            eb var13 = var9.a(var12);
            if (!a(var13, var10.a(var12), var2)) {
               return false;
            }
         }

         return true;
      } else if (var0 instanceof du && var2) {
         du var3 = (du)var0;
         du var4 = (du)var1;
         if (var3.c() == 0) {
            return var4.c() == 0;
         } else {
            for (int var5 = 0; var5 < var3.c(); var5++) {
               eb var6 = var3.g(var5);
               boolean var7 = false;

               for (int var8 = 0; var8 < var4.c(); var8++) {
                  if (a(var6, var4.g(var8), var2)) {
                     var7 = true;
                     break;
                  }
               }

               if (!var7) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return var0.equals(var1);
      }
   }
}
