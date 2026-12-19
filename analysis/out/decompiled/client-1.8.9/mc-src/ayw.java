import java.util.Collection;

public abstract class ayw extends ayl {
   private boolean u;

   public ayw(xi var1) {
      super(☃);
   }

   @Override
   public void b() {
      super.b();
      this.a();
   }

   @Override
   protected void a() {
      if (!this.j.h.bl().isEmpty()) {
         this.i = 160 + (this.l - this.f - 200) / 2;
         this.u = true;
      } else {
         this.i = (this.l - this.f) / 2;
         this.u = false;
      }
   }

   @Override
   public void a(int var1, int var2, float var3) {
      super.a(☃, ☃, ☃);
      if (this.u) {
         this.f();
      }
   }

   private void f() {
      int ☃ = this.i - 124;
      int ☃x = this.r;
      int ☃xx = 166;
      Collection<pf> ☃xxx = this.j.h.bl();
      if (!☃xxx.isEmpty()) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.f();
         int ☃xxxx = 33;
         if (☃xxx.size() > 5) {
            ☃xxxx = 132 / (☃xxx.size() - 1);
         }

         for (pf ☃xxxxx : this.j.h.bl()) {
            pe ☃xxxxxx = pe.a[☃xxxxx.a()];
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            this.j.P().a(a);
            this.b(☃, ☃x, 0, 166, 140, 32);
            if (☃xxxxxx.e()) {
               int ☃xxxxxxx = ☃xxxxxx.f();
               this.b(☃ + 6, ☃x + 7, 0 + ☃xxxxxxx % 8 * 18, 198 + ☃xxxxxxx / 8 * 18, 18, 18);
            }

            String ☃xxxxxxx = bnq.a(☃xxxxxx.a());
            if (☃xxxxx.c() == 1) {
               ☃xxxxxxx = ☃xxxxxxx + " " + bnq.a("enchantment.level.2");
            } else if (☃xxxxx.c() == 2) {
               ☃xxxxxxx = ☃xxxxxxx + " " + bnq.a("enchantment.level.3");
            } else if (☃xxxxx.c() == 3) {
               ☃xxxxxxx = ☃xxxxxxx + " " + bnq.a("enchantment.level.4");
            }

            this.q.a(☃xxxxxxx, (float)(☃ + 10 + 18), (float)(☃x + 6), 16777215);
            String ☃xxxxxxxx = pe.a(☃xxxxx);
            this.q.a(☃xxxxxxxx, (float)(☃ + 10 + 18), (float)(☃x + 6 + 10), 8355711);
            ☃x += ☃xxxx;
         }
      }
   }
}
