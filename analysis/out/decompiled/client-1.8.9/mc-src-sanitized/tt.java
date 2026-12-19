public class tt extends tm {
   private final qw bm;

   public tt(adm var1) {
      super(snowman);
      this.a(0.9F, 0.9F);
      ((sv)this.s()).a(true);
      this.i.a(0, new ra(this));
      this.i.a(1, new rv(this, 1.25));
      this.i.a(2, this.bm = new qw(this, 0.3F));
      this.i.a(3, new qv(this, 1.0));
      this.i.a(4, new sh(this, 1.2, zy.bY, false));
      this.i.a(4, new sh(this, 1.2, zy.bR, false));
      this.i.a(5, new rc(this, 1.1));
      this.i.a(6, new rz(this, 1.0));
      this.i.a(7, new ri(this, wn.class, 6.0F));
      this.i.a(8, new ry(this));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(10.0);
      this.a(vy.d).a(0.25);
   }

   @Override
   public boolean bW() {
      zx snowman = ((wn)this.l).bA();
      return snowman != null && snowman.b() == zy.bY;
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Byte.valueOf((byte)0));
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Saddle", this.cl());
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.l(snowman.n("Saddle"));
   }

   @Override
   protected String z() {
      return "mob.pig.say";
   }

   @Override
   protected String bo() {
      return "mob.pig.say";
   }

   @Override
   protected String bp() {
      return "mob.pig.death";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.pig.step", 0.15F, 1.0F);
   }

   @Override
   public boolean a(wn var1) {
      if (super.a(snowman)) {
         return true;
      } else if (!this.cl() || this.o.D || this.l != null && this.l != snowman) {
         return false;
      } else {
         snowman.a(this);
         return true;
      }
   }

   @Override
   protected zw A() {
      return this.at() ? zy.am : zy.al;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(3) + 1 + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         if (this.at()) {
            this.a(zy.am, 1);
         } else {
            this.a(zy.al, 1);
         }
      }

      if (this.cl()) {
         this.a(zy.aA, 1);
      }
   }

   public boolean cl() {
      return (this.ac.a(16) & 1) != 0;
   }

   public void l(boolean var1) {
      if (snowman) {
         this.ac.b(16, (byte)1);
      } else {
         this.ac.b(16, (byte)0);
      }
   }

   @Override
   public void a(uv var1) {
      if (!this.o.D && !this.I) {
         vw snowman = new vw(this.o);
         snowman.c(0, new zx(zy.B));
         snowman.b(this.s, this.t, this.u, this.y, this.z);
         snowman.k(this.ce());
         if (this.l_()) {
            snowman.a(this.aM());
            snowman.g(this.aN());
         }

         this.o.d(snowman);
         this.J();
      }
   }

   @Override
   public void e(float var1, float var2) {
      super.e(snowman, snowman);
      if (snowman > 5.0F && this.l instanceof wn) {
         ((wn)this.l).b(mr.u);
      }
   }

   public tt b(ph var1) {
      return new tt(this.o);
   }

   @Override
   public boolean d(zx var1) {
      return snowman != null && snowman.b() == zy.bR;
   }

   public qw cm() {
      return this.bm;
   }
}
