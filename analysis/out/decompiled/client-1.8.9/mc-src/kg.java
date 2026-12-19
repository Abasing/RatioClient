import java.io.OutputStream;
import java.io.PrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kg extends PrintStream {
   private static final Logger a = LogManager.getLogger();
   private final String b;

   public kg(String var1, OutputStream var2) {
      super(☃);
      this.b = ☃;
   }

   @Override
   public void println(String var1) {
      this.a(☃);
   }

   @Override
   public void println(Object var1) {
      this.a(String.valueOf(☃));
   }

   private void a(String var1) {
      StackTraceElement[] ☃ = Thread.currentThread().getStackTrace();
      StackTraceElement ☃x = ☃[Math.min(3, ☃.length)];
      a.info("[{}]@.({}:{}): {}", new Object[]{this.b, ☃x.getFileName(), ☃x.getLineNumber(), ☃});
   }
}
