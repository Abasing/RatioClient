package mc;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.IVertexProducer;
import net.optifine.model.QuadBounds;

public class bgg implements IVertexProducer {
   protected int[] a;
   protected final int b;
   protected cq c;
   protected bmi sprite;
   private int[] vertexDataSingle = null;
   private QuadBounds quadBounds;
   private boolean quadEmissiveChecked;
   private bgg quadEmissive;
   private Boolean isDiagonal = null;

   public bgg(int[] var1, int var2, cq var3, bmi var4) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.sprite = var4;
      this.fixVertexData();
   }

   public bgg(int[] var1, int var2, cq var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.fixVertexData();
   }

   public bmi getSprite() {
      if (this.sprite == null) {
         this.sprite = getSpriteByUv(this.a());
      }

      return this.sprite;
   }

   public int[] a() {
      this.fixVertexData();
      return this.a;
   }

   public boolean b() {
      return this.b != -1;
   }

   public int c() {
      return this.b;
   }

   public cq d() {
      if (this.c == null) {
         this.c = bgo.a(this.a());
      }

      return this.c;
   }

   public boolean isDiagonal() {
      if (this.isDiagonal == null) {
         this.isDiagonal = false;

         for (int var1 = 0; var1 < 4; var1++) {
            int var2 = this.a[var1 * 7];
            int var3 = this.a[var1 * 7 + 1];
            int var4 = this.a[var1 * 7 + 2];

            for (int var5 = 0; var5 < 4; var5++) {
               if (var1 != var5) {
                  int var6 = this.a[var5 * 7];
                  int var7 = this.a[var5 * 7 + 1];
                  int var8 = this.a[var5 * 7 + 2];
                  if (var2 != var6 && var3 != var7 && var4 != var8) {
                     this.isDiagonal = true;
                     return this.isDiagonal;
                  }
               }
            }
         }
      }

      return this.isDiagonal;
   }

   public int[] getVertexDataSingle() {
      if (this.vertexDataSingle == null) {
         this.vertexDataSingle = makeVertexDataSingle(this.a(), this.getSprite());
      }

      return this.vertexDataSingle;
   }

   private static int[] makeVertexDataSingle(int[] var0, bmi var1) {
      int[] var2 = (int[])var0.clone();
      int var3 = var2.length / 4;

      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = var4 * var3;
         float var6 = Float.intBitsToFloat(var2[var5 + 4]);
         float var7 = Float.intBitsToFloat(var2[var5 + 4 + 1]);
         float var8 = var1.toSingleU(var6);
         float var9 = var1.toSingleV(var7);
         var2[var5 + 4] = Float.floatToRawIntBits(var8);
         var2[var5 + 4 + 1] = Float.floatToRawIntBits(var9);
      }

      return var2;
   }

   public void pipe(IVertexConsumer var1) {
   }

   private static bmi getSpriteByUv(int[] var0) {
      float var1 = 1.0F;
      float var2 = 1.0F;
      float var3 = 0.0F;
      float var4 = 0.0F;
      int var5 = var0.length / 4;

      for (int var6 = 0; var6 < 4; var6++) {
         int var7 = var6 * var5;
         float var8 = Float.intBitsToFloat(var0[var7 + 4]);
         float var9 = Float.intBitsToFloat(var0[var7 + 4 + 1]);
         var1 = Math.min(var1, var8);
         var2 = Math.min(var2, var9);
         var3 = Math.max(var3, var8);
         var4 = Math.max(var4, var9);
      }

      float var10 = (var1 + var3) / 2.0F;
      float var11 = (var2 + var4) / 2.0F;
      return ave.A().T().getIconByUV(var10, var11);
   }

   protected void fixVertexData() {
      if (Config.isShaders()) {
         if (this.a.length == 28) {
            this.a = expandVertexData(this.a);
         }
      } else if (this.a.length == 56) {
         this.a = compactVertexData(this.a);
      }
   }

   private static int[] expandVertexData(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 * 2;
      int[] var3 = new int[var2 * 4];

      for (int var4 = 0; var4 < 4; var4++) {
         System.arraycopy(var0, var4 * var1, var3, var4 * var2, var1);
      }

      return var3;
   }

   private static int[] compactVertexData(int[] var0) {
      int var1 = var0.length / 4;
      int var2 = var1 / 2;
      int[] var3 = new int[var2 * 4];

      for (int var4 = 0; var4 < 4; var4++) {
         System.arraycopy(var0, var4 * var1, var3, var4 * var2, var2);
      }

      return var3;
   }

   public QuadBounds getQuadBounds() {
      if (this.quadBounds == null) {
         this.quadBounds = new QuadBounds(this.a());
      }

      return this.quadBounds;
   }

   public float getMidX() {
      QuadBounds var1 = this.getQuadBounds();
      return (var1.getMaxX() + var1.getMinX()) / 2.0F;
   }

   public double getMidY() {
      QuadBounds var1 = this.getQuadBounds();
      return (var1.getMaxY() + var1.getMinY()) / 2.0F;
   }

   public double getMidZ() {
      QuadBounds var1 = this.getQuadBounds();
      return (var1.getMaxZ() + var1.getMinZ()) / 2.0F;
   }

   public boolean isFaceQuad() {
      QuadBounds var1 = this.getQuadBounds();
      return var1.isFaceQuad(this.c);
   }

   public boolean isFullQuad() {
      QuadBounds var1 = this.getQuadBounds();
      return var1.isFullQuad(this.c);
   }

   public boolean isFullFaceQuad() {
      return this.isFullQuad() && this.isFaceQuad();
   }

   public bgg getQuadEmissive() {
      if (this.quadEmissiveChecked) {
         return this.quadEmissive;
      } else {
         if (this.quadEmissive == null && this.sprite != null && this.sprite.spriteEmissive != null) {
            this.quadEmissive = new bgn(this, this.sprite.spriteEmissive);
         }

         this.quadEmissiveChecked = true;
         return this.quadEmissive;
      }
   }

   @Override
   public String toString() {
      return "vertex: " + this.a.length / 7 + ", tint: " + this.b + ", facing: " + this.c + ", sprite: " + this.sprite;
   }
}
