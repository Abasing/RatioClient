import com.google.common.collect.Maps;
import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.Map.Entry;

public class or {
   private final Map<String, Object> a = Maps.newHashMap();
   private final Map<String, Object> b = Maps.newHashMap();
   private final String c = UUID.randomUUID().toString();
   private final URL d;
   private final os e;
   private final Timer f = new Timer("Snooper Timer", true);
   private final Object g = new Object();
   private final long h;
   private boolean i;
   private int j;

   public or(String var1, os var2, long var3) {
      try {
         this.d = new URL("http://snoop.minecraft.net/" + ☃ + "?version=" + 2);
      } catch (MalformedURLException var6) {
         throw new IllegalArgumentException();
      }

      this.e = ☃;
      this.h = ☃;
   }

   public void a() {
      if (!this.i) {
         this.i = true;
         this.h();
         this.f.schedule(new TimerTask() {
            @Override
            public void run() {
               if (or.this.e.ad()) {
                  Map<String, Object> ☃;
                  synchronized (or.this.g) {
                     ☃ = Maps.newHashMap(or.this.b);
                     if (or.this.j == 0) {
                        ☃.putAll(or.this.a);
                     }

                     ☃.put("snooper_count", or.this.j++);
                     ☃.put("snooper_token", or.this.c);
                  }

                  nj.a(or.this.d, ☃, true);
               }
            }
         }, 0L, 900000L);
      }
   }

   private void h() {
      this.i();
      this.a("snooper_token", this.c);
      this.b("snooper_token", this.c);
      this.b("os_name", System.getProperty("os.name"));
      this.b("os_version", System.getProperty("os.version"));
      this.b("os_architecture", System.getProperty("os.arch"));
      this.b("java_version", System.getProperty("java.version"));
      this.a("version", "1.8.9");
      this.e.b(this);
   }

   private void i() {
      RuntimeMXBean ☃ = ManagementFactory.getRuntimeMXBean();
      List<String> ☃x = ☃.getInputArguments();
      int ☃xx = 0;

      for (String ☃xxx : ☃x) {
         if (☃xxx.startsWith("-X")) {
            this.a("jvm_arg[" + ☃xx++ + "]", ☃xxx);
         }
      }

      this.a("jvm_args", ☃xx);
   }

   public void b() {
      this.b("memory_total", Runtime.getRuntime().totalMemory());
      this.b("memory_max", Runtime.getRuntime().maxMemory());
      this.b("memory_free", Runtime.getRuntime().freeMemory());
      this.b("cpu_cores", Runtime.getRuntime().availableProcessors());
      this.e.a(this);
   }

   public void a(String var1, Object var2) {
      synchronized (this.g) {
         this.b.put(☃, ☃);
      }
   }

   public void b(String var1, Object var2) {
      synchronized (this.g) {
         this.a.put(☃, ☃);
      }
   }

   public Map<String, String> c() {
      Map<String, String> ☃ = Maps.newLinkedHashMap();
      synchronized (this.g) {
         this.b();

         for (Entry<String, Object> ☃x : this.a.entrySet()) {
            ☃.put(☃x.getKey(), ☃x.getValue().toString());
         }

         for (Entry<String, Object> ☃x : this.b.entrySet()) {
            ☃.put(☃x.getKey(), ☃x.getValue().toString());
         }

         return ☃;
      }
   }

   public boolean d() {
      return this.i;
   }

   public void e() {
      this.f.cancel();
   }

   public String f() {
      return this.c;
   }

   public long g() {
      return this.h;
   }
}
