import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public class bfo {
   private final Map<Integer, bov> a = Maps.newHashMap();
   private final Map<Integer, boq> b = Maps.newHashMap();
   private final Map<zw, bfp> c = Maps.newHashMap();
   private final bou d;

   public bfo(bou var1) {
      this.d = snowman;
   }

   public bmi a(zw var1) {
      return this.a(snowman, 0);
   }

   public bmi a(zw var1, int var2) {
      return this.a(new zx(snowman, 1, snowman)).e();
   }

   public boq a(zx var1) {
      zw snowman = snowman.b();
      boq snowmanx = this.b(snowman, this.b(snowman));
      if (snowmanx == null) {
         bfp snowmanxx = this.c.get(snowman);
         if (snowmanxx != null) {
            snowmanx = this.d.a(snowmanxx.a(snowman));
         }
      }

      if (snowmanx == null) {
         snowmanx = this.d.a();
      }

      return snowmanx;
   }

   protected int b(zx var1) {
      return snowman.e() ? 0 : snowman.i();
   }

   protected boq b(zw var1, int var2) {
      return this.b.get(this.c(snowman, snowman));
   }

   private int c(zw var1, int var2) {
      return zw.b(snowman) << 16 | snowman;
   }

   public void a(zw var1, int var2, bov var3) {
      this.a.put(this.c(snowman, snowman), snowman);
      this.b.put(this.c(snowman, snowman), this.d.a(snowman));
   }

   public void a(zw var1, bfp var2) {
      this.c.put(snowman, snowman);
   }

   public bou a() {
      return this.d;
   }

   public void b() {
      this.b.clear();

      for (Entry<Integer, bov> snowman : this.a.entrySet()) {
         this.b.put(snowman.getKey(), this.d.a(snowman.getValue()));
      }
   }
}
