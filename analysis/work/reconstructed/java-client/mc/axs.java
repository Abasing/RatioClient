package mc;
import net.badlion.a.ml;

public class axs extends axu {
   private bcy a;
   private int f;

   public axs(bcy var1) {
      this.a = var1;
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   public void b() {
      this.n.clear();
   }

   @Override
   public void e() {
      this.f++;
      if (this.f % 20 == 0) {
         this.a.a(new io());
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      ave.A().getLoadingScreenManager().a((axu)this, bnq.a("multiplayer.downloadingTerrain", new Object[0]), ml.SINGLEPLAYER_JOIN);
      super.a(var1, var2, var3);
   }

   @Override
   public boolean d() {
      return false;
   }
}
