package mc;
import java.util.concurrent.Callable;

class bmj$1 implements Callable<String> {
   bmj$1(bmj var1, bmk var2) {
      this.this$0 = var1;
      this.val$finalTextureObj = var2;
   }

   public String a() {
      return this.val$finalTextureObj.getClass().getName();
   }
}
