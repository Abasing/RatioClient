package mc;
import java.util.concurrent.Callable;

class amy$3 implements Callable<String> {
   amy$3(amy var1, int var2, int var3, int var4) {
      this.this$0 = var1;
      this.val$x = var2;
      this.val$y = var3;
      this.val$z = var4;
   }

   public String a() {
      return c.a(new cj(this.val$x, this.val$y, this.val$z));
   }
}
