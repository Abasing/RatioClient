public class vp extends vv {
   private int a = 0;
   private boolean b = false;

   public vp(adm var1) {
      super(snowman);
      this.b_ = 3;
      this.a(0.4F, 0.3F);
      this.i.a(1, new ra(this));
      this.i.a(2, new rl(this, wn.class, 1.0, false));
      this.i.a(3, new rz(this, 1.0));
      this.i.a(7, new ri(this, wn.class, 8.0F));
      this.i.a(8, new ry(this));
      this.bi.a(1, new sm(this, true));
      this.bi.a(2, new sp<>(this, wn.class, true));
   }

   @Override
   public float aS() {
      return 0.1F;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(8.0);
      this.a(vy.d).a(0.25);
      this.a(vy.e).a(2.0);
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected String z() {
      return "mob.silverfish.say";
   }

   @Override
   protected String bo() {
      return "mob.silverfish.hit";
   }

   @Override
   protected String bp() {
      return "mob.silverfish.kill";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.silverfish.step", 0.15F, 1.0F);
   }

   @Override
   protected zw A() {
      return null;
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.a = snowman.f("Lifetime");
      this.b = snowman.n("PlayerSpawned");
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Lifetime", this.a);
      snowman.a("PlayerSpawned", this.b);
   }

   @Override
   public void t_() {
      this.aI = this.y;
      super.t_();
   }

   public boolean n() {
      return this.b;
   }

   public void a(boolean var1) {
      this.b = snowman;
   }

   @Override
   public void m() {
      super.m();
      if (this.o.D) {
         for (int snowman = 0; snowman < 2; snowman++) {
            this.o
               .a(
                  cy.y,
                  this.s + (this.V.nextDouble() - 0.5) * this.J,
                  this.t + this.V.nextDouble() * this.K,
                  this.u + (this.V.nextDouble() - 0.5) * this.J,
                  (this.V.nextDouble() - 0.5) * 2.0,
                  -this.V.nextDouble(),
                  (this.V.nextDouble() - 0.5) * 2.0
               );
         }
      } else {
         if (!this.bZ()) {
            this.a++;
         }

         if (this.a >= 2400) {
            this.J();
         }
      }
   }

   @Override
   protected boolean n_() {
      return true;
   }

   @Override
   public boolean bR() {
      if (super.bR()) {
         wn snowman = this.o.a(this, 5.0);
         return snowman == null;
      } else {
         return false;
      }
   }

   @Override
   public pw bz() {
      return pw.c;
   }
}
