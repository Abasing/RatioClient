package net.badlion.a;
import mc.*;
import mc.axh;


class T implements Runnable {
   T(S var1) {
      this.dZ = var1;
   }

   @Override
   public void run() {
      this.dZ.dW.reconnect();
   }
}
