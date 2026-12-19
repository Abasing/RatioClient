package mc;
import java.util.concurrent.Callable;

class dn$2 implements Callable<String> {
   dn$2(dn var1, int var2) {
      this.this$0 = var1;
      this.val$expectedType = var2;
   }

   public String a() {
      return eb.a[this.val$expectedType];
   }
}
