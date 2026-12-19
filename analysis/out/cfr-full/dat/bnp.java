/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bfm
 *  bmk
 *  bmz
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  com.google.common.collect.Maps
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.InsecureTextureException
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 *  jy
 */
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.common.collect.Maps;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.InsecureTextureException;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import net.badlion.a.aBu;
import net.badlion.a.aij;
import net.badlion.a.db;

public class bnp {
    private static final ExecutorService a = aBu.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("MC Skin Thread %d").build());
    private static final ExecutorService BLC_POOL = aBu.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("BLC Skin Thread %d").build());
    private final bmj b;
    private final File c;
    private final MinecraftSessionService d;
    private final LoadingCache<GameProfile, Map<MinecraftProfileTexture.Type, MinecraftProfileTexture>> e;

    public bnp(bmj bmj2, File file, MinecraftSessionService minecraftSessionService) {
        this.b = bmj2;
        this.c = file;
        this.d = minecraftSessionService;
        this.e = CacheBuilder.newBuilder().expireAfterAccess(15L, TimeUnit.SECONDS).build((CacheLoader)new CacheLoader<GameProfile, Map<MinecraftProfileTexture.Type, MinecraftProfileTexture>>(){

            public Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> a(GameProfile gameProfile) {
                return ave.A().aa().getTextures(gameProfile, false);
            }

            public /* synthetic */ Object load(Object object) {
                return this.a((GameProfile)object);
            }
        });
    }

    public jy a(MinecraftProfileTexture minecraftProfileTexture, MinecraftProfileTexture.Type type) {
        return this.a(minecraftProfileTexture, type, null);
    }

    public jy a(final MinecraftProfileTexture minecraftProfileTexture, final MinecraftProfileTexture.Type type, final a a2) {
        final jy jy2 = new jy("skins/" + minecraftProfileTexture.getHash());
        bmk bmk2 = this.b.b(jy2);
        if (bmk2 != null) {
            if (a2 != null) {
                a2.a(type, jy2, minecraftProfileTexture);
            }
        } else {
            File file = new File(this.c, minecraftProfileTexture.getHash().length() > 2 ? minecraftProfileTexture.getHash().substring(0, 2) : "xx");
            File file2 = new File(file, minecraftProfileTexture.getHash());
            final bfs bfs2 = type == MinecraftProfileTexture.Type.SKIN ? new bfs() : null;
            bma bma2 = new bma(file2, minecraftProfileTexture.getUrl(), bmz.a(), new bfm(){

                public BufferedImage a(BufferedImage bufferedImage) {
                    if (bfs2 != null) {
                        bufferedImage = bfs2.a(bufferedImage);
                    }
                    return bufferedImage;
                }

                public void a() {
                    if (bfs2 != null) {
                        bfs2.a();
                    }
                    if (a2 != null) {
                        a2.a(type, jy2, minecraftProfileTexture);
                    }
                }
            });
            this.b.a(jy2, bma2);
        }
        return jy2;
    }

    public void a(GameProfile gameProfile, a a2, boolean bl2) {
        this.loadProfileTextures(gameProfile, a2, bl2, false);
    }

    public void loadProfileTextures(final GameProfile gameProfile, final a a2, final boolean bl2, final boolean bl3) {
        ExecutorService executorService = bl3 ? BLC_POOL : a;
        executorService.submit(new Runnable(){

            @Override
            public void run() {
                final HashMap hashMap = Maps.newHashMap();
                try {
                    hashMap.putAll(bnp.this.d.getTextures(gameProfile, bl2));
                }
                catch (InsecureTextureException insecureTextureException) {
                    // empty catch block
                }
                if (hashMap.isEmpty() && (db.getInstance().fC().ayu().equals((Object)aij.PLAYBACK) || bl3 || gameProfile.getId().equals(ave.A().L().e().getId()))) {
                    hashMap.putAll(bnp.this.d.getTextures(bnp.this.d.fillProfileProperties(gameProfile, false), false));
                }
                ave.A().a(new Runnable(){

                    @Override
                    public void run() {
                        if (hashMap.containsKey(MinecraftProfileTexture.Type.SKIN)) {
                            bnp.this.a((MinecraftProfileTexture)hashMap.get(MinecraftProfileTexture.Type.SKIN), MinecraftProfileTexture.Type.SKIN, a2);
                        }
                        if (hashMap.containsKey(MinecraftProfileTexture.Type.CAPE)) {
                            bnp.this.a((MinecraftProfileTexture)hashMap.get(MinecraftProfileTexture.Type.CAPE), MinecraftProfileTexture.Type.CAPE, a2);
                        }
                    }
                });
            }
        });
    }

    public Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> a(GameProfile gameProfile) {
        return (Map)this.e.getUnchecked((Object)gameProfile);
    }

    public static interface a {
        public void a(MinecraftProfileTexture.Type var1, jy var2, MinecraftProfileTexture var3);
    }
}

