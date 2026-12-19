import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bns implements bnj {
   private static final Logger b = LogManager.getLogger();
   private final bny c;
   private String d;
   protected static final bnt a = new bnt();
   private Map<String, bnr> e = Maps.newHashMap();

   public bns(bny var1, String var2) {
      this.c = snowman;
      this.d = snowman;
      bnq.a(a);
   }

   public void a(List<bnk> var1) {
      this.e.clear();

      for (bnk snowman : snowman) {
         try {
            bog snowmanx = snowman.a(this.c, "language");
            if (snowmanx != null) {
               for (bnr snowmanxx : snowmanx.a()) {
                  if (!this.e.containsKey(snowmanxx.a())) {
                     this.e.put(snowmanxx.a(), snowmanxx);
                  }
               }
            }
         } catch (RuntimeException var7) {
            b.warn("Unable to parse metadata section of resourcepack: " + snowman.b(), var7);
         } catch (IOException var8) {
            b.warn("Unable to parse metadata section of resourcepack: " + snowman.b(), var8);
         }
      }
   }

   @Override
   public void a(bni var1) {
      List<String> snowman = Lists.newArrayList(new String[]{"en_US"});
      if (!"en_US".equals(this.d)) {
         snowman.add(this.d);
      }

      a.a(snowman, snowman);
      dj.a(a.a);
   }

   public boolean a() {
      return a.a();
   }

   public boolean b() {
      return this.c() != null && this.c().b();
   }

   public void a(bnr var1) {
      this.d = snowman.a();
   }

   public bnr c() {
      return this.e.containsKey(this.d) ? this.e.get(this.d) : this.e.get("en_US");
   }

   public SortedSet<bnr> d() {
      return Sets.newTreeSet(this.e.values());
   }
}
