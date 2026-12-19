import com.google.common.collect.Maps;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class dd<K, V> implements db<K, V> {
   private static final Logger a = LogManager.getLogger();
   protected final Map<K, V> c = this.b();

   protected Map<K, V> b() {
      return Maps.newHashMap();
   }

   @Override
   public V a(K var1) {
      return this.c.get(snowman);
   }

   @Override
   public void a(K var1, V var2) {
      Validate.notNull(snowman);
      Validate.notNull(snowman);
      if (this.c.containsKey(snowman)) {
         a.debug("Adding duplicate key '" + snowman + "' to registry");
      }

      this.c.put(snowman, snowman);
   }

   public Set<K> c() {
      return Collections.unmodifiableSet(this.c.keySet());
   }

   public boolean d(K var1) {
      return this.c.containsKey(snowman);
   }

   @Override
   public Iterator<V> iterator() {
      return this.c.values().iterator();
   }
}
