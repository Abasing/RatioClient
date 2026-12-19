import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;

public class aak extends zw {
   private static final Map<String, aak> b = Maps.newHashMap();
   public final String a;

   protected aak(String var1) {
      this.a = snowman;
      this.h = 1;
      this.a(yz.f);
      b.put("records." + snowman, this);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz snowman = snowman.p(snowman);
      if (snowman.c() != afi.aN || snowman.b(ahq.a)) {
         return false;
      } else if (snowman.D) {
         return true;
      } else {
         ((ahq)afi.aN).a(snowman, snowman, snowman, snowman);
         snowman.a(null, 1005, snowman, zw.b(this));
         snowman.b--;
         snowman.b(na.X);
         return true;
      }
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      snowman.add(this.g());
   }

   public String g() {
      return di.a("item.record." + this.a + ".desc");
   }

   @Override
   public aaj g(zx var1) {
      return aaj.c;
   }

   public static aak b(String var0) {
      return b.get(snowman);
   }
}
