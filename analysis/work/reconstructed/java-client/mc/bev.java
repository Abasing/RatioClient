package mc;
import net.badlion.a.fQ;
import net.badlion.client.Wrapper;

public class bev extends beu {
   private final avh e;

   public bev(avh var1) {
      this.e = var1;
   }

   public void a() {
      this.a = 0.0F;
      this.b = 0.0F;
      if (this.e.Y.d()) {
         this.b++;
      }

      if (this.e.aa.d()) {
         this.b--;
      }

      if (this.e.Z.d()) {
         this.a++;
      }

      if (this.e.ab.d()) {
         this.a--;
      }

      this.c = this.e.ac.d();
      fQ var1 = new fQ(this.e.ad.d());
      Wrapper.getInstance().getActiveModProfile().passEvent(var1);
      this.d = var1.lL();
      if (this.d) {
         this.a = (float)(this.a * 0.3);
         this.b = (float)(this.b * 0.3);
      }
   }
}
