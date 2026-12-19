import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;

public interface auu {
   Map<String, auu> a = Maps.newHashMap();
   auu b = new aus("dummy");
   auu c = new aus("trigger");
   auu d = new aus("deathCount");
   auu e = new aus("playerKillCount");
   auu f = new aus("totalKillCount");
   auu g = new aut("health");
   auu[] h = new auu[]{
      new aur("teamkill.", a.a),
      new aur("teamkill.", a.b),
      new aur("teamkill.", a.c),
      new aur("teamkill.", a.d),
      new aur("teamkill.", a.e),
      new aur("teamkill.", a.f),
      new aur("teamkill.", a.g),
      new aur("teamkill.", a.h),
      new aur("teamkill.", a.i),
      new aur("teamkill.", a.j),
      new aur("teamkill.", a.k),
      new aur("teamkill.", a.l),
      new aur("teamkill.", a.m),
      new aur("teamkill.", a.n),
      new aur("teamkill.", a.o),
      new aur("teamkill.", a.p)
   };
   auu[] i = new auu[]{
      new aur("killedByTeam.", a.a),
      new aur("killedByTeam.", a.b),
      new aur("killedByTeam.", a.c),
      new aur("killedByTeam.", a.d),
      new aur("killedByTeam.", a.e),
      new aur("killedByTeam.", a.f),
      new aur("killedByTeam.", a.g),
      new aur("killedByTeam.", a.h),
      new aur("killedByTeam.", a.i),
      new aur("killedByTeam.", a.j),
      new aur("killedByTeam.", a.k),
      new aur("killedByTeam.", a.l),
      new aur("killedByTeam.", a.m),
      new aur("killedByTeam.", a.n),
      new aur("killedByTeam.", a.o),
      new aur("killedByTeam.", a.p)
   };

   String a();

   int a(List<wn> var1);

   boolean b();

   auu.a c();

   public static enum a {
      a("integer"),
      b("hearts");

      private static final Map<String, auu.a> c = Maps.newHashMap();
      private final String d;

      private a(String var3) {
         this.d = snowman;
      }

      public String a() {
         return this.d;
      }

      public static auu.a a(String var0) {
         auu.a snowman = c.get(snowman);
         return snowman == null ? a : snowman;
      }

      static {
         for (auu.a snowman : values()) {
            c.put(snowman.a(), snowman);
         }
      }
   }
}
