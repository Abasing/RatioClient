import java.util.List;
import java.util.UUID;

public class wd extends vv implements vx {
   private static final UUID a = UUID.fromString("5CD17E52-A79A-43D3-A529-90FDE04B181E");
   private static final qd b = new qd(a, "Drinking speed penalty", -0.25, 0).a(false);
   private static final zw[] c = new zw[]{zy.aT, zy.aY, zy.aC, zy.bB, zy.bA, zy.H, zy.y, zy.y};
   private int bm;

   public wd(adm var1) {
      super(☃);
      this.a(0.6F, 1.95F);
      this.i.a(1, new ra(this));
      this.i.a(2, new sa(this, 1.0, 60, 10.0F));
      this.i.a(2, new rz(this, 1.0));
      this.i.a(3, new ri(this, wn.class, 8.0F));
      this.i.a(3, new ry(this));
      this.bi.a(1, new sm(this, false));
      this.bi.a(2, new sp<>(this, wn.class, true));
   }

   @Override
   protected void h() {
      super.h();
      this.H().a(21, Byte.valueOf((byte)0));
   }

   @Override
   protected String z() {
      return null;
   }

   @Override
   protected String bo() {
      return null;
   }

   @Override
   protected String bp() {
      return null;
   }

   public void a(boolean var1) {
      this.H().b(21, Byte.valueOf((byte)(☃ ? 1 : 0)));
   }

   public boolean n() {
      return this.H().a(21) == 1;
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(26.0);
      this.a(vy.d).a(0.25);
   }

   @Override
   public void m() {
      if (!this.o.D) {
         if (this.n()) {
            if (this.bm-- <= 0) {
               this.a(false);
               zx ☃ = this.bA();
               this.c(0, null);
               if (☃ != null && ☃.b() == zy.bz) {
                  List<pf> ☃x = zy.bz.h(☃);
                  if (☃x != null) {
                     for (pf ☃xx : ☃x) {
                        this.c(new pf(☃xx));
                     }
                  }
               }

               this.a(vy.d).c(b);
            }
         } else {
            int ☃ = -1;
            if (this.V.nextFloat() < 0.15F && this.a(arm.h) && !this.a(pe.o)) {
               ☃ = 8237;
            } else if (this.V.nextFloat() < 0.15F && this.at() && !this.a(pe.n)) {
               ☃ = 16307;
            } else if (this.V.nextFloat() < 0.05F && this.bn() < this.bu()) {
               ☃ = 16341;
            } else if (this.V.nextFloat() < 0.25F && this.u() != null && !this.a(pe.c) && this.u().h(this) > 121.0) {
               ☃ = 16274;
            } else if (this.V.nextFloat() < 0.25F && this.u() != null && !this.a(pe.c) && this.u().h(this) > 121.0) {
               ☃ = 16274;
            }

            if (☃ > -1) {
               this.c(0, new zx(zy.bz, 1, ☃));
               this.bm = this.bA().l();
               this.a(true);
               qc ☃x = this.a(vy.d);
               ☃x.c(b);
               ☃x.b(b);
            }
         }

         if (this.V.nextFloat() < 7.5E-4F) {
            this.o.a(this, (byte)15);
         }
      }

      super.m();
   }

   @Override
   public void a(byte var1) {
      if (☃ == 15) {
         for (int ☃ = 0; ☃ < this.V.nextInt(35) + 10; ☃++) {
            this.o
               .a(
                  cy.r,
                  this.s + this.V.nextGaussian() * 0.13F,
                  this.aR().e + 0.5 + this.V.nextGaussian() * 0.13F,
                  this.u + this.V.nextGaussian() * 0.13F,
                  0.0,
                  0.0,
                  0.0
               );
         }
      } else {
         super.a(☃);
      }
   }

   @Override
   protected float c(ow var1, float var2) {
      ☃ = super.c(☃, ☃);
      if (☃.j() == this) {
         ☃ = 0.0F;
      }

      if (☃.s()) {
         ☃ = (float)(☃ * 0.15);
      }

      return ☃;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int ☃ = this.V.nextInt(3) + 1;

      for (int ☃x = 0; ☃x < ☃; ☃x++) {
         int ☃xx = this.V.nextInt(3);
         zw ☃xxx = c[this.V.nextInt(c.length)];
         if (☃ > 0) {
            ☃xx += this.V.nextInt(☃ + 1);
         }

         for (int ☃xxxx = 0; ☃xxxx < ☃xx; ☃xxxx++) {
            this.a(☃xxx, 1);
         }
      }
   }

   @Override
   public void a(pr var1, float var2) {
      if (!this.n()) {
         xc ☃ = new xc(this.o, this, 32732);
         double ☃x = ☃.t + ☃.aS() - 1.1F;
         ☃.z -= -20.0F;
         double ☃xx = ☃.s + ☃.v - this.s;
         double ☃xxx = ☃x - this.t;
         double ☃xxxx = ☃.u + ☃.x - this.u;
         float ☃xxxxx = ns.a(☃xx * ☃xx + ☃xxxx * ☃xxxx);
         if (☃xxxxx >= 8.0F && !☃.a(pe.d)) {
            ☃.a(32698);
         } else if (☃.bn() >= 8.0F && !☃.a(pe.u)) {
            ☃.a(32660);
         } else if (☃xxxxx <= 3.0F && !☃.a(pe.t) && this.V.nextFloat() < 0.25F) {
            ☃.a(32696);
         }

         ☃.c(☃xx, ☃xxx + ☃xxxxx * 0.2F, ☃xxxx, 0.75F, 8.0F);
         this.o.d(☃);
      }
   }

   @Override
   public float aS() {
      return 1.62F;
   }
}
