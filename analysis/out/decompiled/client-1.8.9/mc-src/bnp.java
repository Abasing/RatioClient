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
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = CacheBuilder.newBuilder().expireAfterAccess(15L, TimeUnit.SECONDS).build(new CacheLoader<GameProfile, Map<Type, MinecraftProfileTexture>>() {
         public Map<Type, MinecraftProfileTexture> a(GameProfile var1) throws Exception {
            return ave.A().aa().getTextures(☃, false);
         }
      });
   }

   public jy a(MinecraftProfileTexture var1, Type var2) {
      return this.a(☃, ☃, null);
   }

   public jy a(final MinecraftProfileTexture var1, final Type var2, final bnp.a var3) {
      final jy ☃ = new jy("skins/" + ☃.getHash());
      bmk ☃x = this.b.b(☃);
      if (☃x != null) {
         if (☃ != null) {
            ☃.a(☃, ☃, ☃);
         }
      } else {
         File ☃xx = new File(this.c, ☃.getHash().length() > 2 ? ☃.getHash().substring(0, 2) : "xx");
         File ☃xxx = new File(☃xx, ☃.getHash());
         final bfm ☃xxxx = ☃ == Type.SKIN ? new bfs() : null;
         bma ☃xxxxx = new bma(☃xxx, ☃.getUrl(), bmz.a(), new bfm() {
            @Override
            public BufferedImage a(BufferedImage var1x) {
               if (☃ != null) {
                  ☃ = ☃.a(☃);
               }

               return ☃;
            }

            @Override
            public void a() {
               if (☃ != null) {
                  ☃.a();
               }

               if (☃ != null) {
                  ☃.a(☃, ☃, ☃);
               }
            }
         });
         this.b.a(☃, ☃xxxxx);
      }

      return ☃;
   }

   public void a(final GameProfile var1, final bnp.a var2, final boolean var3) {
      a.submit(new Runnable() {
         @Override
         public void run() {
            final Map<Type, MinecraftProfileTexture> ☃ = Maps.newHashMap();

            try {
               ☃.putAll(bnp.this.d.getTextures(☃, ☃));
            } catch (InsecureTextureException var3x) {
            }

            if (☃.isEmpty() && ☃.getId().equals(ave.A().L().e().getId())) {
               ☃.getProperties().clear();
               ☃.getProperties().putAll(ave.A().N());
               ☃.putAll(bnp.this.d.getTextures(☃, false));
            }

            ave.A().a(new Runnable() {
               @Override
               public void run() {
                  if (☃.containsKey(Type.SKIN)) {
                     bnp.this.a(☃.get(Type.SKIN), Type.SKIN, ☃);
                  }

                  if (☃.containsKey(Type.CAPE)) {
                     bnp.this.a(☃.get(Type.CAPE), Type.CAPE, ☃);
                  }
               }
            });
         }
      });
   }

   public Map<Type, MinecraftProfileTexture> a(GameProfile var1) {
      return (Map<Type, MinecraftProfileTexture>)this.e.getUnchecked(☃);
   }

   public interface a {
      void a(Type var1, jy var2, MinecraftProfileTexture var3);
   }
}
