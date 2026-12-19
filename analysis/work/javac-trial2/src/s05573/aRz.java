package net.badlion.a;

import net.optifine.player.CapeImageBuffer;

final class aRz implements Runnable {
   aRz(bfm var1) {
      this.a = var1;
   }

   @Override
   public void run() {
      this.a.a();
      if (this.a instanceof CapeImageBuffer) {
         ((CapeImageBuffer)this.a).cleanup();
      }
   }
}
