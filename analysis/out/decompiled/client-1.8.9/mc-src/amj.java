import com.google.common.base.Objects;

public abstract class amj<T extends Comparable<T>> implements amo<T> {
   private final Class<T> a;
   private final String b;

   protected amj(String var1, Class<T> var2) {
      this.a = ☃;
      this.b = ☃;
   }

   @Override
   public String a() {
      return this.b;
   }

   @Override
   public Class<T> b() {
      return this.a;
   }

   @Override
   public String toString() {
      return Objects.toStringHelper(this).add("name", this.b).add("clazz", this.a).add("values", this.c()).toString();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ != null && this.getClass() == ☃.getClass()) {
         amj ☃ = (amj)☃;
         return this.a.equals(☃.a) && this.b.equals(☃.b);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return 31 * this.a.hashCode() + this.b.hashCode();
   }
}
