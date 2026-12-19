import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.hooks.o;
import net.optifine.SmartAnimations;
import net.optifine.shaders.Shaders;
import net.optifine.util.CounterInt;
import net.optifine.util.TextureUtils;

public class bmi {
   private final String j;
   protected List<int[][]> a = Lists.newArrayList();
   protected int[][] b;
   private boa k;
   protected boolean c;
   protected int d;
   protected int e;
   protected int f;
   protected int g;
   private float l;
   private float m;
   private float n;
   private float o;
   protected int h;
   protected int i;
   private static String p = "builtin/clock";
   private static String q = "builtin/compass";
   private int indexInMap = -1;
   public float baseU;
   public float baseV;
   public int sheetWidth;
   public int sheetHeight;
   public int glSpriteTextureId = -1;
   public bmi spriteSingle = null;
   public boolean isSpriteSingle = false;
   public int mipmapLevels = 0;
   public bmi spriteNormal = null;
   public bmi spriteSpecular = null;
   public boolean isShadersSprite = false;
   public boolean isEmissive = false;
   public bmi spriteEmissive = null;
   private int animationIndex = -1;
   private boolean animationActive = false;

   private bmi(String var1, boolean var2) {
      this.j = var1;
      this.isSpriteSingle = var2;
   }

   public bmi(String var1) {
      this.j = var1;
      if (Config.isMultiTexture()) {
         this.spriteSingle = new bmi(this.i() + ".spriteSingle", true);
      }
   }

   protected static bmi a(jy var0) {
      String var1 = var0.toString();
      return (bmi)(p.equals(var1) ? new bmo(var1) : (q.equals(var1) ? new bmp(var1) : new bmi(var1)));
   }

   public static void a(String var0) {
      p = var0;
   }

   public static void b(String var0) {
      q = var0;
   }

   public void a(int var1, int var2, int var3, int var4, boolean var5) {
      this.d = var3;
      this.e = var4;
      this.c = var5;
      float var6 = (float)(0.01F / var1);
      float var7 = (float)(0.01F / var2);
      this.l = var3 / (float)var1 + var6;
      this.m = (var3 + this.f) / (float)var1 - var6;
      this.n = (float)var4 / var2 + var7;
      this.o = (float)(var4 + this.g) / var2 - var7;
      this.baseU = Math.min(this.l, this.m);
      this.baseV = Math.min(this.n, this.o);
      if (this.spriteSingle != null) {
         this.spriteSingle.a(this.f, this.g, 0, 0, false);
      }

      if (this.spriteNormal != null) {
         this.spriteNormal.a(this);
      }

      if (this.spriteSpecular != null) {
         this.spriteSpecular.a(this);
      }
   }

   public void a(bmi var1) {
      this.d = var1.d;
      this.e = var1.e;
      this.f = var1.f;
      this.g = var1.g;
      this.c = var1.c;
      this.l = var1.l;
      this.m = var1.m;
      this.n = var1.n;
      this.o = var1.o;
      if (var1 != Config.getTextureMap().f()) {
         this.indexInMap = var1.indexInMap;
      }

      this.baseU = var1.baseU;
      this.baseV = var1.baseV;
      this.sheetWidth = var1.sheetWidth;
      this.sheetHeight = var1.sheetHeight;
      this.glSpriteTextureId = var1.glSpriteTextureId;
      this.mipmapLevels = var1.mipmapLevels;
      if (this.spriteSingle != null) {
         this.spriteSingle.a(this.f, this.g, 0, 0, false);
      }

      this.animationIndex = var1.animationIndex;
   }

   public int a() {
      return this.d;
   }

   public int b() {
      return this.e;
   }

   public int c() {
      return this.f;
   }

   public int d() {
      return this.g;
   }

   public float e() {
      return this.l;
   }

   public float f() {
      return this.m;
   }

   public float a(double var1) {
      float var3 = this.m - this.l;
      return this.l + var3 * (float)var1 / 16.0F;
   }

   public float g() {
      return this.n;
   }

   public float h() {
      return this.o;
   }

   public float b(double var1) {
      float var3 = this.o - this.n;
      return this.n + var3 * ((float)var1 / 16.0F);
   }

