import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

public class cw {
   public static <K, V> Map<K, V> b(Iterable<K> var0, Iterable<V> var1) {
      return a(☃, ☃, Maps.newLinkedHashMap());
   }

   public static <K, V> Map<K, V> a(Iterable<K> var0, Iterable<V> var1, Map<K, V> var2) {
      Iterator<V> ☃ = ☃.iterator();

      for (K ☃x : ☃) {
         ☃.put(☃x, ☃.next());
      }

      if (☃.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return ☃;
      }
   }
}
