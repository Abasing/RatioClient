import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public class bfo {
   private final Map<Integer, bov> a = Maps.newHashMap();
   private final Map<Integer, boq> b = Maps.newHashMap();
   private final Map<zw, bfp> c = Maps.newHashMap();
   private final bou d;

   public bfo(bou var1) {
      this.d = ☃;
   }

   public bmi a(zw var1) {
      return this.a(☃, 0);
   }

   public bmi a(zw var1, int var2) {
      return this.a(new zx(☃, 1, ☃)).e();
   }

   public boq a(zx var1) {
      zw ☃ = ☃.b();
      boq ☃x = this.b(☃, this.b(☃));
      if (☃x == null) {
         bfp ☃xx = this.c.get(☃);
         if (☃xx != null) {
            ☃x = this.d.a(☃xx.a(☃));
         }
      }

      if (☃x == null) {
         ☃x = this.d.a();
      }

      return ☃x;
   }

   protected int b(zx var1) {
      return ☃.e() ? 0 : ☃.i();
   }

   protected boq b(zw var1, int var2) {
      return this.b.get(this.c(☃, ☃));
   }

   private int c(zw var1, int var2) {
      return zw.b(☃) << 16 | ☃;
   }

   public void a(zw var1, int var2, bov var3) {
      this.a.put(this.c(☃, ☃), ☃);
      this.b.put(this.c(☃, ☃), this.d.a(☃));
   }

   public void a(zw var1, bfp var2) {
      this.c.put(☃, ☃);
   }

   public bou a() {
      return this.d;
   }

   public void b() {
      this.b.clear();

      for (Entry<Integer, bov> ☃ : this.a.entrySet()) {
         this.b.put(☃.getKey(), this.d.a(☃.getValue()));
      }
   }
}
