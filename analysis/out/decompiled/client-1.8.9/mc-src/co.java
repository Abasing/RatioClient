import org.apache.commons.lang3.Validate;

public class co<K, V> extends cx<K, V> {
   private final K d;
   private V e;

   public co(K var1) {
      this.d = ☃;
   }

   @Override
   public void a(int var1, K var2, V var3) {
      if (this.d.equals(☃)) {
         this.e = ☃;
      }

      super.a(☃, ☃, ☃);
   }

   public void a() {
      Validate.notNull(this.d);
   }

   @Override
   public V a(K var1) {
      V ☃ = super.a(☃);
      return ☃ == null ? this.e : ☃;
   }

   @Override
   public V a(int var1) {
      V ☃ = super.a(☃);
      return ☃ == null ? this.e : ☃;
   }
}
