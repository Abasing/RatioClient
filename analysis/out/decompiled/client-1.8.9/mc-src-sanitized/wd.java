import java.util.List;
import java.util.UUID;

public class wd extends vv implements vx {
   private static final UUID a = UUID.fromString("5CD17E52-A79A-43D3-A529-90FDE04B181E");
   private static final qd b = new qd(a, "Drinking speed penalty", -0.25, 0).a(false);
   private static final zw[] c = new zw[]{zy.aT, zy.aY, zy.aC, zy.bB, zy.bA, zy.H, zy.y, zy.y};
   private int bm;

   public wd(adm var1) {
      super(snowman);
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
      this.H().b(21, Byte.valueOf((byte)(snowman ? 1 : 0)));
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
               zx snowman = this.bA();
               this.c(0, null);
               if (snowman != null && snowman.b() == zy.bz) {
                  List<pf> snowmanx = zy.bz.h(snowman);
                  if (snowmanx != null) {
                     for (pf snowmanxx : snowmanx) {
                        this.c(new pf(snowmanxx));
                     }
                  }
               }

               this.a(vy.d).c(b);
            }
         } else {
            int snowman = -1;
            if (this.V.nextFloat() < 0.15F && this.a(arm.h) && !this.a(pe.o)) {
               snowman = 8237;
            } else if (this.V.nextFloat() < 0.15F && this.at() && !this.a(pe.n)) {
               snowman = 16307;
            } else if (this.V.nextFloat() < 0.05F && this.bn() < this.bu()) {
               snowman = 16341;
            } else if (this.V.nextFloat() < 0.25F && this.u() != null && !this.a(pe.c) && this.u().h(this) > 121.0) {
               snowman = 16274;
            } else if (this.V.nextFloat() < 0.25F && this.u() != null && !this.a(pe.c) && this.u().h(this) > 121.0) {
               snowman = 16274;
            }

            if (snowman > -1) {
               this.c(0, new zx(zy.bz, 1, snowman));
               this.bm = this.bA().l();
               this.a(true);
               qc snowmanx = this.a(vy.d);
               snowmanx.c(b);
               snowmanx.b(b);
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
      if (snowman == 15) {
         for (int snowman = 0; snowman < this.V.nextInt(35) + 10; snowman++) {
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
         super.a(snowman);
      }
   }

   @Override
   protected float c(ow var1, float var2) {
      snowman = super.c(snowman, snowman);
      if (snowman.j() == this) {
         snowman = 0.0F;
      }

      if (snowman.s()) {
         snowman = (float)(snowman * 0.15);
      }

      return snowman;
   }

   @Override
   protected void b(boolean var1, int var2) {
      int snowman = this.V.nextInt(3) + 1;

      for (int snowmanx = 0; snowmanx < snowman; snowmanx++) {
         int snowmanxx = this.V.nextInt(3);
         zw snowmanxxx = c[this.V.nextInt(c.length)];
         if (snowman > 0) {
            snowmanxx += this.V.nextInt(snowman + 1);
         }

         for (int snowmanxxxx = 0; snowmanxxxx < snowmanxx; snowmanxxxx++) {
            this.a(snowmanxxx, 1);
         }
      }
   }

   @Override
   public void a(pr var1, float var2) {
      if (!this.n()) {
         xc snowman = new xc(this.o, this, 32732);
         double snowmanx = snowman.t + snowman.aS() - 1.1F;
         snowman.z -= -20.0F;
         double snowmanxx = snowman.s + snowman.v - this.s;
         double snowmanxxx = snowmanx - this.t;
         double snowmanxxxx = snowman.u + snowman.x - this.u;
         float snowmanxxxxx = ns.a(snowmanxx * snowmanxx + snowmanxxxx * snowmanxxxx);
         if (snowmanxxxxx >= 8.0F && !snowman.a(pe.d)) {
            snowman.a(32698);
         } else if (snowman.bn() >= 8.0F && !snowman.a(pe.u)) {
            snowman.a(32660);
         } else if (snowmanxxxxx <= 3.0F && !snowman.a(pe.t) && this.V.nextFloat() < 0.25F) {
            snowman.a(32696);
         }

         snowman.c(snowmanxx, snowmanxxx + snowmanxxxxx * 0.2F, snowmanxxxx, 0.75F, 8.0F);
         this.o.d(snowman);
      }
   }

   @Override
   public float aS() {
      return 1.62F;
   }
}
