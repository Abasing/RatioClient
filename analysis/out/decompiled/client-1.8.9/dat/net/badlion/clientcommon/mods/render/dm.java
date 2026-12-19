package net.badlion.clientcommon.mods.render;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fI;
import net.badlion.a.fJ;
import net.badlion.a.fL;
import net.badlion.a.fM;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class dm extends bF {
   @aBP
   private dm.a formatType = dm.a.TEXT;
   @aBP
   private MutableBoolean showPrefix = new MutableBoolean(true);
   @aBP
   private MutableBoolean dynamicSizing = new MutableBoolean(false);
   private transient auh aUF;
   private transient gp bYX = new gp("Uptime");
   private transient MutableInt renderStringId = new MutableInt(-1);
   private transient long cfl = -1L;
   @aBP
   private boolean useNewSize = false;

   public dm() {
      super(LC.cW("Uptime"), LC.cW("Display the time you have been connected to a server/world"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(100, 100);
      this.h(new net.badlion.a.b(net.badlion.a.l.BOTTOM_RIGHT, 0.5F, 0.8888889F, 130.0F, 30.0F, 1920, 1080));
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.bC(150, 1);
      this.ccW = false;
      this.ccY = true;
      this.ccZ = true;
      this.aUF = new auh(this);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_DISCONNECT);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_DISCONNECT);
      this.customModText.b(this);
      auf.registerCallback(this, auf.UPTIME, new net.badlion.clientcommon.mods.render.dn(this));
      if (this.customModText.bic() != null) {
         this.customModText.bic().clear();
      }

      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (var1) {
         this.useNewSize = true;
      }

      if (this.useNewSize) {
         this.defaultBox.setSize(130.0F, this.defaultBox.getHeight());
      } else {
         this.defaultBox.setSize(150.0F, this.defaultBox.getHeight());
      }

      super.init();
      this.customModText.bhM().d(LC.b("Uptime:") + " ", this.graphicModeSettings.ji().bBe()).a(auf.UPTIME, this.graphicModeSettings.ji().bBe());
   }

   @Override
   public void reset() {
      this.bYX = new gp("Uptime");
      this.customModText.bhU();
      this.formatType = dm.a.TEXT;
      this.showPrefix.setValue(true);
      this.dynamicSizing.setValue(false);
      this.useNewSize = true;
      this.defaultBox.setSize(130.0F, this.defaultBox.getHeight());
      super.reset();
      this.refreshSettingsPage();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && var1 instanceof fC) {
         this.customModText.bhQ();
      }

      if (var1 instanceof fJ || var1 instanceof fM) {
         this.cfl = System.currentTimeMillis();
      } else if (var1 instanceof fI || var1 instanceof fL) {
         this.cfl = -1L;
      }

      if (this.isEnabled()) {
         super.onEvent(var1);
      }
   }

   public String bfX() {
      if (this.cfl == -1L) {
         return "";
      } else {
         long var1 = System.currentTimeMillis() - this.cfl;
         long var3 = var1 / 1000L % 60L;
         long var5 = var1 / 60000L % 60L;
         long var7 = var1 / 3600000L % 24L;
         String var9;
         if (this.formatType == dm.a.DIGITAL) {
            var9 = String.format(Locale.ROOT, "%02d:%02d:%02d", var7, var5, var3);
         } else {
            StringBuilder var10 = new StringBuilder();
            if (var7 > 0L) {
               var10.append(var7).append("h");
            }

            if (var5 > 0L) {
               if (var7 > 0L) {
                  var10.append(" ");
               }

               var10.append(var5).append("m");
            }

            if (var3 > 0L) {
               if (var5 > 0L) {
                  var10.append(" ");
               }

               var10.append(var3).append("s");
            }

            var9 = var10.toString();
         }

         return var9;
      }
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         if (net.badlion.a.db.minecraft.kA() != null && this.cfl == -1L) {
            this.cfl = System.currentTimeMillis();
         }

         switch (this.ccT) {
            case TEXT:
               String var7 = this.bfX();
               this.bYX.setValue(var7);
               this.a(this.ccN, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               boolean var2 = net.badlion.a.db.getInstance().fD().isOpen();
               boolean var3 = !this.graphicModeSettings.iG().isFalse() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var3);
                  this.customModText.a(this.aUF, var1);
               } else {
                  String var4 = LC.b("Uptime") + (this.graphicModeSettings.jk().isTrue() ? ":" : "");
                  String var5;
                  if (var2) {
                     var5 = LC.b("Uptime");
                  } else if (this.showPrefix.isTrue()) {
                     var5 = var4 + " " + this.bfX();
                  } else {
                     var5 = this.bfX();
                  }

                  int var6 = this.dynamicSizing.isFalse() ? (this.formatType == dm.a.TEXT ? 210 : 170) : net.badlion.a.db.minecraft.UO().cq(var5) * 2 + 15;
                  if (var2) {
                     var6 = this.ayg();
                  } else if (this.bfE()) {
                     var6 += 10;
                  }

                  this.c((int)(var6 * (this.getScaleY() / this.getScaleX())), this.ayf(), var3);
                  this.aUF.c(0.0F, 0.0F, var6, this.ayf(), this.graphicModeSettings.jg());
                  this.a(
                     this.graphicModeSettings.iG().isTrue() ? -1 : 0,
                     0,
                     (int)(var6 * this.getScaleX()),
                     this.getHeight(),
                     new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, var5)}
                  );
               }

               this.fe(var3);
         }
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      YQ var4 = var3.a(YJ.GENERAL);
      var4.a(new Ze<>(LC.b("Format"), this.formatType, dm.a.values(), new do(this)));
      if (this.selectedRenderMode == null || this.selectedRenderMode == gb.GRAPHICS) {
         var4.a(new Zh(LC.b("Prefix"), this.showPrefix));
      }

      super.a(var3, var2, true);
      if (this.selectedRenderMode == null || this.selectedRenderMode == gb.GRAPHICS) {
         var3.a(YJ.ADVANCED)
            .a(
               new Zh(
                  LC.b("Dynamic Sizing"), LC.b("Changes the width of the rendered box based on the text length, to leave no extra gaps."), this.dynamicSizing
               )
            );
      }

      return var3.r(this);
   }

   public static enum a {
      DIGITAL,
      TEXT;
   }
}
