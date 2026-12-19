public class vn extends vv {
   private int a;
   private int b;
   private int c = 30;
   private int bm = 3;
   private int bn = 0;

   public vn(adm var1) {
      super(☃);
      this.i.a(1, new ra(this));
      this.i.a(2, new sf(this));
      this.i.a(3, new qs<>(this, ts.class, 6.0F, 1.0, 1.2));
      this.i.a(4, new rl(this, 1.0, false));
      this.i.a(5, new rz(this, 0.8));
      this.i.a(6, new ri(this, wn.class, 8.0F));
      this.i.a(6, new ry(this));
      this.bi.a(1, new sp<>(this, wn.class, true));
      this.bi.a(2, new sm(this, false));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.d).a(0.25);
   }

   @Override
   public int aE() {
      return this.u() == null ? 3 : 3 + (int)(this.bn() - 1.0F);
   }

   @Override
   public void e(float var1, float var2) {
      super.e(☃, ☃);
      this.b = (int)(this.b + ☃ * 1.5F);
      if (this.b > this.c - 5) {
         this.b = this.c - 5;
      }
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, Byte.valueOf((byte)-1));
      this.ac.a(17, Byte.valueOf((byte)0));
      this.ac.a(18, Byte.valueOf((byte)0));
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      if (this.ac.a(17) == 1) {
         ☃.a("powered", true);
      }

      ☃.a("Fuse", (short)this.c);
      ☃.a("ExplosionRadius", (byte)this.bm);
      ☃.a("ignited", this.cn());
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      this.ac.b(17, (byte)(☃.n("powered") ? 1 : 0));
      if (☃.b("Fuse", 99)) {
         this.c = ☃.e("Fuse");
      }

      if (☃.b("ExplosionRadius", 99)) {
         this.bm = ☃.d("ExplosionRadius");
      }

      if (☃.n("ignited")) {
         this.co();
      }
   }

   @Override
   public void t_() {
      if (this.ai()) {
         this.a = this.b;
         if (this.cn()) {
            this.a(1);
         }

         int ☃ = this.cm();
         if (☃ > 0 && this.b == 0) {
            this.a("creeper.primed", 1.0F, 0.5F);
         }

         this.b += ☃;
         if (this.b < 0) {
            this.b = 0;
         }

         if (this.b >= this.c) {
            this.b = this.c;
            this.cr();
         }
      }

      super.t_();
   }

   @Override
   protected String bo() {
      return "mob.creeper.say";
   }

   @Override
   protected String bp() {
      return "mob.creeper.death";
   }

   @Override
   public void a(ow var1) {
      super.a(☃);
      if (☃.j() instanceof wa) {
         int ☃ = zw.b(zy.cq);
         int ☃x = zw.b(zy.cB);
         int ☃xx = ☃ + this.V.nextInt(☃x - ☃ + 1);
         this.a(zw.b(☃xx), 1);
      } else if (☃.j() instanceof vn && ☃.j() != this && ((vn)☃.j()).n() && ((vn)☃.j()).cp()) {
         ((vn)☃.j()).cq();
         this.a(new zx(zy.bX, 1, 4), 0.0F);
      }
   }

   @Override
   public boolean r(pk var1) {
      return true;
   }

   public boolean n() {
      return this.ac.a(17) == 1;
   }

   public float a(float var1) {
      return (this.a + (this.b - this.a) * ☃) / (this.c - 2);
   }

   @Override
   protected zw A() {
      return zy.H;
   }

   public int cm() {
      return this.ac.a(16);
   }

   public void a(int var1) {
      this.ac.b(16, (byte)☃);
   }

   @Override
   public void a(uv var1) {
      super.a(☃);
      this.ac.b(17, (byte)1);
   }

   @Override
   protected boolean a(wn var1) {
      zx ☃ = ☃.bi.h();
      if (☃ != null && ☃.b() == zy.d) {
         this.o.a(this.s + 0.5, this.t + 0.5, this.u + 0.5, "fire.ignite", 1.0F, this.V.nextFloat() * 0.4F + 0.8F);
         ☃.bw();
         if (!this.o.D) {
            this.co();
            ☃.a(1, ☃);
            return true;
         }
      }

      return super.a(☃);
   }

   private void cr() {
      if (!this.o.D) {
         boolean ☃ = this.o.Q().b("mobGriefing");
         float ☃x = this.n() ? 2.0F : 1.0F;
         this.o.a(this, this.s, this.t, this.u, this.bm * ☃x, ☃);
         this.J();
      }
   }

   public boolean cn() {
      return this.ac.a(18) != 0;
   }

   public void co() {
      this.ac.b(18, (byte)1);
   }

   public boolean cp() {
      return this.bn < 1 && this.o.Q().b("doMobLoot");
   }

   public void cq() {
      this.bn++;
   }
}
