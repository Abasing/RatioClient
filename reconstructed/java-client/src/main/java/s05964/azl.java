package mc;
import mc.awd.a;
import com.google.common.collect.Lists;
import java.util.List;

public class azl extends awd {
   private final azh u;
   private final List<azk> v = Lists.newArrayList();
   private final List<azj> w = Lists.newArrayList();
   private final a x = new azi();
   private int y = -1;

   public azl(azh var1, ave var2, int var3, int var4, int var5, int var6, int var7) {
      super(var2, var3, var4, var5, var6, var7);
      this.u = var1;
   }

   public a b(int var1) {
      if (var1 < this.v.size()) {
         return this.v.get(var1);
      } else {
         var1 -= this.v.size();
         return var1 == 0 ? this.x : this.w.get(--var1);
      }
   }

   protected int b() {
      return this.v.size() + 1 + this.w.size();
   }

   public void c(int var1) {
      this.y = var1;
   }

   protected boolean a(int var1) {
      return var1 == this.y;
   }

   public int e() {
      return this.y;
   }

   public void a(bdf var1) {
      this.v.clear();

      for (int var2 = 0; var2 < var1.c(); var2++) {
         this.v.add(new azk(this.u, var1.a(var2)));
      }
   }

   public void a(List<bpq.a> var1) {
      this.w.clear();

      for (bpq.a var3 : var1) {
         this.w.add(new azj(this.u, var3));
      }
   }

   protected int d() {
      return super.d() + 30;
   }

   public int c() {
      return super.c() + 85;
   }
}