   public String i() {
      return this.j;
   }

   public void j() {
      if (this.k != null) {
         this.animationActive = SmartAnimations.isActive() ? SmartAnimations.isSpriteRendered(this.animationIndex) : true;
         this.i++;
         if (this.i >= this.k.a(this.h)) {
            int var1 = this.k.c(this.h);
            int var2 = this.k.c() == 0 ? this.a.size() : this.k.c();
            this.h = (this.h + 1) % var2;
            this.i = 0;
            int var3 = this.k.c(this.h);
            boolean var4 = false;
            boolean var5 = this.isSpriteSingle;
            if (!this.animationActive) {
               return;
            }

            if (var1 != var3 && var3 >= 0 && var3 < this.a.size()) {
               bml.a(this.a.get(var3), this.f, this.g, this.d, this.e, var4, var5);
            }
         } else if (this.k.e()) {
            if (!this.animationActive) {
               return;
            }

            this.n();
         }
      }
   }

   private void n() {
      double var1 = 1.0 - (double)this.i / this.k.a(this.h);
      int var3 = this.k.c(this.h);
      int var4 = this.k.c() == 0 ? this.a.size() : this.k.c();
      int var5 = this.k.c((this.h + 1) % var4);
      if (var3 != var5 && var5 >= 0 && var5 < this.a.size()) {
         int[][] var6 = this.a.get(var3);
         int[][] var7 = this.a.get(var5);
         if (this.b == null || this.b.length != var6.length) {
            this.b = new int[var6.length][];
         }

         for (int var8 = 0; var8 < var6.length; var8++) {
            if (this.b[var8] == null) {
               this.b[var8] = new int[var6[var8].length];
            }

            if (var8 < var7.length && var7[var8].length == var6[var8].length) {
               for (int var9 = 0; var9 < var6[var8].length; var9++) {
                  int var10 = var6[var8][var9];
                  int var11 = var7[var8][var9];
                  int var12 = (int)(((var10 & 0xFF0000) >> 16) * var1 + ((var11 & 0xFF0000) >> 16) * (1.0 - var1));
                  int var13 = (int)(((var10 & 0xFF00) >> 8) * var1 + ((var11 & 0xFF00) >> 8) * (1.0 - var1));
                  int var14 = (int)((var10 & 0xFF) * var1 + (var11 & 0xFF) * (1.0 - var1));
                  this.b[var8][var9] = var10 & 0xFF000000 | var12 << 16 | var13 << 8 | var14;
               }
            }
         }

         bml.a(this.b, this.f, this.g, this.d, this.e, false, false);
      }
   }

   public int[][] a(int var1) {
      return this.a.get(var1);
   }

   public int k() {
      return this.a.size();
   }

   public void b(int var1) {
      this.f = var1;
      if (this.spriteSingle != null) {
         this.spriteSingle.b(this.f);
      }
   }

   public void c(int var1) {
      this.g = var1;
      if (this.spriteSingle != null) {
         this.spriteSingle.c(this.g);
      }
   }

