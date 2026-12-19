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
      if (☃ != null && !☃.startsWith("0.0.0.0") && !☃.isEmpty()) {
         RealmsServerAddress ☃ = RealmsServerAddress.parseString(☃);
         final ek ☃x = ek.a(InetAddress.getByName(☃.getHost()), ☃.getPort(), false);
         this.connections.add(☃x);
         ☃x.a(new jp() {
            private boolean e = false;

            @Override
            public void a(jr var1x) {
               js ☃xx = ☃.a();
               if (☃xx.b() != null) {
                  ☃.nrOfPlayers = String.valueOf(☃xx.b().b());
                  if (ArrayUtils.isNotEmpty(☃xx.b().c())) {
                     StringBuilder ☃x = new StringBuilder();

                     for (GameProfile ☃xx : ☃xx.b().c()) {
                        if (☃x.length() > 0) {
                           ☃x.append("\n");
                        }

                        ☃x.append(☃xx.getName());
                     }

                     if (☃xx.b().c().length < ☃xx.b().b()) {
                        if (☃x.length() > 0) {
                           ☃x.append("\n");
                        }

                        ☃x.append("... and ").append(☃xx.b().b() - ☃xx.b().c().length).append(" more ...");
                     }

                     ☃.playerList = ☃x.toString();
                  }
               } else {
                  ☃.playerList = "";
               }

               ☃.a(new ju(Realms.currentTimeMillis()));
               this.e = true;
            }

            @Override
            public void a(jq var1x) {
               ☃.a(new fa("Finished"));
            }

            @Override
            public void a(eu var1x) {
               if (!this.e) {
                  RealmsServerStatusPinger.LOGGER.error("Can't ping " + ☃ + ": " + ☃.c());
               }
            }
         });

         try {
            ☃x.a(new jc(RealmsSharedConstants.NETWORK_PROTOCOL_VERSION, ☃.getHost(), ☃.getPort(), el.c));
            ☃x.a(new jv());
         } catch (Throwable var6) {
            LOGGER.error(var6);
         }
      }
   }

   public void tick() {
      synchronized (this.connections) {
         Iterator<ek> ☃ = this.connections.iterator();

         while (☃.hasNext()) {
            ek ☃x = ☃.next();
            if (☃x.g()) {
               ☃x.a();
            } else {
               ☃.remove();
               ☃x.l();
            }
         }
      }
   }

   public void removeAll() {
      synchronized (this.connections) {
         Iterator<ek> ☃ = this.connections.iterator();

         while (☃.hasNext()) {
            ek ☃x = ☃.next();
            if (☃x.g()) {
               ☃.remove();
               ☃x.a(new fa("Cancelled"));
            }
         }
      }
   }
}
