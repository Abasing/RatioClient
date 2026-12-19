import com.google.common.collect.Lists;
import java.util.List;

public class azl extends awd {
   private final azh u;
   private final List<azk> v = Lists.newArrayList();
   private final List<azj> w = Lists.newArrayList();
   private final awd.a x = new azi();
   private int y = -1;

   public azl(azh var1, ave var2, int var3, int var4, int var5, int var6, int var7) {
      super(snowman, snowman, snowman, snowman, snowman, snowman);
      this.u = snowman;
   }

   @Override
   public awd.a b(int var1) {
      if (snowman < this.v.size()) {
         return this.v.get(snowman);
      } else {
         snowman -= this.v.size();
         return snowman == 0 ? this.x : this.w.get(--snowman);
      }
   }

   @Override
   protected int b() {
      return this.v.size() + 1 + this.w.size();
   }

   public void c(int var1) {
      this.y = snowman;
   }

   @Override
   protected boolean a(int var1) {
      return snowman == this.y;
   }

   public int e() {
      return this.y;
   }

   public void a(bdf var1) {
      this.v.clear();

      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         this.v.add(new azk(this.u, snowman.a(snowman)));
      }
   }

   public void a(List<bpq.a> var1) {
      this.w.clear();

      for (bpq.a snowman : snowman) {
         this.w.add(new azj(this.u, snowman));
      }
   }

   @Override
   protected int d() {
      return super.d() + 30;
   }

   @Override
   public int c() {
      return super.c() + 85;
   }
}
