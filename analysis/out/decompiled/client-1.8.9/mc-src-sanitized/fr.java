import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Map;
import java.util.Map.Entry;

public class fr implements ff<fj> {
   private Map<mw, Integer> a;

   public fr() {
   }

   public fr(Map<mw, Integer> var1) {
      this.a = snowman;
   }

   public void a(fj var1) {
      snowman.a(this);
   }

   @Override
   public void a(em var1) throws IOException {
      int snowman = snowman.e();
      this.a = Maps.newHashMap();

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         mw snowmanxx = na.a(snowman.c(32767));
         int snowmanxxx = snowman.e();
         if (snowmanxx != null) {
            this.a.put(snowmanxx, snowmanxxx);
         }
      }
   }

   @Override
   public void b(em var1) throws IOException {
      snowman.b(this.a.size());

      for (Entry<mw, Integer> snowman : this.a.entrySet()) {
         snowman.a(snowman.getKey().e);
         snowman.b(snowman.getValue());
      }
   }

   public Map<mw, Integer> a() {
      return this.a;
   }
}
