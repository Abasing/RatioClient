import java.net.IDN;
import java.util.Hashtable;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;

public class bdd {
   private final String a;
   private final int b;

   private bdd(String var1, int var2) {
      this.a = ☃;
      this.b = ☃;
   }

   public String a() {
      return IDN.toASCII(this.a);
   }

   public int b() {
      return this.b;
   }

   public static bdd a(String var0) {
      if (☃ == null) {
         return null;
      } else {
         String[] ☃ = ☃.split(":");
         if (☃.startsWith("[")) {
            int ☃x = ☃.indexOf("]");
            if (☃x > 0) {
               String ☃xx = ☃.substring(1, ☃x);
               String ☃xxx = ☃.substring(☃x + 1).trim();
               if (☃xxx.startsWith(":") && ☃xxx.length() > 0) {
                  ☃xxx = ☃xxx.substring(1);
                  ☃ = new String[]{☃xx, ☃xxx};
               } else {
                  ☃ = new String[]{☃xx};
               }
            }
         }

         if (☃.length > 2) {
            ☃ = new String[]{☃};
         }

         String ☃x = ☃[0];
         int ☃xx = ☃.length > 1 ? a(☃[1], 25565) : 25565;
         if (☃xx == 25565) {
            String[] ☃xxx = b(☃x);
            ☃x = ☃xxx[0];
            ☃xx = a(☃xxx[1], 25565);
         }

         return new bdd(☃x, ☃xx);
      }
   }

   private static String[] b(String var0) {
      try {
         String ☃ = "com.sun.jndi.dns.DnsContextFactory";
         Class.forName("com.sun.jndi.dns.DnsContextFactory");
         Hashtable ☃x = new Hashtable();
         ☃x.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
         ☃x.put("java.naming.provider.url", "dns:");
         ☃x.put("com.sun.jndi.dns.timeout.retries", "1");
         DirContext ☃xx = new InitialDirContext(☃x);
         Attributes ☃xxx = ☃xx.getAttributes("_minecraft._tcp." + ☃, new String[]{"SRV"});
         String[] ☃xxxx = ☃xxx.get("srv").get().toString().split(" ", 4);
         return new String[]{☃xxxx[3], ☃xxxx[2]};
      } catch (Throwable var6) {
         return new String[]{☃, Integer.toString(25565)};
      }
   }

   private static int a(String var0, int var1) {
      try {
         return Integer.parseInt(☃.trim());
      } catch (Exception var3) {
         return ☃;
      }
   }
}
