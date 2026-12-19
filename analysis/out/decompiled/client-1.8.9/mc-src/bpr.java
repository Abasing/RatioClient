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
      this.c = ☃;
      this.f = ☃;
      this.setDaemon(true);
      this.d = new DatagramSocket();
   }

   @Override
   public void run() {
      String ☃ = a(this.c, this.f);
      byte[] ☃x = ☃.getBytes();

      while (!this.isInterrupted() && this.e) {
         try {
            InetAddress ☃xx = InetAddress.getByName("224.0.2.60");
            DatagramPacket ☃xxx = new DatagramPacket(☃x, ☃x.length, ☃xx, 4445);
            this.d.send(☃xxx);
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
      return "[MOTD]" + ☃ + "[/MOTD][AD]" + ☃ + "[/AD]";
   }

   public static String a(String var0) {
      int ☃ = ☃.indexOf("[MOTD]");
      if (☃ < 0) {
         return "missing no";
      } else {
         int ☃x = ☃.indexOf("[/MOTD]", ☃ + "[MOTD]".length());
         return ☃x < ☃ ? "missing no" : ☃.substring(☃ + "[MOTD]".length(), ☃x);
      }
   }

   public static String b(String var0) {
      int ☃ = ☃.indexOf("[/MOTD]");
      if (☃ < 0) {
         return null;
      } else {
         int ☃x = ☃.indexOf("[/MOTD]", ☃ + "[/MOTD]".length());
         if (☃x >= 0) {
            return null;
         } else {
            int ☃xx = ☃.indexOf("[AD]", ☃ + "[/MOTD]".length());
            if (☃xx < 0) {
               return null;
            } else {
               int ☃xxx = ☃.indexOf("[/AD]", ☃xx + "[AD]".length());
               return ☃xxx < ☃xx ? null : ☃.substring(☃xx + "[AD]".length(), ☃xxx);
            }
         }
      }
   }
}
