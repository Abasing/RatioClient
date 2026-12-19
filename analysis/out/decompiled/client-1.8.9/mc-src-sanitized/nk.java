import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class nk<V> implements Map<String, V> {
   private final Map<String, V> a = Maps.newLinkedHashMap();

   @Override
   public int size() {
      return this.a.size();
   }

   @Override
   public boolean isEmpty() {
      return this.a.isEmpty();
   }

   @Override
   public boolean containsKey(Object var1) {
      return this.a.containsKey(snowman.toString().toLowerCase());
   }

   @Override
   public boolean containsValue(Object var1) {
      return this.a.containsKey(snowman);
   }

   @Override
   public V get(Object var1) {
      return this.a.get(snowman.toString().toLowerCase());
   }

   public V a(String var1, V var2) {
      return this.a.put(snowman.toLowerCase(), snowman);
   }

   @Override
   public V remove(Object var1) {
      return this.a.remove(snowman.toString().toLowerCase());
   }

   @Override
   public void putAll(Map<? extends String, ? extends V> var1) {
      for (Entry<? extends String, ? extends V> snowman : snowman.entrySet()) {
         this.a(snowman.getKey(), (V)snowman.getValue());
      }
   }

   @Override
   public void clear() {
      this.a.clear();
   }

   @Override
   public Set<String> keySet() {
      return this.a.keySet();
   }

   @Override
   public Collection<V> values() {
      return this.a.values();
   }

   @Override
   public Set<Entry<String, V>> entrySet() {
      return this.a.entrySet();
   }
}
