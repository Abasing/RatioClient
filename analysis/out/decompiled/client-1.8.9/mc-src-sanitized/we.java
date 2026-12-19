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
      super(snowman);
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
      int snowman = super.br() + 2;
      if (snowman > 20) {
         snowman = 20;
      }

      return snowman;
   }

   public boolean cn() {
      return this.bo;
   }

   public void a(boolean var1) {
      if (this.bo != snowman) {
         this.bo = snowman;
         if (snowman) {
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

      return super.b(snowman);
   }

   public void l(boolean var1) {
      this.H().b(12, (byte)(snowman ? 1 : 0));
      if (this.o != null && !this.o.D) {
         qc snowman = this.a(vy.d);
         snowman.c(c);
         if (snowman) {
            snowman.b(c);
         }
      }

      this.n(snowman);
   }

   public boolean co() {
      return this.H().a(13) == 1;
   }

   public void m(boolean var1) {
      this.H().b(13, (byte)(snowman ? 1 : 0));
   }

   @Override
   public void m() {
      if (this.o.w() && !this.o.D && !this.j_()) {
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

      if (this.au() && this.u() != null && this.m instanceof tn) {
         ((ps)this.m).s().a(this.s().j(), 1.5);
      }

      super.m();
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (super.a(snowman, snowman)) {
         pr snowman = this.u();
         if (snowman == null && snowman.j() instanceof pr) {
            snowman = (pr)snowman.j();
         }

         if (snowman != null && this.o.aa() == oj.d && this.V.nextFloat() < this.a(a).e()) {
            int snowmanx = ns.c(this.s);
            int snowmanxx = ns.c(this.t);
            int snowmanxxx = ns.c(this.u);
            we snowmanxxxx = new we(this.o);

            for (int snowmanxxxxx = 0; snowmanxxxxx < 50; snowmanxxxxx++) {
               int snowmanxxxxxx = snowmanx + ns.a(this.V, 7, 40) * ns.a(this.V, -1, 1);
               int snowmanxxxxxxx = snowmanxx + ns.a(this.V, 7, 40) * ns.a(this.V, -1, 1);
               int snowmanxxxxxxxx = snowmanxxx + ns.a(this.V, 7, 40) * ns.a(this.V, -1, 1);
               if (adm.a(this.o, new cj(snowmanxxxxxx, snowmanxxxxxxx - 1, snowmanxxxxxxxx)) && this.o.l(new cj(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx)) < 10) {
                  snowmanxxxx.b(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx);
                  if (!this.o.b(snowmanxxxxxx, snowmanxxxxxxx, snowmanxxxxxxxx, 7.0)
                     && this.o.a(snowmanxxxx.aR(), snowmanxxxx)
                     && this.o.a(snowmanxxxx, snowmanxxxx.aR()).isEmpty()
                     && !this.o.d(snowmanxxxx.aR())) {
                     this.o.d(snowmanxxxx);
                     snowmanxxxx.d(snowman);
                     snowmanxxxx.a(this.o.E(new cj(snowmanxxxx)), null);
                     this.a(a).b(new qd("Zombie reinforcement caller charge", -0.05F, 0));
                     snowmanxxxx.a(a).b(new qd("Zombie reinforcement callee charge", -0.05F, 0));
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
         int snowman = this.cr();
         this.bn -= snowman;
         if (this.bn <= 0) {
            this.cq();
         }
      }

      super.t_();
   }

   @Override
   public boolean r(pk var1) {
      boolean snowman = super.r(snowman);
      if (snowman) {
         int snowmanx = this.o.aa().a();
         if (this.bA() == null && this.at() && this.V.nextFloat() < snowmanx * 0.3F) {
            snowman.e(2 * snowmanx);
         }
      }

      return snowman;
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
      super.a(snowman);
      if (this.V.nextFloat() < (this.o.aa() == oj.d ? 0.05F : 0.01F)) {
         int snowman = this.V.nextInt(3);
         if (snowman == 0) {
            this.c(0, new zx(zy.l));
         } else {
            this.c(0, new zx(zy.a));
         }
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      if (this.j_()) {
         snowman.a("IsBaby", true);
      }

      if (this.co()) {
         snowman.a("IsVillager", true);
      }

      snowman.a("ConversionTime", this.cp() ? this.bn : -1);
      snowman.a("CanBreakDoors", this.cn());
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.n("IsBaby")) {
         this.l(true);
      }

      if (snowman.n("IsVillager")) {
         this.m(true);
      }

      if (snowman.b("ConversionTime", 99) && snowman.f("ConversionTime") > -1) {
         this.a(snowman.f("ConversionTime"));
      }

      this.a(snowman.n("CanBreakDoors"));
   }

   @Override
   public void a(pr var1) {
      super.a(snowman);
      if ((this.o.aa() == oj.c || this.o.aa() == oj.d) && snowman instanceof wi) {
         if (this.o.aa() != oj.d && this.V.nextBoolean()) {
            return;
         }

         ps snowman = (ps)snowman;
         we snowmanx = new we(this.o);
         snowmanx.m(snowman);
         this.o.e(snowman);
         snowmanx.a(this.o.E(new cj(snowmanx)), null);
         snowmanx.m(true);
         if (snowman.j_()) {
            snowmanx.l(true);
         }

         snowmanx.k(snowman.ce());
         if (snowman.l_()) {
            snowmanx.a(snowman.aM());
            snowmanx.g(snowman.aN());
         }

         this.o.d(snowmanx);
         this.o.a(null, 1016, new cj((int)this.s, (int)this.t, (int)this.u), 0);
      }
   }

   @Override
   public float aS() {
      float snowman = 1.74F;
      if (this.j_()) {
         snowman = (float)(snowman - 0.81);
      }

      return snowman;
   }

   @Override
   protected boolean a(zx var1) {
      return snowman.b() == zy.aP && this.j_() && this.au() ? false : super.a(snowman);
   }

   @Override
   public pu a(ok var1, pu var2) {
      snowman = super.a(snowman, snowman);
      float snowman = snowman.c();
      this.j(this.V.nextFloat() < 0.55F * snowman);
      if (snowman == null) {
         snowman = new we.a(this.o.s.nextFloat() < 0.05F, this.o.s.nextFloat() < 0.05F);
      }

      if (snowman instanceof we.a) {
         we.a snowmanx = (we.a)snowman;
         if (snowmanx.b) {
            this.m(true);
         }

         if (snowmanx.a) {
            this.l(true);
            if (this.o.s.nextFloat() < 0.05) {
               List<tn> snowmanxx = this.o.a(tn.class, this.aR().b(5.0, 3.0, 5.0), po.b);
               if (!snowmanxx.isEmpty()) {
                  tn snowmanxxx = snowmanxx.get(0);
                  snowmanxxx.l(true);
                  this.a(snowmanxxx);
               }
            } else if (this.o.s.nextFloat() < 0.05) {
               tn snowmanxx = new tn(this.o);
               snowmanxx.b(this.s, this.t, this.u, this.y, 0.0F);
               snowmanxx.a(snowman, null);
               snowmanxx.l(true);
               this.o.d(snowmanxx);
               this.a(snowmanxx);
            }
         }
      }

      this.a(this.V.nextFloat() < snowman * 0.1F);
      this.a(snowman);
      this.b(snowman);
      if (this.p(4) == null) {
         Calendar snowmanxx = this.o.Y();
         if (snowmanxx.get(2) + 1 == 10 && snowmanxx.get(5) == 31 && this.V.nextFloat() < 0.25F) {
            this.c(4, new zx(this.V.nextFloat() < 0.1F ? afi.aZ : afi.aU));
            this.bj[4] = 0.0F;
         }
      }

      this.a(vy.c).b(new qd("Random spawn bonus", this.V.nextDouble() * 0.05F, 0));
      double snowmanxx = this.V.nextDouble() * 1.5 * snowman;
      if (snowmanxx > 1.0) {
         this.a(vy.b).b(new qd("Random zombie-spawn bonus", snowmanxx, 2));
      }

      if (this.V.nextFloat() < snowman * 0.05F) {
         this.a(a).b(new qd("Leader zombie bonus", this.V.nextDouble() * 0.25 + 0.5, 0));
         this.a(vy.a).b(new qd("Leader zombie bonus", this.V.nextDouble() * 3.0 + 1.0, 2));
         this.a(true);
      }

      return snowman;
   }

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bZ();
      if (snowman != null && snowman.b() == zy.ao && snowman.i() == 0 && this.co() && this.a(pe.t)) {
         if (!snowman.bA.d) {
            snowman.b--;
         }

         if (snowman.b <= 0) {
            snowman.bi.a(snowman.bi.c, null);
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
      this.bn = snowman;
      this.H().b(14, (byte)1);
      this.m(pe.t.H);
      this.c(new pf(pe.g.H, snowman, Math.min(this.o.aa().a() - 1, 0)));
      this.o.a(this, (byte)16);
   }

   @Override
   public void a(byte var1) {
      if (snowman == 16) {
         if (!this.R()) {
            this.o.a(this.s + 0.5, this.t + 0.5, this.u + 0.5, "mob.zombie.remedy", 1.0F + this.V.nextFloat(), this.V.nextFloat() * 0.7F + 0.3F, false);
         }
      } else {
         super.a(snowman);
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
      wi snowman = new wi(this.o);
      snowman.m(this);
      snowman.a(this.o.E(new cj(snowman)), null);
      snowman.cp();
      if (this.j_()) {
         snowman.b(-24000);
      }

      this.o.e(this);
      snowman.k(this.ce());
      if (this.l_()) {
         snowman.a(this.aM());
         snowman.g(this.aN());
      }

      this.o.d(snowman);
      snowman.c(new pf(pe.k.H, 200, 0));
      this.o.a(null, 1017, new cj((int)this.s, (int)this.t, (int)this.u), 0);
   }

   protected int cr() {
      int snowman = 1;
      if (this.V.nextFloat() < 0.01F) {
         int snowmanx = 0;
         cj.a snowmanxx = new cj.a();

         for (int snowmanxxx = (int)this.s - 4; snowmanxxx < (int)this.s + 4 && snowmanx < 14; snowmanxxx++) {
            for (int snowmanxxxx = (int)this.t - 4; snowmanxxxx < (int)this.t + 4 && snowmanx < 14; snowmanxxxx++) {
               for (int snowmanxxxxx = (int)this.u - 4; snowmanxxxxx < (int)this.u + 4 && snowmanx < 14; snowmanxxxxx++) {
                  afh snowmanxxxxxx = this.o.p(snowmanxx.c(snowmanxxx, snowmanxxxx, snowmanxxxxx)).c();
                  if (snowmanxxxxxx == afi.bi || snowmanxxxxxx == afi.C) {
                     if (this.V.nextFloat() < 0.3F) {
                        snowman++;
                     }

                     snowmanx++;
                  }
               }
            }
         }
      }

      return snowman;
   }

   public void n(boolean var1) {
      this.a(snowman ? 0.5F : 1.0F);
   }

   @Override
   protected final void a(float var1, float var2) {
      boolean snowman = this.bp > 0.0F && this.bq > 0.0F;
      this.bp = snowman;
      this.bq = snowman;
      if (!snowman) {
         this.a(1.0F);
      }
   }

   protected final void a(float var1) {
      super.a(this.bp * snowman, this.bq * snowman);
   }

   @Override
   public double am() {
      return this.j_() ? 0.0 : -0.35;
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      if (snowman.j() instanceof vn && !(this instanceof vw) && ((vn)snowman.j()).n() && ((vn)snowman.j()).cp()) {
         ((vn)snowman.j()).cq();
         this.a(new zx(zy.bX, 1, 2), 0.0F);
      }
   }

   class a implements pu {
      public boolean a = false;
      public boolean b = false;

      private a(boolean var2, boolean var3) {
         this.a = snowman;
         this.b = snowman;
      }
   }
}
