import com.google.common.collect.Multimap;
import java.util.Set;

public class za extends zw {
   private Set<afh> c;
   protected float a = 4.0F;
   private float d;
   protected zw.a b;

   protected za(float var1, zw.a var2, Set<afh> var3) {
      this.b = snowman;
      this.c = snowman;
      this.h = 1;
      this.d(snowman.a());
      this.a = snowman.b();
      this.d = snowman + snowman.c();
      this.a(yz.i);
   }

   @Override
   public float a(zx var1, afh var2) {
      return this.c.contains(snowman) ? this.a : 1.0F;
   }

   @Override
   public boolean a(zx var1, pr var2, pr var3) {
      snowman.a(2, snowman);
      return true;
   }

   @Override
   public boolean a(zx var1, adm var2, afh var3, cj var4, pr var5) {
      if (snowman.g(snowman, snowman) != 0.0) {
         snowman.a(1, snowman);
      }

      return true;
   }

   @Override
   public boolean w_() {
      return true;
   }

   public zw.a g() {
      return this.b;
   }

   @Override
   public int b() {
      return this.b.e();
   }

   public String h() {
      return this.b.toString();
   }

   @Override
   public boolean a(zx var1, zx var2) {
      return this.b.f() == snowman.b() ? true : super.a(snowman, snowman);
   }

   @Override
   public Multimap<String, qd> i() {
      Multimap<String, qd> snowman = super.i();
      snowman.put(vy.e.a(), new qd(f, "Tool modifier", this.d, 0));
      return snowman;
   }
}
