import java.util.List;

public class yx extends zw {
   public yx() {
      this.a(true);
      this.d(0);
      this.a(yz.l);
   }

   @Override
   public String e_(zx var1) {
      return snowman.i() == 1 ? "item.charcoal" : "item.coal";
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      snowman.add(new zx(snowman, 1, 0));
      snowman.add(new zx(snowman, 1, 1));
   }
}
