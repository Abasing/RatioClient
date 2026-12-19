import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.apache.logging.log4j.Logger;

public class g {
   public static g.a a() {
      String ☃ = System.getProperty("os.name").toLowerCase();
      if (☃.contains("win")) {
         return g.a.c;
      } else if (☃.contains("mac")) {
         return g.a.d;
      } else if (☃.contains("solaris")) {
         return g.a.b;
      } else if (☃.contains("sunos")) {
         return g.a.b;
      } else if (☃.contains("linux")) {
         return g.a.a;
      } else {
         return ☃.contains("unix") ? g.a.a : g.a.e;
      }
   }

   public static <V> V a(FutureTask<V> var0, Logger var1) {
      try {
         ☃.run();
         return ☃.get();
      } catch (ExecutionException var3) {
         ☃.fatal("Error executing task", var3);
      } catch (InterruptedException var4) {
         ☃.fatal("Error executing task", var4);
      }

      return null;
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;
   }
}
