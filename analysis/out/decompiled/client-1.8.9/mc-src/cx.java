import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.Iterator;
import java.util.Map;

public class cx<K, V> extends dd<K, V> implements cs<V> {
   protected final ct<V> a = new ct<>();
   protected final Map<V, K> b = ((BiMap)this.c).inverse();

   public void a(int var1, K var2, V var3) {
      this.a.a(☃, ☃);
      this.a(☃, ☃);
   }

   @Override
   protected Map<K, V> b() {
      return HashBiMap.create();
   }

   @Override
   public V a(K var1) {
      return super.a(☃);
   }

   public K c(V var1) {
      return this.b.get(☃);
   }

   @Override
   public boolean d(K var1) {
      return super.d(☃);
   }

   public int b(V var1) {
      return this.a.b(☃);
   }

   public V a(int var1) {
      return this.a.a(☃);
   }

   @Override
   public Iterator<V> iterator() {
      return this.a.iterator();
   }
}
