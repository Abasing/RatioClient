package net.badlion.a;

import java.io.IOException;

class cD implements Runnable {
   cD(cC var1, cv var2, WJ var3) {
      this.ih = var1;
      this.if = var2;
      this.ig = var3;
   }

   @Override
   public void run() {
      try {
         this.if.c(ave.A().Q());
      } catch (IOException var5) {
         cC.access$000().warn("Failed to load texture: " + this.ig, var5);
         this.if.M(bml.a.b());
         cC.a(this.ih).put(this.ig, this.if);
      } catch (Throwable var6) {
         b var2 = b.a(var6, "Registering texture");
         c var3 = var2.a("Resource location being registered");
         var3.a("Resource location", this.ig);
         cv var4 = this.if;
         var3.a("Texture object class", new cE(this, var4));
         throw new e(var2);
      }
   }
}
