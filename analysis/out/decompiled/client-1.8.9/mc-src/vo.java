import com.google.common.base.Predicate;
import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;

public class vo extends vv {
   private static final UUID a = UUID.fromString("020E0DFB-87AE-4653-9556-831010E291A0");
   private static final qd b = new qd(a, "Attacking speed boost", 0.15F, 0).a(false);
   private static final Set<afh> c = Sets.newIdentityHashSet();
   private boolean bm;

   public vo(adm var1) {
      super(☃);
      this.a(0.6F, 2.9F);
      this.S = 1.0F;
      this.i.a(0, new ra(this));
      this.i.a(2, new rl(this, 1.0, false));
      this.i.a(7, new rz(this, 1.0));
      this.i.a(8, new ri(this, wn.class, 8.0F));
      this.i.a(8, new ry(this));
      this.i.a(10, new vo.a(this));
      this.i.a(11, new vo.c(this));
      this.bi.a(1, new sm(this, false));
      this.bi.a(2, new vo.b(this));
      this.bi.a(3, new sp<>(this, vp.class, 10, true, false, new Predicate<vp>() {
         public boolean a(vp var1) {
            return ☃.n();
         }
      }));
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(40.0);
      this.a(vy.d).a(0.3F);
      this.a(vy.e).a(7.0);
      this.a(vy.b).a(64.0);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, new Short((short)0));
      this.ac.a(17, new Byte((byte)0));
      this.ac.a(18, new Byte((byte)0));
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      alz ☃ = this.cm();
      ☃.a("carried", (short)afh.a(☃.c()));
      ☃.a("carriedData", (short)☃.c().c(☃));
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      alz ☃;
      if (☃.b("carried", 8)) {
         ☃ = afh.b(☃.j("carried")).a(☃.e("carriedData") & '\uffff');
      } else {
         ☃ = afh.c(☃.e("carried")).a(☃.e("carriedData") & '\uffff');
      }

