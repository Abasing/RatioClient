import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.optifine.util.IteratorCache;

public class ne<T> extends AbstractSet<T> {
   private static final Set<Class<?>> a = Collections.newSetFromMap(new ConcurrentHashMap<>());
   private final Map<Class<?>, List<T>> b = Maps.newIdentityHashMap();
   private final Set<Class<?>> c = Sets.newIdentityHashSet();
   private final Class<T> d;
   private final List<T> e = Lists.newArrayList();
   public boolean empty;

   public ne(Class<T> var1) {
      this.d = var1;
      this.c.add(var1);
      this.b.put(var1, this.e);

      for (Class var3 : a) {
         this.a(var3);
      }

      this.empty = this.e.size() == 0;
   }

   protected void a(Class<?> var1) {
      a.add(var1);
      int var2 = this.e.size();

      for (int var3 = 0; var3 < var2; var3++) {
         Object var4 = this.e.get(var3);
         if (var1.isAssignableFrom(var4.getClass())) {
            this.a((T)var4, var1);
         }
      }

      this.c.add(var1);
   }

   protected Class<?> b(Class<?> var1) {
      if (this.d.isAssignableFrom(var1)) {
         if (!this.c.contains(var1)) {
            this.a(var1);
         }

         return var1;
      } else {
         throw new IllegalArgumentException("Don't know how to search for " + var1);
      }
   }

   @Override
   public boolean add(T var1) {
      for (Class var3 : this.c) {
         if (var3.isAssignableFrom(var1.getClass())) {
            this.a((T)var1, var3);
         }
      }

      this.empty = this.e.size() == 0;
      return true;
   }

   private void a(T var1, Class<?> var2) {
      List var3 = this.b.get(var2);
      if (var3 == null) {
         this.b.put(var2, Lists.newArrayList(new Object[]{var1}));
      } else {
         var3.add(var1);
      }

      this.empty = this.e.size() == 0;
   }

   @Override
   public boolean remove(Object var1) {
      boolean var2 = false;

      for (Class var4 : this.c) {
         if (var4.isAssignableFrom(var1.getClass())) {
            List var5 = this.b.get(var4);
            if (var5 != null && var5.remove(var1)) {
               var2 = true;
            }
         }
      }

      this.empty = this.e.size() == 0;
      return var2;
   }

   @Override
   public boolean contains(Object var1) {
      return Iterators.contains(this.c(var1.getClass()).iterator(), var1);
   }

   public <S> Iterable<S> c(Class<S> var1) {
      return new ne$1(this, var1);
   }

   @Override
   public Iterator<T> iterator() {
      return (Iterator<T>)(this.e.isEmpty() ? Iterators.emptyIterator() : IteratorCache.getReadOnly(this.e));
   }

   @Override
   public int size() {
      return this.e.size();
   }

   @Override
   public boolean isEmpty() {
      return this.empty;
   }

   public List<T> getValues() {
      return this.e;
   }
}
