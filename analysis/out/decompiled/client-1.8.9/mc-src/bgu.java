import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public abstract class bgu implements bgy {
   protected Map<alz, bov> b = Maps.newLinkedHashMap();

   public String a(Map<amo, Comparable> var1) {
      StringBuilder ☃ = new StringBuilder();

      for (Entry<amo, Comparable> ☃x : ☃.entrySet()) {
         if (☃.length() != 0) {
            ☃.append(",");
         }

         amo ☃xx = ☃x.getKey();
         Comparable ☃xxx = ☃x.getValue();
         ☃.append(☃xx.a());
         ☃.append("=");
         ☃.append(☃xx.a(☃xxx));
      }

      if (☃.length() == 0) {
         ☃.append("normal");
      }

      return ☃.toString();
   }

   @Override
   public Map<alz, bov> a(afh var1) {
      for (alz ☃ : ☃.P().a()) {
         this.b.put(☃, this.a(☃));
      }

      return this.b;
   }

   protected abstract bov a(alz var1);
}
