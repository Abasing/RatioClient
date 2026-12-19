package mc;
import net.badlion.a.ais;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.f;

public class zq extends zw {
   public zq() {
      this.d(64);
      this.c(1);
      this.a(yz.i);
   }

   @Override
   public boolean w_() {
      return true;
   }

   @Override
   public boolean e() {
      f var1 = Wrapper.getInstance().getActiveModProfile().getAnimations();
      return var1.isEnabled() && var1.bcR().isTrue();
   }

   @Override
   public zx a(zx var1, adm var2, wn var3) {
      if (var3.bG != null) {
         int var4 = var3.bG.l();
         var1.a(var4, var3);
         var3.bw();
         if (ais.bhw.aEm()) {
            ais.bhK.fB(false);
         }
      } else {
         var2.a((pk)var3, "random.bow", 0.5F, 0.4F / (g.nextFloat() * 0.4F + 0.8F));
         if (!var2.D) {
            var2.d(new ur(var2, var3));
         }

         var3.bw();
         var3.b(na.ad[zw.b(this)]);
         if (ais.bhw.aEm()) {
            ais.bhK.fB(true);
            ais.bhK.R(System.currentTimeMillis());
         }
      }

      return var1;
   }

   @Override
   public boolean f_(zx var1) {
      return super.f_(var1);
   }

   @Override
   public int b() {
      return 1;
   }
}
