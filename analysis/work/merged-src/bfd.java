import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import java.util.BitSet;
import net.badlion.clientcommon.util.bE;
import net.optifine.SmartAnimations;
import net.optifine.render.RenderEnv;
import net.optifine.shaders.SVertexBuilder;
import net.optifine.util.TextureUtils;
import org.apache.logging.log4j.LogManager;
import org.lwjgl.opengl.GL11;

public class bfd {
   protected ByteBuffer a;
   public IntBuffer b;
   private ShortBuffer c;
   public FloatBuffer d;
   public int e;
   private bmv f;
   private int g;
   private boolean h;
   public int i;
   private double j;
   private double k;
   private double l;
   private bmu m;
   private boolean n;
   private adf blockLayer = null;
   private boolean[] drawnIcons = new boolean[256];
   private bmi[] quadSprites = null;
   private bmi[] quadSpritesPrev = null;
   private bmi quadSprite = null;
   public SVertexBuilder sVertexBuilder;
   public RenderEnv renderEnv = null;
   public BitSet animatedSprites = null;
   public BitSet animatedSpritesCached = new BitSet();
   private boolean modeTriangles = false;
   private ByteBuffer byteBufferTriangles;

   public bfd(int var1) {
      this.a = avd.c(var1 * 4);
      this.b = this.a.asIntBuffer();
      this.c = this.a.asShortBuffer();
      this.d = this.a.asFloatBuffer();
      SVertexBuilder.initVertexBuilder(this);
   }

   public void b(int var1) {
      if (var1 > this.b.remaining()) {
         int var2 = this.a.capacity();
         int var3 = var2 % 2097152;
         int var4 = var3 + (((this.b.position() + var1) * 4 - var3) / 2097152 + 1) * 2097152;
         LogManager.getLogger().warn("Needed to grow BufferBuilder buffer: Old size " + var2 + " bytes, new size " + var4 + " bytes.");
         int var5 = this.b.position();
         ByteBuffer var6 = avd.c(var4);
         ((Buffer)this.a).position(0);
         var6.put(this.a);
         ((Buffer)var6).rewind();
         this.a = var6;
         this.d = this.a.asFloatBuffer();
         this.b = this.a.asIntBuffer();
         ((Buffer)this.b).position(var5);
         this.c = this.a.asShortBuffer();
         ((Buffer)this.c).position(var5 << 1);
         if (this.quadSprites != null) {
            bmi[] var7 = this.quadSprites;
            int var8 = this.getBufferQuadSize();
            this.quadSprites = new bmi[var8];
            System.arraycopy(var7, 0, this.quadSprites, 0, Math.min(var7.length, this.quadSprites.length));
            this.quadSpritesPrev = null;
         }
      }
   }

   public void a(float var1, float var2, float var3) {
      int var4 = this.e / 4;
      float[] var5 = new float[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         var5[var6] = a(this.d, (float)(var1 + this.j), (float)(var2 + this.k), (float)(var3 + this.l), this.m.f(), var6 * this.m.g());
      }

      Integer[] var15 = new Integer[var4];

      for (int var7 = 0; var7 < var15.length; var7++) {
         var15[var7] = var7;
      }

      Arrays.sort(var15, new bfd$1(this, var5));
      BitSet var16 = new BitSet();
      int var8 = this.m.g();
      int[] var9 = new int[var8];

      for (int var17 = 0; (var17 = var16.nextClearBit(var17)) < var15.length; var17++) {
         int var11 = var15[var17];
         if (var11 != var17) {
            ((Buffer)this.b).limit(var11 * var8 + var8);
            ((Buffer)this.b).position(var11 * var8);
            this.b.get(var9);
            int var12 = var11;

            for (int var13 = var15[var11]; var12 != var17; var13 = var15[var13]) {
               ((Buffer)this.b).limit(var13 * var8 + var8);
               ((Buffer)this.b).position(var13 * var8);
               IntBuffer var14 = this.b.slice();
               ((Buffer)this.b).limit(var12 * var8 + var8);
               ((Buffer)this.b).position(var12 * var8);
               this.b.put(var14);
               var16.set(var12);
               var12 = var13;
            }

            ((Buffer)this.b).limit(var17 * var8 + var8);
            ((Buffer)this.b).position(var17 * var8);
            this.b.put(var9);
         }

         var16.set(var17);
      }

      ((Buffer)this.b).limit(this.b.capacity());
      ((Buffer)this.b).position(this.j());
      if (this.quadSprites != null) {
         bmi[] var18 = new bmi[this.e / 4];
         int var19 = this.m.g() / 4 * 4;

         for (int var20 = 0; var20 < var15.length; var20++) {
            int var21 = var15[var20];
            var18[var20] = this.quadSprites[var21];
         }

         System.arraycopy(var18, 0, this.quadSprites, 0, var18.length);
      }
   }

