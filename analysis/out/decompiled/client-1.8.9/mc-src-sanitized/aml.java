import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;

public class aml extends amm<cq> {
   protected aml(String var1, Collection<cq> var2) {
      super(snowman, cq.class, snowman);
   }

   public static aml a(String var0) {
      return a(snowman, Predicates.alwaysTrue());
   }

   public static aml a(String var0, Predicate<cq> var1) {
      return a(snowman, Collections2.filter(Lists.newArrayList(cq.values()), snowman));
   }

   public static aml a(String var0, Collection<cq> var1) {
      return new aml(snowman, snowman);
   }
}
