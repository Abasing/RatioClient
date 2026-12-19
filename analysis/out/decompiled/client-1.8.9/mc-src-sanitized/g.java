import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import org.apache.logging.log4j.Logger;

public class g {
   public static g.a a() {
      String snowman = System.getProperty("os.name").toLowerCase();
      if (snowman.contains("win")) {
         return g.a.c;
      } else if (snowman.contains("mac")) {
         return g.a.d;
      } else if (snowman.contains("solaris")) {
         return g.a.b;
      } else if (snowman.contains("sunos")) {
         return g.a.b;
      } else if (snowman.contains("linux")) {
         return g.a.a;
      } else {
         return snowman.contains("unix") ? g.a.a : g.a.e;
      }
   }

   public static <V> V a(FutureTask<V> var0, Logger var1) {
      try {
         snowman.run();
         return snowman.get();
      } catch (ExecutionException var3) {
         snowman.fatal("Error executing task", var3);
      } catch (InterruptedException var4) {
         snowman.fatal("Error executing task", var4);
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
