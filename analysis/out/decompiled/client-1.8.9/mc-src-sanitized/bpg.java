import com.google.common.collect.Maps;
import java.util.Map;

public enum bpg {
   a("master", 0),
   b("music", 1),
   c("record", 2),
   d("weather", 3),
   e("block", 4),
   f("hostile", 5),
   g("neutral", 6),
   h("player", 7),
   i("ambient", 8);

   private static final Map<String, bpg> j = Maps.newHashMap();
   private static final Map<Integer, bpg> k = Maps.newHashMap();
   private final String l;
   private final int m;

   private bpg(String var3, int var4) {
      this.l = snowman;
      this.m = snowman;
   }

   public String a() {
      return this.l;
   }

   public int b() {
      return this.m;
   }

   public static bpg a(String var0) {
      return j.get(snowman);
   }

   static {
      for (bpg snowman : values()) {
         if (j.containsKey(snowman.a()) || k.containsKey(snowman.b())) {
            throw new Error("Clash in Sound Category ID & Name pools! Cannot insert " + snowman);
         }

         j.put(snowman.a(), snowman);
         k.put(snowman.b(), snowman);
      }
   }
}
