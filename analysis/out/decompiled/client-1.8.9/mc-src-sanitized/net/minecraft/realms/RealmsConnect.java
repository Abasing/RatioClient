package net.minecraft.realms;

import java.net.InetAddress;
import java.net.UnknownHostException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RealmsConnect {
   private static final Logger LOGGER = LogManager.getLogger();
   private final RealmsScreen onlineScreen;
   private volatile boolean aborted = false;
   private ek connection;

   public RealmsConnect(RealmsScreen var1) {
      this.onlineScreen = snowman;
   }

   public void connect(final String var1, final int var2) {
      Realms.setConnectedToRealms(true);
      (new Thread("Realms-connect-task") {
            @Override
            public void run() {
               InetAddress snowman = null;

               try {
                  snowman = InetAddress.getByName(snowman);
                  if (RealmsConnect.this.aborted) {
                     return;
                  }

                  RealmsConnect.this.connection = ek.a(snowman, snowman, ave.A().t.f());
                  if (RealmsConnect.this.aborted) {
                     return;
                  }

                  RealmsConnect.this.connection.a(new bcx(RealmsConnect.this.connection, ave.A(), RealmsConnect.this.onlineScreen.getProxy()));
                  if (RealmsConnect.this.aborted) {
                     return;
                  }

                  RealmsConnect.this.connection.a(new jc(47, snowman, snowman, el.d));
                  if (RealmsConnect.this.aborted) {
                     return;
                  }

                  RealmsConnect.this.connection.a(new jl(ave.A().L().e()));
               } catch (UnknownHostException var5) {
                  Realms.clearResourcePack();
                  if (RealmsConnect.this.aborted) {
                     return;
                  }

                  RealmsConnect.LOGGER.error("Couldn't connect to world", var5);
                  ave.A().R().f();
                  Realms.setScreen(
                     new DisconnectedRealmsScreen(
                        RealmsConnect.this.onlineScreen, "connect.failed", new fb("disconnect.genericReason", "Unknown host '" + snowman + "'")
                     )
                  );
               } catch (Exception var6) {
                  Realms.clearResourcePack();
                  if (RealmsConnect.this.aborted) {
                     return;
                  }

                  RealmsConnect.LOGGER.error("Couldn't connect to world", var6);
                  String snowmanx = var6.toString();
                  if (snowman != null) {
                     String snowmanxx = snowman.toString() + ":" + snowman;
                     snowmanx = snowmanx.replaceAll(snowmanxx, "");
                  }

                  Realms.setScreen(new DisconnectedRealmsScreen(RealmsConnect.this.onlineScreen, "connect.failed", new fb("disconnect.genericReason", snowmanx)));
               }
            }
         })
         .start();
   }

   public void abort() {
      this.aborted = true;
   }

   public void tick() {
      if (this.connection != null) {
         if (this.connection.g()) {
            this.connection.a();
         } else {
            this.connection.l();
         }
      }
   }
}
