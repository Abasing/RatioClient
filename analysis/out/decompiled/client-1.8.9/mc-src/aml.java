import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;

public class aml extends amm<cq> {
   protected aml(String var1, Collection<cq> var2) {
      super(☃, cq.class, ☃);
   }

   public static aml a(String var0) {
      return a(☃, Predicates.alwaysTrue());
   }

   public static aml a(String var0, Predicate<cq> var1) {
      return a(☃, Collections2.filter(Lists.newArrayList(cq.values()), ☃));
   }

   public static aml a(String var0, Collection<cq> var1) {
      return new aml(☃, ☃);
   }
}
