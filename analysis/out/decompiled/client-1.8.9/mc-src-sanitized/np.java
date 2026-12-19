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
      this.b = snowman;
      this.a = (T[])((Object[])Array.newInstance(snowman, snowman));
   }

   public T a(T var1) {
      this.c.writeLock().lock();
      this.a[this.e] = snowman;
      this.e = (this.e + 1) % this.b();
      if (this.d < this.b()) {
         this.d++;
      }

      this.c.writeLock().unlock();
      return snowman;
   }

   public int b() {
      this.c.readLock().lock();
      int snowman = this.a.length;
      this.c.readLock().unlock();
      return snowman;
   }

   public T[] c() {
      T[] snowman = (T[])((Object[])Array.newInstance(this.b, this.d));
      this.c.readLock().lock();

      for (int snowmanx = 0; snowmanx < this.d; snowmanx++) {
         int snowmanxx = (this.e - this.d + snowmanx) % this.b();
         if (snowmanxx < 0) {
            snowmanxx += this.b();
         }

         snowman[snowmanx] = this.a[snowmanxx];
      }

      this.c.readLock().unlock();
      return snowman;
   }
}