   public bfd.a a() {
      ((Buffer)this.b).rewind();
      int var1 = this.j();
      ((Buffer)this.b).limit(var1);
      int[] var2 = new int[var1];
      this.b.get(var2);
      ((Buffer)this.b).limit(this.b.capacity());
      ((Buffer)this.b).position(var1);
      bmi[] var3 = null;
      if (this.quadSprites != null) {
         int var4 = this.e / 4;
         var3 = new bmi[var4];
         System.arraycopy(this.quadSprites, 0, var3, 0, var4);
      }

      return new bfd.a(var2, new bmu(this.m), var3);
   }

   public int j() {
      return this.e * this.m.f();
   }

   private static float a(FloatBuffer var0, float var1, float var2, float var3, int var4, int var5) {
      float var6 = var0.get(var5 + var4 * 0 + 0);
      float var7 = var0.get(var5 + var4 * 0 + 1);
      float var8 = var0.get(var5 + var4 * 0 + 2);
      float var9 = var0.get(var5 + var4 * 1 + 0);
      float var10 = var0.get(var5 + var4 * 1 + 1);
      float var11 = var0.get(var5 + var4 * 1 + 2);
      float var12 = var0.get(var5 + var4 * 2 + 0);
      float var13 = var0.get(var5 + var4 * 2 + 1);
      float var14 = var0.get(var5 + var4 * 2 + 2);
      float var15 = var0.get(var5 + var4 * 3 + 0);
      float var16 = var0.get(var5 + var4 * 3 + 1);
      float var17 = var0.get(var5 + var4 * 3 + 2);
      float var18 = (var6 + var9 + var12 + var15) * 0.25F - var1;
      float var19 = (var7 + var10 + var13 + var16) * 0.25F - var2;
      float var20 = (var8 + var11 + var14 + var17) * 0.25F - var3;
      return var18 * var18 + var19 * var19 + var20 * var20;
   }

   public void a(bfd.a var1) {
      ((Buffer)this.b).clear();
      this.b(var1.a().length);
      this.b.put(var1.a());
      this.e = var1.b();
      this.m = new bmu(var1.c());
      if (var1.stateQuadSprites != null) {
         if (this.quadSprites == null) {
            this.quadSprites = this.quadSpritesPrev;
         }

         if (this.quadSprites == null || this.quadSprites.length < this.getBufferQuadSize()) {
            this.quadSprites = new bmi[this.getBufferQuadSize()];
         }

         bmi[] var2 = var1.stateQuadSprites;
         System.arraycopy(var2, 0, this.quadSprites, 0, var2.length);
      } else {
         if (this.quadSprites != null) {
            this.quadSpritesPrev = this.quadSprites;
         }

         this.quadSprites = null;
      }
   }

   public void b() {
      this.e = 0;
      this.f = null;
      this.g = 0;
      this.quadSprite = null;
      if (SmartAnimations.isActive()) {
         if (this.animatedSprites == null) {
            this.animatedSprites = this.animatedSpritesCached;
         }

         this.animatedSprites.clear();
      } else if (this.animatedSprites != null) {
         this.animatedSprites = null;
      }

      this.modeTriangles = false;
   }

