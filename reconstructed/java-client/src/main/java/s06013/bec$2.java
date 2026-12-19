package mc;
import java.util.concurrent.Callable;

class bec$2 implements Callable<String> {
   bec$2(bec var1, int var2) {
      this.this$0 = var1;
      this.val$i = var2;
   }

   public String a() {
      return this.val$i == 0
         ? "MISC_TEXTURE"
         : (this.val$i == 1 ? "TERRAIN_TEXTURE" : (this.val$i == 3 ? "ENTITY_PARTICLE_TEXTURE" : "Unknown - " + this.val$i));
   }
}
