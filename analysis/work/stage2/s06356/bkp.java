import net.badlion.a.K;
import net.badlion.a.Mx;
import net.badlion.a.ap;
import net.badlion.clientcommon.util.aF;

public class bkp implements blb<bet> {
   private final bln a;

   public bkp(bln var1) {
      this.a = var1;
   }

   public void a(bet var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (aF.cFR) {
         if (K.e(var1)) {
            Mx.Ok().Oh().dg(true);
            K.a(var1, var4, this.a);
            Mx.Ok().Oh().dg(false);
         }
      } else {
         ap.renderCosmetic(this.a, var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   public boolean b() {
      return false;
   }
}
