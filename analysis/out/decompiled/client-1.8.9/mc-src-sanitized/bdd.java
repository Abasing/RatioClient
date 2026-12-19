import java.net.IDN;
import java.util.Hashtable;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

public class bdd {
   private final String a;
   private final int b;

   private bdd(String var1, int var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public String a() {
      return IDN.toASCII(this.a);
   }

   public int b() {
      return this.b;
   }

   public static bdd a(String var0) {
      if (snowman == null) {
         return null;
      } else {
         String[] snowman = snowman.split(":");
         if (snowman.startsWith("[")) {
            int snowmanx = snowman.indexOf("]");
            if (snowmanx > 0) {
               String snowmanxx = snowman.substring(1, snowmanx);
               String snowmanxxx = snowman.substring(snowmanx + 1).trim();
               if (snowmanxxx.startsWith(":") && snowmanxxx.length() > 0) {
                  snowmanxxx = snowmanxxx.substring(1);
                  snowman = new String[]{snowmanxx, snowmanxxx};
               } else {
                  snowman = new String[]{snowmanxx};
               }
            }
         }

         if (snowman.length > 2) {
            snowman = new String[]{snowman};
         }

         String snowmanx = snowman[0];
         int snowmanxx = snowman.length > 1 ? a(snowman[1], 25565) : 25565;
         if (snowmanxx == 25565) {
            String[] snowmanxxx = b(snowmanx);
            snowmanx = snowmanxxx[0];
            snowmanxx = a(snowmanxxx[1], 25565);
         }

         return new bdd(snowmanx, snowmanxx);
      }
   }

   private static String[] b(String var0) {
      try {
         String snowman = "com.sun.jndi.dns.DnsContextFactory";
         Class.forName("com.sun.jndi.dns.DnsContextFactory");
         Hashtable snowmanx = new Hashtable();
         snowmanx.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
         snowmanx.put("java.naming.provider.url", "dns:");
         snowmanx.put("com.sun.jndi.dns.timeout.retries", "1");
         DirContext snowmanxx = new InitialDirContext(snowmanx);
         Attributes snowmanxxx = snowmanxx.getAttributes("_minecraft._tcp." + snowman, new String[]{"SRV"});
         String[] snowmanxxxx = snowmanxxx.get("srv").get().toString().split(" ", 4);
         return new String[]{snowmanxxxx[3], snowmanxxxx[2]};
      } catch (Throwable var6) {
         return new String[]{snowman, Integer.toString(25565)};
      }
   }

   private static int a(String var0, int var1) {
      try {
         return Integer.parseInt(snowman.trim());
      } catch (Exception var3) {
         return snowman;
      }
   }
}
