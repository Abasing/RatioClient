import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class so extends rd {
   private static final Logger a = LogManager.getLogger();
   private ps b;
   private final Predicate<pk> c;
   private final sp.a d;
   private pr e;

   public so(ps var1) {
      this.b = snowman;
      if (snowman instanceof py) {
         a.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
      }

      this.c = new Predicate<pk>() {
         public boolean a(pk var1) {
            if (!(snowman instanceof wn)) {
               return false;
            } else if (((wn)snowman).bA.a) {
               return false;
            } else {
               double snowman = so.this.f();
               if (snowman.av()) {
                  snowman *= 0.8F;
               }

               if (snowman.ax()) {
                  float snowmanx = ((wn)snowman).bY();
                  if (snowmanx < 0.1F) {
                     snowmanx = 0.1F;
                  }

                  snowman *= 0.7F * snowmanx;
               }

               return snowman.g(so.this.b) > snowman ? false : st.a(so.this.b, (pr)snowman, false, true);
            }
         }
      };
      this.d = new sp.a(snowman);
   }

   @Override
   public boolean a() {
      double snowman = this.f();
      List<wn> snowmanx = this.b.o.a(wn.class, this.b.aR().b(snowman, 4.0, snowman), this.c);
      Collections.sort(snowmanx, this.d);
      if (snowmanx.isEmpty()) {
         return false;
      } else {
         this.e = snowmanx.get(0);
         return true;
      }
   }

   @Override
   public boolean b() {
      pr snowman = this.b.u();
      if (snowman == null) {
         return false;
      } else if (!snowman.ai()) {
         return false;
      } else if (snowman instanceof wn && ((wn)snowman).bA.a) {
         return false;
      } else {
         auq snowmanx = this.b.bO();
         auq snowmanxx = snowman.bO();
         if (snowmanx != null && snowmanxx == snowmanx) {
            return false;
         } else {
            double snowmanxxx = this.f();
            return this.b.h(snowman) > snowmanxxx * snowmanxxx ? false : !(snowman instanceof lf) || !((lf)snowman).c.d();
         }
      }
   }

   @Override
   public void c() {
      this.b.d(this.e);
      super.c();
   }

   @Override
   public void d() {
      this.b.d(null);
      super.c();
   }

   protected double f() {
      qc snowman = this.b.a(vy.b);
      return snowman == null ? 16.0 : snowman.e();
   }
}
