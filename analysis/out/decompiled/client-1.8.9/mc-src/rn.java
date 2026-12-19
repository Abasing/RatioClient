import com.google.common.collect.Lists;
import java.util.List;

public class rn extends rd {
   private py a;
   private double b;
   private asx c;
   private te d;
   private boolean e;
   private List<te> f = Lists.newArrayList();

   public rn(py var1, double var2, boolean var4) {
      this.a = ☃;
      this.b = ☃;
      this.e = ☃;
      this.a(1);
      if (!(☃.s() instanceof sv)) {
         throw new IllegalArgumentException("Unsupported mob for MoveThroughVillageGoal");
      }
   }

   @Override
   public boolean a() {
      this.f();
      if (this.e && this.a.o.w()) {
         return false;
      } else {
         tf ☃ = this.a.o.ae().a(new cj(this.a), 0);
         if (☃ == null) {
            return false;
         } else {
            this.d = this.a(☃);
            if (this.d == null) {
               return false;
            } else {
               sv ☃x = (sv)this.a.s();
               boolean ☃xx = ☃x.g();
               ☃x.b(false);
               this.c = ☃x.a(this.d.d());
               ☃x.b(☃xx);
               if (this.c != null) {
                  return true;
               } else {
                  aui ☃xxx = tc.a(this.a, 10, 7, new aui(this.d.d().n(), this.d.d().o(), this.d.d().p()));
                  if (☃xxx == null) {
                     return false;
                  } else {
                     ☃x.b(false);
                     this.c = this.a.s().a(☃xxx.a, ☃xxx.b, ☃xxx.c);
                     ☃x.b(☃xx);
                     return this.c != null;
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean b() {
      if (this.a.s().m()) {
         return false;
      } else {
         float ☃ = this.a.J + 4.0F;
         return this.a.b(this.d.d()) > ☃ * ☃;
      }
   }

   @Override
   public void c() {
      this.a.s().a(this.c, this.b);
   }

   @Override
   public void d() {
      if (this.a.s().m() || this.a.b(this.d.d()) < 16.0) {
         this.f.add(this.d);
      }
   }

   private te a(tf var1) {
      te ☃ = null;
      int ☃x = Integer.MAX_VALUE;

      for (te ☃xx : ☃.f()) {
         int ☃xxx = ☃xx.b(ns.c(this.a.s), ns.c(this.a.t), ns.c(this.a.u));
         if (☃xxx < ☃x && !this.a(☃xx)) {
            ☃ = ☃xx;
            ☃x = ☃xxx;
         }
      }

      return ☃;
   }

   private boolean a(te var1) {
      for (te ☃ : this.f) {
         if (☃.d().equals(☃.d())) {
            return true;
         }
      }

      return false;
   }

   private void f() {
      if (this.f.size() > 15) {
         this.f.remove(0);
      }
   }
}
