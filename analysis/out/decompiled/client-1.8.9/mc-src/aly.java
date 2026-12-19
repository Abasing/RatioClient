import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;

public abstract class aly implements alz {
   private static final Joiner a = Joiner.on(',');
   private static final Function<Entry<amo, Comparable>, String> b = new Function<Entry<amo, Comparable>, String>() {
      public String a(Entry<amo, Comparable> var1) {
         if (☃ == null) {
            return "<NULL>";
         } else {
            amo ☃ = ☃.getKey();
            return ☃.a() + "=" + ☃.a(☃.getValue());
         }
      }
   };

   @Override
   public <T extends Comparable<T>> alz a(amo<T> var1) {
      return this.a(☃, a(☃.c(), this.b(☃)));
   }

   protected static <T> T a(Collection<T> var0, T var1) {
      Iterator<T> ☃ = ☃.iterator();

      while (☃.hasNext()) {
         if (☃.next().equals(☃)) {
            if (☃.hasNext()) {
               return ☃.next();
            }

            return ☃.iterator().next();
         }
      }

      return ☃.next();
   }

   @Override
   public String toString() {
      StringBuilder ☃ = new StringBuilder();
      ☃.append(afh.c.c(this.c()));
      if (!this.b().isEmpty()) {
         ☃.append("[");
         a.appendTo(☃, Iterables.transform(this.b().entrySet(), b));
         ☃.append("]");
      }

      return ☃.toString();
   }
}
