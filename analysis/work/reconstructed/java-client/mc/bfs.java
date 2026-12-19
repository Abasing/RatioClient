package mc;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.awt.image.ImageObserver;

public class bfs implements bfm {
   private int[] a;
   private int b;
   private int c;

   public BufferedImage a(BufferedImage var1) {
      if (var1 == null) {
         return null;
      } else {
         this.b = 64;
         this.c = 64;
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();

         byte var4;
         for (var4 = 1; this.b < var2 || this.c < var3; var4 *= 2) {
            this.b *= 2;
            this.c *= 2;
         }

         BufferedImage var5 = new BufferedImage(this.b, this.c, 2);
         Graphics var6 = var5.getGraphics();
         var6.drawImage(var1, 0, 0, (ImageObserver)null);
         boolean var7 = var1.getHeight() == 32 * var4;
         if (var7) {
            var6.drawImage(var5, 24 * var4, 48 * var4, 20 * var4, 52 * var4, 4 * var4, 16 * var4, 8 * var4, 20 * var4, (ImageObserver)null);
            var6.drawImage(var5, 28 * var4, 48 * var4, 24 * var4, 52 * var4, 8 * var4, 16 * var4, 12 * var4, 20 * var4, (ImageObserver)null);
            var6.drawImage(var5, 20 * var4, 52 * var4, 16 * var4, 64 * var4, 8 * var4, 20 * var4, 12 * var4, 32 * var4, (ImageObserver)null);
            var6.drawImage(var5, 24 * var4, 52 * var4, 20 * var4, 64 * var4, 4 * var4, 20 * var4, 8 * var4, 32 * var4, (ImageObserver)null);
            var6.drawImage(var5, 28 * var4, 52 * var4, 24 * var4, 64 * var4, 0 * var4, 20 * var4, 4 * var4, 32 * var4, (ImageObserver)null);
            var6.drawImage(var5, 32 * var4, 52 * var4, 28 * var4, 64 * var4, 12 * var4, 20 * var4, 16 * var4, 32 * var4, (ImageObserver)null);
            var6.drawImage(var5, 40 * var4, 48 * var4, 36 * var4, 52 * var4, 44 * var4, 16 * var4, 48 * var4, 20 * var4, (ImageObserver)null);
            var6.drawImage(var5, 44 * var4, 48 * var4, 40 * var4, 52 * var4, 48 * var4, 16 * var4, 52 * var4, 20 * var4, (ImageObserver)null);
            var6.drawImage(var5, 36 * var4, 52 * var4, 32 * var4, 64 * var4, 48 * var4, 20 * var4, 52 * var4, 32 * var4, (ImageObserver)null);
            var6.drawImage(var5, 40 * var4, 52 * var4, 36 * var4, 64 * var4, 44 * var4, 20 * var4, 48 * var4, 32 * var4, (ImageObserver)null);
            var6.drawImage(var5, 44 * var4, 52 * var4, 40 * var4, 64 * var4, 40 * var4, 20 * var4, 44 * var4, 32 * var4, (ImageObserver)null);
            var6.drawImage(var5, 48 * var4, 52 * var4, 44 * var4, 64 * var4, 52 * var4, 20 * var4, 56 * var4, 32 * var4, (ImageObserver)null);
         }

         var6.dispose();
         this.a = ((DataBufferInt)var5.getRaster().getDataBuffer()).getData();
         this.b(0, 0, 32 * var4, 16 * var4);
         if (var7) {
            this.a(32 * var4, 0, 64 * var4, 32 * var4);
         }

         this.b(0, 16 * var4, 64 * var4, 32 * var4);
         this.b(16 * var4, 48 * var4, 48 * var4, 64 * var4);
         return var5;
      }
   }

   public void a() {
   }

   private void a(int var1, int var2, int var3, int var4) {
      if (!this.c(var1, var2, var3, var4)) {
         for (int var5 = var1; var5 < var3; var5++) {
            for (int var6 = var2; var6 < var4; var6++) {
               this.a[var5 + var6 * this.b] = this.a[var5 + var6 * this.b] & 16777215;
            }
         }
      }
   }

   private void b(int var1, int var2, int var3, int var4) {
      for (int var5 = var1; var5 < var3; var5++) {
         for (int var6 = var2; var6 < var4; var6++) {
            this.a[var5 + var6 * this.b] = this.a[var5 + var6 * this.b] | 0xFF000000;
         }
      }
   }

   private boolean c(int var1, int var2, int var3, int var4) {
      for (int var5 = var1; var5 < var3; var5++) {
         for (int var6 = var2; var6 < var4; var6++) {
            int var7 = this.a[var5 + var6 * this.b];
            if ((var7 >> 24 & 0xFF) < 128) {
               return true;
            }
         }
      }

      return false;
   }
}
