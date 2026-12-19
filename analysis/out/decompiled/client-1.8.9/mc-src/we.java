import java.util.Calendar;
import java.util.List;
import java.util.UUID;

public class we extends vv {
   protected static final qb a = new qj(null, "zombie.spawnReinforcements", 0.0, 0.0, 1.0).a("Spawn Reinforcements Chance");
   private static final UUID b = UUID.fromString("B9766B59-9566-4402-BC1F-2EE2A276D836");
   private static final qd c = new qd(b, "Baby speed boost", 0.5, 1);
   private final qu bm = new qu(this);
   private int bn;
   private boolean bo = false;
   private float bp = -1.0F;
   private float bq;

   public we(adm var1) {
      super(☃);
      ((sv)this.s()).b(true);
      this.i.a(0, new ra(this));
      this.i.a(2, new rl(this, wn.class, 1.0, false));
      this.i.a(5, new rp(this, 1.0));
      this.i.a(7, new rz(this, 1.0));
      this.i.a(8, new ri(this, wn.class, 8.0F));
      this.i.a(8, new ry(this));
      this.n();
      this.a(0.6F, 1.95F);
   }

   @Override
   protected void n() {
      this.i.a(4, new rl(this, wi.class, 1.0, true));
      this.i.a(4, new rl(this, ty.class, 1.0, true));
      this.i.a(6, new rn(this, 1.0, false));
      this.bi.a(1, new sm(this, true, vw.class));
      this.bi.a(2, new sp<>(this, wn.class, true));
      this.bi.a(2, new sp<>(this, wi.class, false));
      this.bi.a(2, new sp<>(this, ty.class, true));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.b).a(35.0);
      this.a(vy.d).a(0.23F);
      this.a(vy.e).a(3.0);
      this.by().b(a).a(this.V.nextDouble() * 0.1F);
   }

   @Override
   protected void h() {
      super.h();
      this.H().a(12, Byte.valueOf((byte)0));
      this.H().a(13, Byte.valueOf((byte)0));
      this.H().a(14, Byte.valueOf((byte)0));
   }

   @Override
   public int br() {
      int ☃ = super.br() + 2;
      if (☃ > 20) {
         ☃ = 20;
      }

      return ☃;
   }

   public boolean cn() {
      return this.bo;
   }

   public void a(boolean var1) {
      if (this.bo != ☃) {
         this.bo = ☃;
         if (☃) {
            this.i.a(1, this.bm);
         } else {
            this.i.a(this.bm);
         }
      }
   }

   @Override
   public boolean j_() {
      return this.H().a(12) == 1;
   }

   @Override
   protected int b(wn var1) {
      if (this.j_()) {
         this.b_ = (int)(this.b_ * 2.5F);
      }

      return super.b(☃);
   }

   public void l(boolean var1) {
      this.H().b(12, (byte)(☃ ? 1 : 0));
      if (this.o != null && !this.o.D) {
         qc ☃ = this.a(vy.d);
         ☃.c(c);
         if (☃) {
            ☃.b(c);
         }
      }

      this.n(☃);
   }

   public boolean co() {
      return this.H().a(13) == 1;
   }

   public void m(boolean var1) {
      this.H().b(13, (byte)(☃ ? 1 : 0));
   }

   @Override
   public void m() {
      if (this.o.w() && !this.o.D && !this.j_()) {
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

      if (this.au() && this.u() != null && this.m instanceof tn) {
         ((ps)this.m).s().a(this.s().j(), 1.5);
      }

      super.m();
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (super.a(☃, ☃)) {
         pr ☃ = this.u();
         if (☃ == null && ☃.j() instanceof pr) {
            ☃ = (pr)☃.j();
         }

         if (☃ != null && this.o.aa() == oj.d && this.V.nextFloat() < this.a(a).e()) {
            int ☃x = ns.c(this.s);
            int ☃xx = ns.c(this.t);
            int ☃xxx = ns.c(this.u);
            we ☃xxxx = new we(this.o);

            for (int ☃xxxxx = 0; ☃xxxxx < 50; ☃xxxxx++) {
               int ☃xxxxxx = ☃x + ns.a(this.V, 7, 40) * ns.a(this.V, -1, 1);
               int ☃xxxxxxx = ☃xx + ns.a(this.V, 7, 40) * ns.a(this.V, -1, 1);
               int ☃xxxxxxxx = ☃xxx + ns.a(this.V, 7, 40) * ns.a(this.V, -1, 1);
               if (adm.a(this.o, new cj(☃xxxxxx, ☃xxxxxxx - 1, ☃xxxxxxxx)) && this.o.l(new cj(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx)) < 10) {
                  ☃xxxx.b(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx);
                  if (!this.o.b(☃xxxxxx, ☃xxxxxxx, ☃xxxxxxxx, 7.0)
                     && this.o.a(☃xxxx.aR(), ☃xxxx)
                     && this.o.a(☃xxxx, ☃xxxx.aR()).isEmpty()
                     && !this.o.d(☃xxxx.aR())) {
                     this.o.d(☃xxxx);
                     ☃xxxx.d(☃);
                     ☃xxxx.a(this.o.E(new cj(☃xxxx)), null);
                     this.a(a).b(new qd("Zombie reinforcement caller charge", -0.05F, 0));
                     ☃xxxx.a(a).b(new qd("Zombie reinforcement callee charge", -0.05F, 0));
                     break;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void t_() {
      if (!this.o.D && this.cp()) {
         int ☃ = this.cr();
         this.bn -= ☃;
         if (this.bn <= 0) {
            this.cq();
         }
      }

      super.t_();
   }

   @Override
   public boolean r(pk var1) {
      boolean ☃ = super.r(☃);
      if (☃) {
         int ☃x = this.o.aa().a();
         if (this.bA() == null && this.at() && this.V.nextFloat() < ☃x * 0.3F) {
            ☃.e(2 * ☃x);
         }
      }

      return ☃;
   }

   @Override
   protected String z() {
      return "mob.zombie.say";
   }

   @Override
   protected String bo() {
      return "mob.zombie.hurt";
   }

   @Override
   protected String bp() {
      return "mob.zombie.death";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.zombie.step", 0.15F, 1.0F);
   }

   @Override
   protected zw A() {
      return zy.bt;
   }

   @Override
   public pw bz() {
      return pw.b;
   }

   @Override
   protected void bq() {
      switch (this.V.nextInt(3)) {
         case 0:
            this.a(zy.j, 1);
            break;
         case 1:
            this.a(zy.bR, 1);
            break;
         case 2:
            this.a(zy.bS, 1);
      }
   }

   @Override
   protected void a(ok var1) {
      super.a(☃);
      if (this.V.nextFloat() < (this.o.aa() == oj.d ? 0.05F : 0.01F)) {
         int ☃ = this.V.nextInt(3);
         if (☃ == 0) {
            this.c(0, new zx(zy.l));
         } else {
            this.c(0, new zx(zy.a));
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      if (this.j_()) {
         ☃.a("IsBaby", true);
      }

      if (this.co()) {
         ☃.a("IsVillager", true);
      }

      ☃.a("ConversionTime", this.cp() ? this.bn : -1);
      ☃.a("CanBreakDoors", this.cn());
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.n("IsBaby")) {
         this.l(true);
      }

      if (☃.n("IsVillager")) {
         this.m(true);
      }

      if (☃.b("ConversionTime", 99) && ☃.f("ConversionTime") > -1) {
         this.a(☃.f("ConversionTime"));
      }

      this.a(☃.n("CanBreakDoors"));
   }

   @Override
   public void a(pr var1) {
      super.a(☃);
      if ((this.o.aa() == oj.c || this.o.aa() == oj.d) && ☃ instanceof wi) {
         if (this.o.aa() != oj.d && this.V.nextBoolean()) {
            return;
         }

         ps ☃ = (ps)☃;
         we ☃x = new we(this.o);
         ☃x.m(☃);
         this.o.e(☃);
         ☃x.a(this.o.E(new cj(☃x)), null);
         ☃x.m(true);
         if (☃.j_()) {
            ☃x.l(true);
         }

         ☃x.k(☃.ce());
         if (☃.l_()) {
            ☃x.a(☃.aM());
            ☃x.g(☃.aN());
         }

         this.o.d(☃x);
         this.o.a(null, 1016, new cj((int)this.s, (int)this.t, (int)this.u), 0);
      }
   }

   @Override
   public float aS() {
      float ☃ = 1.74F;
      if (this.j_()) {
         ☃ = (float)(☃ - 0.81);
      }

      return ☃;
   }

   @Override
   protected boolean a(zx var1) {
      return ☃.b() == zy.aP && this.j_() && this.au() ? false : super.a(☃);
   }

   @Override
   public pu a(ok var1, pu var2) {
      ☃ = super.a(☃, ☃);
      float ☃ = ☃.c();
      this.j(this.V.nextFloat() < 0.55F * ☃);
      if (☃ == null) {
         ☃ = new we.a(this.o.s.nextFloat() < 0.05F, this.o.s.nextFloat() < 0.05F);
      }

      if (☃ instanceof we.a) {
         we.a ☃x = (we.a)☃;
         if (☃x.b) {
            this.m(true);
         }

         if (☃x.a) {
            this.l(true);
            if (this.o.s.nextFloat() < 0.05) {
               List<tn> ☃xx = this.o.a(tn.class, this.aR().b(5.0, 3.0, 5.0), po.b);
               if (!☃xx.isEmpty()) {
                  tn ☃xxx = ☃xx.get(0);
                  ☃xxx.l(true);
                  this.a(☃xxx);
               }
            } else if (this.o.s.nextFloat() < 0.05) {
               tn ☃xx = new tn(this.o);
               ☃xx.b(this.s, this.t, this.u, this.y, 0.0F);
               ☃xx.a(☃, null);
               ☃xx.l(true);
               this.o.d(☃xx);
               this.a(☃xx);
            }
         }
      }

      this.a(this.V.nextFloat() < ☃ * 0.1F);
      this.a(☃);
      this.b(☃);
      if (this.p(4) == null) {
         Calendar ☃xx = this.o.Y();
         if (☃xx.get(2) + 1 == 10 && ☃xx.get(5) == 31 && this.V.nextFloat() < 0.25F) {
            this.c(4, new zx(this.V.nextFloat() < 0.1F ? afi.aZ : afi.aU));
            this.bj[4] = 0.0F;
         }
      }

      this.a(vy.c).b(new qd("Random spawn bonus", this.V.nextDouble() * 0.05F, 0));
      double ☃xx = this.V.nextDouble() * 1.5 * ☃;
      if (☃xx > 1.0) {
         this.a(vy.b).b(new qd("Random zombie-spawn bonus", ☃xx, 2));
      }

      if (this.V.nextFloat() < ☃ * 0.05F) {
         this.a(a).b(new qd("Leader zombie bonus", this.V.nextDouble() * 0.25 + 0.5, 0));
         this.a(vy.a).b(new qd("Leader zombie bonus", this.V.nextDouble() * 3.0 + 1.0, 2));
         this.a(true);
      }

      return ☃;
   }

   @Override
   public boolean a(wn var1) {
      zx ☃ = ☃.bZ();
      if (☃ != null && ☃.b() == zy.ao && ☃.i() == 0 && this.co() && this.a(pe.t)) {
         if (!☃.bA.d) {
            ☃.b--;
         }

         if (☃.b <= 0) {
            ☃.bi.a(☃.bi.c, null);
         }

         if (!this.o.D) {
            this.a(this.V.nextInt(2401) + 3600);
         }

         return true;
      } else {
         return false;
      }
   }

   protected void a(int var1) {
      this.bn = ☃;
      this.H().b(14, (byte)1);
      this.m(pe.t.H);
      this.c(new pf(pe.g.H, ☃, Math.min(this.o.aa().a() - 1, 0)));
      this.o.a(this, (byte)16);
   }

   @Override
   public void a(byte var1) {
      if (☃ == 16) {
         if (!this.R()) {
            this.o.a(this.s + 0.5, this.t + 0.5, this.u + 0.5, "mob.zombie.remedy", 1.0F + this.V.nextFloat(), this.V.nextFloat() * 0.7F + 0.3F, false);
         }
      } else {
         super.a(☃);
      }
   }

   @Override
   protected boolean C() {
      return !this.cp();
   }

   public boolean cp() {
      return this.H().a(14) == 1;
   }

   protected void cq() {
      wi ☃ = new wi(this.o);
      ☃.m(this);
      ☃.a(this.o.E(new cj(☃)), null);
      ☃.cp();
      if (this.j_()) {
         ☃.b(-24000);
      }

      this.o.e(this);
      ☃.k(this.ce());
      if (this.l_()) {
         ☃.a(this.aM());
         ☃.g(this.aN());
      }

      this.o.d(☃);
      ☃.c(new pf(pe.k.H, 200, 0));
      this.o.a(null, 1017, new cj((int)this.s, (int)this.t, (int)this.u), 0);
   }

   protected int cr() {
      int ☃ = 1;
      if (this.V.nextFloat() < 0.01F) {
         int ☃x = 0;
         cj.a ☃xx = new cj.a();

         for (int ☃xxx = (int)this.s - 4; ☃xxx < (int)this.s + 4 && ☃x < 14; ☃xxx++) {
            for (int ☃xxxx = (int)this.t - 4; ☃xxxx < (int)this.t + 4 && ☃x < 14; ☃xxxx++) {
               for (int ☃xxxxx = (int)this.u - 4; ☃xxxxx < (int)this.u + 4 && ☃x < 14; ☃xxxxx++) {
                  afh ☃xxxxxx = this.o.p(☃xx.c(☃xxx, ☃xxxx, ☃xxxxx)).c();
                  if (☃xxxxxx == afi.bi || ☃xxxxxx == afi.C) {
                     if (this.V.nextFloat() < 0.3F) {
                        ☃++;
                     }

                     ☃x++;
                  }
               }
            }
         }
      }

      return ☃;
   }

   public void n(boolean var1) {
      this.a(☃ ? 0.5F : 1.0F);
   }

   @Override
   protected final void a(float var1, float var2) {
      boolean ☃ = this.bp > 0.0F && this.bq > 0.0F;
      this.bp = ☃;
      this.bq = ☃;
      if (!☃) {
         this.a(1.0F);
      }
   }

   protected final void a(float var1) {
      super.a(this.bp * ☃, this.bq * ☃);
   }

   @Override
   public double am() {
      return this.j_() ? 0.0 : -0.35;
   }

   @Override
   public void a(ow var1) {
      super.a(☃);
      if (☃.j() instanceof vn && !(this instanceof vw) && ((vn)☃.j()).n() && ((vn)☃.j()).cp()) {
         ((vn)☃.j()).cq();
         this.a(new zx(zy.bX, 1, 2), 0.0F);
      }
   }

   class a implements pu {
      public boolean a = false;
      public boolean b = false;

      private a(boolean var2, boolean var3) {
         this.a = ☃;
         this.b = ☃;
      }
   }
}
