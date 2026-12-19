import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

public class cw {
   public static <K, V> Map<K, V> b(Iterable<K> var0, Iterable<V> var1) {
      return a(snowman, snowman, Maps.newLinkedHashMap());
   }

   public static <K, V> Map<K, V> a(Iterable<K> var0, Iterable<V> var1, Map<K, V> var2) {
      Iterator<V> snowman = snowman.iterator();

      for (K snowmanx : snowman) {
         snowman.put(snowmanx, snowman.next());
      }

      if (snowman.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return snowman;
      }
   }
}
