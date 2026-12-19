import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public abstract class bgu implements bgy {
   protected Map<alz, bov> b = Maps.newLinkedHashMap();

   public String a(Map<amo, Comparable> var1) {
      StringBuilder snowman = new StringBuilder();

      for (Entry<amo, Comparable> snowmanx : snowman.entrySet()) {
         if (snowman.length() != 0) {
            snowman.append(",");
         }

         amo snowmanxx = snowmanx.getKey();
         Comparable snowmanxxx = snowmanx.getValue();
         snowman.append(snowmanxx.a());
         snowman.append("=");
         snowman.append(snowmanxx.a(snowmanxxx));
      }

      if (snowman.length() == 0) {
         snowman.append("normal");
      }

      return snowman.toString();
   }

   @Override
   public Map<alz, bov> a(afh var1) {
      for (alz snowman : snowman.P().a()) {
         this.b.put(snowman, this.a(snowman));
      }

      return this.b;
   }

   protected abstract bov a(alz var1);
}
