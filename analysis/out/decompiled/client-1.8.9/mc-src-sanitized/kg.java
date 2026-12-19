import java.io.OutputStream;
import java.io.PrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kg extends PrintStream {
   private static final Logger a = LogManager.getLogger();
   private final String b;

   public kg(String var1, OutputStream var2) {
      super(snowman);
      this.b = snowman;
   }

   @Override
   public void println(String var1) {
      this.a(snowman);
   }

   @Override
   public void println(Object var1) {
      this.a(String.valueOf(snowman));
   }

   private void a(String var1) {
      StackTraceElement[] snowman = Thread.currentThread().getStackTrace();
      StackTraceElement snowmanx = snowman[Math.min(3, snowman.length)];
      a.info("[{}]@.({}:{}): {}", new Object[]{this.b, snowmanx.getFileName(), snowmanx.getLineNumber(), snowman});
   }
}
