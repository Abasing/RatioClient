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
      this.a = snowman;
      this.b = snowman;
      this.e = snowman;
      this.a(1);
      if (!(snowman.s() instanceof sv)) {
         throw new IllegalArgumentException("Unsupported mob for MoveThroughVillageGoal");
      }
   }

   @Override
   public boolean a() {
      this.f();
      if (this.e && this.a.o.w()) {
         return false;
      } else {
         tf snowman = this.a.o.ae().a(new cj(this.a), 0);
         if (snowman == null) {
            return false;
         } else {
            this.d = this.a(snowman);
            if (this.d == null) {
               return false;
            } else {
               sv snowmanx = (sv)this.a.s();
               boolean snowmanxx = snowmanx.g();
               snowmanx.b(false);
               this.c = snowmanx.a(this.d.d());
               snowmanx.b(snowmanxx);
               if (this.c != null) {
                  return true;
               } else {
                  aui snowmanxxx = tc.a(this.a, 10, 7, new aui(this.d.d().n(), this.d.d().o(), this.d.d().p()));
                  if (snowmanxxx == null) {
                     return false;
                  } else {
                     snowmanx.b(false);
                     this.c = this.a.s().a(snowmanxxx.a, snowmanxxx.b, snowmanxxx.c);
                     snowmanx.b(snowmanxx);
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
         float snowman = this.a.J + 4.0F;
         return this.a.b(this.d.d()) > snowman * snowman;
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
      te snowman = null;
      int snowmanx = Integer.MAX_VALUE;

      for (te snowmanxx : snowman.f()) {
         int snowmanxxx = snowmanxx.b(ns.c(this.a.s), ns.c(this.a.t), ns.c(this.a.u));
         if (snowmanxxx < snowmanx && !this.a(snowmanxx)) {
            snowman = snowmanxx;
            snowmanx = snowmanxxx;
         }
      }

      return snowman;
   }

   private boolean a(te var1) {
      for (te snowman : this.f) {
         if (snowman.d().equals(snowman.d())) {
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
