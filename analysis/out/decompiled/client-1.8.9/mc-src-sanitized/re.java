import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class re {
   private static final Logger a = LogManager.getLogger();
   private List<re.a> b = Lists.newArrayList();
   private List<re.a> c = Lists.newArrayList();
   private final nt d;
   private int e;
   private int f = 3;

   public re(nt var1) {
      this.d = snowman;
   }

   public void a(int var1, rd var2) {
      this.b.add(new re.a(snowman, snowman));
   }

   public void a(rd var1) {
      Iterator<re.a> snowman = this.b.iterator();

      while (snowman.hasNext()) {
         re.a snowmanx = snowman.next();
         rd snowmanxx = snowmanx.a;
         if (snowmanxx == snowman) {
            if (this.c.contains(snowmanx)) {
               snowmanxx.d();
               this.c.remove(snowmanx);
            }

            snowman.remove();
         }
      }
   }

   public void a() {
      this.d.a("goalSetup");
      if (this.e++ % this.f == 0) {
         for (re.a snowman : this.b) {
            boolean snowmanx = this.c.contains(snowman);
            if (snowmanx) {
               if (this.b(snowman) && this.a(snowman)) {
                  continue;
               }

               snowman.a.d();
               this.c.remove(snowman);
            }

            if (this.b(snowman) && snowman.a.a()) {
               snowman.a.c();
               this.c.add(snowman);
            }
         }
      } else {
         Iterator<re.a> snowman = this.c.iterator();

         while (snowman.hasNext()) {
            re.a snowmanxx = snowman.next();
            if (!this.a(snowmanxx)) {
               snowmanxx.a.d();
               snowman.remove();
            }
         }
      }

      this.d.b();
      this.d.a("goalTick");

      for (re.a snowman : this.c) {
         snowman.a.e();
      }

      this.d.b();
   }

   private boolean a(re.a var1) {
      return snowman.a.b();
   }

   private boolean b(re.a var1) {
      for (re.a snowman : this.b) {
         if (snowman != snowman) {
            if (snowman.b >= snowman.b) {
               if (!this.a(snowman, snowman) && this.c.contains(snowman)) {
                  return false;
               }
            } else if (!snowman.a.i() && this.c.contains(snowman)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean a(re.a var1, re.a var2) {
      return (snowman.a.j() & snowman.a.j()) == 0;
   }

   class a {
      public rd a;
      public int b;

      public a(int var2, rd var3) {
         this.b = snowman;
         this.a = snowman;
      }
   }
}
