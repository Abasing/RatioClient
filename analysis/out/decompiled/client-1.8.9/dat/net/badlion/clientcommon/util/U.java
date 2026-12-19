package net.badlion.clientcommon.util;

final class u implements Runnable {
   u(int var1, cx var2, String var3) {
      this.cDk = var1;
      this.cDl = var2;
      this.Lg = var3;
   }

   @Override
   public void run() {
      int var1 = 1;

      while (var1 < this.cDk) {
         try {
            String var2 = t.mi(this.Lg);
            if (var2 != null) {
               this.cDl.update(new t.a(var2));
               t.eR().debug("[AssetUtil] Fetched after " + var1 + " attempts on: " + this.Lg);
               return;
            }

            t.eR().debug("[AssetUtil] Failed to execute web fetch on: " + this.Lg + ", attempt: " + var1);
         } catch (Exception var8) {
            t.eR().error("[AssetUtil] Failed to execute web fetch on: " + this.Lg + ", attempt: " + var1, var8);
         } finally {
            var1++;
         }

         try {
            Thread.sleep(t.if(var1) * 1000L);
         } catch (InterruptedException var7) {
            this.cDl.update(new t.a(t.b.INTERRUPTED));
            return;
         }
      }

      this.cDl.update(new t.a(t.b.MAX_ATTEMPTS));
   }
}
