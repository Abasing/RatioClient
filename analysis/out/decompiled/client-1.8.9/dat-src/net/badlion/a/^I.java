package net.badlion.a;

import net.badlion.client.Wrapper;

final class I implements Runnable {
   I(XP.a var1, bde var2) {
      this.dn = var1;
      this.do = var2;
   }

   @Override
   public void run() {
      int var1 = XP.b(this.dn.getServerName(), Wrapper.getInstance().getBacServers());
      if (var1 != -1) {
         this.do.bacCount = var1;
      }
   }
}
