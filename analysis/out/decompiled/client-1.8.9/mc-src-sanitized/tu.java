public class tu extends tm {
   private tu.c<ua> bm;
   private int bo = 0;
   private int bp = 0;
   private boolean bq = false;
   private boolean br = false;
   private int bs = 0;
   private tu.b bt = tu.b.b;
   private int bu = 0;
   private wn bv = null;

   public tu(adm var1) {
      super(snowman);
      this.a(0.6F, 0.7F);
      this.g = new tu.e(this);
      this.f = new tu.f(this);
      ((sv)this.s()).a(true);
      this.h.a(2.5F);
      this.i.a(1, new ra(this));
      this.i.a(1, new tu.g(this, 1.33));
      this.i.a(2, new sh(this, 1.0, zy.bR, false));
      this.i.a(2, new sh(this, 1.0, zy.bW, false));
      this.i.a(2, new sh(this, 1.0, zw.a(afi.N), false));
      this.i.a(3, new qv(this, 0.8));
      this.i.a(5, new tu.h(this));
      this.i.a(5, new rz(this, 0.6));
      this.i.a(11, new ri(this, wn.class, 10.0F));
      this.bm = new tu.c<>(this, ua.class, 16.0F, 1.33, 1.33);
      this.i.a(4, this.bm);
      this.b(0.0);
   }

   @Override
   protected float bE() {
      return this.f.a() && this.f.e() > this.t + 0.5 ? 0.5F : this.bt.b();
   }

   public void a(tu.b var1) {
      this.bt = snowman;
   }

   public float p(float var1) {
      return this.bp == 0 ? 0.0F : (this.bo + snowman) / this.bp;
   }

   public void b(double var1) {
      this.s().a(snowman);
      this.f.a(this.f.d(), this.f.e(), this.f.f(), snowman);
   }

   public void a(boolean var1, tu.b var2) {
      super.i(snowman);
      if (!snowman) {
         if (this.bt == tu.b.e) {
            this.bt = tu.b.b;
         }
      } else {
         this.b(1.5 * snowman.a());
         this.a(this.cm(), this.bB(), ((this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F) * 0.8F);
      }

      this.bq = snowman;
   }

   public void b(tu.b var1) {
      this.a(true, snowman);
      this.bp = snowman.d();
      this.bo = 0;
   }

   public boolean cl() {
      return this.bq;
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(18, Byte.valueOf((byte)0));
   }

   @Override
   public void E() {
      if (this.f.b() > 0.8) {
         this.a(tu.b.d);
      } else if (this.bt != tu.b.e) {
         this.a(tu.b.b);
      }

      if (this.bs > 0) {
         this.bs--;
      }

      if (this.bu > 0) {
         this.bu = this.bu - this.V.nextInt(3);
         if (this.bu < 0) {
            this.bu = 0;
         }
      }

      if (this.C) {
         if (!this.br) {
            this.a(false, tu.b.a);
            this.cw();
         }

         if (this.cn() == 99 && this.bs == 0) {
            pr snowman = this.u();
            if (snowman != null && this.h(snowman) < 16.0) {
               this.a(snowman.s, snowman.u);
               this.f.a(snowman.s, snowman.t, snowman.u, this.f.b());
               this.b(tu.b.e);
               this.br = true;
            }
         }

         tu.e snowman = (tu.e)this.g;
         if (!snowman.c()) {
            if (this.f.a() && this.bs == 0) {
               asx snowmanx = this.h.j();
               aui snowmanxx = new aui(this.f.d(), this.f.e(), this.f.f());
               if (snowmanx != null && snowmanx.e() < snowmanx.d()) {
                  snowmanxx = snowmanx.a(this);
               }

               this.a(snowmanxx.a, snowmanxx.c);
               this.b(this.bt);
            }
         } else if (!snowman.d()) {
            this.ct();
         }
      }

      this.br = this.C;
   }

   @Override
   public void Y() {
   }

   private void a(double var1, double var3) {
      this.y = (float)(ns.b(snowman - this.u, snowman - this.s) * 180.0 / (float) Math.PI) - 90.0F;
   }

   private void ct() {
      ((tu.e)this.g).a(true);
   }

   private void cu() {
      ((tu.e)this.g).a(false);
   }

   private void cv() {
      this.bs = this.co();
   }

   private void cw() {
      this.cv();
      this.cu();
   }

   @Override
   public void m() {
      super.m();
      if (this.bo != this.bp) {
         if (this.bo == 0 && !this.o.D) {
            this.o.a(this, (byte)1);
         }

         this.bo++;
      } else if (this.bp != 0) {
         this.bo = 0;
         this.bp = 0;
      }
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(10.0);
      this.a(vy.d).a(0.3F);
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("RabbitType", this.cn());
      snowman.a("MoreCarrotTicks", this.bu);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.r(snowman.f("RabbitType"));
      this.bu = snowman.f("MoreCarrotTicks");
   }

   protected String cm() {
      return "mob.rabbit.hop";
   }

   @Override
   protected String z() {
      return "mob.rabbit.idle";
   }

   @Override
   protected String bo() {
      return "mob.rabbit.hurt";
   }

   @Override
   protected String bp() {
      return "mob.rabbit.death";
   }

   @Override
   public boolean r(pk var1) {
      if (this.cn() == 99) {
         this.a("mob.attack", 1.0F, (this.V.nextFloat() - this.V.nextFloat()) * 0.2F + 1.0F);
         return snowman.a(ow.a((pr)this), 8.0F);
      } else {
         return snowman.a(ow.a((pr)this), 3.0F);
      }
   }

   @Override
   public int br() {
      return this.cn() == 99 ? 8 : super.br();
   }

   @Override
   public boolean a(ow var1, float var2) {
      return this.b(snowman) ? false : super.a(snowman, snowman);
   }

   @Override
   protected void bq() {
      this.a(new zx(zy.br, 1), 0.0F);
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(2) + this.V.nextInt(1 + snowman);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         this.a(zy.bs, 1);
      }

      snowman = this.V.nextInt(2);

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         if (this.at()) {
            this.a(zy.bp, 1);
         } else {
            this.a(zy.bo, 1);
         }
      }
   }

   private boolean a(zw var1) {
      return snowman == zy.bR || snowman == zy.bW || snowman == zw.a(afi.N);
   }

   public tu b(ph var1) {
      tu snowman = new tu(this.o);
      if (snowman instanceof tu) {
         snowman.r(this.V.nextBoolean() ? this.cn() : ((tu)snowman).cn());
      }

      return snowman;
   }

   @Override
   public boolean d(zx var1) {
      return snowman != null && this.a(snowman.b());
   }

   public int cn() {
      return this.ac.a(18);
   }

   public void r(int var1) {
      if (snowman == 99) {
         this.i.a(this.bm);
         this.i.a(4, new tu.a(this));
         this.bi.a(1, new sm(this, false));
         this.bi.a(2, new sp<>(this, wn.class, true));
         this.bi.a(2, new sp<>(this, ua.class, true));
         if (!this.l_()) {
            this.a(di.a("entity.KillerBunny.name"));
         }
      }

      this.ac.b(18, (byte)snowman);
   }

   @Override
   public pu a(ok var1, pu var2) {
      snowman = super.a(snowman, snowman);
      int snowman = this.V.nextInt(6);
      boolean snowmanx = false;
      if (snowman instanceof tu.d) {
         snowman = ((tu.d)snowman).a;
         snowmanx = true;
      } else {
         snowman = new tu.d(snowman);
      }

      this.r(snowman);
      if (snowmanx) {
         this.b(-24000);
      }

      return snowman;
   }

   private boolean cx() {
      return this.bu == 0;
   }

   protected int co() {
      return this.bt.c();
   }

   protected void cp() {
      this.o
         .a(
            cy.M,
            this.s + this.V.nextFloat() * this.J * 2.0F - this.J,
            this.t + 0.5 + this.V.nextFloat() * this.K,
            this.u + this.V.nextFloat() * this.J * 2.0F - this.J,
            0.0,
            0.0,
            0.0,
            afh.f(afi.cb.a(7))
         );
      this.bu = 100;
   }

   @Override
   public void a(byte var1) {
      if (snowman == 1) {
         this.Z();
         this.bp = 10;
         this.bo = 0;
      } else {
         super.a(snowman);
      }
   }

   static class a extends rl {
      public a(tu var1) {
         super(snowman, pr.class, 1.4, true);
      }

      @Override
      protected double a(pr var1) {
         return 4.0F + snowman.J;
      }
   }

   static enum b {
      a(0.0F, 0.0F, 30, 1),
      b(0.8F, 0.2F, 20, 10),
      c(1.0F, 0.45F, 14, 14),
      d(1.75F, 0.4F, 1, 8),
      e(2.0F, 0.7F, 7, 8);

      private final float f;
      private final float g;
      private final int h;
      private final int i;

      private b(float var3, float var4, int var5, int var6) {
         this.f = snowman;
         this.g = snowman;
         this.h = snowman;
         this.i = snowman;
      }

      public float a() {
         return this.f;
      }

      public float b() {
         return this.g;
      }

      public int c() {
         return this.h;
      }

      public int d() {
         return this.i;
      }
   }

   static class c<T extends pk> extends qs<T> {
      private tu c;

      public c(tu var1, Class<T> var2, float var3, double var4, double var6) {
         super(snowman, snowman, snowman, snowman, snowman);
         this.c = snowman;
      }

      @Override
      public void e() {
         super.e();
      }
   }

   public static class d implements pu {
      public int a;

      public d(int var1) {
         this.a = snowman;
      }
   }

   public class e extends qo {
      private tu c;
      private boolean d = false;

      public e(tu var2) {
         super(snowman);
         this.c = snowman;
      }

      public boolean c() {
         return this.a;
      }

      public boolean d() {
         return this.d;
      }

      public void a(boolean var1) {
         this.d = snowman;
      }

      @Override
      public void b() {
         if (this.a) {
            this.c.b(tu.b.c);
            this.a = false;
         }
      }
   }

   static class f extends qq {
      private tu g;

      public f(tu var1) {
         super(snowman);
         this.g = snowman;
      }

      @Override
      public void c() {
         if (this.g.C && !this.g.cl()) {
            this.g.b(0.0);
         }

         super.c();
      }
   }

   static class g extends rv {
      private tu b;

      public g(tu var1, double var2) {
         super(snowman, snowman);
         this.b = snowman;
      }

      @Override
      public void e() {
         super.e();
         this.b.b(this.a);
      }
   }

   static class h extends ro {
      private final tu c;
      private boolean d;
      private boolean e = false;

      public h(tu var1) {
         super(snowman, 0.7F, 16);
         this.c = snowman;
      }

      @Override
      public boolean a() {
         if (this.a <= 0) {
            if (!this.c.o.Q().b("mobGriefing")) {
               return false;
            }

            this.e = false;
            this.d = this.c.cx();
         }

         return super.a();
      }

      @Override
      public boolean b() {
         return this.e && super.b();
      }

      @Override
      public void c() {
         super.c();
      }

      @Override
      public void d() {
         super.d();
      }

      @Override
      public void e() {
         super.e();
         this.c.p().a(this.b.n() + 0.5, this.b.o() + 1, this.b.p() + 0.5, 10.0F, this.c.bQ());
         if (this.f()) {
            adm snowman = this.c.o;
            cj snowmanx = this.b.a();
            alz snowmanxx = snowman.p(snowmanx);
            afh snowmanxxx = snowmanxx.c();
            if (this.e && snowmanxxx instanceof afq && snowmanxx.b(afq.a) == 7) {
               snowman.a(snowmanx, afi.a.Q(), 2);
               snowman.b(snowmanx, true);
               this.c.cp();
            }

            this.e = false;
            this.a = 10;
         }
      }

      @Override
      protected boolean a(adm var1, cj var2) {
         afh snowman = snowman.p(snowman).c();
         if (snowman == afi.ak) {
            snowman = snowman.a();
            alz snowmanx = snowman.p(snowman);
            snowman = snowmanx.c();
            if (snowman instanceof afq && snowmanx.b(afq.a) == 7 && this.d && !this.e) {
               this.e = true;
               return true;
            }
         }

         return false;
      }
   }
}