   public void a(BufferedImage[] var1, boa var2) {
      this.o();
      int var3 = var1[0].getWidth();
      int var4 = var1[0].getHeight();
      this.f = var3;
      this.g = var4;
      if (this.spriteSingle != null) {
         this.spriteSingle.f = this.f;
         this.spriteSingle.g = this.g;
      }

      int[][] var5 = new int[var1.length][];

      for (int var6 = 0; var6 < var1.length; var6++) {
         BufferedImage var7 = var1[var6];
         if (var7 != null) {
            if (this.f >> var6 != var7.getWidth()) {
               var7 = TextureUtils.scaleImage(var7, this.f >> var6);
            }

            if (var6 > 0 && (var7.getWidth() != var3 >> var6 || var7.getHeight() != var4 >> var6)) {
               throw new RuntimeException(
                  String.format(
                     "Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", var6, var7.getWidth(), var7.getHeight(), var3 >> var6, var4 >> var6
                  )
               );
            }

            var5[var6] = net.badlion.clientcommon.hooks.o.getPixelData(var7);
         }
      }

      if (var2 == null) {
         if (var4 != var3) {
            throw new RuntimeException("broken aspect ratio and not an animation");
         }

         this.a.add(var5);
      } else {
         int var11 = var4 / var3;
         int var13 = var3;
         int var8 = var3;
         this.g = this.f;
         if (var2.c() > 0) {
            for (int var10 : var2.f()) {
               if (var10 >= var11) {
                  throw new RuntimeException("invalid frameindex " + var10);
               }

               this.e(var10);
               this.a.set(var10, a(var5, var13, var8, var10));
            }

            this.k = var2;
            if (var11 == 0) {
               throw new RuntimeException("animation frames must be vertical");
            }
         } else {
            ArrayList var16 = Lists.newArrayList();

            for (int var18 = 0; var18 < var11; var18++) {
               this.a.add(a(var5, var13, var8, var18));
               var16.add(new bnz(var18, -1));
            }

            this.k = new boa(var16, this.f, this.g, var2.d(), var2.e());
         }
      }

      if (!this.isShadersSprite) {
         if (Config.isShaders()) {
            this.loadShadersSprites();
         }

         for (int var12 = 0; var12 < this.a.size(); var12++) {
            int[][] var14 = this.a.get(var12);
            if (var14 != null && !this.j.startsWith("minecraft:blocks/leaves_")) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  int[] var17 = var14[var15];
                  this.fixTransparentColor(var17);
               }
            }
         }

