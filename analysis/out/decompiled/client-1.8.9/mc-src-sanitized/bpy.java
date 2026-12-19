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
      this.c = snowman;
      this.f = snowman;
      this.e = snowman;
      this.d = snowman;
   }

   @Override
   public int a() {
      int snowman = 0;

      for (bqb<bpw> snowmanx : this.a) {
         snowman += snowmanx.a();
      }

      return snowman;
   }

   public bpw b() {
      int snowman = this.a();
      if (!this.a.isEmpty() && snowman != 0) {
         int snowmanx = this.b.nextInt(snowman);

         for (bqb<bpw> snowmanxx : this.a) {
            snowmanx -= snowmanxx.a();
            if (snowmanx < 0) {
               bpw snowmanxxx = snowmanxx.g();
               snowmanxxx.a(snowmanxxx.b() * this.e);
               snowmanxxx.b(snowmanxxx.c() * this.f);
               return snowmanxxx;
            }
         }

         return bpz.a;
      } else {
         return bpz.a;
      }
   }

   public void a(bqb<bpw> var1) {
      this.a.add(snowman);
   }

   public jy c() {
      return this.c;
   }

   public bpg d() {
      return this.d;
   }
}
