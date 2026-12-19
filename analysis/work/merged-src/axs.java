import net.badlion.a.ml;
import net.optifine.CustomLoadingScreen;
import net.optifine.CustomLoadingScreens;

public class axs extends axu {
   private bcy a;
   private int f;
   private CustomLoadingScreen customLoadingScreen = CustomLoadingScreens.getCustomLoadingScreen();

   public axs(bcy var1) {
      this.a = var1;
   }

   public void b() {
      this.n.clear();
   }

   public void e() {
      this.f++;
      if (this.f % 20 == 0) {
         this.a.a(new io());
      }
   }

   public void a(int var1, int var2, float var3) {
      ave.A().getLoadingScreenManager().a(this, bnq.a("multiplayer.downloadingTerrain", new Object[0]), ml.MULTIPLAYER_JOIN);
      super.a(var1, var2, var3);
   }

   public boolean d() {
      return false;
   }
}