         if (this.spriteSingle != null) {
            this.spriteSingle.a(var1, var2);
         }
      }
   }

   public void d(int var1) {
      ArrayList var2 = Lists.newArrayList();

      for (int var3 = 0; var3 < this.a.size(); var3++) {
         int[][] var4 = this.a.get(var3);
         if (var4 != null) {
            try {
               var2.add(bml.a(var1, this.f, var4));
            } catch (Throwable var8) {
               b var6 = b.a(var8, "Generating mipmaps for frame");
               c var7 = var6.a("Frame being iterated");
               var7.a("Frame index", var3);
               var7.a("Frame sizes", new bmi$1(this, var4));
               throw new e(var6);
            }
         }
      }

      this.a(var2);
      if (this.spriteSingle != null) {
         this.spriteSingle.d(var1);
      }
   }

   private void e(int var1) {
      if (this.a.size() <= var1) {
         for (int var2 = this.a.size(); var2 <= var1; var2++) {
            this.a.add((int[][])null);
         }
      }

      if (this.spriteSingle != null) {
         this.spriteSingle.e(var1);
      }
   }

   private static int[][] a(int[][] var0, int var1, int var2, int var3) {
      int[][] var4 = new int[var0.length][];

      for (int var5 = 0; var5 < var0.length; var5++) {
         int[] var6 = var0[var5];
         if (var6 != null) {
            var4[var5] = new int[(var1 >> var5) * (var2 >> var5)];
            System.arraycopy(var6, var3 * var4[var5].length, var4[var5], 0, var4[var5].length);
         }
      }

      return var4;
   }

   public void l() {
      this.a.clear();
      if (this.spriteSingle != null) {
         this.spriteSingle.l();
      }
   }

   public boolean m() {
      return this.k != null;
   }

   public void a(List<int[][]> var1) {
      this.a = var1;
      if (this.spriteSingle != null) {
         this.spriteSingle.a(var1);
      }
   }

   private void o() {
      this.k = null;
      this.a(Lists.newArrayList());
      this.h = 0;
      this.i = 0;
      if (this.spriteSingle != null) {
         this.spriteSingle.o();
      }
   }

   @Override
   public String toString() {
      return "TextureAtlasSprite{name='"
         + this.j
         + '\''
         + ", frameCount="
         + this.a.size()
         + ", rotated="
         + this.c
         + ", x="
         + this.d
         + ", y="
         + this.e
         + ", height="
         + this.g
         + ", width="
         + this.f
         + ", u0="
         + this.l
         + ", u1="
         + this.m
         + ", v0="
         + this.n
         + ", v1="
         + this.o
         + '}';
   }

   public boolean hasCustomLoader(bni var1, jy var2) {
      return false;
   }

   public boolean load(bni var1, jy var2) {
      return true;
   }

   public int getIndexInMap() {
      return this.indexInMap;
   }

   public void setIndexInMap(int var1) {
      this.indexInMap = var1;
   }

   public void updateIndexInMap(CounterInt var1) {
      if (this.indexInMap < 0) {
         this.indexInMap = var1.nextValue();
      }
   }

   public int getAnimationIndex() {
      return this.animationIndex;
   }

   public void setAnimationIndex(int var1) {
      this.animationIndex = var1;
      if (this.spriteNormal != null) {
         this.spriteNormal.setAnimationIndex(var1);
      }

      if (this.spriteSpecular != null) {
         this.spriteSpecular.setAnimationIndex(var1);
      }
   }

   public boolean isAnimationActive() {
      return this.animationActive;
   }

   private void fixTransparentColor(int[] var1) {
      if (var1 != null) {
         long var2 = 0L;
         long var4 = 0L;
         long var6 = 0L;
         long var8 = 0L;

         for (int var10 = 0; var10 < var1.length; var10++) {
            int var11 = var1[var10];
            int var12 = var11 >> 24 & 0xFF;
            if (var12 >= 16) {
               int var13 = var11 >> 16 & 0xFF;
               int var14 = var11 >> 8 & 0xFF;
               int var15 = var11 & 0xFF;
               var2 += var13;
               var4 += var14;
               var6 += var15;
               var8++;
            }
         }

         if (var8 > 0L) {
            int var17 = (int)(var2 / var8);
            int var18 = (int)(var4 / var8);
            int var19 = (int)(var6 / var8);
            int var20 = var17 << 16 | var18 << 8 | var19;

            for (int var21 = 0; var21 < var1.length; var21++) {
               int var22 = var1[var21];
               int var16 = var22 >> 24 & 0xFF;
               if (var16 <= 16) {
                  var1[var21] = var20;
               }
            }
         }
      }
   }

   public double getSpriteU16(float var1) {
      float var2 = this.m - this.l;
      return (var1 - this.l) / var2 * 16.0F;
   }

   public double getSpriteV16(float var1) {
      float var2 = this.o - this.n;
      return (var1 - this.n) / var2 * 16.0F;
   }

   public void bindSpriteTexture() {
      if (this.glSpriteTextureId < 0) {
         this.glSpriteTextureId = bml.a();
         bml.a(this.glSpriteTextureId, this.mipmapLevels, this.f, this.g);
         TextureUtils.applyAnisotropicLevel();
      }

      TextureUtils.bindTexture(this.glSpriteTextureId);
   }

   public void deleteSpriteTexture() {
      if (this.glSpriteTextureId >= 0) {
         bml.a(this.glSpriteTextureId);
         this.glSpriteTextureId = -1;
      }
   }

   public float toSingleU(float var1) {
      var1 -= this.baseU;
      float var2 = (float)this.sheetWidth / this.f;
      return var1 * var2;
   }

   public float toSingleV(float var1) {
      var1 -= this.baseV;
      float var2 = (float)this.sheetHeight / this.g;
      return var1 * var2;
   }

   public List<int[][]> getFramesTextureData() {
      ArrayList var1 = new ArrayList();
      var1.addAll(this.a);
      return var1;
   }

   public boa getAnimationMetadata() {
      return this.k;
   }

   public void setAnimationMetadata(boa var1) {
      this.k = var1;
   }

   private void loadShadersSprites() {
      if (Shaders.configNormalMap) {
         String var1 = this.j + "_n";
         jy var2 = new jy(var1);
         var2 = Config.getTextureMap().completeResourceLocation(var2);
         if (Config.hasResource(var2)) {
            this.spriteNormal = new bmi(var1);
            this.spriteNormal.isShadersSprite = true;
            this.spriteNormal.a(this);
            this.spriteNormal.d(this.mipmapLevels);
         }
      }

      if (Shaders.configSpecularMap) {
         String var3 = this.j + "_s";
         jy var5 = new jy(var3);
         var5 = Config.getTextureMap().completeResourceLocation(var5);
         if (Config.hasResource(var5)) {
            this.spriteSpecular = new bmi(var3);
            this.spriteSpecular.isShadersSprite = true;
            this.spriteSpecular.a(this);
            this.spriteSpecular.d(this.mipmapLevels);
         }
      }
   }
}
