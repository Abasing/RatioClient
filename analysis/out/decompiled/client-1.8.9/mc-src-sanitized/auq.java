import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Map;

public abstract class auq {
   public boolean a(auq var1) {
      return snowman == null ? false : this == snowman;
   }

   public abstract String b();

   public abstract String d(String var1);

   public abstract boolean h();

   public abstract boolean g();

   public abstract auq.a i();

   public abstract Collection<String> d();

   public abstract auq.a j();

   public static enum a {
      a("always", 0),
      b("never", 1),
      c("hideForOtherTeams", 2),
      d("hideForOwnTeam", 3);

      private static Map<String, auq.a> g = Maps.newHashMap();
      public final String e;
      public final int f;

      public static String[] a() {
         return g.keySet().toArray(new String[g.size()]);
      }

      public static auq.a a(String var0) {
         return g.get(snowman);
      }

      private a(String var3, int var4) {
         this.e = snowman;
         this.f = snowman;
      }

      static {
         for (auq.a snowman : values()) {
            g.put(snowman.e, snowman);
         }
      }
   }
}
