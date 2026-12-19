import net.badlion.a.ml;
import net.optifine.CustomLoadingScreen;
import net.optifine.CustomLoadingScreens;

public class axr extends axu implements nu {
   private String a = "";
   private String f = "";
   private int g;
   private boolean h;
   private CustomLoadingScreen customLoadingScreen = CustomLoadingScreens.getCustomLoadingScreen();

   public void a(String var1) {
      this.b(var1);
   }

   public void b(String var1) {
      this.a = var1;
      this.c("Working...");
   }

   public void c(String var1) {
      this.f = var1;
      this.a(0);
   }

   public void a(int var1) {
      this.g = var1;
   }

   public void a() {
      this.h = true;
   }

   public void a(int var1, int var2, float var3) {
      if (this.h) {
         if (!this.j.al()) {
            this.j.a((axu)null);
         }
      } else {
         ave.A().getLoadingScreenManager().a(this, bnq.a("multiplayer.downloadingTerrain", new Object[0]), ml.MULTIPLAYER_JOIN);
         super.a(var1, var2, var3);
      }
   }
}
