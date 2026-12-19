import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.File;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lw {
   private static final Logger e = LogManager.getLogger();
   public static final File a = new File("banned-ips.txt");
   public static final File b = new File("banned-players.txt");
   public static final File c = new File("ops.txt");
   public static final File d = new File("white-list.txt");

   private static void a(MinecraftServer var0, Collection<String> var1, ProfileLookupCallback var2) {
      String[] ☃ = (String[])Iterators.toArray(Iterators.filter(☃.iterator(), new Predicate<String>() {
         public boolean a(String var1) {
            return !nx.b(☃);
         }
      }), String.class);
      if (☃.af()) {
         ☃.aE().findProfilesByNames(☃, Agent.MINECRAFT, ☃);
      } else {
         for (String ☃x : ☃) {
            UUID ☃xx = wn.a(new GameProfile(null, ☃x));
            GameProfile ☃xxx = new GameProfile(☃xx, ☃x);
            ☃.onProfileLookupSucceeded(☃xxx);
         }
      }
   }

   public static String a(String var0) {
      if (!nx.b(☃) && ☃.length() <= 16) {
         final MinecraftServer ☃ = MinecraftServer.N();
         GameProfile ☃x = ☃.aF().a(☃);
         if (☃x != null && ☃x.getId() != null) {
            return ☃x.getId().toString();
         } else if (!☃.T() && ☃.af()) {
            final List<GameProfile> ☃xx = Lists.newArrayList();
            ProfileLookupCallback ☃xxx = new ProfileLookupCallback() {
               public void onProfileLookupSucceeded(GameProfile var1x) {
                  ☃.aF().a(☃);
                  ☃.add(☃);
               }

               public void onProfileLookupFailed(GameProfile var1x, Exception var2) {
                  lw.e.warn("Could not lookup user whitelist entry for " + ☃.getName(), ☃);
               }
            };
            a(☃, Lists.newArrayList(new String[]{☃}), ☃xxx);
            return ☃xx.size() > 0 && ☃xx.get(0).getId() != null ? ☃xx.get(0).getId().toString() : "";
         } else {
            return wn.a(new GameProfile(null, ☃)).toString();
         }
      } else {
         return ☃;
      }
   }
}
