import java.nio.Buffer;
import java.nio.ByteBuffer;

public class bcr {
   private bcg[] h;
   private bbs[] i;
   public final float a;
   public final float b;
   public final float c;
   public final float d;
   public final float e;
   public final float f;
   public String g;
   public int boxID = -1;

   public bcr(bct var1, int var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var1.i);
   }

   public bcr(bct var1, int[][] var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, boolean var10) {
      this.a = var3;
      this.b = var4;
      this.c = var5;
      this.d = var3 + var6;
      this.e = var4 + var7;
      this.f = var5 + var8;
      this.h = new bcg[8];
      this.i = new bbs[6];
      float var11 = var3 + var6;
      float var12 = var4 + var7;
      float var13 = var5 + var8;
      var3 -= var9;
      var4 -= var9;
      var5 -= var9;
      var11 += var9;
      var12 += var9;
      var13 += var9;
      if (var10) {
         float var14 = var11;
         var11 = var3;
         var3 = var14;
      }

      bcg var32 = new bcg(var3, var4, var5, 0.0F, 0.0F);
      bcg var15 = new bcg(var11, var4, var5, 0.0F, 8.0F);
      bcg var16 = new bcg(var11, var12, var5, 8.0F, 8.0F);
      bcg var17 = new bcg(var3, var12, var5, 8.0F, 0.0F);
      bcg var18 = new bcg(var3, var4, var13, 0.0F, 0.0F);
      bcg var19 = new bcg(var11, var4, var13, 0.0F, 8.0F);
      bcg var20 = new bcg(var11, var12, var13, 8.0F, 8.0F);
      bcg var21 = new bcg(var3, var12, var13, 8.0F, 0.0F);
      this.h[0] = var32;
      this.h[1] = var15;
      this.h[2] = var16;
      this.h[3] = var17;
      this.h[4] = var18;
      this.h[5] = var19;
      this.h[6] = var20;
      this.h[7] = var21;
      this.i[0] = this.makeTexturedQuad(new bcg[]{var19, var15, var16, var20}, var2[4], false, var1.a, var1.b);
      this.i[1] = this.makeTexturedQuad(new bcg[]{var32, var18, var21, var17}, var2[5], false, var1.a, var1.b);
      this.i[2] = this.makeTexturedQuad(new bcg[]{var19, var18, var32, var15}, var2[1], true, var1.a, var1.b);
      this.i[3] = this.makeTexturedQuad(new bcg[]{var16, var17, var21, var20}, var2[0], true, var1.a, var1.b);
      this.i[4] = this.makeTexturedQuad(new bcg[]{var15, var32, var17, var16}, var2[2], false, var1.a, var1.b);
      this.i[5] = this.makeTexturedQuad(new bcg[]{var18, var19, var20, var21}, var2[3], false, var1.a, var1.b);
      if (var10) {
         for (bbs var25 : this.i) {
            var25.a();
         }
      }
   }

   private bbs makeTexturedQuad(bcg[] var1, int[] var2, boolean var3, float var4, float var5) {
      return var2 == null
         ? null
         : (var3 ? new bbs(var1, var2[2], var2[3], var2[0], var2[1], var4, var5) : new bbs(var1, var2[0], var2[1], var2[2], var2[3], var4, var5));
   }

   public bcr(bct var1, int var2, int var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, boolean var11) {
      this.a = var4;
      this.b = var5;
      this.c = var6;
      this.d = var4 + var7;
      this.e = var5 + var8;
      this.f = var6 + var9;
      this.h = new bcg[8];
      this.i = new bbs[6];
      float var12 = var4 + var7;
      float var13 = var5 + var8;
      float var14 = var6 + var9;
      var4 -= var10;
      var5 -= var10;
      var6 -= var10;
      var12 += var10;
      var13 += var10;
      var14 += var10;
      if (var11) {
         float var15 = var12;
         var12 = var4;
         var4 = var15;
      }

      bcg var30 = new bcg(var4, var5, var6, 0.0F, 0.0F);
      bcg var16 = new bcg(var12, var5, var6, 0.0F, 8.0F);
      bcg var17 = new bcg(var12, var13, var6, 8.0F, 8.0F);
      bcg var18 = new bcg(var4, var13, var6, 8.0F, 0.0F);
      bcg var19 = new bcg(var4, var5, var14, 0.0F, 0.0F);
      bcg var20 = new bcg(var12, var5, var14, 0.0F, 8.0F);
      bcg var21 = new bcg(var12, var13, var14, 8.0F, 8.0F);
      bcg var22 = new bcg(var4, var13, var14, 8.0F, 0.0F);
      this.h[0] = var30;
      this.h[1] = var16;
      this.h[2] = var17;
      this.h[3] = var18;
      this.h[4] = var19;
      this.h[5] = var20;
      this.h[6] = var21;
      this.h[7] = var22;
      this.i[0] = new bbs(new bcg[]{var20, var16, var17, var21}, var2 + var9 + var7, var3 + var9, var2 + var9 + var7 + var9, var3 + var9 + var8, var1.a, var1.b);
      this.i[1] = new bbs(new bcg[]{var30, var19, var22, var18}, var2, var3 + var9, var2 + var9, var3 + var9 + var8, var1.a, var1.b);
      this.i[2] = new bbs(new bcg[]{var20, var19, var30, var16}, var2 + var9, var3, var2 + var9 + var7, var3 + var9, var1.a, var1.b);
      this.i[3] = new bbs(new bcg[]{var17, var18, var22, var21}, var2 + var9 + var7, var3 + var9, var2 + var9 + var7 + var7, var3, var1.a, var1.b);
      this.i[4] = new bbs(new bcg[]{var16, var30, var18, var17}, var2 + var9, var3 + var9, var2 + var9 + var7, var3 + var9 + var8, var1.a, var1.b);
      this.i[5] = new bbs(
         new bcg[]{var19, var20, var21, var22}, var2 + var9 + var7 + var9, var3 + var9, var2 + var9 + var7 + var9 + var7, var3 + var9 + var8, var1.a, var1.b
      );
      if (var11) {
         for (int var23 = 0; var23 < this.i.length; var23++) {
            this.i[var23].a();
         }
      }
   }

   public void a(bfd var1, float var2) {
      for (int var3 = 0; var3 < this.i.length; var3++) {
         bbs var4 = this.i[var3];
         if (var4 != null) {
            var4.a(var1, var2);
         }
      }
   }

   public bcr a(String var1) {
      this.g = var1;
      return this;
   }

   public void draw(ByteBuffer var1, float var2) {
      for (int var3 = 0; var3 < this.i.length; var3++) {
         if (this.i[var3] == null) {
            ((Buffer)var1).position(var1.position() + 96);
         } else {
            this.i[var3].addVertexData(var1, var2);
         }
      }
   }
}
