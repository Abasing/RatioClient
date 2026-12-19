import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public class amh implements Predicate<alz> {
   private final ama a;
   private final Map<amo, Predicate> b = Maps.newHashMap();

   private amh(ama var1) {
      this.a = ☃;
   }

   public static amh a(afh var0) {
      return new amh(☃.P());
   }

   public boolean a(alz var1) {
      if (☃ != null && ☃.c().equals(this.a.c())) {
         for (Entry<amo, Predicate> ☃ : this.b.entrySet()) {
            Object ☃x = ☃.b(☃.getKey());
            if (!☃.getValue().apply(☃x)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public <V extends Comparable<V>> amh a(amo<V> var1, Predicate<? extends V> var2) {
      if (!this.a.d().contains(☃)) {
         throw new IllegalArgumentException(this.a + " cannot support property " + ☃);
      } else {
         this.b.put(☃, ☃);
         return this;
      }
   }
}
