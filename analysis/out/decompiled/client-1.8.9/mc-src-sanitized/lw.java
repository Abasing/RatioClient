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
      String[] snowman = (String[])Iterators.toArray(Iterators.filter(snowman.iterator(), new Predicate<String>() {
         public boolean a(String var1) {
            return !nx.b(snowman);
         }
      }), String.class);
      if (snowman.af()) {
         snowman.aE().findProfilesByNames(snowman, Agent.MINECRAFT, snowman);
      } else {
         for (String snowmanx : snowman) {
            UUID snowmanxx = wn.a(new GameProfile(null, snowmanx));
            GameProfile snowmanxxx = new GameProfile(snowmanxx, snowmanx);
            snowman.onProfileLookupSucceeded(snowmanxxx);
         }
      }
   }

   public static String a(String var0) {
      if (!nx.b(snowman) && snowman.length() <= 16) {
         final MinecraftServer snowman = MinecraftServer.N();
         GameProfile snowmanx = snowman.aF().a(snowman);
         if (snowmanx != null && snowmanx.getId() != null) {
            return snowmanx.getId().toString();
         } else if (!snowman.T() && snowman.af()) {
            final List<GameProfile> snowmanxx = Lists.newArrayList();
            ProfileLookupCallback snowmanxxx = new ProfileLookupCallback() {
               public void onProfileLookupSucceeded(GameProfile var1x) {
                  snowman.aF().a(snowman);
                  snowman.add(snowman);
               }

               public void onProfileLookupFailed(GameProfile var1x, Exception var2) {
                  lw.e.warn("Could not lookup user whitelist entry for " + snowman.getName(), snowman);
               }
            };
            a(snowman, Lists.newArrayList(new String[]{snowman}), snowmanxxx);
            return snowmanxx.size() > 0 && snowmanxx.get(0).getId() != null ? snowmanxx.get(0).getId().toString() : "";
         } else {
            return wn.a(new GameProfile(null, snowman)).toString();
         }
      } else {
         return snowman;
      }
   }
}
