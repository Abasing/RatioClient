import java.util.Calendar;

public class wa extends vv implements vx {
   private sa a = new sa(this, 1.0, 20, 60, 15.0F);
   private rl b = new rl(this, wn.class, 1.2, false);

   public wa(adm var1) {
      super(snowman);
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
      if (snowman != null && !snowman.D) {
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
      if (super.r(snowman)) {
         if (this.cm() == 1 && snowman instanceof pr) {
            ((pr)snowman).c(new pf(pe.v.H, 200));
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
         float snowman = this.c(1.0F);
         cj snowmanx = new cj(this.s, (double)Math.round(this.t), this.u);
         if (snowman > 0.5F && this.V.nextFloat() * 30.0F < (snowman - 0.4F) * 2.0F && this.o.i(snowmanx)) {
            boolean snowmanxx = true;
            zx snowmanxxx = this.p(4);
            if (snowmanxxx != null) {
               if (snowmanxxx.e()) {
                  snowmanxxx.b(snowmanxxx.h() + this.V.nextInt(2));
                  if (snowmanxxx.h() >= snowmanxxx.j()) {
                     this.b(snowmanxxx);
                     this.c(4, null);
                  }
               }

               snowmanxx = false;
            }

            if (snowmanxx) {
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
         py snowman = (py)this.m;
         this.aI = snowman.aI;
      }
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      if (snowman.i() instanceof wq && snowman.j() instanceof wn) {
         wn snowman = (wn)snowman.j();
         double snowmanx = snowman.s - this.s;
         double snowmanxx = snowman.u - this.u;
         if (snowmanx * snowmanx + snowmanxx * snowmanxx >= 2500.0) {
            snowman.b(mr.v);
         }
      } else if (snowman.j() instanceof vn && ((vn)snowman.j()).n() && ((vn)snowman.j()).cp()) {
         ((vn)snowman.j()).cq();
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
         int snowman = this.V.nextInt(3 + snowman) - 1;

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            this.a(zy.h, 1);
         }
      } else {
         int snowman = this.V.nextInt(3 + snowman);

         for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
            this.a(zy.g, 1);
         }
      }

      int snowman = this.V.nextInt(3 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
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
      super.a(snowman);
      this.c(0, new zx(zy.f));
   }

   @Override
   public pu a(ok var1, pu var2) {
      snowman = super.a(snowman, snowman);
      if (this.o.t instanceof ann && this.bc().nextInt(5) > 0) {
         this.i.a(4, this.b);
         this.a(1);
         this.c(0, new zx(zy.q));
         this.a(vy.e).a(4.0);
      } else {
         this.i.a(4, this.a);
         this.a(snowman);
         this.b(snowman);
      }

      this.j(this.V.nextFloat() < 0.55F * snowman.c());
      if (this.p(4) == null) {
         Calendar snowman = this.o.Y();
         if (snowman.get(2) + 1 == 10 && snowman.get(5) == 31 && this.V.nextFloat() < 0.25F) {
            this.c(4, new zx(this.V.nextFloat() < 0.1F ? afi.aZ : afi.aU));
            this.bj[4] = 0.0F;
         }
      }

      return snowman;
   }

   @Override
   public void n() {
      this.i.a(this.b);
      this.i.a(this.a);
      zx snowman = this.bA();
      if (snowman != null && snowman.b() == zy.f) {
         this.i.a(4, this.a);
      } else {
         this.i.a(4, this.b);
      }
   }

   @Override
   public void a(pr var1, float var2) {
      wq snowman = new wq(this.o, this, snowman, 1.6F, 14 - this.o.aa().a() * 4);
      int snowmanx = ack.a(aci.v.B, this.bA());
      int snowmanxx = ack.a(aci.w.B, this.bA());
      snowman.b(snowman * 2.0F + (this.V.nextGaussian() * 0.25 + this.o.aa().a() * 0.11F));
      if (snowmanx > 0) {
         snowman.b(snowman.j() + snowmanx * 0.5 + 0.5);
      }

      if (snowmanxx > 0) {
         snowman.a(snowmanxx);
      }

      if (ack.a(aci.x.B, this.bA()) > 0 || this.cm() == 1) {
         snowman.e(100);
      }

      this.a("random.bow", 1.0F, 1.0F / (this.bc().nextFloat() * 0.4F + 0.8F));
      this.o.d(snowman);
   }

   public int cm() {
      return this.ac.a(13);
   }

   public void a(int var1) {
      this.ac.b(13, (byte)snowman);
      this.ab = snowman == 1;
      if (snowman == 1) {
         this.a(0.72F, 2.535F);
      } else {
         this.a(0.6F, 1.95F);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("SkeletonType", 99)) {
         int snowman = snowman.d("SkeletonType");
         this.a(snowman);
      }

      this.n();
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("SkeletonType", (byte)this.cm());
   }

   @Override
   public void c(int var1, zx var2) {
      super.c(snowman, snowman);
      if (!this.o.D && snowman == 0) {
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
