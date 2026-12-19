package net.minecraft.realms;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RealmsServerStatusPinger {
   private static final Logger LOGGER = LogManager.getLogger();
   private final List<ek> connections = Collections.synchronizedList(Lists.newArrayList());

   public void pingServer(final String var1, final RealmsServerPing var2) throws UnknownHostException {
      if (snowman != null && !snowman.startsWith("0.0.0.0") && !snowman.isEmpty()) {
         RealmsServerAddress snowman = RealmsServerAddress.parseString(snowman);
         final ek snowmanx = ek.a(InetAddress.getByName(snowman.getHost()), snowman.getPort(), false);
         this.connections.add(snowmanx);
         snowmanx.a(new jp() {
            private boolean e = false;

            @Override
            public void a(jr var1x) {
               js snowmanxx = snowman.a();
               if (snowmanxx.b() != null) {
                  snowman.nrOfPlayers = String.valueOf(snowmanxx.b().b());
                  if (ArrayUtils.isNotEmpty(snowmanxx.b().c())) {
                     StringBuilder snowmanx = new StringBuilder();

                     for (GameProfile snowmanxx : snowmanxx.b().c()) {
                        if (snowmanx.length() > 0) {
                           snowmanx.append("\n");
                        }

                        snowmanx.append(snowmanxx.getName());
                     }

                     if (snowmanxx.b().c().length < snowmanxx.b().b()) {
                        if (snowmanx.length() > 0) {
                           snowmanx.append("\n");
                        }

                        snowmanx.append("... and ").append(snowmanxx.b().b() - snowmanxx.b().c().length).append(" more ...");
                     }

                     snowman.playerList = snowmanx.toString();
                  }
               } else {
                  snowman.playerList = "";
               }

               snowman.a(new ju(Realms.currentTimeMillis()));
               this.e = true;
            }

            @Override
            public void a(jq var1x) {
               snowman.a(new fa("Finished"));
            }

            @Override
            public void a(eu var1x) {
               if (!this.e) {
                  RealmsServerStatusPinger.LOGGER.error("Can't ping " + snowman + ": " + snowman.c());
               }
            }
         });

         try {
            snowmanx.a(new jc(RealmsSharedConstants.NETWORK_PROTOCOL_VERSION, snowman.getHost(), snowman.getPort(), el.c));
            snowmanx.a(new jv());
         } catch (Throwable var6) {
            LOGGER.error(var6);
         }
      }
   }

   public void tick() {
      synchronized (this.connections) {
         Iterator<ek> snowman = this.connections.iterator();

         while (snowman.hasNext()) {
            ek snowmanx = snowman.next();
            if (snowmanx.g()) {
               snowmanx.a();
            } else {
               snowman.remove();
               snowmanx.l();
            }
         }
      }
   }

   public void removeAll() {
      synchronized (this.connections) {
         Iterator<ek> snowman = this.connections.iterator();

         while (snowman.hasNext()) {
            ek snowmanx = snowman.next();
            if (snowmanx.g()) {
               snowman.remove();
               snowmanx.a(new fa("Cancelled"));
            }
         }
      }
   }
}
