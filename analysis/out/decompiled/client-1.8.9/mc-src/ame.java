import com.google.common.base.Joiner;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.lang.reflect.Array;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

public class ame {
   private static final Joiner a = Joiner.on(",");
   private final List<String[]> b = Lists.newArrayList();
   private final Map<Character, Predicate<amc>> c = Maps.newHashMap();
   private int d;
   private int e;

   private ame() {
      this.c.put(' ', Predicates.alwaysTrue());
   }

   public ame a(String... var1) {
      if (!ArrayUtils.isEmpty(☃) && !StringUtils.isEmpty(☃[0])) {
         if (this.b.isEmpty()) {
            this.d = ☃.length;
            this.e = ☃[0].length();
         }

         if (☃.length != this.d) {
            throw new IllegalArgumentException("Expected aisle with height of " + this.d + ", but was given one with a height of " + ☃.length + ")");
         } else {
            for (String ☃ : ☃) {
               if (☃.length() != this.e) {
                  throw new IllegalArgumentException(
                     "Not all rows in the given aisle are the correct width (expected " + this.e + ", found one with " + ☃.length() + ")"
                  );
               }

               for (char ☃x : ☃.toCharArray()) {
                  if (!this.c.containsKey(☃x)) {
                     this.c.put(☃x, null);
                  }
               }
            }

            this.b.add(☃);
            return this;
         }
      } else {
         throw new IllegalArgumentException("Empty pattern for aisle");
      }
   }

   public static ame a() {
      return new ame();
   }

   public ame a(char var1, Predicate<amc> var2) {
      this.c.put(☃, ☃);
      return this;
   }

   public amd b() {
      return new amd(this.c());
   }

   private Predicate<amc>[][][] c() {
      this.d();
      Predicate<amc>[][][] ☃ = (Predicate<amc>[][][])Array.newInstance(Predicate.class, this.b.size(), this.d, this.e);

      for (int ☃x = 0; ☃x < this.b.size(); ☃x++) {
         for (int ☃xx = 0; ☃xx < this.d; ☃xx++) {
            for (int ☃xxx = 0; ☃xxx < this.e; ☃xxx++) {
               ☃[☃x][☃xx][☃xxx] = this.c.get(this.b.get(☃x)[☃xx].charAt(☃xxx));
            }
         }
      }

      return ☃;
   }

   private void d() {
      List<Character> ☃ = Lists.newArrayList();

      for (Entry<Character, Predicate<amc>> ☃x : this.c.entrySet()) {
         if (☃x.getValue() == null) {
            ☃.add(☃x.getKey());
         }
      }

      if (!☃.isEmpty()) {
         throw new IllegalStateException("Predicates for character(s) " + a.join(☃) + " are missing");
      }
   }
}
