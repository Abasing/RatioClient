public class tn extends tm {
   public float bm;
   public float bo;
   public float bp;
   public float bq;
   public float br = 1.0F;
   public int bs;
   public boolean bt;

   public tn(adm var1) {
      super(snowman);
      this.a(0.4F, 0.7F);
      this.bs = this.V.nextInt(6000) + 6000;
      this.i.a(0, new ra(this));
      this.i.a(1, new rv(this, 1.4));
      this.i.a(2, new qv(this, 1.0));
      this.i.a(3, new sh(this, 1.0, zy.N, false));
      this.i.a(4, new rc(this, 1.1));
      this.i.a(5, new rz(this, 1.0));
      this.i.a(6, new ri(this, wn.class, 6.0F));
      this.i.a(7, new ry(this));
   }

   @Override
   public float aS() {
      return this.K;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(4.0);
      this.a(vy.d).a(0.25);
   }

   @Override
   public void m() {
      super.m();
      this.bq = this.bm;
      this.bp = this.bo;
      this.bo = (float)(this.bo + (this.C ? -1 : 4) * 0.3);
      this.bo = ns.a(this.bo, 0.0F, 1.0F);
      if (!this.C && this.br < 1.0F) {
         this.br = 1.0F;
      }

      this.br = (float)(this.br * 0.9);
      if (!this.C && this.w < 0.0) {
         this.w *= 0.6;
      }

      this.bm = this.bm + this.br * 2.0F;
      if (!this.o.D && !this.j_() && !this.cl() && --this.bs <= 0) {
         this.a("mob.chicken.plop", 1.0F, (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         this.a(zy.aP, 1);
         this.bs = this.V.nextInt(6000) + 6000;
      }
   }

   @Override
   public void e(float var1, float var2) {
   }

   @Override
   protected String z() {
      return "mob.chicken.say";
   }

   @Override
   protected String bo() {
      return "mob.chicken.hurt";
   }

   @Override
   protected String bp() {
      return "mob.chicken.hurt";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.chicken.step", 0.15F, 1.0F);
   }

   @Override
   protected zw A() {
      return zy.G;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(3) + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(zy.G, 1);
      }

      if (this.at()) {
         this.a(zy.bl, 1);
      } else {
         this.a(zy.bk, 1);
      }
   }

   public tn b(ph var1) {
      return new tn(this.o);
   }

   @Override
   public boolean d(zx var1) {
      return snowman != null && snowman.b() == zy.N;
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.bt = snowman.n("IsChickenJockey");
      if (snowman.c("EggLayTime")) {
         this.bs = snowman.f("EggLayTime");
      }
   }

   @Override
   protected int b(wn var1) {
      return this.cl() ? 10 : super.b(snowman);
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("IsChickenJockey", this.bt);
      snowman.a("EggLayTime", this.bs);
   }

   @Override
   protected boolean C() {
      return this.cl() && this.l == null;
   }

   @Override
   public void al() {
      super.al();
      float snowman = ns.a(this.aI * (float) Math.PI / 180.0F);
      float snowmanx = ns.b(this.aI * (float) Math.PI / 180.0F);
      float snowmanxx = 0.1F;
      float snowmanxxx = 0.0F;
      this.l.b(this.s + snowmanxx * snowman, this.t + this.K * 0.5F + this.l.am() + snowmanxxx, this.u - snowmanxx * snowmanx);
      if (this.l instanceof pr) {
         ((pr)this.l).aI = this.aI;
      }
   }

   public boolean cl() {
      return this.bt;
   }

   public void l(boolean var1) {
      this.bt = snowman;
   }
}
