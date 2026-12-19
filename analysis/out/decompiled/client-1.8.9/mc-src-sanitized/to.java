public class to extends tm {
   public to(adm var1) {
      super(snowman);
      this.a(0.9F, 1.3F);
      ((sv)this.s()).a(true);
      this.i.a(0, new ra(this));
      this.i.a(1, new rv(this, 2.0));
      this.i.a(2, new qv(this, 1.0));
      this.i.a(3, new sh(this, 1.25, zy.O, false));
      this.i.a(4, new rc(this, 1.25));
      this.i.a(5, new rz(this, 1.0));
      this.i.a(6, new ri(this, wn.class, 6.0F));
      this.i.a(7, new ry(this));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(10.0);
      this.a(vy.d).a(0.2F);
   }

   @Override
   protected String z() {
      return "mob.cow.say";
   }

   @Override
   protected String bo() {
      return "mob.cow.hurt";
   }

   @Override
   protected String bp() {
      return "mob.cow.hurt";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.cow.step", 0.15F, 1.0F);
   }

   @Override
   protected float bB() {
      return 0.4F;
   }

   @Override
   protected zw A() {
      return zy.aF;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(3) + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(zy.aF, 1);
      }

      snowman = this.V.nextInt(3) + 1 + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         if (this.at()) {
            this.a(zy.bj, 1);
         } else {
            this.a(zy.bi, 1);
         }
      }
   }

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (snowman != null && snowman.b() == zy.aw && !snowman.bA.d && !this.j_()) {
         if (snowman.b-- == 1) {
            snowman.bi.a(snowman.bi.c, new zx(zy.aG));
         } else if (!snowman.bi.a(new zx(zy.aG))) {
            snowman.a(new zx(zy.aG, 1, 0), false);
         }

         return true;
      } else {
         return super.a(snowman);
      }
   }

   public to b(ph var1) {
      return new to(this.o);
   }

   @Override
   public float aS() {
      return this.K;
   }
}
