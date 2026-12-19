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
      this.b = ☃;
      if (☃ instanceof py) {
         a.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
      }

      this.c = new Predicate<pk>() {
         public boolean a(pk var1) {
            if (!(☃ instanceof wn)) {
               return false;
            } else if (((wn)☃).bA.a) {
               return false;
            } else {
               double ☃ = so.this.f();
               if (☃.av()) {
                  ☃ *= 0.8F;
               }

               if (☃.ax()) {
                  float ☃x = ((wn)☃).bY();
                  if (☃x < 0.1F) {
                     ☃x = 0.1F;
                  }

                  ☃ *= 0.7F * ☃x;
               }

               return ☃.g(so.this.b) > ☃ ? false : st.a(so.this.b, (pr)☃, false, true);
            }
         }
      };
      this.d = new sp.a(☃);
   }

   @Override
   public boolean a() {
      double ☃ = this.f();
      List<wn> ☃x = this.b.o.a(wn.class, this.b.aR().b(☃, 4.0, ☃), this.c);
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
      } else if (☃ instanceof wn && ((wn)☃).bA.a) {
         return false;
      } else {
         auq ☃x = this.b.bO();
         auq ☃xx = ☃.bO();
         if (☃x != null && ☃xx == ☃x) {
            return false;
         } else {
            double ☃xxx = this.f();
            return this.b.h(☃) > ☃xxx * ☃xxx ? false : !(☃ instanceof lf) || !((lf)☃).c.d();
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
      qc ☃ = this.b.a(vy.b);
      return ☃ == null ? 16.0 : ☃.e();
   }
}
