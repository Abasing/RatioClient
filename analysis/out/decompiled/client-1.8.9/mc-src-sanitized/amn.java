import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Set;

public class amn extends amj<Integer> {
   private final ImmutableSet<Integer> a;

   protected amn(String var1, int var2, int var3) {
      super(snowman, Integer.class);
      if (snowman < 0) {
         throw new IllegalArgumentException("Min value of " + snowman + " must be 0 or greater");
      } else if (snowman <= snowman) {
         throw new IllegalArgumentException("Max value of " + snowman + " must be greater than min (" + snowman + ")");
      } else {
         Set<Integer> snowman = Sets.newHashSet();

         for (int snowmanx = snowman; snowmanx <= snowman; snowmanx++) {
            snowman.add(snowmanx);
         }

         this.a = ImmutableSet.copyOf(snowman);
      }
   }

   @Override
   public Collection<Integer> c() {
      return this.a;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == snowman) {
         return true;
      } else if (snowman == null || this.getClass() != snowman.getClass()) {
         return false;
      } else if (!super.equals(snowman)) {
         return false;
      } else {
         amn snowman = (amn)snowman;
         return this.a.equals(snowman.a);
      }
   }

   @Override
   public int hashCode() {
      int snowman = super.hashCode();
      return 31 * snowman + this.a.hashCode();
   }

   public static amn a(String var0, int var1, int var2) {
      return new amn(snowman, snowman, snowman);
   }

   public String a(Integer var1) {
      return snowman.toString();
   }
}
