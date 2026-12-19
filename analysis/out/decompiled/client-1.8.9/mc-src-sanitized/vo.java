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
      super(snowman);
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
            return snowman.n();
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
      super.b(snowman);
      alz snowman = this.cm();
      snowman.a("carried", (short)afh.a(snowman.c()));
      snowman.a("carriedData", (short)snowman.c().c(snowman));
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      alz snowman;
      if (snowman.b("carried", 8)) {
         snowman = afh.b(snowman.j("carried")).a(snowman.e("carriedData") & '\uffff');
      } else {
         snowman = afh.c(snowman.e("carried")).a(snowman.e("carriedData") & '\uffff');
      }

      this.a(snowman);
   }

   private boolean c(wn var1) {
      zx snowman = snowman.bi.b[3];
      if (snowman != null && snowman.b() == zw.a(afi.aU)) {
         return false;
      } else {
         aui snowmanx = snowman.d(1.0F).a();
         aui snowmanxx = new aui(this.s - snowman.s, this.aR().b + this.K / 2.0F - (snowman.t + snowman.aS()), this.u - snowman.u);
         double snowmanxxx = snowmanxx.b();
         snowmanxx = snowmanxx.a();
         double snowmanxxxx = snowmanx.b(snowmanxx);
         return snowmanxxxx > 1.0 - 0.025 / snowmanxxx ? snowman.t(this) : false;
      }
   }

   @Override
   public float aS() {
      return 2.55F;
   }

   @Override
   public void m() {
      if (this.o.D) {
         for (int snowman = 0; snowman < 2; snowman++) {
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
         float snowman = this.c(1.0F);
         if (snowman > 0.5F && this.o.i(new cj(this)) && this.V.nextFloat() * 30.0F < (snowman - 0.4F) * 2.0F) {
            this.d(null);
            this.a(false);
            this.bm = false;
            this.n();
         }
      }

      super.E();
   }

   protected boolean n() {
      double snowman = this.s + (this.V.nextDouble() - 0.5) * 64.0;
      double snowmanx = this.t + (this.V.nextInt(64) - 32);
      double snowmanxx = this.u + (this.V.nextDouble() - 0.5) * 64.0;
      return this.k(snowman, snowmanx, snowmanxx);
   }

   protected boolean b(pk var1) {
      aui snowman = new aui(this.s - snowman.s, this.aR().b + this.K / 2.0F - snowman.t + snowman.aS(), this.u - snowman.u);
      snowman = snowman.a();
      double snowmanx = 16.0;
      double snowmanxx = this.s + (this.V.nextDouble() - 0.5) * 8.0 - snowman.a * snowmanx;
      double snowmanxxx = this.t + (this.V.nextInt(16) - 8) - snowman.b * snowmanx;
      double snowmanxxxx = this.u + (this.V.nextDouble() - 0.5) * 8.0 - snowman.c * snowmanx;
      return this.k(snowmanxx, snowmanxxx, snowmanxxxx);
   }

   protected boolean k(double var1, double var3, double var5) {
      double snowman = this.s;
      double snowmanx = this.t;
      double snowmanxx = this.u;
      this.s = snowman;
      this.t = snowman;
      this.u = snowman;
      boolean snowmanxxx = false;
      cj snowmanxxxx = new cj(this.s, this.t, this.u);
      if (this.o.e(snowmanxxxx)) {
         boolean snowmanxxxxx = false;

         while (!snowmanxxxxx && snowmanxxxx.o() > 0) {
            cj snowmanxxxxxx = snowmanxxxx.b();
            afh snowmanxxxxxxx = this.o.p(snowmanxxxxxx).c();
            if (snowmanxxxxxxx.t().c()) {
               snowmanxxxxx = true;
            } else {
               this.t--;
               snowmanxxxx = snowmanxxxxxx;
            }
         }

         if (snowmanxxxxx) {
            super.a(this.s, this.t, this.u);
            if (this.o.a(this, this.aR()).isEmpty() && !this.o.d(this.aR())) {
               snowmanxxx = true;
            }
         }
      }

      if (!snowmanxxx) {
         this.b(snowman, snowmanx, snowmanxx);
         return false;
      } else {
         int snowmanxxxxx = 128;

         for (int snowmanxxxxxx = 0; snowmanxxxxxx < snowmanxxxxx; snowmanxxxxxx++) {
            double snowmanxxxxxxx = snowmanxxxxxx / (snowmanxxxxx - 1.0);
            float snowmanxxxxxxxx = (this.V.nextFloat() - 0.5F) * 0.2F;
            float snowmanxxxxxxxxx = (this.V.nextFloat() - 0.5F) * 0.2F;
            float snowmanxxxxxxxxxx = (this.V.nextFloat() - 0.5F) * 0.2F;
            double snowmanxxxxxxxxxxx = snowman + (this.s - snowman) * snowmanxxxxxxx + (this.V.nextDouble() - 0.5) * this.J * 2.0;
            double snowmanxxxxxxxxxxxx = snowmanx + (this.t - snowmanx) * snowmanxxxxxxx + this.V.nextDouble() * this.K;
            double snowmanxxxxxxxxxxxxx = snowmanxx + (this.u - snowmanxx) * snowmanxxxxxxx + (this.V.nextDouble() - 0.5) * this.J * 2.0;
            this.o.a(cy.y, snowmanxxxxxxxxxxx, snowmanxxxxxxxxxxxx, snowmanxxxxxxxxxxxxx, snowmanxxxxxxxx, snowmanxxxxxxxxx, snowmanxxxxxxxxxx);
         }

         this.o.a(snowman, snowmanx, snowmanxx, "mob.endermen.portal", 1.0F, 1.0F);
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
      zw snowman = this.A();
      if (snowman != null) {
         int snowmanx = this.V.nextInt(2 + snowman);

         for (int snowmanxx = 0; snowmanxx < snowmanx; snowmanxx++) {
            this.a(snowman, 1);
         }
      }
   }

   public void a(alz var1) {
      this.ac.b(16, (short)(afh.f(snowman) & 65535));
   }

   public alz cm() {
      return afh.d(this.ac.b(16) & '\uffff');
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         if (snowman.j() == null || !(snowman.j() instanceof vp)) {
            if (!this.o.D) {
               this.a(true);
            }

            if (snowman instanceof ox && snowman.j() instanceof wn) {
               if (snowman.j() instanceof lf && ((lf)snowman.j()).c.d()) {
                  this.a(false);
               } else {
                  this.bm = true;
               }
            }

            if (snowman instanceof oy) {
               this.bm = false;

               for (int snowman = 0; snowman < 64; snowman++) {
                  if (this.n()) {
                     return true;
                  }
               }

               return false;
            }
         }

         boolean snowmanx = super.a(snowman, snowman);
         if (snowman.e() && this.V.nextInt(10) != 0) {
            this.n();
         }

         return snowmanx;
      }
   }

   public boolean co() {
      return this.ac.a(18) > 0;
   }

   public void a(boolean var1) {
      this.ac.b(18, (byte)(snowman ? 1 : 0));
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
         this.a = snowman;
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
         Random snowman = this.a.bc();
         adm snowmanx = this.a.o;
         int snowmanxx = ns.c(this.a.s - 1.0 + snowman.nextDouble() * 2.0);
         int snowmanxxx = ns.c(this.a.t + snowman.nextDouble() * 2.0);
         int snowmanxxxx = ns.c(this.a.u - 1.0 + snowman.nextDouble() * 2.0);
         cj snowmanxxxxx = new cj(snowmanxx, snowmanxxx, snowmanxxxx);
         afh snowmanxxxxxx = snowmanx.p(snowmanxxxxx).c();
         afh snowmanxxxxxxx = snowmanx.p(snowmanxxxxx.b()).c();
         if (this.a(snowmanx, snowmanxxxxx, this.a.cm().c(), snowmanxxxxxx, snowmanxxxxxxx)) {
            snowmanx.a(snowmanxxxxx, this.a.cm(), 3);
            this.a.a(afi.a.Q());
         }
      }

      private boolean a(adm var1, cj var2, afh var3, afh var4, afh var5) {
         if (!snowman.d(snowman, snowman)) {
            return false;
         } else if (snowman.t() != arm.a) {
            return false;
         } else {
            return snowman.t() == arm.a ? false : snowman.d();
         }
      }
   }

   static class b extends sp {
      private wn g;
      private int h;
      private int i;
      private vo j;

      public b(vo var1) {
         super(snowman, wn.class, true);
         this.j = snowman;
      }

      @Override
      public boolean a() {
         double snowman = this.f();
         List<wn> snowmanx = this.e.o.a(wn.class, this.e.aR().b(snowman, 4.0, snowman), this.c);
         Collections.sort(snowmanx, this.b);
         if (snowmanx.isEmpty()) {
            return false;
         } else {
            this.g = snowmanx.get(0);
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
         qc snowman = this.j.a(vy.d);
         snowman.c(vo.b);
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
               qc snowman = this.j.a(vy.d);
               snowman.b(vo.b);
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
         this.a = snowman;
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
         Random snowman = this.a.bc();
         adm snowmanx = this.a.o;
         int snowmanxx = ns.c(this.a.s - 2.0 + snowman.nextDouble() * 4.0);
         int snowmanxxx = ns.c(this.a.t + snowman.nextDouble() * 3.0);
         int snowmanxxxx = ns.c(this.a.u - 2.0 + snowman.nextDouble() * 4.0);
         cj snowmanxxxxx = new cj(snowmanxx, snowmanxxx, snowmanxxxx);
         alz snowmanxxxxxx = snowmanx.p(snowmanxxxxx);
         afh snowmanxxxxxxx = snowmanxxxxxx.c();
         if (vo.c.contains(snowmanxxxxxxx)) {
            this.a.a(snowmanxxxxxx);
            snowmanx.a(snowmanxxxxx, afi.a.Q());
         }
      }
   }
}