   public void a(int var1, bmu var2) {
      if (this.n) {
         throw new IllegalStateException("Already building!");
      } else {
         this.n = true;
         this.b();
         this.i = var1;
         this.m = var2;
         this.f = var2.c(this.g);
         this.h = false;
         ((Buffer)this.a).limit(this.a.capacity());
         if (Config.isShaders()) {
            SVertexBuilder.endSetVertexFormat(this);
         }

         if (Config.isMultiTexture()) {
            if (this.blockLayer != null) {
               if (this.quadSprites == null) {
                  this.quadSprites = this.quadSpritesPrev;
               }

               if (this.quadSprites == null || this.quadSprites.length < this.getBufferQuadSize()) {
                  this.quadSprites = new bmi[this.getBufferQuadSize()];
               }
            }
         } else {
            if (this.quadSprites != null) {
               this.quadSpritesPrev = this.quadSprites;
            }

            this.quadSprites = null;
         }
      }
   }

   public bfd a(double var1, double var3) {
      if (bE.R(this)) {
         bE.af((float)var1, (float)var3);
         return this;
      } else {
         if (this.quadSprite != null && this.quadSprites != null) {
            var1 = this.quadSprite.toSingleU((float)var1);
            var3 = this.quadSprite.toSingleV((float)var3);
            this.quadSprites[this.e / 4] = this.quadSprite;
         }

         int var5 = this.e * this.m.g() + this.m.d(this.g);
         switch (this.f.a()) {
            case a:
               this.a.putFloat(var5, (float)var1);
               this.a.putFloat(var5 + 4, (float)var3);
               break;
            case f:
            case g:
               this.a.putInt(var5, (int)var1);
               this.a.putInt(var5 + 4, (int)var3);
               break;
            case d:
            case e:
               this.a.putShort(var5, (short)var3);
               this.a.putShort(var5 + 2, (short)var1);
               break;
            case b:
            case c:
               this.a.put(var5, (byte)var3);
               this.a.put(var5 + 1, (byte)var1);
         }

         this.k();
         return this;
      }
   }

   public bfd a(int var1, int var2) {
      if (bE.R(this)) {
         bE.cd(var1, var2);
         return this;
      } else {
         int var3 = this.e * this.m.g() + this.m.d(this.g);
         switch (this.f.a()) {
            case a:
               this.a.putFloat(var3, var1);
               this.a.putFloat(var3 + 4, var2);
               break;
            case f:
            case g:
               this.a.putInt(var3, var1);
               this.a.putInt(var3 + 4, var2);
               break;
            case d:
            case e:
               this.a.putShort(var3, (short)var2);
               this.a.putShort(var3 + 2, (short)var1);
               break;
            case b:
            case c:
               this.a.put(var3, (byte)var2);
               this.a.put(var3 + 1, (byte)var1);
         }

         this.k();
         return this;
      }
   }

   public void a(int var1, int var2, int var3, int var4) {
      int var5 = (this.e - 4) * this.m.f() + this.m.b(1) / 4;
      int var6 = this.m.g() >> 2;
      this.b.put(var5, var1);
      this.b.put(var5 + var6, var2);
      this.b.put(var5 + var6 * 2, var3);
      this.b.put(var5 + var6 * 3, var4);
   }

   public void a(double var1, double var3, double var5) {
      int var7 = this.m.f();
      int var8 = (this.e - 4) * var7;

      for (int var9 = 0; var9 < 4; var9++) {
         int var10 = var8 + var9 * var7;
         int var11 = var10 + 1;
         int var12 = var11 + 1;
         this.b.put(var10, Float.floatToRawIntBits((float)(var1 + this.j) + Float.intBitsToFloat(this.b.get(var10))));
         this.b.put(var11, Float.floatToRawIntBits((float)(var3 + this.k) + Float.intBitsToFloat(this.b.get(var11))));
         this.b.put(var12, Float.floatToRawIntBits((float)(var5 + this.l) + Float.intBitsToFloat(this.b.get(var12))));
      }
   }

   public int c(int var1) {
      return ((this.e - var1) * this.m.g() + this.m.e()) / 4;
   }

