import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ne<T> extends AbstractSet<T> {
   private static final Set<Class<?>> a = Sets.newHashSet();
   private final Map<Class<?>, List<T>> b = Maps.newHashMap();
   private final Set<Class<?>> c = Sets.newIdentityHashSet();
   private final Class<T> d;
   private final List<T> e = Lists.newArrayList();

   public ne(Class<T> var1) {
      this.d = ☃;
      this.c.add(☃);
      this.b.put(☃, this.e);

      for (Class<?> ☃ : a) {
         this.a(☃);
      }
   }

   protected void a(Class<?> var1) {
      a.add(☃);

      for (T ☃ : this.e) {
         if (☃.isAssignableFrom(☃.getClass())) {
            this.a(☃, ☃);
         }
      }

      this.c.add(☃);
   }

   protected Class<?> b(Class<?> var1) {
      if (this.d.isAssignableFrom(☃)) {
         if (!this.c.contains(☃)) {
            this.a(☃);
         }

         return ☃;
      } else {
         throw new IllegalArgumentException("Don't know how to search for " + ☃);
      }
   }

   @Override
   public boolean add(T var1) {
      for (Class<?> ☃ : this.c) {
         if (☃.isAssignableFrom(☃.getClass())) {
            this.a(☃, ☃);
         }
      }

      return true;
   }

   private void a(T var1, Class<?> var2) {
      List<T> ☃ = this.b.get(☃);
      if (☃ == null) {
         this.b.put(☃, Lists.newArrayList(new Object[]{☃}));
      } else {
         ☃.add(☃);
      }
   }

   @Override
   public boolean remove(Object var1) {
      T ☃ = (T)☃;
      boolean ☃x = false;

      for (Class<?> ☃xx : this.c) {
         if (☃xx.isAssignableFrom(☃.getClass())) {
            List<T> ☃xxx = this.b.get(☃xx);
            if (☃xxx != null && ☃xxx.remove(☃)) {
               ☃x = true;
            }
         }
      }

      return ☃x;
   }

   @Override
   public boolean contains(Object var1) {
      return Iterators.contains(this.c(☃.getClass()).iterator(), ☃);
   }

   public <S> Iterable<S> c(final Class<S> var1) {
      return new Iterable<S>() {
         @Override
         public Iterator<S> iterator() {
            List<T> ☃ = ne.this.b.get(ne.this.b(☃));
            if (☃ == null) {
               return Iterators.emptyIterator();
            } else {
               Iterator<T> ☃x = ☃.iterator();
               return Iterators.filter(☃x, ☃);
            }
         }
      };
   }

   @Override
   public Iterator<T> iterator() {
      return this.e.isEmpty() ? Iterators.emptyIterator() : Iterators.unmodifiableIterator(this.e.iterator());
   }

   @Override
   public int size() {
      return this.e.size();
   }
}
