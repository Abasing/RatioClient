import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;

public class aak extends zw {
   private static final Map<String, aak> b = Maps.newHashMap();
   public final String a;

   protected aak(String var1) {
      this.a = ☃;
      this.h = 1;
      this.a(yz.f);
      b.put("records." + ☃, this);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz ☃ = ☃.p(☃);
      if (☃.c() != afi.aN || ☃.b(ahq.a)) {
         return false;
      } else if (☃.D) {
         return true;
      } else {
         ((ahq)afi.aN).a(☃, ☃, ☃, ☃);
         ☃.a(null, 1005, ☃, zw.b(this));
         ☃.b--;
         ☃.b(na.X);
         return true;
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      ☃.add(this.g());
   }

   public String g() {
      return di.a("item.record." + this.a + ".desc");
   }

   @Override
   public aaj g(zx var1) {
      return aaj.c;
   }

   public static aak b(String var0) {
      return b.get(☃);
   }
}
