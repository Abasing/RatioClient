package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bns implements bnj {
   private static final Logger b = LogManager.getLogger();
   private final bny c;
   private String d;
   public static final bnt a = new bnt();
   private Map<String, bnr> e = Maps.newHashMap();

   public bns(bny var1, String var2) {
      this.c = var1;
      this.d = var2;
      bnq.a(a);
   }

   public void a(List<bnk> var1) {
      this.e.clear();

      for (bnk var3 : var1) {
         try {
            bog var4 = var3.a(this.c, "language");
            if (var4 != null) {
               for (bnr var6 : var4.a()) {
                  if (!this.e.containsKey(var6.a())) {
                     this.e.put(var6.a(), var6);
                  }
               }
            }
         } catch (RuntimeException var7) {
            b.warn("Unable to parse metadata section of resourcepack: " + var3.b(), var7);
         } catch (IOException var8) {
            b.warn("Unable to parse metadata section of resourcepack: " + var3.b(), var8);
         }
      }
   }

   public void a(bni var1) {
      ArrayList var2 = Lists.newArrayList(new String[]{"en_US"});
      if (!"en_US".equals(this.d)) {
         var2.add(this.d);
      }

      a.a(var1, var2);
      dj.a(a.a);
   }

   public boolean a() {
      return a.a();
   }

   public boolean b() {
      return this.c() != null && this.c().b();
   }

   public void a(bnr var1) {
      this.d = var1.a();
   }

   public bnr c() {
      return this.e.containsKey(this.d) ? this.e.get(this.d) : this.e.get("en_US");
   }

   public SortedSet<bnr> d() {
      return Sets.newTreeSet(this.e.values());
   }
}
