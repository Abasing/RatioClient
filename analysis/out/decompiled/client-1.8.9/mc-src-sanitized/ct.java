import com.google.common.base.Predicates;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

public class ct<T> implements cs<T> {
   private final IdentityHashMap<T, Integer> a = new IdentityHashMap<>(512);
   private final List<T> b = Lists.newArrayList();

   public void a(T var1, int var2) {
      this.a.put(snowman, snowman);

      while (this.b.size() <= snowman) {
         this.b.add(null);
      }

      this.b.set(snowman, snowman);
   }

   public int b(T var1) {
      Integer snowman = this.a.get(snowman);
      return snowman == null ? -1 : snowman;
   }

   public final T a(int var1) {
      return snowman >= 0 && snowman < this.b.size() ? this.b.get(snowman) : null;
   }

   @Override
   public Iterator<T> iterator() {
      return Iterators.filter(this.b.iterator(), Predicates.notNull());
   }
}
