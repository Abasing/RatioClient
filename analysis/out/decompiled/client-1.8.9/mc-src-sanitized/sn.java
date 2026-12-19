import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class sn extends rd {
   private static final Logger a = LogManager.getLogger();
   private ps b;
   private final Predicate<pr> c;
   private final sp.a d;
   private pr e;
   private Class<? extends pr> f;

   public sn(ps var1, Class<? extends pr> var2) {
      this.b = snowman;
      this.f = snowman;
      if (snowman instanceof py) {
         a.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
      }

      this.c = new Predicate<pr>() {
         public boolean a(pr var1) {
            double snowman = sn.this.f();
            if (snowman.av()) {
               snowman *= 0.8F;
            }

            if (snowman.ax()) {
               return false;
            } else {
               return snowman.g(sn.this.b) > snowman ? false : st.a(sn.this.b, snowman, false, true);
            }
         }
      };
      this.d = new sp.a(snowman);
   }

   @Override
   public boolean a() {
      double snowman = this.f();
      List<pr> snowmanx = this.b.o.a(this.f, this.b.aR().b(snowman, 4.0, snowman), this.c);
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
      } else {
         double snowmanx = this.f();
         return this.b.h(snowman) > snowmanx * snowmanx ? false : !(snowman instanceof lf) || !((lf)snowman).c.d();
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
