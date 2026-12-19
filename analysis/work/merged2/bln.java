import net.badlion.a.LC;
import net.badlion.a.LH;
import net.badlion.a.Wr;
import net.badlion.a.aDh;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aPJ;
import net.badlion.a.abL;
import net.badlion.a.afR;
import net.badlion.a.agf;
import net.badlion.a.ap;
import net.badlion.a.db;
import net.badlion.a.fF;
import net.badlion.a.o;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.hooks.a;
import net.badlion.clientcommon.util.aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bln extends bjl<bet> {
   private static final Logger LOGGER = LogManager.getLogger(bln.class);
   private static boolean sentNotification = false;
   public boolean a;

   public bln(biu var1) {
      this(var1, false);
   }

   public bln(biu var1, boolean var2) {
      super(var1, new bbr(0.0F, var2), 0.5F);
      this.a = var2;
      this.a(new aPJ(this));
      this.a(new bkx(this));
      this.a(new bky(this));
      this.a(new bko(this));
      this.a(new bkt(this));
      this.a(new bkp(this));
      this.a(new bks(this.g().e));
   }

   public bbr g() {
      return (bbr)super.b();
   }

   public void a(bet var1, double var2, double var4, double var6, float var8, float var9) {
      boolean var10 = aF.cFR;
      if (var10 || !var1.controller.a(var1, this, var2, var4, var6, var9, this.canRenderName(var1))) {
         if (!var10) {
            Wrapper.getInstance().getActiveModProfile().passEvent(new fF(var1.getBadlionEntity(), var2, var4, var6));
            ap.d(var1, var9);
            if (!this.i) {
               db.getInstance().getWrapper().getActiveModProfile().getLevelHead().a(var1.getBadlionEntity(), var9);
            }
         }

         double var11 = var1.P + (var1.s - var1.P) * var9;
         double var13 = var1.Q + (var1.t - var1.Q) * var9;
         double var15 = var1.R + (var1.u - var1.R) * var9;
         db.getInstance().getWrapper().getActiveModProfile().getTeamMarker().a(var1.aK(), var11, var13, var15);
         if (!var1.cc() || this.b.c == var1) {
            double var17 = var4;
            if (var1.av() && !(var1 instanceof bew)) {
               var17 = var4 - 0.125;
            }

            this.d(var1);
            if (!aF.cFR) {
               bfl.l();
               bfl.a(770, 771, 1, 0);
            }

            int var19 = aF.cFW.cBs;
            LH.f(var1.aK());
            super.a(var1, var2, var17, var6, var8, var9);
            this.preventStackPositionCrash(var19);
            if (!aF.cFR) {
               bfl.k();
            }

            LH.f(null);
         }
      }
   }

   private void preventStackPositionCrash(int var1) {
      if (var1 != aF.cFW.cBs) {
         while (var1 < aF.cFW.cBs) {
            aF.glPopMatrix();
         }

         if (!sentNotification) {
            LOGGER.error("GLManager Stack Position is not correct {} {} manually popping, Hypixel Data: {}", var1, aF.cFW.cBs, db.iS.bEb());
            sentNotification = true;
            db.getInstance()
               .fJ()
               .a(
                  new aHI()
                     .a(aHH.a.ERROR)
                     .lM(LC.b("Advanced FPS Boost"))
                     .lN(LC.b("An error occurred rendering with Advanced FPS Boost, please submit a bug report!"))
                     .aC(10000L)
                     .byS()
               );
         }
      }
   }

   private void d(bet var1) {
      bbr var2 = this.g();
      if (var1.v()) {
         var2.a(false);
         var2.e.j = true;
         var2.f.j = true;
      } else {
         zx var3 = var1.bi.h();
         var2.a(true);
         var2.f.j = var1.a(wo.g);
         var2.v.j = var1.a(wo.b);
         var2.c.j = var1.a(wo.e);
         var2.d.j = var1.a(wo.f);
         var2.a.j = var1.a(wo.c);
         var2.b.j = var1.a(wo.d);
         var2.l = 0;
         var2.o = false;
         var2.n = var1.av();
         if (var3 == null) {
            var2.m = 0;
         } else {
            var2.m = 1;
            if (var1.bR() > 0) {
               aba var4 = var3.m();
               if (var4 == aba.d) {
                  var2.m = 3;
               } else if (var4 == aba.e) {
                  var2.o = true;
               }
            }
         }
      }

      if (o.cl == null) {
         aPJ.a(var2, false);
      }
   }

   public boolean canRenderName(bet var1, boolean var2) {
      if ((db.getInstance().getWrapper().getActiveModProfile().getNameTags().awE() || var2) && var1 == ave.A().h && !var1.f(var1)) {
         Wr var3 = db.minecraft.US();
         return var3 == null || !var3.afJ().isInventoryType();
      } else {
         return super.a(var1);
      }
   }

   public boolean canRenderName(bet var1) {
      return this.canRenderName(var1, false);
   }

   protected jy a(bet var1) {
      return var1.i();
   }

   @Override
   public void C_() {
      bfl.b(0.0F, 0.1875F, 0.0F);
   }

   protected void a(bet var1, float var2) {
      float var3 = 0.9375F;
      bfl.a(var3, var3, var3);
   }

   protected void a(bet var1, double var2, double var4, double var6, String var8, float var9, double var10) {
      if (agf.shouldRenderNameTags()) {
         if (var10 < 100.0) {
            auo var12 = var1.cp();
            auk var13 = var12.a(2);
            if (var13 != null) {
               aum var14 = var12.c(var1.e_(), var13);
               db.kG.do(true);
               this.a(var1, var14.c() + " " + var13.d(), var2, var4, var6, 64);
               db.kG.do(false);
               var4 += this.c().a * 1.15F * var9;
            }
         }

         super.a(var1, var2, var4, var6, var8, var9, var10);
      }
   }

   public void b(bet var1) {
      float var2 = 1.0F;
      bfl.c(var2, var2, var2);
      bbr var3 = this.g();
      this.d(var1);
      if (!aF.cFR) {
         bfl.l();
      }

      var3.p = 0.0F;
      var3.n = false;
      var3.q = false;
      var3.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, var1);
      var3.a();
      bfl.k();
      if (abL.g(var1.getBadlionEntity())) {
         aPJ.a(var3, true);
         db.getInstance().fc().b(this.a, 655360, 0);
      }

      net.badlion.clientcommon.hooks.a.a(var1.getBadlionEntity(), aDh.a.RIGHT);
   }

   public void c(bet var1) {
      float var2 = 1.0F;
      bfl.c(var2, var2, var2);
      bbr var3 = this.g();
      this.d(var1);
      if (!aF.cFR) {
         bfl.l();
      }

      var3.n = false;
      var3.p = 0.0F;
      var3.a(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F, var1);
      var3.b();
      bfl.k();
      if (abL.g(var1.getBadlionEntity())) {
         aPJ.a(var3, true);
         db.getInstance().fc().c(this.a, 655360, 0);
      }

      net.badlion.clientcommon.hooks.a.a(var1.getBadlionEntity(), aDh.a.LEFT);
   }

   protected void a(bet var1, double var2, double var4, double var6) {
      if (var1.ai() && var1.bJ()) {
         super.a(var1, var2 + var1.by, var4 + var1.bZ, var6 + var1.bz);
      } else {
         super.a(var1, var2, var4, var6);
      }
   }

   protected void a(bet var1, float var2, float var3, float var4) {
      if (var1.ai() && var1.bJ()) {
         bfl.b(var1.ce(), 0.0F, 1.0F, 0.0F);
         bfl.b(this.b((bet)var1), 0.0F, 0.0F, 1.0F);
         bfl.b(270.0F, 0.0F, 1.0F, 0.0F);
      } else {
         super.a(var1, var2, var3, var4);
      }
   }

   public boolean shouldRender(bet var1, bia var2, double var3, double var5, double var7) {
      afR var9 = db.getInstance().fC();
      return var9.ayv() && var9.wr().w(var1.aK()) ? false : super.a(var1, var2, var3, var5, var7);
   }
}
