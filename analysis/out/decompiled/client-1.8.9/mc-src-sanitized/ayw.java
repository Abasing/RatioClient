import java.util.Collection;

public abstract class ayw extends ayl {
   private boolean u;

   public ayw(xi var1) {
      super(snowman);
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
      super.a(snowman, snowman, snowman);
      if (this.u) {
         this.f();
      }
   }

   private void f() {
      int snowman = this.i - 124;
      int snowmanx = this.r;
      int snowmanxx = 166;
      Collection<pf> snowmanxxx = this.j.h.bl();
      if (!snowmanxxx.isEmpty()) {
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.f();
         int snowmanxxxx = 33;
         if (snowmanxxx.size() > 5) {
            snowmanxxxx = 132 / (snowmanxxx.size() - 1);
         }

         for (pf snowmanxxxxx : this.j.h.bl()) {
            pe snowmanxxxxxx = pe.a[snowmanxxxxx.a()];
            bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
            this.j.P().a(a);
            this.b(snowman, snowmanx, 0, 166, 140, 32);
            if (snowmanxxxxxx.e()) {
               int snowmanxxxxxxx = snowmanxxxxxx.f();
               this.b(snowman + 6, snowmanx + 7, 0 + snowmanxxxxxxx % 8 * 18, 198 + snowmanxxxxxxx / 8 * 18, 18, 18);
            }

            String snowmanxxxxxxx = bnq.a(snowmanxxxxxx.a());
            if (snowmanxxxxx.c() == 1) {
               snowmanxxxxxxx = snowmanxxxxxxx + " " + bnq.a("enchantment.level.2");
            } else if (snowmanxxxxx.c() == 2) {
               snowmanxxxxxxx = snowmanxxxxxxx + " " + bnq.a("enchantment.level.3");
            } else if (snowmanxxxxx.c() == 3) {
               snowmanxxxxxxx = snowmanxxxxxxx + " " + bnq.a("enchantment.level.4");
            }

            this.q.a(snowmanxxxxxxx, (float)(snowman + 10 + 18), (float)(snowmanx + 6), 16777215);
            String snowmanxxxxxxxx = pe.a(snowmanxxxxx);
            this.q.a(snowmanxxxxxxxx, (float)(snowman + 10 + 18), (float)(snowmanx + 6 + 10), 8355711);
            snowmanx += snowmanxxxx;
         }
      }
   }
}
