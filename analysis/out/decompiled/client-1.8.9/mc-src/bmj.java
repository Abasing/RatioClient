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
      this.e = ☃;
   }

   public void a(jy var1) {
      bmk ☃ = this.b.get(☃);
      if (☃ == null) {
         ☃ = new bme(☃);
         this.a(☃, ☃);
      }

      bml.b(☃.b());
   }

   public boolean a(jy var1, bmn var2) {
      if (this.a(☃, (bmk)☃)) {
         this.c.add(☃);
         return true;
      } else {
         return false;
      }
   }

   public boolean a(jy var1, final bmk var2) {
      boolean ☃ = true;

      try {
         ☃.a(this.e);
      } catch (IOException var8) {
         a.warn("Failed to load texture: " + ☃, var8);
         ☃ = bml.a;
         this.b.put(☃, ☃);
         ☃ = false;
      } catch (Throwable var9) {
         b ☃x = b.a(var9, "Registering texture");
         c ☃xx = ☃x.a("Resource location being registered");
         ☃xx.a("Resource location", ☃);
         ☃xx.a("Texture object class", new Callable<String>() {
            public String a() throws Exception {
               return ☃.getClass().getName();
            }
         });
         throw new e(☃x);
      }

      this.b.put(☃, ☃);
      return ☃;
   }

   public bmk b(jy var1) {
      return this.b.get(☃);
   }

   public jy a(String var1, blz var2) {
      Integer ☃ = this.d.get(☃);
      if (☃ == null) {
         ☃ = 1;
      } else {
         ☃ = ☃ + 1;
      }

      this.d.put(☃, ☃);
      jy ☃x = new jy(String.format("dynamic/%s_%d", ☃, ☃));
      this.a(☃x, ☃);
      return ☃x;
   }

   @Override
   public void e() {
      for (bmm ☃ : this.c) {
         ☃.e();
      }
   }

   public void c(jy var1) {
      bmk ☃ = this.b(☃);
      if (☃ != null) {
         bml.a(☃.b());
      }
   }

   @Override
   public void a(bni var1) {
      for (Entry<jy, bmk> ☃ : this.b.entrySet()) {
         this.a(☃.getKey(), ☃.getValue());
      }
   }
}
