import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;

public class fr implements ff<fj> {
   private Map<mw, Integer> a;

   public fr() {
   }

   public fr(Map<mw, Integer> var1) {
      this.a = ☃;
   }

   public void a(fj var1) {
      ☃.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      int ☃ = ☃.e();
      this.a = Maps.newHashMap();

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         mw ☃xx = na.a(☃.c(32767));
         int ☃xxx = ☃.e();
         if (☃xx != null) {
            this.a.put(☃xx, ☃xxx);
         }
      }
   }

   @Override
   public void b(em var1) throws IOException {
      ☃.b(this.a.size());

      for (Entry<mw, Integer> ☃ : this.a.entrySet()) {
         ☃.a(☃.getKey().e);
         ☃.b(☃.getValue());
      }
   }

   public Map<mw, Integer> a() {
      return this.a;
   }
}
