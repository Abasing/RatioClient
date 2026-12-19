import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.Maps;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.InsecureTextureException;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class bnp {
   private static final ExecutorService a = new ThreadPoolExecutor(0, 2, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue<>());
   private final bmj b;
   private final File c;
   private final MinecraftSessionService d;
   private final LoadingCache<GameProfile, Map<Type, MinecraftProfileTexture>> e;

   public bnp(bmj var1, File var2, MinecraftSessionService var3) {
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = CacheBuilder.newBuilder().expireAfterAccess(15L, TimeUnit.SECONDS).build(new CacheLoader<GameProfile, Map<Type, MinecraftProfileTexture>>() {
         public Map<Type, MinecraftProfileTexture> a(GameProfile var1) throws Exception {
            return ave.A().aa().getTextures(snowman, false);
         }
      });
   }

   public jy a(MinecraftProfileTexture var1, Type var2) {
      return this.a(snowman, snowman, null);
   }

   public jy a(final MinecraftProfileTexture var1, final Type var2, final bnp.a var3) {
      final jy snowman = new jy("skins/" + snowman.getHash());
      bmk snowmanx = this.b.b(snowman);
      if (snowmanx != null) {
         if (snowman != null) {
            snowman.a(snowman, snowman, snowman);
         }
      } else {
         File snowmanxx = new File(this.c, snowman.getHash().length() > 2 ? snowman.getHash().substring(0, 2) : "xx");
         File snowmanxxx = new File(snowmanxx, snowman.getHash());
         final bfm snowmanxxxx = snowman == Type.SKIN ? new bfs() : null;
         bma snowmanxxxxx = new bma(snowmanxxx, snowman.getUrl(), bmz.a(), new bfm() {
            @Override
            public BufferedImage a(BufferedImage var1x) {
               if (snowman != null) {
                  snowman = snowman.a(snowman);
               }

               return snowman;
            }

            @Override
            public void a() {
               if (snowman != null) {
                  snowman.a();
               }

               if (snowman != null) {
                  snowman.a(snowman, snowman, snowman);
               }
            }
         });
         this.b.a(snowman, snowmanxxxxx);
      }

      return snowman;
   }

   public void a(final GameProfile var1, final bnp.a var2, final boolean var3) {
      a.submit(new Runnable() {
         @Override
         public void run() {
            final Map<Type, MinecraftProfileTexture> snowman = Maps.newHashMap();

            try {
               snowman.putAll(bnp.this.d.getTextures(snowman, snowman));
            } catch (InsecureTextureException var3x) {
            }

            if (snowman.isEmpty() && snowman.getId().equals(ave.A().L().e().getId())) {
               snowman.getProperties().clear();
               snowman.getProperties().putAll(ave.A().N());
               snowman.putAll(bnp.this.d.getTextures(snowman, false));
            }

            ave.A().a(new Runnable() {
               @Override
               public void run() {
                  if (snowman.containsKey(Type.SKIN)) {
                     bnp.this.a(snowman.get(Type.SKIN), Type.SKIN, snowman);
                  }

                  if (snowman.containsKey(Type.CAPE)) {
                     bnp.this.a(snowman.get(Type.CAPE), Type.CAPE, snowman);
                  }
               }
            });
         }
      });
   }

   public Map<Type, MinecraftProfileTexture> a(GameProfile var1) {
      return (Map<Type, MinecraftProfileTexture>)this.e.getUnchecked(snowman);
   }

   public interface a {
      void a(Type var1, jy var2, MinecraftProfileTexture var3);
   }
}
