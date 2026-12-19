import java.lang.reflect.Array;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class np<T> {
   private final T[] a;
   private final Class<? extends T> b;
   private final ReadWriteLock c = new ReentrantReadWriteLock();
   private int d;
   private int e;

   public np(Class<? extends T> var1, int var2) {
      this.b = ☃;
      this.a = (T[])((Object[])Array.newInstance(☃, ☃));
   }

   public T a(T var1) {
      this.c.writeLock().lock();
      this.a[this.e] = ☃;
      this.e = (this.e + 1) % this.b();
      if (this.d < this.b()) {
         this.d++;
      }

      this.c.writeLock().unlock();
      return ☃;
   }

   public int b() {
      this.c.readLock().lock();
      int ☃ = this.a.length;
      this.c.readLock().unlock();
      return ☃;
   }

   public T[] c() {
      T[] ☃ = (T[])((Object[])Array.newInstance(this.b, this.d));
      this.c.readLock().lock();

      for (int ☃x = 0; ☃x < this.d; ☃x++) {
         int ☃xx = (this.e - this.d + ☃x) % this.b();
         if (☃xx < 0) {
            ☃xx += this.b();
         }

         ☃[☃x] = this.a[☃xx];
      }

      this.c.readLock().unlock();
      return ☃;
   }
}
