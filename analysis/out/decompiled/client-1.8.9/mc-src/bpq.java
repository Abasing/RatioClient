import com.google.common.collect.Lists;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bpq {
   private static final AtomicInteger a = new AtomicInteger(0);
   private static final Logger b = LogManager.getLogger();

   public static class a {
      private String a;
      private String b;
      private long c;

      public a(String var1, String var2) {
         this.a = ☃;
         this.b = ☃;
         this.c = ave.J();
      }

      public String a() {
         return this.a;
      }

      public String b() {
         return this.b;
      }

      public void c() {
         this.c = ave.J();
      }
   }

   public static class b extends Thread {
      private final bpq.c a;
      private final InetAddress b;
      private final MulticastSocket c;

      public b(bpq.c var1) throws IOException {
         super("LanServerDetector #" + bpq.a.incrementAndGet());
         this.a = ☃;
         this.setDaemon(true);
         this.c = new MulticastSocket(4445);
         this.b = InetAddress.getByName("224.0.2.60");
         this.c.setSoTimeout(5000);
         this.c.joinGroup(this.b);
      }

      @Override
      public void run() {
         byte[] ☃ = new byte[1024];

         while (!this.isInterrupted()) {
            DatagramPacket ☃x = new DatagramPacket(☃, ☃.length);

            try {
               this.c.receive(☃x);
            } catch (SocketTimeoutException var5) {
               continue;
            } catch (IOException var6) {
               bpq.b.error("Couldn't ping server", var6);
               break;
            }

            String ☃xx = new String(☃x.getData(), ☃x.getOffset(), ☃x.getLength());
            bpq.b.debug(☃x.getAddress() + ": " + ☃xx);
            this.a.a(☃xx, ☃x.getAddress());
         }

         try {
            this.c.leaveGroup(this.b);
         } catch (IOException var4) {
         }

         this.c.close();
      }
   }

   public static class c {
      private List<bpq.a> b = Lists.newArrayList();
      boolean a;

      public synchronized boolean a() {
         return this.a;
      }

      public synchronized void b() {
         this.a = false;
      }

      public synchronized List<bpq.a> c() {
         return Collections.unmodifiableList(this.b);
      }

      public synchronized void a(String var1, InetAddress var2) {
         String ☃ = bpr.a(☃);
         String ☃x = bpr.b(☃);
         if (☃x != null) {
            ☃x = ☃.getHostAddress() + ":" + ☃x;
            boolean ☃xx = false;

            for (bpq.a ☃xxx : this.b) {
               if (☃xxx.b().equals(☃x)) {
                  ☃xxx.c();
                  ☃xx = true;
                  break;
               }
            }

            if (!☃xx) {
               this.b.add(new bpq.a(☃, ☃x));
               this.a = true;
            }
         }
      }
   }
}
