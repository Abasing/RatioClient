import java.nio.ByteBuffer;
import net.optifine.shaders.SVertexFormat;

public class bbs {
   public bcg[] a;
   public int b;
   private boolean c;

   public bbs(bcg[] var1) {
      this.a = var1;
      this.b = var1.length;
   }

   public bbs(bcg[] var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      this(var1);
      float var8 = 0.0F / var6;
      float var9 = 0.0F / var7;
      var1[0] = var1[0].a(var4 / var6 - var8, var3 / var7 + var9);
      var1[1] = var1[1].a(var2 / var6 + var8, var3 / var7 + var9);
      var1[2] = var1[2].a(var2 / var6 + var8, var5 / var7 - var9);
      var1[3] = var1[3].a(var4 / var6 - var8, var5 / var7 - var9);
   }

   public void a() {
      bcg[] var1 = new bcg[this.a.length];

      for (int var2 = 0; var2 < this.a.length; var2++) {
         var1[var2] = this.a[this.a.length - var2 - 1];
      }

      this.a = var1;
   }

   public void a(bfd var1, float var2) {
      aui var3 = this.a[1].a.a(this.a[0].a);
      aui var4 = this.a[1].a.a(this.a[2].a);
      aui var5 = var4.c(var3).a();
      float var6 = (float)var5.a;
      float var7 = (float)var5.b;
      float var8 = (float)var5.c;
      if (this.c) {
         var6 = -var6;
         var7 = -var7;
         var8 = -var8;
      }

      if (Config.isShaders()) {
         var1.a(7, SVertexFormat.defVertexFormatTextured);
      } else {
         var1.a(7, bms.c);
      }

      for (int var9 = 0; var9 < 4; var9++) {
         bcg var10 = this.a[var9];
         var1.b(var10.a.a * var2, var10.a.b * var2, var10.a.c * var2).a((double)var10.b, (double)var10.c).c(var6, var7, var8).d();
      }

      bfx.a().b();
   }

   public void addVertexData(ByteBuffer var1, float var2) {
      aui var3 = this.a[1].a.a(this.a[0].a);
      aui var4 = this.a[1].a.a(this.a[2].a);
      aui var5 = var4.c(var3).a();
      float var6 = (float)var5.a;
      float var7 = (float)var5.b;
      float var8 = (float)var5.c;
      if (this.c) {
         var6 = -var6;
         var7 = -var7;
         var8 = -var8;
      }

      for (int var9 = 0; var9 < 4; var9++) {
         bcg var10 = this.a[var9];
         var1.putFloat((float)(var10.a.a * var2));
         var1.putFloat((float)(var10.a.b * var2));
         var1.putFloat((float)(var10.a.c * var2));
         var1.putFloat(var10.b);
         var1.putFloat(var10.c);
         var1.put((byte)((int)(var6 * 127.0F) & 0xFF));
         var1.put((byte)((int)(var7 * 127.0F) & 0xFF));
         var1.put((byte)((int)(var8 * 127.0F) & 0xFF));
         var1.put((byte)0);
      }
   }
}
