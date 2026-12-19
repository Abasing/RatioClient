import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;

public class amm<T extends Enum<T> & nw> extends amj<T> {
   private final ImmutableSet<T> a;
   private final Map<String, T> b = Maps.newHashMap();

   protected amm(String var1, Class<T> var2, Collection<T> var3) {
      super(snowman, snowman);
      this.a = ImmutableSet.copyOf(snowman);

      for (T snowman : snowman) {
         String snowmanx = snowman.l();
         if (this.b.containsKey(snowmanx)) {
            throw new IllegalArgumentException("Multiple values have the same name '" + snowmanx + "'");
         }

         this.b.put(snowmanx, snowman);
      }
   }

   @Override
   public Collection<T> c() {
      return this.a;
   }

   public String a(T var1) {
      return snowman.l();
   }

   public static <T extends Enum<T> & nw> amm<T> a(String var0, Class<T> var1) {
      return a(snowman, snowman, Predicates.alwaysTrue());
   }

   public static <T extends Enum<T> & nw> amm<T> a(String var0, Class<T> var1, Predicate<T> var2) {
      return a(snowman, snowman, Collections2.filter(Lists.newArrayList(snowman.getEnumConstants()), snowman));
   }

   public static <T extends Enum<T> & nw> amm<T> a(String var0, Class<T> var1, T... var2) {
      return a(snowman, snowman, Lists.newArrayList(snowman));
   }

   public static <T extends Enum<T> & nw> amm<T> a(String var0, Class<T> var1, Collection<T> var2) {
      return new amm<>(snowman, snowman, snowman);
   }
}
