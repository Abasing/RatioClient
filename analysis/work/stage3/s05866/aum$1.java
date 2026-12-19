package mc;
import java.util.Comparator;

final class aum$1 implements Comparator<aum> {
   public int a(aum var1, aum var2) {
      return var1.c() > var2.c() ? 1 : (var1.c() < var2.c() ? -1 : var2.e().compareToIgnoreCase(var1.e()));
   }
}
