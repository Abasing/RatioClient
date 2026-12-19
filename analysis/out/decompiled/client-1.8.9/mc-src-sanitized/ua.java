import com.google.common.base.Predicate;

public class ua extends qa {
   private float bo;
   private float bp;
   private boolean bq;
   private boolean br;
   private float bs;
   private float bt;

   public ua(adm var1) {
      super(snowman);
      this.a(0.6F, 0.8F);
      ((sv)this.s()).a(true);
      this.i.a(1, new ra(this));
      this.i.a(2, this.bm);
      this.i.a(3, new rh(this, 0.4F));
      this.i.a(4, new rl(this, 1.0, true));
      this.i.a(5, new rb(this, 1.0, 10.0F, 2.0F));
      this.i.a(6, new qv(this, 1.0));
      this.i.a(7, new rz(this, 1.0));
      this.i.a(8, new qt(this, 8.0F));
      this.i.a(9, new ri(this, wn.class, 8.0F));
      this.i.a(9, new ry(this));
      this.bi.a(1, new sr(this));
      this.bi.a(2, new ss(this));
      this.bi.a(3, new sm(this, true));
      this.bi.a(4, new sq<>(this, tm.class, false, new Predicate<pk>() {
         public boolean a(pk var1) {
            return snowman instanceof tv || snowman instanceof tu;
         }
      }));
      this.bi.a(5, new sp<>(this, wa.class, false));
      this.m(false);
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.d).a(0.3F);
      if (this.cl()) {
         this.a(vy.a).a(20.0);
      } else {
         this.a(vy.a).a(8.0);
      }

