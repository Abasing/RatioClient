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
         if (snowman == null) {
            return "<NULL>";
         } else {
            amo snowman = snowman.getKey();
            return snowman.a() + "=" + snowman.a(snowman.getValue());
         }
      }
   };

   @Override
   public <T extends Comparable<T>> alz a(amo<T> var1) {
      return this.a(snowman, a(snowman.c(), this.b(snowman)));
   }

   protected static <T> T a(Collection<T> var0, T var1) {
      Iterator<T> snowman = snowman.iterator();

      while (snowman.hasNext()) {
         if (snowman.next().equals(snowman)) {
            if (snowman.hasNext()) {
               return snowman.next();
            }

            return snowman.iterator().next();
         }
      }

      return snowman.next();
   }

   @Override
   public String toString() {
      StringBuilder snowman = new StringBuilder();
      snowman.append(afh.c.c(this.c()));
      if (!this.b().isEmpty()) {
         snowman.append("[");
         a.appendTo(snowman, Iterables.transform(this.b().entrySet(), b));
         snowman.append("]");
      }

      return snowman.toString();
   }
}
