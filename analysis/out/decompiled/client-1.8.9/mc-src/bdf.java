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
      this.b = ☃;
      this.a();
   }

   public void a() {
      try {
         this.c.clear();
         dn ☃ = dx.a(new File(this.b.v, "servers.dat"));
         if (☃ == null) {
            return;
         }

         du ☃x = ☃.c("servers", 10);

         for (int ☃xx = 0; ☃xx < ☃x.c(); ☃xx++) {
            this.c.add(bde.a(☃x.b(☃xx)));
         }
      } catch (Exception var4) {
         a.error("Couldn't load server list", var4);
      }
   }

   public void b() {
      try {
         du ☃ = new du();

         for (bde ☃x : this.c) {
            ☃.a(☃x.a());
         }

         dn ☃x = new dn();
         ☃x.a("servers", ☃);
         dx.a(☃x, new File(this.b.v, "servers.dat"));
      } catch (Exception var4) {
         a.error("Couldn't save server list", var4);
      }
   }

   public bde a(int var1) {
      return this.c.get(☃);
   }

   public void b(int var1) {
      this.c.remove(☃);
   }

   public void a(bde var1) {
      this.c.add(☃);
   }

   public int c() {
      return this.c.size();
   }

   public void a(int var1, int var2) {
      bde ☃ = this.a(☃);
      this.c.set(☃, this.a(☃));
      this.c.set(☃, ☃);
      this.b();
   }

   public void a(int var1, bde var2) {
      this.c.set(☃, ☃);
   }

   public static void b(bde var0) {
      bdf ☃ = new bdf(ave.A());
      ☃.a();

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         bde ☃xx = ☃.a(☃x);
         if (☃xx.a.equals(☃.a) && ☃xx.b.equals(☃.b)) {
            ☃.a(☃x, ☃);
            break;
         }
      }

      ☃.b();
   }
}
