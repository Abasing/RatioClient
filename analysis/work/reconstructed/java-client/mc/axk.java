package mc;
import mc.is.a;
import net.badlion.a.yQ;

public class axk extends awv {
   @Override
   public void b() {
      super.b();
      this.n.add(new avs(1, this.l / 2 - 100, this.m - 40, bnq.a("multiplayer.stopSleeping", new Object[0])));
   }

   @Override
   protected void a(char var1, int var2) {
      if (var2 == 1) {
         this.f();
      } else {
         if (var2 != 28 && var2 != 156) {
            super.a(var1, var2);
         } else {
            String var3 = this.a.b().trim();
            if (!var3.isEmpty()) {
               this.j.h.e(var3);
            }

            this.a.a("");
            this.j.q.d().d();
         }
      }
   }

   @Override
   protected void a(avs var1) {
      if (var1.k == 1) {
         this.f();
      } else {
         super.a(var1);
      }
   }

   private void f() {
      bcy var1 = this.j.h.a;
      var1.a(new is(this.j.h, is.a.c));
      yQ.bc(false);
   }
}
