package mc;
public abstract class no<T> {
   private T a;
   private boolean b = false;

   public synchronized T c() {
      if (!this.b) {
         this.b = true;
         this.a = this.b();
      }

      return this.a;
   }

   protected abstract T b();
}
