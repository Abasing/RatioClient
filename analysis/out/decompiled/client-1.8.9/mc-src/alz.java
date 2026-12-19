import com.google.common.collect.ImmutableMap;
import java.util.Collection;

public interface alz {
   Collection<amo> a();

   <T extends Comparable<T>> T b(amo<T> var1);

   <T extends Comparable<T>, V extends T> alz a(amo<T> var1, V var2);

   <T extends Comparable<T>> alz a(amo<T> var1);

   ImmutableMap<amo, Comparable> b();

   afh c();
}
