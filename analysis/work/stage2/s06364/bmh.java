import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import net.badlion.a.Mb;
import net.badlion.a.Y;
import net.badlion.a.aQp;
import net.badlion.a.aRx;
import net.badlion.a.abq;
import net.badlion.a.ad;
import net.optifine.BetterGrass;
import net.optifine.ConnectedTextures;
import net.optifine.CustomItems;
import net.optifine.EmissiveTextures;
import net.optifine.SmartAnimations;
import net.optifine.shaders.ShadersTex;
import net.optifine.util.CounterInt;
import net.optifine.util.TextureUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmh extends bly implements bmn {
   private static final boolean ENABLE_SKIP = Boolean.parseBoolean(System.getProperty("fml.skipFirstTextureLoad", "true"));
   private static final Logger h = LogManager.getLogger();
   public static final jy f = new jy("missingno");
   public static final jy g = new jy("textures/atlas/blocks.png");
   private final List<bmi> i;
   private final Map<String, bmi> j;
   private final Map<String, bmi> k;
   private final String l;
   private final bmb m;
   public int n;
   private final bmi o;
   private boolean skipFirst = false;
   private bmi[] iconGrid = null;
   private int iconGridSize = -1;
   private int iconGridCountX = -1;
   private int iconGridCountY = -1;
   private double iconGridSizeU = -1.0;
   private double iconGridSizeV = -1.0;
   public CounterInt counterIndexInMap = new CounterInt(0);
   public int atlasWidth = 0;
   public int atlasHeight = 0;
   private int countAnimationsActive;
   private int frameCountAnimations;

   public bmh(String var1) {
      this(var1, (bmb)null);
   }

   public bmh(String var1, boolean var2) {
      this(var1, (bmb)null, var2);
   }

   public bmh(String var1, bmb var2) {
      this(var1, var2, false);
   }

   public bmh(String var1, bmb var2, boolean var3) {
      this.i = Lists.newArrayList();
      this.j = Maps.newHashMap();
      this.k = Maps.newHashMap();
      this.o = new bmi("missingno");
      this.l = var1;
      this.m = var2;
      this.skipFirst = var3 && ENABLE_SKIP;
   }

   private void g() {
      int var1 = this.getMinSpriteSize();
      int[] var2 = this.getMissingImageData(var1);
      this.o.b(var1);
      this.o.c(var1);
      int[][] var3 = new int[this.n + 1][];
      var3[0] = var2;
      this.o.a(Lists.newArrayList(new int[][][]{var3}));
      this.o.setIndexInMap(this.counterIndexInMap.nextValue());
   }

   public void a(bni var1) {
      if (this.m != null) {
         this.a(var1, this.m);
      }
   }

   public void a(bni var1, bmb var2) {
      this.j.clear();
      this.counterIndexInMap.reset();
      var2.a(this);
      if (this.n >= 4) {
         this.n = this.detectMaxMipmapLevel(this.j, var1);
         Config.log("Mipmap levels: " + this.n);
      }

      this.g();
      this.c();
      this.b(var1);
   }

   public void b(bni var1) {
      Config.dbg("Multitexture: " + Config.isMultiTexture());
      if (Config.isMultiTexture()) {
         for (bmi var3 : this.k.values()) {
            var3.deleteSpriteTexture();
         }
      }

      ConnectedTextures.updateIcons(this);
      CustomItems.updateIcons(this);
      BetterGrass.updateIcons(this);
      int var29 = TextureUtils.getGLMaximumTextureSize();
      bmf var30 = new bmf(var29, var29, true, 0, this.n);
      this.k.clear();
      this.i.clear();

      for (jy var7 : aQp.cXf) {
         bmi var8 = this.a(var7);
         this.k.put(var8.i(), var8);
      }

      try {
         if (this == ave.A().T() && abq.arA().ary()) {
            abq.aUS = null;
            BufferedImage var31 = abq.arA().arz();
            bmi var33 = new bmi("pt_barrier_outline");
            this.k.put(var33.i(), var33);
            BufferedImage[] var35 = new BufferedImage[this.n + 1];
            var35[0] = var31;
            var33.a(var35, null);
            var30.a(var33);
            var33.d(this.n);
         }
      } catch (Exception var28) {
         h.throwing(var28);
      }

      int var32 = Integer.MAX_VALUE;
      int var34 = this.getMinSpriteSize();
      this.iconGridSize = var34;
      int var36 = 1 << this.n;
      int var37 = 0;
      int var38 = 0;
      Iterator var9 = this.j.entrySet().iterator();
      CountDownLatch var10 = new CountDownLatch(this.j.size());

      while (var9.hasNext()) {
         Entry var11 = (Entry)var9.next();
         bmi var12 = (bmi)var11.getValue();
         jy var13 = new jy(var12.i());
         jy var14 = this.a(var13, 0);
         var12.updateIndexInMap(this.counterIndexInMap);
         if (var12.hasCustomLoader(var1, var13)) {
            if (!var12.load(var1, var13)) {
               var32 = Math.min(var32, Math.min(var12.c(), var12.d()));
               var30.a(var12);
               Config.detail("Custom loader (skipped): " + var12);
               var38++;
            }

            Config.detail("Custom loader: " + var12);
            var37++;
            var10.countDown();
         } else {
            aRx.a(this, var1, var11, var13, var14, var34, var30, var10);
         }
      }

      try {
         var10.await();
      } catch (InterruptedException var27) {
         h.error("Thread got interrupted");
         Thread.currentThread().interrupt();
      }

      for (bmf.a var41 : var30.b) {
         bmi var43 = var41.a();
         var32 = Math.min(var32, Math.min(var43.c(), var43.d()));
         int var45 = Math.min(Integer.lowestOneBit(var43.c()), Integer.lowestOneBit(var43.d()));
         if (var45 < var36) {
            h.warn("Texture {} with size {}x{} limits mip level from {} to {}", new Object[]{var43.i(), var43.c(), var43.d(), ns.c(var36), ns.c(var45)});
            var36 = var45;
         }
      }

      if (var37 > 0) {
         Config.dbg("Custom loader sprites: " + var37);
      }

      if (var38 > 0) {
         Config.dbg("Custom loader sprites (skipped): " + var38);
      }

      int var40 = Math.min(var32, var36);
      int var42 = ns.c(var40);
      if (var42 < 0) {
         var42 = 0;
      }

      if (var42 < this.n) {
         h.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.l, this.n, var42, var40});
         this.n = var42;
      }

      Phaser var44 = new Phaser(1);

      for (bmi var15 : this.j.values()) {
         if (this.skipFirst) {
            break;
         }

         try {
            Y.generateMipmap(var44, var15, this.n);
         } catch (Throwable var26) {
            b var17 = b.a(var26, "Applying mipmap");
            c var18 = var17.a("Sprite being mipmapped");
            var18.a("Sprite name", new bmh$1(this, var15));
            var18.a("Sprite size", new bmh$2(this, var15));
            var18.a("Sprite frames", new bmh$3(this, var15));
            var18.a("Mipmap levels", this.n);
            throw new e(var17);
         }
      }

      var44.arriveAndAwaitAdvance();
      this.o.d(this.n);
      var30.a(this.o);
      this.skipFirst = false;

      try {
         var30.c();
      } catch (bmg var25) {
         throw var25;
      }

      h.info("Created: {}x{} {}-atlas", new Object[]{var30.a(), var30.b(), this.l});
      if (Config.isShaders()) {
         ShadersTex.allocateTextureMap(this.b(), this.n, var30.a(), var30.b(), var30, this);
      } else {
         bml.a(this.b(), this.n, var30.a(), var30.b());
      }

      HashMap var47 = Maps.newHashMap(this.j);

      for (bmi var16 : var30.d()) {
         String var53 = var16.i();
         var47.remove(var53);
         this.k.put(var53, var16);

         try {
            if (Config.isShaders()) {
               ShadersTex.uploadTexSubForLoadAtlas(this, var16.i(), var16.a(0), var16.c(), var16.d(), var16.a(), var16.b(), false, false);
            } else {
               bml.a(var16.a(0), var16.c(), var16.d(), var16.a(), var16.b(), false, false);
            }
         } catch (Throwable var24) {
            b var19 = b.a(var24, "Stitching texture atlas");
            c var20 = var19.a("Texture being stitched together");
            var20.a("Atlas path", this.l);
            var20.a("Sprite", var16);
            throw new e(var19);
         }

         if (var16.m()) {
            var16.setAnimationIndex(this.i.size());
            this.i.add(var16);
         }
      }

      for (bmi var51 : var47.values()) {
         var51.a(this.o);
      }

      Config.log("Animated sprites: " + this.i.size());
      if (Config.isMultiTexture()) {
         int var50 = var30.a();
         int var52 = var30.b();

         for (bmi var55 : var30.d()) {
            var55.sheetWidth = var50;
            var55.sheetHeight = var52;
            var55.mipmapLevels = this.n;
            bmi var56 = var55.spriteSingle;
            if (var56 != null) {
               if (var56.c() <= 0) {
                  var56.b(var55.c());
                  var56.c(var55.d());
                  var56.a(var55.c(), var55.d(), 0, 0, false);
                  var56.l();
                  List var57 = var55.getFramesTextureData();
                  var56.a(var57);
                  var56.setAnimationMetadata(var55.getAnimationMetadata());
               }

               var56.sheetWidth = var50;
               var56.sheetHeight = var52;
               var56.mipmapLevels = this.n;
               var56.setAnimationIndex(var55.getAnimationIndex());
               var55.bindSpriteTexture();
               boolean var58 = false;
               boolean var21 = true;

               try {
                  bml.a(var56.a(0), var56.c(), var56.d(), var56.a(), var56.b(), var58, var21);
               } catch (Exception var23) {
                  Config.dbg("Error uploading sprite single: " + var56 + ", parent: " + var55);
                  var23.printStackTrace();
               }
            }
         }

         Config.getMinecraft().P().a(g);
      }

      this.updateIconGrid(var30.a(), var30.b());
      if (Config.equals(System.getProperty("saveTextureMap"), "true")) {
         Config.dbg("Exporting texture map: " + this.l);
         TextureUtils.saveGlTexture("debug/" + this.l.replaceAll("/", "_"), this.b(), this.n, var30.a(), var30.b());
      }
   }

   public jy completeResourceLocation(jy var1) {
      return this.a(var1, 0);
   }

   public jy a(jy var1, int var2) {
      if (var1.a().contains("textures/entity/bed/")) {
         return var1;
      } else {
         return this.isAbsoluteLocation(var1) ? new jy(var1.b(), var1.a() + ".png") : ad.a(this.l, var1, var2);
      }
   }

   public bmi a(String var1) {
      bmi var2 = this.k.get(var1);
      if (var2 == null) {
         var2 = this.o;
      }

      return var2;
   }

   public void d() {
      boolean var1 = false;
      boolean var2 = false;
      bml.b(this.b());
      int var3 = 0;

      for (bmi var5 : this.i) {
         if (this.isTerrainAnimationActive(var5)) {
            var5.j();
            if (var5.isAnimationActive()) {
               var3++;
            }

            if (var5.spriteNormal != null) {
               var1 = true;
            }

            if (var5.spriteSpecular != null) {
               var2 = true;
            }
         }
      }

      if (Config.isMultiTexture()) {
         for (bmi var11 : this.i) {
            if (this.isTerrainAnimationActive(var11)) {
               bmi var6 = var11.spriteSingle;
               if (var6 != null) {
                  if (var11 == TextureUtils.iconClock || var11 == TextureUtils.iconCompass) {
                     var6.h = var11.h;
                  }

                  var11.bindSpriteTexture();
                  var6.j();
                  if (var6.isAnimationActive()) {
                     var3++;
                  }
               }
            }
         }

         bml.b(this.b());
      }

      if (Config.isShaders()) {
         if (var1) {
            bml.b(this.getMultiTexID().norm);

            for (bmi var12 : this.i) {
               if (var12.spriteNormal != null && this.isTerrainAnimationActive(var12)) {
                  if (var12 == TextureUtils.iconClock || var12 == TextureUtils.iconCompass) {
                     var12.spriteNormal.h = var12.h;
                  }

                  var12.spriteNormal.j();
                  if (var12.spriteNormal.isAnimationActive()) {
                     var3++;
                  }
               }
            }
         }

         if (var2) {
            bml.b(this.getMultiTexID().spec);

            for (bmi var13 : this.i) {
               if (var13.spriteSpecular != null && this.isTerrainAnimationActive(var13)) {
                  if (var13 == TextureUtils.iconClock || var13 == TextureUtils.iconCompass) {
                     var13.spriteNormal.h = var13.h;
                  }

                  var13.spriteSpecular.j();
                  if (var13.spriteSpecular.isAnimationActive()) {
                     var3++;
                  }
               }
            }
         }

         if (var1 || var2) {
            bml.b(this.b());
         }
      }

      int var10 = Config.getMinecraft().o.ae;
      if (var10 != this.frameCountAnimations) {
         this.countAnimationsActive = var3;
         this.frameCountAnimations = var10;
      }

      if (SmartAnimations.isActive()) {
         SmartAnimations.resetSpritesRendered();
      }
   }

   public bmi a(jy var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Location cannot be null!");
      } else {
         bmi var2 = this.j.get(var1.toString());
         if (var2 == null) {
            var2 = bmi.a(var1);
            this.j.put(var1.toString(), var2);
            var2.updateIndexInMap(this.counterIndexInMap);
            if (Config.isEmissiveTextures()) {
               this.checkEmissive(var1, var2);
            }
         }

         return var2;
      }
   }

   public void e() {
      this.d();
   }

   public void a(int var1) {
      Mb.Nb().bG(var1);
      this.n = var1;
   }

   public bmi f() {
      return this.o;
   }

   public bmi getTextureExtry(String var1) {
      return this.j.get(var1);
   }

   public boolean setTextureEntry(String var1, bmi var2) {
      if (!this.j.containsKey(var1)) {
         this.j.put(var1, var2);
         var2.updateIndexInMap(this.counterIndexInMap);
         return true;
      } else {
         return false;
      }
   }

   public boolean setTextureEntry(bmi var1) {
      return this.setTextureEntry(var1.i(), var1);
   }

   public String getBasePath() {
      return this.l;
   }

   public int getMipmapLevels() {
      return this.n;
   }

   private boolean isAbsoluteLocation(jy var1) {
      String var2 = var1.a();
      return this.isAbsoluteLocationPath(var2);
   }

   private boolean isAbsoluteLocationPath(String var1) {
      String var2 = var1.toLowerCase();
      return var2.startsWith("mcpatcher/") || var2.startsWith("optifine/");
   }

   public bmi getSpriteSafe(String var1) {
      jy var2 = new jy(var1);
      return this.j.get(var2.toString());
   }

   public bmi getRegisteredSprite(jy var1) {
      return this.j.get(var1.toString());
   }

   private boolean isTerrainAnimationActive(bmi var1) {
      if (var1 == TextureUtils.iconWaterStill || var1 == TextureUtils.iconWaterFlow) {
         return Config.isAnimatedWater();
      } else if (var1 == TextureUtils.iconLavaStill || var1 == TextureUtils.iconLavaFlow) {
         return Config.isAnimatedLava();
      } else if (var1 == TextureUtils.iconFireLayer0 || var1 == TextureUtils.iconFireLayer1) {
         return Config.isAnimatedFire();
      } else if (var1 == TextureUtils.iconPortal) {
         return Config.isAnimatedPortal();
      } else {
         return var1 != TextureUtils.iconClock && var1 != TextureUtils.iconCompass ? Config.isAnimatedTerrain() : true;
      }
   }

   public int getCountRegisteredSprites() {
      return this.counterIndexInMap.getValue();
   }

   private int detectMaxMipmapLevel(Map var1, bni var2) {
      int var3 = this.detectMinimumSpriteSize(var1, var2, 20);
      if (var3 < 16) {
         var3 = 16;
      }

      var3 = ns.b(var3);
      if (var3 > 16) {
         Config.log("Sprite size: " + var3);
      }

      int var4 = ns.c(var3);
      if (var4 < 4) {
         var4 = 4;
      }

      return var4;
   }

   private int detectMinimumSpriteSize(Map<String, bmi> var1, bni var2, int var3) {
      HashMap var4 = new HashMap();

      for (Entry var6 : var1.entrySet()) {
         bmi var7 = (bmi)var6.getValue();
         jy var8 = new jy(var7.i());
         jy var9 = this.completeResourceLocation(var8);
         if (!var7.hasCustomLoader(var2, var8)) {
            try {
               bnh var10 = var2.a(var9);
               if (var10 != null) {
                  InputStream var11 = var10.b();
                  if (var11 != null) {
                     Dimension var12 = TextureUtils.getImageSize(var11, "png");
                     var11.close();
                     if (var12 != null) {
                        int var13 = var12.width;
                        int var14 = ns.b(var13);
                        if (!var4.containsKey(var14)) {
                           var4.put(var14, 1);
                        } else {
                           int var15 = (Integer)var4.get(var14);
                           var4.put(var14, var15 + 1);
                        }
                     }
                  }
               }
            } catch (Exception var16) {
            }
         }
      }

      int var17 = 0;
      Set var18 = var4.keySet();
      TreeSet var19 = new TreeSet(var18);

      for (int var24 : var19) {
         int var20 = (Integer)var4.get(var24);
         var17 += var20;
      }

      int var23 = 16;
      int var25 = 0;
      int var21 = var17 * var3 / 100;

      for (int var27 : var19) {
         int var28 = (Integer)var4.get(var27);
         var25 += var28;
         if (var27 > var23) {
            var23 = var27;
         }

         if (var25 > var21) {
            return var23;
         }
      }

      return var23;
   }

   private int getMinSpriteSize() {
      int var1 = 1 << this.n;
      if (var1 < 8) {
         var1 = 8;
      }

      return var1;
   }

   private int[] getMissingImageData(int var1) {
      BufferedImage var2 = new BufferedImage(16, 16, 2);
      var2.setRGB(0, 0, 16, 16, bml.b, 0, 16);
      BufferedImage var3 = TextureUtils.scaleImage(var2, var1);
      int[] var4 = new int[var1 * var1];
      var3.getRGB(0, 0, var1, var1, var4, 0, var1);
      return var4;
   }

   public boolean isTextureBound() {
      int var1 = bfl.getBoundTexture();
      int var2 = this.b();
      return var1 == var2;
   }

   private void updateIconGrid(int var1, int var2) {
      this.iconGridCountX = -1;
      this.iconGridCountY = -1;
      this.iconGrid = null;
      if (this.iconGridSize > 0) {
         this.iconGridCountX = var1 / this.iconGridSize;
         this.iconGridCountY = var2 / this.iconGridSize;
         this.iconGrid = new bmi[this.iconGridCountX * this.iconGridCountY];
         this.iconGridSizeU = 1.0 / this.iconGridCountX;
         this.iconGridSizeV = 1.0 / this.iconGridCountY;

         for (bmi var4 : this.k.values()) {
            double var5 = 0.5 / var1;
            double var7 = 0.5 / var2;
            double var9 = Math.min(var4.e(), var4.f()) + var5;
            double var11 = Math.min(var4.g(), var4.h()) + var7;
            double var13 = Math.max(var4.e(), var4.f()) - var5;
            double var15 = Math.max(var4.g(), var4.h()) - var7;
            int var17 = (int)(var9 / this.iconGridSizeU);
            int var18 = (int)(var11 / this.iconGridSizeV);
            int var19 = (int)(var13 / this.iconGridSizeU);
            int var20 = (int)(var15 / this.iconGridSizeV);

            for (int var21 = var17; var21 <= var19; var21++) {
               if (var21 >= 0 && var21 < this.iconGridCountX) {
                  for (int var22 = var18; var22 <= var20; var22++) {
                     if (var22 >= 0 && var22 < this.iconGridCountX) {
                        int var23 = var22 * this.iconGridCountX + var21;
                        this.iconGrid[var23] = var4;
                     } else {
                        Config.warn("Invalid grid V: " + var22 + ", icon: " + var4.i());
                     }
                  }
               } else {
                  Config.warn("Invalid grid U: " + var21 + ", icon: " + var4.i());
               }
            }
         }
      }
   }

   public bmi getIconByUV(double var1, double var3) {
      if (this.iconGrid == null) {
         return null;
      } else {
         int var5 = (int)(var1 / this.iconGridSizeU);
         int var6 = (int)(var3 / this.iconGridSizeV);
         int var7 = var6 * this.iconGridCountX + var5;
         return var7 >= 0 && var7 <= this.iconGrid.length ? this.iconGrid[var7] : null;
      }
   }

   private void checkEmissive(jy var1, bmi var2) {
      String var3 = EmissiveTextures.getSuffixEmissive();
      if (var3 != null && !var1.a().endsWith(var3)) {
         jy var4 = new jy(var1.b(), var1.a() + var3);
         jy var5 = this.completeResourceLocation(var4);
         if (Config.hasResource(var5)) {
            bmi var6 = this.a(var4);
            var6.isEmissive = true;
            var2.spriteEmissive = var6;
         }
      }
   }

   public int getCountAnimations() {
      return this.i.size();
   }

   public int getCountAnimationsActive() {
      return this.countAnimationsActive;
   }
}
