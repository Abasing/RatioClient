package mc;
import java.util.concurrent.Callable;
import org.lwjgl.Sys;

class ave$15 implements Callable<String> {
   ave$15(ave var1) {
      this.this$0 = var1;
   }

   public String a() {
      return Sys.getVersion();
   }
}
