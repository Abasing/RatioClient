import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

public class bfs implements bfm {
   private int[] a;
   private int b;
   private int c;

   @Override
   public BufferedImage a(BufferedImage var1) {
      if (☃ == null) {
         return null;
      } else {
         this.b = 64;
         this.c = 64;
         BufferedImage ☃ = new BufferedImage(this.b, this.c, 2);
         Graphics ☃x = ☃.getGraphics();
         ☃x.drawImage(☃, 0, 0, null);
         if (☃.getHeight() == 32) {
            ☃x.drawImage(☃, 24, 48, 20, 52, 4, 16, 8, 20, null);
            ☃x.drawImage(☃, 28, 48, 24, 52, 8, 16, 12, 20, null);
            ☃x.drawImage(☃, 20, 52, 16, 64, 8, 20, 12, 32, null);
            ☃x.drawImage(☃, 24, 52, 20, 64, 4, 20, 8, 32, null);
            ☃x.drawImage(☃, 28, 52, 24, 64, 0, 20, 4, 32, null);
            ☃x.drawImage(☃, 32, 52, 28, 64, 12, 20, 16, 32, null);
            ☃x.drawImage(☃, 40, 48, 36, 52, 44, 16, 48, 20, null);
            ☃x.drawImage(☃, 44, 48, 40, 52, 48, 16, 52, 20, null);
            ☃x.drawImage(☃, 36, 52, 32, 64, 48, 20, 52, 32, null);
            ☃x.drawImage(☃, 40, 52, 36, 64, 44, 20, 48, 32, null);
            ☃x.drawImage(☃, 44, 52, 40, 64, 40, 20, 44, 32, null);
            ☃x.drawImage(☃, 48, 52, 44, 64, 52, 20, 56, 32, null);
         }

         ☃x.dispose();
         this.a = ((DataBufferInt)☃.getRaster().getDataBuffer()).getData();
         this.b(0, 0, 32, 16);
         this.a(32, 0, 64, 32);
         this.b(0, 16, 64, 32);
         this.a(0, 32, 16, 48);
         this.a(16, 32, 40, 48);
         this.a(40, 32, 56, 48);
         this.a(0, 48, 16, 64);
         this.b(16, 48, 48, 64);
         this.a(48, 48, 64, 64);
         return ☃;
      }
   }

   @Override
   public void a() {
   }

   private void a(int var1, int var2, int var3, int var4) {
      if (!this.c(☃, ☃, ☃, ☃)) {
         for (int ☃ = ☃; ☃ < ☃; ☃++) {
            for (int ☃x = ☃; ☃x < ☃; ☃x++) {
               this.a[☃ + ☃x * this.b] = this.a[☃ + ☃x * this.b] & 16777215;
            }
         }
      }
   }

   private void b(int var1, int var2, int var3, int var4) {
      for (int ☃ = ☃; ☃ < ☃; ☃++) {
         for (int ☃x = ☃; ☃x < ☃; ☃x++) {
            this.a[☃ + ☃x * this.b] = this.a[☃ + ☃x * this.b] | 0xFF000000;
         }
      }
   }

   private boolean c(int var1, int var2, int var3, int var4) {
      for (int ☃ = ☃; ☃ < ☃; ☃++) {
         for (int ☃x = ☃; ☃x < ☃; ☃x++) {
            int ☃xx = this.a[☃ + ☃x * this.b];
            if ((☃xx >> 24 & 0xFF) < 128) {
               return true;
            }
         }
      }

      return false;
   }
}
