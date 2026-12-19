import java.util.Calendar;

public class wa extends vv implements vx {
   private sa a = new sa(this, 1.0, 20, 60, 15.0F);
   private rl b = new rl(this, wn.class, 1.2, false);

   public wa(adm var1) {
      super(☃);
      this.i.a(1, new ra(this));
      this.i.a(2, new sc(this));
      this.i.a(3, new qz(this, 1.0));
      this.i.a(3, new qs<>(this, ua.class, 6.0F, 1.0, 1.2));
      this.i.a(4, new rz(this, 1.0));
      this.i.a(6, new ri(this, wn.class, 8.0F));
      this.i.a(6, new ry(this));
      this.bi.a(1, new sm(this, false));
      this.bi.a(2, new sp<>(this, wn.class, true));
      this.bi.a(3, new sp<>(this, ty.class, true));
      if (☃ != null && !☃.D) {
         this.n();
      }
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.d).a(0.25);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(13, new Byte((byte)0));
   }

   @Override
   protected String z() {
      return "mob.skeleton.say";
   }

   @Override
   protected String bo() {
      return "mob.skeleton.hurt";
   }

   @Override
   protected String bp() {
      return "mob.skeleton.death";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.skeleton.step", 0.15F, 1.0F);
   }

   @Override
   public boolean r(pk var1) {
      if (super.r(☃)) {
         if (this.cm() == 1 && ☃ instanceof pr) {
            ((pr)☃).c(new pf(pe.v.H, 200));
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public pw bz() {
      return pw.b;
   }

   @Override
   public void m() {
      if (this.o.w() && !this.o.D) {
         float ☃ = this.c(1.0F);
         cj ☃x = new cj(this.s, (double)Math.round(this.t), this.u);
         if (☃ > 0.5F && this.V.nextFloat() * 30.0F < (☃ - 0.4F) * 2.0F && this.o.i(☃x)) {
            boolean ☃xx = true;
            zx ☃xxx = this.p(4);
            if (☃xxx != null) {
               if (☃xxx.e()) {
                  ☃xxx.b(☃xxx.h() + this.V.nextInt(2));
                  if (☃xxx.h() >= ☃xxx.j()) {
                     this.b(☃xxx);
                     this.c(4, null);
                  }
               }

               ☃xx = false;
            }

            if (☃xx) {
               this.e(8);
            }
         }
      }

      if (this.o.D && this.cm() == 1) {
         this.a(0.72F, 2.535F);
      }

      super.m();
   }

   @Override
   public void ak() {
      super.ak();
      if (this.m instanceof py) {
         py ☃ = (py)this.m;
         this.aI = ☃.aI;
      }
   }

   @Override
   public void a(ow var1) {
      super.a(☃);
      if (☃.i() instanceof wq && ☃.j() instanceof wn) {
         wn ☃ = (wn)☃.j();
         double ☃x = ☃.s - this.s;
         double ☃xx = ☃.u - this.u;
         if (☃x * ☃x + ☃xx * ☃xx >= 2500.0) {
            ☃.b(mr.v);
         }
      } else if (☃.j() instanceof vn && ((vn)☃.j()).n() && ((vn)☃.j()).cp()) {
         ((vn)☃.j()).cq();
         this.a(new zx(zy.bX, 1, this.cm() == 1 ? 1 : 0), 0.0F);
      }
   }

   @Override
   protected zw A() {
      return zy.g;
   }

   @Override
   protected void b(boolean var1, int var2) {
      if (this.cm() == 1) {
         int ☃ = this.V.nextInt(3 + ☃) - 1;

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            this.a(zy.h, 1);
         }
      } else {
         int ☃ = this.V.nextInt(3 + ☃);

         for (int ☃x = 0; ☃x < ☃; ☃x++) {
            this.a(zy.g, 1);
         }
      }

      int ☃ = this.V.nextInt(3 + ☃);

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         this.a(zy.aX, 1);
      }
   }

   @Override
   protected void bq() {
      if (this.cm() == 1) {
         this.a(new zx(zy.bX, 1, 1), 0.0F);
      }
   }

   @Override
   protected void a(ok var1) {
      super.a(☃);
      this.c(0, new zx(zy.f));
   }

   @Override
   public pu a(ok var1, pu var2) {
      ☃ = super.a(☃, ☃);
      if (this.o.t instanceof ann && this.bc().nextInt(5) > 0) {
         this.i.a(4, this.b);
         this.a(1);
         this.c(0, new zx(zy.q));
         this.a(vy.e).a(4.0);
      } else {
         this.i.a(4, this.a);
         this.a(☃);
         this.b(☃);
      }

      this.j(this.V.nextFloat() < 0.55F * ☃.c());
      if (this.p(4) == null) {
         Calendar ☃ = this.o.Y();
         if (☃.get(2) + 1 == 10 && ☃.get(5) == 31 && this.V.nextFloat() < 0.25F) {
            this.c(4, new zx(this.V.nextFloat() < 0.1F ? afi.aZ : afi.aU));
            this.bj[4] = 0.0F;
         }
      }

      return ☃;
   }

   @Override
   public void n() {
      this.i.a(this.b);
      this.i.a(this.a);
      zx ☃ = this.bA();
      if (☃ != null && ☃.b() == zy.f) {
         this.i.a(4, this.a);
      } else {
         this.i.a(4, this.b);
      }
   }

   @Override
   public void a(pr var1, float var2) {
      wq ☃ = new wq(this.o, this, ☃, 1.6F, 14 - this.o.aa().a() * 4);
      int ☃x = ack.a(aci.v.B, this.bA());
      int ☃xx = ack.a(aci.w.B, this.bA());
      ☃.b(☃ * 2.0F + (this.V.nextGaussian() * 0.25 + this.o.aa().a() * 0.11F));
      if (☃x > 0) {
         ☃.b(☃.j() + ☃x * 0.5 + 0.5);
      }

      if (☃xx > 0) {
         ☃.a(☃xx);
      }

      if (ack.a(aci.x.B, this.bA()) > 0 || this.cm() == 1) {
         ☃.e(100);
      }

      this.a("random.bow", 1.0F, 1.0F / (this.bc().nextFloat() * 0.4F + 0.8F));
      this.o.d(☃);
   }

   public int cm() {
      return this.ac.a(13);
   }

   public void a(int var1) {
      this.ac.b(13, (byte)☃);
      this.ab = ☃ == 1;
      if (☃ == 1) {
         this.a(0.72F, 2.535F);
      } else {
         this.a(0.6F, 1.95F);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("SkeletonType", 99)) {
         int ☃ = ☃.d("SkeletonType");
         this.a(☃);
      }

      this.n();
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("SkeletonType", (byte)this.cm());
   }

   @Override
   public void c(int var1, zx var2) {
      super.c(☃, ☃);
      if (!this.o.D && ☃ == 0) {
         this.n();
      }
   }

   @Override
   public float aS() {
      return this.cm() == 1 ? super.aS() : 1.74F;
   }

   @Override
   public double am() {
      return this.j_() ? 0.0 : -0.35;
   }
}