   public void a(float var1, float var2, float var3, int var4) {
      int var5 = this.c(var4);
      int var6 = -1;
      if (!this.h) {
         var6 = this.b.get(var5);
         if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            int var7 = (int)((var6 & 0xFF) * var1);
            int var8 = (int)((var6 >> 8 & 0xFF) * var2);
            int var9 = (int)((var6 >> 16 & 0xFF) * var3);
            var6 &= -16777216;
            var6 = var6 | var9 << 16 | var8 << 8 | var7;
         } else {
            int var13 = (int)((var6 >> 24 & 0xFF) * var1);
            int var14 = (int)((var6 >> 16 & 0xFF) * var2);
            int var15 = (int)((var6 >> 8 & 0xFF) * var3);
            var6 &= 255;
            var6 = var6 | var13 << 24 | var14 << 16 | var15 << 8;
         }
      }

      this.b.put(var5, var6);
   }

   private void b(int var1, int var2) {
      int var3 = this.c(var2);
      int var4 = var1 >> 16 & 0xFF;
      int var5 = var1 >> 8 & 0xFF;
      int var6 = var1 & 0xFF;
      int var7 = var1 >> 24 & 0xFF;
      this.a(var3, var4, var5, var6, var7);
   }

   public void b(float var1, float var2, float var3, int var4) {
      int var5 = this.c(var4);
      int var6 = ns.a((int)(var1 * 255.0F), 0, 255);
      int var7 = ns.a((int)(var2 * 255.0F), 0, 255);
      int var8 = ns.a((int)(var3 * 255.0F), 0, 255);
      this.a(var5, var6, var7, var8, 255);
   }

   public void a(int var1, int var2, int var3, int var4, int var5) {
      if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
         this.b.put(var1, var5 << 24 | var4 << 16 | var3 << 8 | var2);
      } else {
         this.b.put(var1, var2 << 24 | var3 << 16 | var4 << 8 | var5);
      }
   }

   public void c() {
      this.h = true;
   }

   public bfd a(float var1, float var2, float var3, float var4) {
      if (bE.R(this)) {
         bE.I(var1, var2, var3, var4);
         return this;
      } else {
         return this.b((int)(var1 * 255.0F), (int)(var2 * 255.0F), (int)(var3 * 255.0F), (int)(var4 * 255.0F));
      }
   }

   public bfd b(int var1, int var2, int var3, int var4) {
      if (this.h) {
         return this;
      } else {
         int var5 = this.e * this.m.g() + this.m.d(this.g);
         switch (this.f.a()) {
            case a:
               this.a.putFloat(var5, var1 / 255.0F);
               this.a.putFloat(var5 + 4, var2 / 255.0F);
               this.a.putFloat(var5 + 8, var3 / 255.0F);
               this.a.putFloat(var5 + 12, var4 / 255.0F);
               break;
            case f:
            case g:
               this.a.putFloat(var5, var1);
               this.a.putFloat(var5 + 4, var2);
               this.a.putFloat(var5 + 8, var3);
               this.a.putFloat(var5 + 12, var4);
               break;
            case d:
            case e:
               this.a.putShort(var5, (short)var1);
               this.a.putShort(var5 + 2, (short)var2);
               this.a.putShort(var5 + 4, (short)var3);
               this.a.putShort(var5 + 6, (short)var4);
               break;
            case b:
            case c:
               if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
                  this.a.put(var5, (byte)var1);
                  this.a.put(var5 + 1, (byte)var2);
                  this.a.put(var5 + 2, (byte)var3);
                  this.a.put(var5 + 3, (byte)var4);
               } else {
                  this.a.put(var5, (byte)var4);
                  this.a.put(var5 + 1, (byte)var3);
                  this.a.put(var5 + 2, (byte)var2);
                  this.a.put(var5 + 3, (byte)var1);
               }
         }

         this.k();
         return this;
      }
   }

   public void a(int[] var1) {
      if (Config.isShaders()) {
         SVertexBuilder.beginAddVertexData(this, var1);
      }

      this.b(var1.length);
      ((Buffer)this.b).position(this.j());
      this.b.put(var1);
      this.e = this.e + var1.length / this.m.f();
      if (Config.isShaders()) {
         SVertexBuilder.endAddVertexData(this);
      }
   }

   public void d() {
      if (bE.R(this)) {
         if (bE.bCz()) {
            this.addParticleInfo(bE.bCA());
         }
      } else {
         this.e++;
         this.b(this.m.f());
         this.g = 0;
         this.f = this.m.c(this.g);
         if (Config.isShaders()) {
            SVertexBuilder.endAddVertex(this);
         }
      }
   }

   public bfd b(double var1, double var3, double var5) {
      if (bE.R(this)) {
         bE.O((float)var1, (float)var3, (float)var5);
         return this;
      } else {
         if (Config.isShaders()) {
            SVertexBuilder.beginAddVertex(this);
         }

         int var7 = this.e * this.m.g() + this.m.d(this.g);
         switch (this.f.a()) {
            case a:
               this.a.putFloat(var7, (float)(var1 + this.j));
               this.a.putFloat(var7 + 4, (float)(var3 + this.k));
               this.a.putFloat(var7 + 8, (float)(var5 + this.l));
               break;
            case f:
            case g:
               this.a.putInt(var7, Float.floatToRawIntBits((float)(var1 + this.j)));
               this.a.putInt(var7 + 4, Float.floatToRawIntBits((float)(var3 + this.k)));
               this.a.putInt(var7 + 8, Float.floatToRawIntBits((float)(var5 + this.l)));
               break;
            case d:
            case e:
               this.a.putShort(var7, (short)(var1 + this.j));
               this.a.putShort(var7 + 2, (short)(var3 + this.k));
               this.a.putShort(var7 + 4, (short)(var5 + this.l));
               break;
            case b:
            case c:
               this.a.put(var7, (byte)(var1 + this.j));
               this.a.put(var7 + 1, (byte)(var3 + this.k));
               this.a.put(var7 + 2, (byte)(var5 + this.l));
         }

         this.k();
         return this;
      }
   }

   public void b(float var1, float var2, float var3) {
      int var4 = (byte)(var1 * 127.0F) & 255;
      int var5 = (byte)(var2 * 127.0F) & 255;
      int var6 = (byte)(var3 * 127.0F) & 255;
      int var7 = var4 | var5 << 8 | var6 << 16;
      int var8 = this.m.g() >> 2;
      int var9 = (this.e - 4) * var8 + this.m.c() / 4;
      this.b.put(var9, var7);
      this.b.put(var9 + var8, var7);
      this.b.put(var9 + var8 * 2, var7);
      this.b.put(var9 + var8 * 3, var7);
   }

   private void k() {
      this.g++;
      this.g = this.g % this.m.i();
      this.f = this.m.c(this.g);
      if (this.f.b() == bmv.b.g) {
         this.k();
      }
   }

   public bfd c(float var1, float var2, float var3) {
      int var4 = this.e * this.m.g() + this.m.d(this.g);
      switch (this.f.a()) {
         case a:
            this.a.putFloat(var4, var1);
            this.a.putFloat(var4 + 4, var2);
            this.a.putFloat(var4 + 8, var3);
            break;
         case f:
         case g:
            this.a.putInt(var4, (int)var1);
            this.a.putInt(var4 + 4, (int)var2);
            this.a.putInt(var4 + 8, (int)var3);
            break;
         case d:
         case e:
            this.a.putShort(var4, (short)((int)(var1 * 32767.0F) & 65535));
            this.a.putShort(var4 + 2, (short)((int)(var2 * 32767.0F) & 65535));
            this.a.putShort(var4 + 4, (short)((int)(var3 * 32767.0F) & 65535));
            break;
         case b:
         case c:
            this.a.put(var4, (byte)((int)(var1 * 127.0F) & 0xFF));
            this.a.put(var4 + 1, (byte)((int)(var2 * 127.0F) & 0xFF));
            this.a.put(var4 + 2, (byte)((int)(var3 * 127.0F) & 0xFF));
      }

      this.k();
      return this;
   }

   public void c(double var1, double var3, double var5) {
      this.j = var1;
      this.k = var3;
      this.l = var5;
   }

   public void e() {
      if (!this.n) {
         throw new IllegalStateException("Not building!");
      } else {
         this.n = false;
         ((Buffer)this.a).position(0);
         ((Buffer)this.a).limit(this.j() * 4);
      }
   }

   public ByteBuffer f() {
      return this.modeTriangles ? this.byteBufferTriangles : this.a;
   }

   public bmu g() {
      return this.m;
   }

   public int h() {
      return this.modeTriangles ? this.e / 4 * 6 : this.e;
   }

   public int i() {
      return this.modeTriangles ? 4 : this.i;
   }

   public void a(int var1) {
      for (int var2 = 0; var2 < 4; var2++) {
         this.b(var1, var2 + 1);
      }
   }

   public void d(float var1, float var2, float var3) {
      for (int var4 = 0; var4 < 4; var4++) {
         this.b(var1, var2, var3, var4 + 1);
      }
   }

   public void putSprite(bmi var1) {
      if (this.animatedSprites != null && var1 != null && var1.getAnimationIndex() >= 0) {
         this.animatedSprites.set(var1.getAnimationIndex());
      }

      if (this.quadSprites != null) {
         int var2 = this.e / 4;
         this.quadSprites[var2 - 1] = var1;
      }
   }

   public void setSprite(bmi var1) {
      if (this.animatedSprites != null && var1 != null && var1.getAnimationIndex() >= 0) {
         this.animatedSprites.set(var1.getAnimationIndex());
      }

      if (this.quadSprites != null) {
         this.quadSprite = var1;
      }
   }

   public boolean isMultiTexture() {
      return this.quadSprites != null;
   }

   public void drawMultiTexture() {
      if (this.quadSprites != null) {
         int var1 = Config.getMinecraft().T().getCountRegisteredSprites();
         if (this.drawnIcons.length <= var1) {
            this.drawnIcons = new boolean[var1 + 1];
         }

         Arrays.fill(this.drawnIcons, false);
         int var2 = 0;
         int var3 = -1;
         int var4 = this.e / 4;

         for (int var5 = 0; var5 < var4; var5++) {
            bmi var6 = this.quadSprites[var5];
            if (var6 != null) {
               int var7 = var6.getIndexInMap();
               if (!this.drawnIcons[var7]) {
                  if (var6 == TextureUtils.iconGrassSideOverlay) {
                     if (var3 < 0) {
                        var3 = var5;
                     }
                  } else {
                     var5 = this.drawForIcon(var6, var5) - 1;
                     var2++;
                     if (this.blockLayer != adf.d) {
                        this.drawnIcons[var7] = true;
                     }
                  }
               }
            }
         }

         if (var3 >= 0) {
            this.drawForIcon(TextureUtils.iconGrassSideOverlay, var3);
            var2++;
         }

         if (var2 > 0) {
         }
      }
   }

   private int drawForIcon(bmi var1, int var2) {
      GL11.glBindTexture(3553, var1.glSpriteTextureId);
      int var3 = -1;
      int var4 = -1;
      int var5 = this.e / 4;

      for (int var6 = var2; var6 < var5; var6++) {
         bmi var7 = this.quadSprites[var6];
         if (var7 == var1) {
            if (var4 < 0) {
               var4 = var6;
            }
         } else if (var4 >= 0) {
            this.draw(var4, var6);
            if (this.blockLayer == adf.d) {
               return var6;
            }

            var4 = -1;
            if (var3 < 0) {
               var3 = var6;
            }
         }
      }

      if (var4 >= 0) {
         this.draw(var4, var5);
      }

      if (var3 < 0) {
         var3 = var5;
      }

      return var3;
   }

   private void draw(int var1, int var2) {
      int var3 = var2 - var1;
      if (var3 > 0) {
         int var4 = var1 * 4;
         int var5 = var3 * 4;
         GL11.glDrawArrays(this.i, var4, var5);
      }
   }

   public void setBlockLayer(adf var1) {
      this.blockLayer = var1;
      if (var1 == null) {
         if (this.quadSprites != null) {
            this.quadSpritesPrev = this.quadSprites;
         }

         this.quadSprites = null;
         this.quadSprite = null;
      }
   }

   private int getBufferQuadSize() {
      return this.b.capacity() * 4 / (this.m.f() * 4);
   }

   public RenderEnv getRenderEnv(alz var1, cj var2) {
      if (this.renderEnv == null) {
         this.renderEnv = new RenderEnv(var1, var2);
         return this.renderEnv;
      } else {
         this.renderEnv.reset(var1, var2);
         return this.renderEnv;
      }
   }

   public boolean isDrawing() {
      return this.n;
   }

   public double getXOffset() {
      return this.j;
   }

   public double getYOffset() {
      return this.k;
   }

   public double getZOffset() {
      return this.l;
   }

   public adf getBlockLayer() {
      return this.blockLayer;
   }

   public void putColorMultiplierRgba(float var1, float var2, float var3, float var4, int var5) {
      int var6 = this.c(var5);
      int var7 = -1;
      if (!this.h) {
         var7 = this.b.get(var6);
         if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            int var8 = (int)((var7 & 0xFF) * var1);
            int var9 = (int)((var7 >> 8 & 0xFF) * var2);
            int var10 = (int)((var7 >> 16 & 0xFF) * var3);
            int var11 = (int)((var7 >> 24 & 0xFF) * var4);
            var7 = var11 << 24 | var10 << 16 | var9 << 8 | var8;
         } else {
            int var13 = (int)((var7 >> 24 & 0xFF) * var1);
            int var14 = (int)((var7 >> 16 & 0xFF) * var2);
            int var15 = (int)((var7 >> 8 & 0xFF) * var3);
            int var16 = (int)((var7 & 0xFF) * var4);
            var7 = var13 << 24 | var14 << 16 | var15 << 8 | var16;
         }
      }

      this.b.put(var6, var7);
   }

   public void quadsToTriangles() {
      if (this.i == 7) {
         if (this.byteBufferTriangles == null) {
            this.byteBufferTriangles = avd.c(this.a.capacity() * 2);
         }

         if (this.byteBufferTriangles.capacity() < this.a.capacity() * 2) {
            this.byteBufferTriangles = avd.c(this.a.capacity() * 2);
         }

         int var1 = this.m.g();
         int var2 = this.a.limit();
         ((Buffer)this.a).rewind();
         ((Buffer)this.byteBufferTriangles).clear();

         for (byte var3 = 0; var3 < this.e; var3 += 4) {
            ((Buffer)this.a).limit((var3 + 3) * var1);
            ((Buffer)this.a).position(var3 * var1);
            this.byteBufferTriangles.put(this.a);
            ((Buffer)this.a).limit((var3 + 1) * var1);
            ((Buffer)this.a).position(var3 * var1);
            this.byteBufferTriangles.put(this.a);
            ((Buffer)this.a).limit((var3 + 2 + 2) * var1);
            ((Buffer)this.a).position((var3 + 2) * var1);
            this.byteBufferTriangles.put(this.a);
         }

         ((Buffer)this.a).limit(var2);
         ((Buffer)this.a).rewind();
         ((Buffer)this.byteBufferTriangles).flip();
         this.modeTriangles = true;
      }
   }

   public boolean isColorDisabled() {
      return this.h;
   }

   public void addParticleInfo(float[] var1) {
      ((Buffer)this.d).position(this.j());
      this.d.put(var1);
      this.e = this.e + var1.length / this.m.f();
   }

   public static boolean modifiesChunkRendering() {
      return Config.modifiesChunkRendering();
   }

   public class a {
      private final int[] b;
      private final bmu c;
      private bmi[] stateQuadSprites;

      public a(int[] var2, bmu var3, bmi[] var4) {
         this.b = var2;
         this.c = var3;
         this.stateQuadSprites = var4;
      }

      public a(int[] var2, bmu var3) {
         this.b = var2;
         this.c = var3;
      }

      public int[] a() {
         return this.b;
      }

      public int b() {
         return this.b.length / this.c.f();
      }

      public bmu c() {
         return this.c;
      }
   }
}
