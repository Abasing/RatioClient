import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;

public class bpy implements bqb<bpw> {
   private final List<bqb<bpw>> a = Lists.newArrayList();
   private final Random b = new Random();
   private final jy c;
   private final bpg d;
   private double e;
   private double f;

   public bpy(jy var1, double var2, double var4, bpg var6) {
      this.c = ☃;
      this.f = ☃;
      this.e = ☃;
      this.d = ☃;
   }

   @Override
   public int a() {
      int ☃ = 0;

      for (bqb<bpw> ☃x : this.a) {
         ☃ += ☃x.a();
      }

      return ☃;
   }

   public bpw b() {
      int ☃ = this.a();
      if (!this.a.isEmpty() && ☃ != 0) {
         int ☃x = this.b.nextInt(☃);

         for (bqb<bpw> ☃xx : this.a) {
            ☃x -= ☃xx.a();
            if (☃x < 0) {
               bpw ☃xxx = ☃xx.g();
               ☃xxx.a(☃xxx.b() * this.e);
               ☃xxx.b(☃xxx.c() * this.f);
               return ☃xxx;
            }
         }

         return bpz.a;
      } else {
         return bpz.a;
      }
   }

   public void a(bqb<bpw> var1) {
      this.a.add(☃);
   }

   public jy c() {
      return this.c;
   }

   public bpg d() {
      return this.d;
   }
}
