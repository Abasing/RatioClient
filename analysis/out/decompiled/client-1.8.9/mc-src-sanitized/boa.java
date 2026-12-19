import com.google.common.collect.Sets;
import java.util.List;
import java.util.Set;

public class boa implements bnw {
   private final List<bnz> a;
   private final int b;
   private final int c;
   private final int d;
   private final boolean e;

   public boa(List<bnz> var1, int var2, int var3, int var4, boolean var5) {
      this.a = snowman;
      this.b = snowman;
      this.c = snowman;
      this.d = snowman;
      this.e = snowman;
   }

   public int a() {
      return this.c;
   }

   public int b() {
      return this.b;
   }

   public int c() {
      return this.a.size();
   }

   public int d() {
      return this.d;
   }

   public boolean e() {
      return this.e;
   }

   private bnz d(int var1) {
      return this.a.get(snowman);
   }

   public int a(int var1) {
      bnz snowman = this.d(snowman);
      return snowman.a() ? this.d : snowman.b();
   }

   public boolean b(int var1) {
      return !this.a.get(snowman).a();
   }

   public int c(int var1) {
      return this.a.get(snowman).c();
   }

   public Set<Integer> f() {
      Set<Integer> snowman = Sets.newHashSet();

      for (bnz snowmanx : this.a) {
         snowman.add(snowmanx.c());
      }

      return snowman;
   }
}
