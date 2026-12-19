import com.google.common.base.Function;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class cm {
   public static <T> Iterable<T[]> a(Class<T> var0, Iterable<? extends Iterable<? extends T>> var1) {
      return new cm.b<>(☃, b(Iterable.class, ☃));
   }

   public static <T> Iterable<List<T>> a(Iterable<? extends Iterable<? extends T>> var0) {
      return b(a(Object.class, ☃));
   }

   private static <T> Iterable<List<T>> b(Iterable<Object[]> var0) {
      return Iterables.transform(☃, new cm.a());
   }

   private static <T> T[] b(Class<? super T> var0, Iterable<? extends T> var1) {
      List<T> ☃ = Lists.newArrayList();

      for (T ☃x : ☃) {
         ☃.add(☃x);
      }

      return (T[])☃.toArray(b(☃, ☃.size()));
   }

   private static <T> T[] b(Class<? super T> var0, int var1) {
      return (T[])((Object[])Array.newInstance(☃, ☃));
   }

   static class a<T> implements Function<Object[], List<T>> {
      private a() {
      }

      public List<T> a(Object[] var1) {
         return Arrays.asList((T[])☃);
      }
   }

   static class b<T> implements Iterable<T[]> {
      private final Class<T> a;
      private final Iterable<? extends T>[] b;

      private b(Class<T> var1, Iterable<? extends T>[] var2) {
         this.a = ☃;
         this.b = ☃;
      }

      @Override
      public Iterator<T[]> iterator() {
         return (Iterator<T[]>)(this.b.length <= 0 ? Collections.singletonList(cm.b(this.a, 0)).iterator() : new cm.b.a(this.a, this.b));
      }

      static class a<T> extends UnmodifiableIterator<T[]> {
         private int a = -2;
         private final Iterable<? extends T>[] b;
         private final Iterator<? extends T>[] c;
         private final T[] d;

         private a(Class<T> var1, Iterable<? extends T>[] var2) {
            this.b = ☃;
            this.c = cm.b(Iterator.class, this.b.length);

            for (int ☃ = 0; ☃ < this.b.length; ☃++) {
               this.c[☃] = ☃[☃].iterator();
            }

            this.d = cm.b(☃, this.c.length);
         }

         private void b() {
            this.a = -1;
            Arrays.fill(this.c, null);
            Arrays.fill(this.d, null);
         }

         public boolean hasNext() {
            if (this.a == -2) {
               this.a = 0;

               for (Iterator<? extends T> ☃ : this.c) {
                  if (!☃.hasNext()) {
                     this.b();
                     break;
                  }
               }

               return true;
            } else {
               if (this.a >= this.c.length) {
                  for (this.a = this.c.length - 1; this.a >= 0; this.a--) {
                     Iterator<? extends T> ☃x = this.c[this.a];
                     if (☃x.hasNext()) {
                        break;
                     }

                     if (this.a == 0) {
                        this.b();
                        break;
                     }

                     ☃x = this.b[this.a].iterator();
                     this.c[this.a] = ☃x;
                     if (!☃x.hasNext()) {
                        this.b();
                        break;
                     }
                  }
               }

               return this.a >= 0;
            }
         }

         public T[] a() {
            if (!this.hasNext()) {
               throw new NoSuchElementException();
            } else {
               while (this.a < this.c.length) {
                  this.d[this.a] = (T)this.c[this.a].next();
                  this.a++;
               }

               return (T[])((Object[])this.d.clone());
            }
         }
      }
   }
}
