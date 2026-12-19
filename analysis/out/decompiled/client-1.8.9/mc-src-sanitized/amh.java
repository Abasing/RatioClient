import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Map.Entry;

public class amh implements Predicate<alz> {
   private final ama a;
   private final Map<amo, Predicate> b = Maps.newHashMap();

   private amh(ama var1) {
      this.a = snowman;
   }

   public static amh a(afh var0) {
      return new amh(snowman.P());
   }

   public boolean a(alz var1) {
      if (snowman != null && snowman.c().equals(this.a.c())) {
         for (Entry<amo, Predicate> snowman : this.b.entrySet()) {
            Object snowmanx = snowman.b(snowman.getKey());
            if (!snowman.getValue().apply(snowmanx)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public <V extends Comparable<V>> amh a(amo<V> var1, Predicate<? extends V> var2) {
      if (!this.a.d().contains(snowman)) {
         throw new IllegalArgumentException(this.a + " cannot support property " + snowman);
      } else {
         this.b.put(snowman, snowman);
         return this;
      }
   }
}
