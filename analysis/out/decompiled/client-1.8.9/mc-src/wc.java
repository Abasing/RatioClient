import java.util.Random;

public class wc extends vv {
   public wc(adm var1) {
      super(☃);
      this.a(1.4F, 0.9F);
      this.i.a(1, new ra(this));
      this.i.a(3, new rh(this, 0.4F));
      this.i.a(4, new wc.a(this, wn.class));
      this.i.a(4, new wc.a(this, ty.class));
      this.i.a(5, new rz(this, 0.8));
      this.i.a(6, new ri(this, wn.class, 8.0F));
      this.i.a(6, new ry(this));
      this.bi.a(1, new sm(this, false));
      this.bi.a(2, new wc.c<>(this, wn.class));
      this.bi.a(3, new wc.c<>(this, ty.class));
   }

   @Override
   public double an() {
      return this.K * 0.5F;
   }

   @Override
   protected sw b(adm var1) {
      return new sx(this, ☃);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, new Byte((byte)0));
   }

   @Override
   public void t_() {
      super.t_();
      if (!this.o.D) {
         this.a(this.D);
      }
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(16.0);
      this.a(vy.d).a(0.3F);
   }

   @Override
   protected String z() {
      return "mob.spider.say";
   }

   @Override
   protected String bo() {
      return "mob.spider.say";
   }

   @Override
   protected String bp() {
      return "mob.spider.death";
   }

   @Override
   protected void a(cj var1, afh var2) {
      this.a("mob.spider.step", 0.15F, 1.0F);
   }

   @Override
   protected zw A() {
      return zy.F;
   }

   @Override
   protected void b(boolean var1, int var2) {
      super.b(☃, ☃);
      if (☃ && (this.V.nextInt(3) == 0 || this.V.nextInt(1 + ☃) > 0)) {
         this.a(zy.bB, 1);
      }
   }

   @Override
   public boolean k_() {
      return this.n();
   }

   @Override
   public void aA() {
   }

   @Override
   public pw bz() {
      return pw.c;
   }

   @Override
   public boolean d(pf var1) {
      return ☃.a() == pe.u.H ? false : super.d(☃);
   }

   public boolean n() {
      return (this.ac.a(16) & 1) != 0;
   }

   public void a(boolean var1) {
      byte ☃ = this.ac.a(16);
      if (☃) {
         ☃ = (byte)(☃ | 1);
      } else {
         ☃ = (byte)(☃ & -2);
      }

      this.ac.b(16, ☃);
   }

   @Override
   public pu a(ok var1, pu var2) {
      ☃ = super.a(☃, ☃);
      if (this.o.s.nextInt(100) == 0) {
         wa ☃ = new wa(this.o);
         ☃.b(this.s, this.t, this.u, this.y, 0.0F);
         ☃.a(☃, null);
         this.o.d(☃);
         ☃.a(this);
      }

      if (☃ == null) {
         ☃ = new wc.b();
         if (this.o.aa() == oj.d && this.o.s.nextFloat() < 0.1F * ☃.c()) {
            ((wc.b)☃).a(this.o.s);
         }
      }

      if (☃ instanceof wc.b) {
         int ☃ = ((wc.b)☃).a;
         if (☃ > 0 && pe.a[☃] != null) {
            this.c(new pf(☃, Integer.MAX_VALUE));
         }
      }

      return ☃;
   }

   @Override
   public float aS() {
      return 0.65F;
   }

   static class a extends rl {
      public a(wc var1, Class<? extends pk> var2) {
         super(☃, ☃, 1.0, true);
      }

      @Override
      public boolean b() {
         float ☃ = this.b.c(1.0F);
         if (☃ >= 0.5F && this.b.bc().nextInt(100) == 0) {
            this.b.d(null);
            return false;
         } else {
            return super.b();
         }
      }

      @Override
      protected double a(pr var1) {
         return 4.0F + ☃.J;
      }
   }

   public static class b implements pu {
      public int a;

      public void a(Random var1) {
         int ☃ = ☃.nextInt(5);
         if (☃ <= 1) {
            this.a = pe.c.H;
         } else if (☃ <= 2) {
            this.a = pe.g.H;
         } else if (☃ <= 3) {
            this.a = pe.l.H;
         } else if (☃ <= 4) {
            this.a = pe.p.H;
         }
      }
   }

   static class c<T extends pr> extends sp {
      public c(wc var1, Class<T> var2) {
         super(☃, ☃, true);
      }

      @Override
      public boolean a() {
         float ☃ = this.e.c(1.0F);
         return ☃ >= 0.5F ? false : super.a();
      }
   }
}
