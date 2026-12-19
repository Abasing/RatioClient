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
      this.d = snowman;
      this.c.add(snowman);
      this.b.put(snowman, this.e);

      for (Class<?> snowman : a) {
         this.a(snowman);
      }
   }

   protected void a(Class<?> var1) {
      a.add(snowman);

      for (T snowman : this.e) {
         if (snowman.isAssignableFrom(snowman.getClass())) {
            this.a(snowman, snowman);
         }
      }

      this.c.add(snowman);
   }

   protected Class<?> b(Class<?> var1) {
      if (this.d.isAssignableFrom(snowman)) {
         if (!this.c.contains(snowman)) {
            this.a(snowman);
         }

         return snowman;
      } else {
         throw new IllegalArgumentException("Don't know how to search for " + snowman);
      }
   }

   @Override
   public boolean add(T var1) {
      for (Class<?> snowman : this.c) {
         if (snowman.isAssignableFrom(snowman.getClass())) {
            this.a(snowman, snowman);
         }
      }

      return true;
   }

   private void a(T var1, Class<?> var2) {
      List<T> snowman = this.b.get(snowman);
      if (snowman == null) {
         this.b.put(snowman, Lists.newArrayList(new Object[]{snowman}));
      } else {
         snowman.add(snowman);
      }
   }

   @Override
   public boolean remove(Object var1) {
      T snowman = (T)snowman;
      boolean snowmanx = false;

      for (Class<?> snowmanxx : this.c) {
         if (snowmanxx.isAssignableFrom(snowman.getClass())) {
            List<T> snowmanxxx = this.b.get(snowmanxx);
            if (snowmanxxx != null && snowmanxxx.remove(snowman)) {
               snowmanx = true;
            }
         }
      }

      return snowmanx;
   }

   @Override
   public boolean contains(Object var1) {
      return Iterators.contains(this.c(snowman.getClass()).iterator(), snowman);
   }

   public <S> Iterable<S> c(final Class<S> var1) {
      return new Iterable<S>() {
         @Override
         public Iterator<S> iterator() {
            List<T> snowman = ne.this.b.get(ne.this.b(snowman));
            if (snowman == null) {
               return Iterators.emptyIterator();
            } else {
               Iterator<T> snowmanx = snowman.iterator();
               return Iterators.filter(snowmanx, snowman);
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
