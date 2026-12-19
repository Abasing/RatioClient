package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dn {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.dn.class);
   private static final long mj = 15000L;
   private static final Executor mk = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Analytics Manager").build());
   private long ml = 0L;
   private boolean init = true;
   private dm glData;
   private int mm = 0;
   private boolean mn = false;
   private final dw mo = new dw();

   public void tick() {
      try {
         if (this.init) {
            this.init = false;
            this.glData = db.getInstance().getWrapper().getGlData();
            String var1 = db.iQ.toJson(this.glData);
            LOGGER.info("GL Debug:");
            LOGGER.info(var1);
         }

         if (db.getInstance().eY().bsc() == null) {
            return;
         }

         long var5 = System.currentTimeMillis();
         if (var5 >= this.ml + 15000L) {
            this.ml = System.currentTimeMillis();
            this.q(this.mm % 4 == 0 && !dt.mt);
            this.mm++;
            this.mn = false;
         }

         if (var5 >= this.ml + 15000L - 1000L && this.mm % 4 == 0 && db.minecraft.kA() != null && !this.mn) {
            if (!dt.isEnabled()) {
               dt.a(true, 1000L, true, false);
            }

            this.mn = true;
         }
      } catch (UnsatisfiedLinkError var3) {
      } catch (Throwable var4) {
         LOGGER.warn("Failed to send analytics : " + var4.getMessage(), var4);
      }
   }

   private void q(boolean var1) {
      dl var2 = this.r(var1);
      if (this.glData != null) {
         var2.a(this.glData);
      }

      mk.execute(() -> {
         var2.c(this.mo.gw());
         String var2x = db.iR.toJson(var2);
         db.getInstance().getWrapper().sendClientAnalytics(var2x);
      });
   }

   private dl r(boolean var1) {
      dp var2 = new dp(db.minecraft.Vi());
      dr var3 = new dr(var1);
      do var4 = new do();
      dq var5 = new dq();
      return new dl(var2, var3, var4, var5);
   }

   public dw gj() {
      return this.mo;
   }
}
