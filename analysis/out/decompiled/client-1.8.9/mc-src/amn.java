import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Set;

public class amn extends amj<Integer> {
   private final ImmutableSet<Integer> a;

   protected amn(String var1, int var2, int var3) {
      super(☃, Integer.class);
      if (☃ < 0) {
         throw new IllegalArgumentException("Min value of " + ☃ + " must be 0 or greater");
      } else if (☃ <= ☃) {
         throw new IllegalArgumentException("Max value of " + ☃ + " must be greater than min (" + ☃ + ")");
      } else {
         Set<Integer> ☃ = Sets.newHashSet();

         for (int ☃x = ☃; ☃x <= ☃; ☃x++) {
            ☃.add(☃x);
         }

         this.a = ImmutableSet.copyOf(☃);
      }
   }

   @Override
   public Collection<Integer> c() {
      return this.a;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == ☃) {
         return true;
      } else if (☃ == null || this.getClass() != ☃.getClass()) {
         return false;
      } else if (!super.equals(☃)) {
         return false;
      } else {
         amn ☃ = (amn)☃;
         return this.a.equals(☃.a);
      }
   }

   @Override
   public int hashCode() {
      int ☃ = super.hashCode();
      return 31 * ☃ + this.a.hashCode();
   }

   public static amn a(String var0, int var1, int var2) {
      return new amn(☃, ☃, ☃);
   }

   public String a(Integer var1) {
      return ☃.toString();
   }
}
