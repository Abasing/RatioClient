import com.google.common.collect.Lists;
import java.io.File;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bdf {
   private static final Logger a = LogManager.getLogger();
   private final ave b;
   private final List<bde> c = Lists.newArrayList();

   public bdf(ave var1) {
      this.b = snowman;
      this.a();
   }

   public void a() {
      try {
         this.c.clear();
         dn snowman = dx.a(new File(this.b.v, "servers.dat"));
         if (snowman == null) {
            return;
         }

         du snowmanx = snowman.c("servers", 10);

         for (int snowmanxx = 0; snowmanxx < snowmanx.c(); snowmanxx++) {
            this.c.add(bde.a(snowmanx.b(snowmanxx)));
         }
      } catch (Exception var4) {
         a.error("Couldn't load server list", var4);
      }
   }

   public void b() {
      try {
         du snowman = new du();

         for (bde snowmanx : this.c) {
            snowman.a(snowmanx.a());
         }

         dn snowmanx = new dn();
         snowmanx.a("servers", snowman);
         dx.a(snowmanx, new File(this.b.v, "servers.dat"));
      } catch (Exception var4) {
         a.error("Couldn't save server list", var4);
      }
   }

   public bde a(int var1) {
      return this.c.get(snowman);
   }

   public void b(int var1) {
      this.c.remove(snowman);
   }

   public void a(bde var1) {
      this.c.add(snowman);
   }

   public int c() {
      return this.c.size();
   }

   public void a(int var1, int var2) {
      bde snowman = this.a(snowman);
      this.c.set(snowman, this.a(snowman));
      this.c.set(snowman, snowman);
      this.b();
   }

   public void a(int var1, bde var2) {
      this.c.set(snowman, snowman);
   }

   public static void b(bde var0) {
      bdf snowman = new bdf(ave.A());
      snowman.a();

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         bde snowmanxx = snowman.a(snowmanx);
         if (snowmanxx.a.equals(snowman.a) && snowmanxx.b.equals(snowman.b)) {
            snowman.a(snowmanx, snowman);
            break;
         }
      }

      snowman.b();
   }
}
