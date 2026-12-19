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
      this.b = ☃;
      this.f = ☃;
      if (☃ instanceof py) {
         a.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
      }

      this.c = new Predicate<pr>() {
         public boolean a(pr var1) {
            double ☃ = sn.this.f();
            if (☃.av()) {
               ☃ *= 0.8F;
            }

            if (☃.ax()) {
               return false;
            } else {
               return ☃.g(sn.this.b) > ☃ ? false : st.a(sn.this.b, ☃, false, true);
            }
         }
      };
      this.d = new sp.a(☃);
   }

   @Override
   public boolean a() {
      double ☃ = this.f();
      List<pr> ☃x = this.b.o.a(this.f, this.b.aR().b(☃, 4.0, ☃), this.c);
      Collections.sort(☃x, this.d);
      if (☃x.isEmpty()) {
         return false;
      } else {
         this.e = ☃x.get(0);
         return true;
      }
   }

   @Override
   public boolean b() {
      pr ☃ = this.b.u();
      if (☃ == null) {
         return false;
      } else if (!☃.ai()) {
         return false;
      } else {
         double ☃x = this.f();
         return this.b.h(☃) > ☃x * ☃x ? false : !(☃ instanceof lf) || !((lf)☃).c.d();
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
      qc ☃ = this.b.a(vy.b);
      return ☃ == null ? 16.0 : ☃.e();
   }
}
