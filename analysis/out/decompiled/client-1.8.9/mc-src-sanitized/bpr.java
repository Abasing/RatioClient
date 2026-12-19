import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpr extends Thread {
   private static final AtomicInteger a = new AtomicInteger(0);
   private static final Logger b = LogManager.getLogger();
   private final String c;
   private final DatagramSocket d;
   private boolean e = true;
   private final String f;

   public bpr(String var1, String var2) throws IOException {
      super("LanServerPinger #" + a.incrementAndGet());
      this.c = snowman;
      this.f = snowman;
      this.setDaemon(true);
      this.d = new DatagramSocket();
   }

   @Override
   public void run() {
      String snowman = a(this.c, this.f);
      byte[] snowmanx = snowman.getBytes();

      while (!this.isInterrupted() && this.e) {
         try {
            InetAddress snowmanxx = InetAddress.getByName("224.0.2.60");
            DatagramPacket snowmanxxx = new DatagramPacket(snowmanx, snowmanx.length, snowmanxx, 4445);
            this.d.send(snowmanxxx);
         } catch (IOException var6) {
            b.warn("LanServerPinger: " + var6.getMessage());
            break;
         }

         try {
            sleep(1500L);
         } catch (InterruptedException var5) {
         }
      }
   }

   @Override
   public void interrupt() {
      super.interrupt();
      this.e = false;
   }

   public static String a(String var0, String var1) {
      return "[MOTD]" + snowman + "[/MOTD][AD]" + snowman + "[/AD]";
   }

   public static String a(String var0) {
      int snowman = snowman.indexOf("[MOTD]");
      if (snowman < 0) {
         return "missing no";
      } else {
         int snowmanx = snowman.indexOf("[/MOTD]", snowman + "[MOTD]".length());
         return snowmanx < snowman ? "missing no" : snowman.substring(snowman + "[MOTD]".length(), snowmanx);
      }
   }

   public static String b(String var0) {
      int snowman = snowman.indexOf("[/MOTD]");
      if (snowman < 0) {
         return null;
      } else {
         int snowmanx = snowman.indexOf("[/MOTD]", snowman + "[/MOTD]".length());
         if (snowmanx >= 0) {
            return null;
         } else {
            int snowmanxx = snowman.indexOf("[AD]", snowman + "[/MOTD]".length());
            if (snowmanxx < 0) {
               return null;
            } else {
               int snowmanxxx = snowman.indexOf("[/AD]", snowmanxx + "[AD]".length());
               return snowmanxxx < snowmanxx ? null : snowman.substring(snowmanxx + "[AD]".length(), snowmanxxx);
            }
         }
      }
   }
}
