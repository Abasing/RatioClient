package mc;
import net.badlion.a.ais;
import org.apache.commons.lang3.mutable.MutableInt;

public final class bfc {
   public static float a;
   public static int b;
   public static String c;
   public static boolean d;
   public static MutableInt stringRenderId = new MutableInt(-1);

   public static void a(uc var0, boolean var1) {
      if (!ais.aDy() || !var0.f_().c().equals("Wither") && !var0.f_().c().equals("Ender Dragon")) {
         a = var0.bn() / var0.bu();
         b = 100;
         c = var0.f_().d();
         d = var1;
      }
   }
}
