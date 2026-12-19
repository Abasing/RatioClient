package mc;
import java.util.concurrent.Callable;

class pk$1 implements Callable<String> {
   pk$1(pk var1) {
      this.this$0 = var1;
   }

   public String a() {
      return pm.b(this.this$0) + " (" + this.this$0.getClass().getCanonicalName() + ")";
   }
}
