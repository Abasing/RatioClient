import com.google.common.base.Objects;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class bgv {
   private Map<afh, bgy> a = Maps.newIdentityHashMap();
   private Set<afh> b = Sets.newIdentityHashSet();

   public void a(afh var1, bgy var2) {
      this.a.put(☃, ☃);
   }

   public void a(afh... var1) {
      Collections.addAll(this.b, ☃);
   }

   public Map<alz, bov> a() {
      Map<alz, bov> ☃ = Maps.newIdentityHashMap();

      for (afh ☃x : afh.c) {
         if (!this.b.contains(☃x)) {
            ☃.putAll(((bgy)Objects.firstNonNull(this.a.get(☃x), new bgw())).a(☃x));
         }
      }

      return ☃;
   }
}
