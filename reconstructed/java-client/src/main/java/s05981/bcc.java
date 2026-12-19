package mc;
import net.badlion.a.ais;
import net.badlion.a.asc;
import net.badlion.a.asw;
import net.badlion.a.db;

public class bcc extends bbo {
   bct a;
   bct b;
   bct c;
   bct d;

   public bcc(int var1) {
      this.a = new bct(this, 0, var1);
      this.a.a(-4.0F, 16.0F, -4.0F, 8, 8, 8);
      if (var1 > 0) {
         this.a = new bct(this, 0, var1);
         this.a.a(-3.0F, 17.0F, -3.0F, 6, 6, 6);
         this.b = new bct(this, 32, 0);
         this.b.a(-3.25F, 18.0F, -3.5F, 2, 2, 2);
         this.c = new bct(this, 32, 4);
         this.c.a(1.25F, 18.0F, -3.5F, 2, 2, 2);
         this.d = new bct(this, 32, 8);
         this.d.a(0.0F, 21.0F, -3.5F, 1, 1, 1);
      }
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(var2, var3, var4, var5, var6, var7, var1);
      ais var8 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      boolean var9 = false;
      if (asw.getCurrentLocation() == asw.SPIDERS_DEN && var8.toxicRainSlimeRecolor.isTrue()) {
         asc var10 = var8.aDw();
         wb var11 = (wb)var1;
         var9 = var11.cm() > 8 && var10.baf().bVW;
         if (var9) {
            bfl.c(1.0F, 0.0F, 1.0F, 0.6F);
         }
      }

      this.a.a(var7);
      if (var9) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      }

      if (this.b != null) {
         this.b.a(var7);
         this.c.a(var7);
         this.d.a(var7);
      }
   }
}