      this.by().b(vy.e);
      this.a(vy.e).a(2.0);
   }

   @Override
   public void d(pr var1) {
      super.d(snowman);
      if (snowman == null) {
         this.o(false);
      } else if (!this.cl()) {
         this.o(true);
      }
   }

   @Override
   protected void E() {
      this.ac.b(18, this.bn());
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(18, new Float(this.bn()));
      this.ac.a(19, new Byte((byte)0));
      this.ac.a(20, new Byte((byte)zd.o.a()));
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.wolf.step", 0.15F, 1.0F);
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("Angry", this.cv());
      snowman.a("CollarColor", (byte)this.cw().b());
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.o(snowman.n("Angry"));
      if (snowman.b("CollarColor", 99)) {
         this.a(zd.a(snowman.d("CollarColor")));
      }
   }

   @Override
   protected String z() {
      if (this.cv()) {
         return "mob.wolf.growl";
      } else if (this.V.nextInt(3) == 0) {
         return this.cl() && this.ac.d(18) < 10.0F ? "mob.wolf.whine" : "mob.wolf.panting";
      } else {
         return "mob.wolf.bark";
      }
   }

   @Override
   protected String bo() {
      return "mob.wolf.hurt";
   }

   @Override
   protected String bp() {
      return "mob.wolf.death";
   }

   @Override
   protected float bB() {
      return 0.4F;
   }

   @Override
   protected zw A() {
      return zw.b(-1);
   }

   @Override
   public void m() {
      super.m();
      if (!this.o.D && this.bq && !this.br && !this.cf() && this.C) {
         this.br = true;
         this.bs = 0.0F;
         this.bt = 0.0F;
         this.o.a(this, (byte)8);
      }

      if (!this.o.D && this.u() == null && this.cv()) {
         this.o(false);
      }
   }

   @Override
   public void t_() {
      super.t_();
      this.bp = this.bo;
      if (this.cx()) {
         this.bo = this.bo + (1.0F - this.bo) * 0.4F;
      } else {
         this.bo = this.bo + (0.0F - this.bo) * 0.4F;
      }

      if (this.U()) {
         this.bq = true;
         this.br = false;
         this.bs = 0.0F;
         this.bt = 0.0F;
      } else if ((this.bq || this.br) && this.br) {
         if (this.bs == 0.0F) {
            this.a("mob.wolf.shake", this.bB(), (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         }

         this.bt = this.bs;
         this.bs += 0.05F;
         if (this.bt >= 2.0F) {
            this.bq = false;
            this.br = false;
            this.bt = 0.0F;
            this.bs = 0.0F;
         }

         if (this.bs > 0.4F) {
            float snowman = (float)this.aR().b;
            int snowmanx = (int)(ns.a((this.bs - 0.4F) * (float) Math.PI) * 7.0F);

            for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
               float snowmanxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J * 0.5F;
               float snowmanxxxx = (this.V.nextFloat() * 2.0F - 1.0F) * this.J * 0.5F;
               this.o.a(cy.f, this.s + snowmanxxx, snowman + 0.8F, this.u + snowmanxxxx, this.v, this.w, this.x);
            }
         }
      }
   }

   public boolean ct() {
      return this.bq;
   }

   public float p(float var1) {
      return 0.75F + (this.bt + (this.bs - this.bt) * snowman) / 2.0F * 0.25F;
   }

   public float i(float var1, float var2) {
      float snowman = (this.bt + (this.bs - this.bt) * snowman + snowman) / 1.8F;
      if (snowman < 0.0F) {
         snowman = 0.0F;
      } else if (snowman > 1.0F) {
         snowman = 1.0F;
      }

      return ns.a(snowman * (float) Math.PI) * ns.a(snowman * (float) Math.PI * 11.0F) * 0.15F * (float) Math.PI;
   }

   public float q(float var1) {
      return (this.bp + (this.bo - this.bp) * snowman) * 0.15F * (float) Math.PI;
   }

   @Override
   public float aS() {
      return this.K * 0.8F;
   }

   @Override
   public int bQ() {
      return this.cn() ? 20 : super.bQ();
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         pk snowman = snowman.j();
         this.bm.a(false);
         if (snowman != null && !(snowman instanceof wn) && !(snowman instanceof wq)) {
            snowman = (snowman + 1.0F) / 2.0F;
         }

         return super.a(snowman, snowman);
      }
   }

   @Override
   public boolean r(pk var1) {
      boolean snowman = snowman.a(ow.a((pr)this), (float)((int)this.a(vy.e).e()));
      if (snowman) {
         this.a(this, snowman);
      }

      return snowman;
   }

   @Override
   public void m(boolean var1) {
      super.m(snowman);
      if (snowman) {
         this.a(vy.a).a(20.0);
      } else {
         this.a(vy.a).a(8.0);
      }

      this.a(vy.e).a(4.0);
   }

   @Override
   public boolean a(wn var1) {
      zx snowman = snowman.bi.h();
      if (this.cl()) {
         if (snowman != null) {
            if (snowman.b() instanceof zs) {
               zs snowmanx = (zs)snowman.b();
               if (snowmanx.g() && this.ac.d(18) < 20.0F) {
                  if (!snowman.bA.d) {
                     snowman.b--;
                  }

                  this.h(snowmanx.h(snowman));
                  if (snowman.b <= 0) {
                     snowman.bi.a(snowman.bi.c, null);
                  }

                  return true;
               }
            } else if (snowman.b() == zy.aW) {
               zd snowmanx = zd.a(snowman.i());
               if (snowmanx != this.cw()) {
                  this.a(snowmanx);
                  if (!snowman.bA.d && --snowman.b <= 0) {
                     snowman.bi.a(snowman.bi.c, null);
                  }

                  return true;
               }
            }
         }

         if (this.e((pr)snowman) && !this.o.D && !this.d(snowman)) {
            this.bm.a(!this.cn());
            this.aY = false;
            this.h.n();
            this.d(null);
         }
      } else if (snowman != null && snowman.b() == zy.aX && !this.cv()) {
         if (!snowman.bA.d) {
            snowman.b--;
         }

         if (snowman.b <= 0) {
            snowman.bi.a(snowman.bi.c, null);
         }

         if (!this.o.D) {
            if (this.V.nextInt(3) == 0) {
               this.m(true);
               this.h.n();
               this.d(null);
               this.bm.a(true);
               this.i(20.0F);
               this.b(snowman.aK().toString());
               this.l(true);
               this.o.a(this, (byte)7);
            } else {
               this.l(false);
               this.o.a(this, (byte)6);
            }
         }

         return true;
      }

      return super.a(snowman);
   }

   @Override
   public void a(byte var1) {
      if (snowman == 8) {
         this.br = true;
         this.bs = 0.0F;
         this.bt = 0.0F;
      } else {
         super.a(snowman);
      }
   }

   public float cu() {
      if (this.cv()) {
         return 1.5393804F;
      } else {
         return this.cl() ? (0.55F - (20.0F - this.ac.d(18)) * 0.02F) * (float) Math.PI : (float) (Math.PI / 5);
      }
   }

   @Override
   public boolean d(zx var1) {
      if (snowman == null) {
         return false;
      } else {
         return !(snowman.b() instanceof zs) ? false : ((zs)snowman.b()).g();
      }
   }

   @Override
   public int bV() {
      return 8;
   }

   public boolean cv() {
      return (this.ac.a(16) & 2) != 0;
   }

   public void o(boolean var1) {
      byte snowman = this.ac.a(16);
      if (snowman) {
         this.ac.b(16, (byte)(snowman | 2));
      } else {
         this.ac.b(16, (byte)(snowman & -3));
      }
   }

   public zd cw() {
      return zd.a(this.ac.a(20) & 15);
   }

   public void a(zd var1) {
      this.ac.b(20, (byte)(snowman.b() & 15));
   }

   public ua b(ph var1) {
      ua snowman = new ua(this.o);
      String snowmanx = this.b();
      if (snowmanx != null && snowmanx.trim().length() > 0) {
         snowman.b(snowmanx);
         snowman.m(true);
      }

      return snowman;
   }

   public void p(boolean var1) {
      if (snowman) {
         this.ac.b(19, (byte)1);
      } else {
         this.ac.b(19, (byte)0);
      }
   }

   @Override
   public boolean a(tm var1) {
      if (snowman == this) {
         return false;
      } else if (!this.cl()) {
         return false;
      } else if (!(snowman instanceof ua)) {
         return false;
      } else {
         ua snowman = (ua)snowman;
         if (!snowman.cl()) {
            return false;
         } else {
            return snowman.cn() ? false : this.cr() && snowman.cr();
         }
      }
   }

   public boolean cx() {
      return this.ac.a(19) == 1;
   }

   @Override
   protected boolean C() {
      return !this.cl() && this.W > 2400;
   }

   @Override
   public boolean a(pr var1, pr var2) {
      if (!(snowman instanceof vn) && !(snowman instanceof vr)) {
         if (snowman instanceof ua) {
            ua snowman = (ua)snowman;
            if (snowman.cl() && snowman.co() == snowman) {
               return false;
            }
         }

         return snowman instanceof wn && snowman instanceof wn && !((wn)snowman).a((wn)snowman) ? false : !(snowman instanceof tp) || !((tp)snowman).co();
      } else {
         return false;
      }
   }

   @Override
   public boolean cb() {
      return !this.cv() && super.cb();
   }
}
