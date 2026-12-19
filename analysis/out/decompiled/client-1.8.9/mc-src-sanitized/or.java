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
         this.d = new URL("http://snoop.minecraft.net/" + snowman + "?version=" + 2);
      } catch (MalformedURLException var6) {
         throw new IllegalArgumentException();
      }

      this.e = snowman;
      this.h = snowman;
   }

   public void a() {
      if (!this.i) {
         this.i = true;
         this.h();
         this.f.schedule(new TimerTask() {
            @Override
            public void run() {
               if (or.this.e.ad()) {
                  Map<String, Object> snowman;
                  synchronized (or.this.g) {
                     snowman = Maps.newHashMap(or.this.b);
                     if (or.this.j == 0) {
                        snowman.putAll(or.this.a);
                     }

                     snowman.put("snooper_count", or.this.j++);
                     snowman.put("snooper_token", or.this.c);
                  }

                  nj.a(or.this.d, snowman, true);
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
      RuntimeMXBean snowman = ManagementFactory.getRuntimeMXBean();
      List<String> snowmanx = snowman.getInputArguments();
      int snowmanxx = 0;

      for (String snowmanxxx : snowmanx) {
         if (snowmanxxx.startsWith("-X")) {
            this.a("jvm_arg[" + snowmanxx++ + "]", snowmanxxx);
         }
      }

      this.a("jvm_args", snowmanxx);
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
         this.b.put(snowman, snowman);
      }
   }

   public void b(String var1, Object var2) {
      synchronized (this.g) {
         this.a.put(snowman, snowman);
      }
   }

   public Map<String, String> c() {
      Map<String, String> snowman = Maps.newLinkedHashMap();
      synchronized (this.g) {
         this.b();

         for (Entry<String, Object> snowmanx : this.a.entrySet()) {
            snowman.put(snowmanx.getKey(), snowmanx.getValue().toString());
         }

         for (Entry<String, Object> snowmanx : this.b.entrySet()) {
            snowman.put(snowmanx.getKey(), snowmanx.getValue().toString());
         }

         return snowman;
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
