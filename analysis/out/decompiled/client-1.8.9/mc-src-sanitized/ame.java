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
      if (!ArrayUtils.isEmpty(snowman) && !StringUtils.isEmpty(snowman[0])) {
         if (this.b.isEmpty()) {
            this.d = snowman.length;
            this.e = snowman[0].length();
         }

         if (snowman.length != this.d) {
            throw new IllegalArgumentException("Expected aisle with height of " + this.d + ", but was given one with a height of " + snowman.length + ")");
         } else {
            for (String snowman : snowman) {
               if (snowman.length() != this.e) {
                  throw new IllegalArgumentException(
                     "Not all rows in the given aisle are the correct width (expected " + this.e + ", found one with " + snowman.length() + ")"
                  );
               }

               for (char snowmanx : snowman.toCharArray()) {
                  if (!this.c.containsKey(snowmanx)) {
                     this.c.put(snowmanx, null);
                  }
               }
            }

            this.b.add(snowman);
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
      this.c.put(snowman, snowman);
      return this;
   }

   public amd b() {
      return new amd(this.c());
   }

   private Predicate<amc>[][][] c() {
      this.d();
      Predicate<amc>[][][] snowman = (Predicate<amc>[][][])Array.newInstance(Predicate.class, this.b.size(), this.d, this.e);

      for (int snowmanx = 0; snowmanx < this.b.size(); snowmanx++) {
         for (int snowmanxx = 0; snowmanxx < this.d; snowmanxx++) {
            for (int snowmanxxx = 0; snowmanxxx < this.e; snowmanxxx++) {
               snowman[snowmanx][snowmanxx][snowmanxxx] = this.c.get(this.b.get(snowmanx)[snowmanxx].charAt(snowmanxxx));
            }
         }
      }

      return snowman;
   }

   private void d() {
      List<Character> snowman = Lists.newArrayList();

      for (Entry<Character, Predicate<amc>> snowmanx : this.c.entrySet()) {
         if (snowmanx.getValue() == null) {
            snowman.add(snowmanx.getKey());
         }
      }

      if (!snowman.isEmpty()) {
         throw new IllegalStateException("Predicates for character(s) " + a.join(snowman) + " are missing");
      }
   }
}