      this.a(☃);
   }

   private boolean c(wn var1) {
      zx ☃ = ☃.bi.b[3];
      if (☃ != null && ☃.b() == zw.a(afi.aU)) {
         return false;
      } else {
         aui ☃x = ☃.d(1.0F).a();
         aui ☃xx = new aui(this.s - ☃.s, this.aR().b + this.K / 2.0F - (☃.t + ☃.aS()), this.u - ☃.u);
         double ☃xxx = ☃xx.b();
         ☃xx = ☃xx.a();
         double ☃xxxx = ☃x.b(☃xx);
         return ☃xxxx > 1.0 - 0.025 / ☃xxx ? ☃.t(this) : false;
      }
   }

   @Override
   public float aS() {
      return 2.55F;
   }

   @Override
   public void m() {
      if (this.o.D) {
         for (int ☃ = 0; ☃ < 2; ☃++) {
            this.o
               .a(
                  cy.y,
                  this.s + (this.V.nextDouble() - 0.5) * this.J,
                  this.t + this.V.nextDouble() * this.K - 0.25,
                  this.u + (this.V.nextDouble() - 0.5) * this.J,
                  (this.V.nextDouble() - 0.5) * 2.0,
                  -this.V.nextDouble(),
                  (this.V.nextDouble() - 0.5) * 2.0
               );
         }
      }

      this.aY = false;
      super.m();
   }

   @Override
   protected void E() {
      if (this.U()) {
         this.a(ow.f, 1.0F);
      }

      if (this.co() && !this.bm && this.V.nextInt(100) == 0) {
         this.a(false);
      }

      if (this.o.w()) {
         float ☃ = this.c(1.0F);
         if (☃ > 0.5F && this.o.i(new cj(this)) && this.V.nextFloat() * 30.0F < (☃ - 0.4F) * 2.0F) {
            this.d(null);
            this.a(false);
            this.bm = false;
            this.n();
         }
      }

      super.E();
   }

   protected boolean n() {
      double ☃ = this.s + (this.V.nextDouble() - 0.5) * 64.0;
      double ☃x = this.t + (this.V.nextInt(64) - 32);
      double ☃xx = this.u + (this.V.nextDouble() - 0.5) * 64.0;
      return this.k(☃, ☃x, ☃xx);
   }

   protected boolean b(pk var1) {
      aui ☃ = new aui(this.s - ☃.s, this.aR().b + this.K / 2.0F - ☃.t + ☃.aS(), this.u - ☃.u);
      ☃ = ☃.a();
      double ☃x = 16.0;
      double ☃xx = this.s + (this.V.nextDouble() - 0.5) * 8.0 - ☃.a * ☃x;
      double ☃xxx = this.t + (this.V.nextInt(16) - 8) - ☃.b * ☃x;
      double ☃xxxx = this.u + (this.V.nextDouble() - 0.5) * 8.0 - ☃.c * ☃x;
      return this.k(☃xx, ☃xxx, ☃xxxx);
   }

   protected boolean k(double var1, double var3, double var5) {
      double ☃ = this.s;
      double ☃x = this.t;
      double ☃xx = this.u;
      this.s = ☃;
      this.t = ☃;
      this.u = ☃;
      boolean ☃xxx = false;
      cj ☃xxxx = new cj(this.s, this.t, this.u);
      if (this.o.e(☃xxxx)) {
         boolean ☃xxxxx = false;

         while (!☃xxxxx && ☃xxxx.o() > 0) {
            cj ☃xxxxxx = ☃xxxx.b();
            afh ☃xxxxxxx = this.o.p(☃xxxxxx).c();
            if (☃xxxxxxx.t().c()) {
               ☃xxxxx = true;
            } else {
               this.t--;
               ☃xxxx = ☃xxxxxx;
            }
         }

         if (☃xxxxx) {
            super.a(this.s, this.t, this.u);
            if (this.o.a(this, this.aR()).isEmpty() && !this.o.d(this.aR())) {
               ☃xxx = true;
            }
         }
      }

      if (!☃xxx) {
         this.b(☃, ☃x, ☃xx);
         return false;
      } else {
         int ☃xxxxx = 128;

         for (int ☃xxxxxx = 0; ☃xxxxxx < ☃xxxxx; ☃xxxxxx++) {
            double ☃xxxxxxx = ☃xxxxxx / (☃xxxxx - 1.0);
            float ☃xxxxxxxx = (this.V.nextFloat() - 0.5F) * 0.2F;
            float ☃xxxxxxxxx = (this.V.nextFloat() - 0.5F) * 0.2F;
            float ☃xxxxxxxxxx = (this.V.nextFloat() - 0.5F) * 0.2F;
            double ☃xxxxxxxxxxx = ☃ + (this.s - ☃) * ☃xxxxxxx + (this.V.nextDouble() - 0.5) * this.J * 2.0;
            double ☃xxxxxxxxxxxx = ☃x + (this.t - ☃x) * ☃xxxxxxx + this.V.nextDouble() * this.K;
            double ☃xxxxxxxxxxxxx = ☃xx + (this.u - ☃xx) * ☃xxxxxxx + (this.V.nextDouble() - 0.5) * this.J * 2.0;
            this.o.a(cy.y, ☃xxxxxxxxxxx, ☃xxxxxxxxxxxx, ☃xxxxxxxxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx, ☃xxxxxxxxxx);
         }

         this.o.a(☃, ☃x, ☃xx, "mob.endermen.portal", 1.0F, 1.0F);
         this.a("mob.endermen.portal", 1.0F, 1.0F);
         return true;
      }
   }

   @Override
   protected String z() {
      return this.co() ? "mob.endermen.scream" : "mob.endermen.idle";
   }

   @Override
   protected String bo() {
      return "mob.endermen.hit";
   }

   @Override
   protected String bp() {
      return "mob.endermen.death";
   }

   @Override
   protected zw A() {
      return zy.bu;
   }

   @Override
   protected void b(boolean var1, int var2) {
      zw ☃ = this.A();
      if (☃ != null) {
         int ☃x = this.V.nextInt(2 + ☃);

         for (int ☃xx = 0; ☃xx < ☃x; ☃xx++) {
            this.a(☃, 1);
         }
      }
   }

   public void a(alz var1) {
      this.ac.b(16, (short)(afh.f(☃) & 65535));
   }

   public alz cm() {
      return afh.d(this.ac.b(16) & '\uffff');
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(☃)) {
         return false;
      } else {
         if (☃.j() == null || !(☃.j() instanceof vp)) {
            if (!this.o.D) {
               this.a(true);
            }

            if (☃ instanceof ox && ☃.j() instanceof wn) {
               if (☃.j() instanceof lf && ((lf)☃.j()).c.d()) {
                  this.a(false);
               } else {
                  this.bm = true;
               }
            }

            if (☃ instanceof oy) {
               this.bm = false;

               for (int ☃ = 0; ☃ < 64; ☃++) {
                  if (this.n()) {
                     return true;
                  }
               }

               return false;
            }
         }

         boolean ☃x = super.a(☃, ☃);
         if (☃.e() && this.V.nextInt(10) != 0) {
            this.n();
         }

         return ☃x;
      }
   }

   public boolean co() {
      return this.ac.a(18) > 0;
   }

   public void a(boolean var1) {
      this.ac.b(18, (byte)(☃ ? 1 : 0));
   }

   static {
      c.add(afi.c);
      c.add(afi.d);
      c.add(afi.m);
      c.add(afi.n);
      c.add(afi.N);
      c.add(afi.O);
      c.add(afi.P);
      c.add(afi.Q);
      c.add(afi.W);
      c.add(afi.aK);
      c.add(afi.aL);
      c.add(afi.aU);
      c.add(afi.bk);
      c.add(afi.bw);
   }

   static class a extends rd {
      private vo a;

      public a(vo var1) {
         this.a = ☃;
      }

      @Override
      public boolean a() {
         if (!this.a.o.Q().b("mobGriefing")) {
            return false;
         } else {
            return this.a.cm().c().t() == arm.a ? false : this.a.bc().nextInt(2000) == 0;
         }
      }

      @Override
      public void e() {
         Random ☃ = this.a.bc();
         adm ☃x = this.a.o;
         int ☃xx = ns.c(this.a.s - 1.0 + ☃.nextDouble() * 2.0);
         int ☃xxx = ns.c(this.a.t + ☃.nextDouble() * 2.0);
         int ☃xxxx = ns.c(this.a.u - 1.0 + ☃.nextDouble() * 2.0);
         cj ☃xxxxx = new cj(☃xx, ☃xxx, ☃xxxx);
         afh ☃xxxxxx = ☃x.p(☃xxxxx).c();
         afh ☃xxxxxxx = ☃x.p(☃xxxxx.b()).c();
         if (this.a(☃x, ☃xxxxx, this.a.cm().c(), ☃xxxxxx, ☃xxxxxxx)) {
            ☃x.a(☃xxxxx, this.a.cm(), 3);
            this.a.a(afi.a.Q());
         }
      }

      private boolean a(adm var1, cj var2, afh var3, afh var4, afh var5) {
         if (!☃.d(☃, ☃)) {
            return false;
         } else if (☃.t() != arm.a) {
            return false;
         } else {
            return ☃.t() == arm.a ? false : ☃.d();
         }
      }
   }

   static class b extends sp {
      private wn g;
      private int h;
      private int i;
      private vo j;

      public b(vo var1) {
         super(☃, wn.class, true);
         this.j = ☃;
      }

      @Override
      public boolean a() {
         double ☃ = this.f();
         List<wn> ☃x = this.e.o.a(wn.class, this.e.aR().b(☃, 4.0, ☃), this.c);
         Collections.sort(☃x, this.b);
         if (☃x.isEmpty()) {
            return false;
         } else {
            this.g = ☃x.get(0);
            return true;
         }
      }

      @Override
      public void c() {
         this.h = 5;
         this.i = 0;
      }

      @Override
      public void d() {
         this.g = null;
         this.j.a(false);
         qc ☃ = this.j.a(vy.d);
         ☃.c(vo.b);
         super.d();
      }

      @Override
      public boolean b() {
         if (this.g != null) {
            if (!this.j.c(this.g)) {
               return false;
            } else {
               this.j.bm = true;
               this.j.a(this.g, 10.0F, 10.0F);
               return true;
            }
         } else {
            return super.b();
         }
      }

      @Override
      public void e() {
         if (this.g != null) {
            if (--this.h <= 0) {
               this.d = this.g;
               this.g = null;
               super.c();
               this.j.a("mob.endermen.stare", 1.0F, 1.0F);
               this.j.a(true);
               qc ☃ = this.j.a(vy.d);
               ☃.b(vo.b);
            }
         } else {
            if (this.d != null) {
               if (this.d instanceof wn && this.j.c((wn)this.d)) {
                  if (this.d.h(this.j) < 16.0) {
                     this.j.n();
                  }

                  this.i = 0;
               } else if (this.d.h(this.j) > 256.0 && this.i++ >= 30 && this.j.b(this.d)) {
                  this.i = 0;
               }
            }

            super.e();
         }
      }
   }

   static class c extends rd {
      private vo a;

      public c(vo var1) {
         this.a = ☃;
      }

      @Override
      public boolean a() {
         if (!this.a.o.Q().b("mobGriefing")) {
            return false;
         } else {
            return this.a.cm().c().t() != arm.a ? false : this.a.bc().nextInt(20) == 0;
         }
      }

      @Override
      public void e() {
         Random ☃ = this.a.bc();
         adm ☃x = this.a.o;
         int ☃xx = ns.c(this.a.s - 2.0 + ☃.nextDouble() * 4.0);
         int ☃xxx = ns.c(this.a.t + ☃.nextDouble() * 3.0);
         int ☃xxxx = ns.c(this.a.u - 2.0 + ☃.nextDouble() * 4.0);
         cj ☃xxxxx = new cj(☃xx, ☃xxx, ☃xxxx);
         alz ☃xxxxxx = ☃x.p(☃xxxxx);
         afh ☃xxxxxxx = ☃xxxxxx.c();
         if (vo.c.contains(☃xxxxxxx)) {
            this.a.a(☃xxxxxx);
            ☃x.a(☃xxxxx, afi.a.Q());
         }
      }
   }
}
