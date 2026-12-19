import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmj implements bmm, bnj {
   private static final Logger a = LogManager.getLogger();
   private final Map<jy, bmk> b = Maps.newHashMap();
   private final List<bmm> c = Lists.newArrayList();
   private final Map<String, Integer> d = Maps.newHashMap();
   private bni e;

   public bmj(bni var1) {
      this.e = snowman;
   }

   public void a(jy var1) {
      bmk snowman = this.b.get(snowman);
      if (snowman == null) {
         snowman = new bme(snowman);
         this.a(snowman, snowman);
      }

      bml.b(snowman.b());
   }

   public boolean a(jy var1, bmn var2) {
      if (this.a(snowman, (bmk)snowman)) {
         this.c.add(snowman);
         return true;
      } else {
         return false;
      }
   }

   public boolean a(jy var1, final bmk var2) {
      boolean snowman = true;

      try {
         snowman.a(this.e);
      } catch (IOException var8) {
         a.warn("Failed to load texture: " + snowman, var8);
         snowman = bml.a;
         this.b.put(snowman, snowman);
         snowman = false;
      } catch (Throwable var9) {
         b snowmanx = b.a(var9, "Registering texture");
         c snowmanxx = snowmanx.a("Resource location being registered");
         snowmanxx.a("Resource location", snowman);
         snowmanxx.a("Texture object class", new Callable<String>() {
            public String a() throws Exception {
               return snowman.getClass().getName();
            }
         });
         throw new e(snowmanx);
      }

      this.b.put(snowman, snowman);
      return snowman;
   }

   public bmk b(jy var1) {
      return this.b.get(snowman);
   }

   public jy a(String var1, blz var2) {
      Integer snowman = this.d.get(snowman);
      if (snowman == null) {
         snowman = 1;
      } else {
         snowman = snowman + 1;
      }

      this.d.put(snowman, snowman);
      jy snowmanx = new jy(String.format("dynamic/%s_%d", snowman, snowman));
      this.a(snowmanx, snowman);
      return snowmanx;
   }

   @Override
   public void e() {
      for (bmm snowman : this.c) {
         snowman.e();
      }
   }

   public void c(jy var1) {
      bmk snowman = this.b(snowman);
      if (snowman != null) {
         bml.a(snowman.b());
      }
   }

   @Override
   public void a(bni var1) {
      for (Entry<jy, bmk> snowman : this.b.entrySet()) {
         this.a(snowman.getKey(), snowman.getValue());
      }
   }
}
