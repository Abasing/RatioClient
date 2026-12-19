import java.util.Calendar;

public class tk extends tj {
   private cj a;

   public tk(adm var1) {
      super(snowman);
      this.a(0.5F, 0.9F);
      this.a(true);
   }

   @Override
   protected void h() {
      super.h();
      this.ac.a(16, new Byte((byte)0));
   }

   @Override
   protected float bB() {
      return 0.1F;
   }

   @Override
   protected float bC() {
      return super.bC() * 0.95F;
   }

   @Override
   protected String z() {
      return this.n() && this.V.nextInt(4) != 0 ? null : "mob.bat.idle";
   }

   @Override
   protected String bo() {
      return "mob.bat.hurt";
   }

   @Override
   protected String bp() {
      return "mob.bat.death";
   }

   @Override
   public boolean ae() {
      return false;
   }

   @Override
   protected void s(pk var1) {
   }

   @Override
   protected void bL() {
   }

   @Override
   protected void aX() {
      super.aX();
      this.a(vy.a).a(6.0);
   }

   public boolean n() {
      return (this.ac.a(16) & 1) != 0;
   }

   public void a(boolean var1) {
      byte snowman = this.ac.a(16);
      if (snowman) {
         this.ac.b(16, (byte)(snowman | 1));
      } else {
         this.ac.b(16, (byte)(snowman & -2));
      }
   }

   @Override
   public void t_() {
      super.t_();
      if (this.n()) {
         this.v = this.w = this.x = 0.0;
         this.t = ns.c(this.t) + 1.0 - this.K;
      } else {
         this.w *= 0.6F;
      }
   }

   @Override
   protected void E() {
      super.E();
      cj snowman = new cj(this);
      cj snowmanx = snowman.a();
      if (this.n()) {
         if (!this.o.p(snowmanx).c().v()) {
            this.a(false);
            this.o.a(null, 1015, snowman, 0);
         } else {
            if (this.V.nextInt(200) == 0) {
               this.aK = this.V.nextInt(360);
            }

            if (this.o.a(this, 4.0) != null) {
               this.a(false);
               this.o.a(null, 1015, snowman, 0);
            }
         }
      } else {
         if (this.a != null && (!this.o.d(this.a) || this.a.o() < 1)) {
            this.a = null;
         }

         if (this.a == null || this.V.nextInt(30) == 0 || this.a.c((int)this.s, (int)this.t, (int)this.u) < 4.0) {
            this.a = new cj(
               (int)this.s + this.V.nextInt(7) - this.V.nextInt(7), (int)this.t + this.V.nextInt(6) - 2, (int)this.u + this.V.nextInt(7) - this.V.nextInt(7)
            );
         }

         double snowmanxx = this.a.n() + 0.5 - this.s;
         double snowmanxxx = this.a.o() + 0.1 - this.t;
         double snowmanxxxx = this.a.p() + 0.5 - this.u;
         this.v = this.v + (Math.signum(snowmanxx) * 0.5 - this.v) * 0.1F;
         this.w = this.w + (Math.signum(snowmanxxx) * 0.7F - this.w) * 0.1F;
         this.x = this.x + (Math.signum(snowmanxxxx) * 0.5 - this.x) * 0.1F;
         float snowmanxxxxx = (float)(ns.b(this.x, this.v) * 180.0 / (float) Math.PI) - 90.0F;
         float snowmanxxxxxx = ns.g(snowmanxxxxx - this.y);
         this.ba = 0.5F;
         this.y += snowmanxxxxxx;
         if (this.V.nextInt(100) == 0 && this.o.p(snowmanx).c().v()) {
            this.a(true);
         }
      }
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   public void e(float var1, float var2) {
   }

   @Override
   protected void a(double var1, boolean var3, afh var4, cj var5) {
   }

   @Override
   public boolean aI() {
      return true;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         if (!this.o.D && this.n()) {
            this.a(false);
         }

         return super.a(snowman, snowman);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      this.ac.b(16, snowman.d("BatFlags"));
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("BatFlags", this.ac.a(16));
   }

   @Override
   public boolean bR() {
      cj snowman = new cj(this.s, this.aR().b, this.u);
      if (snowman.o() >= this.o.F()) {
         return false;
      } else {
         int snowmanx = this.o.l(snowman);
         int snowmanxx = 4;
         if (this.a(this.o.Y())) {
            snowmanxx = 7;
         } else if (this.V.nextBoolean()) {
            return false;
         }

         return snowmanx > this.V.nextInt(snowmanxx) ? false : super.bR();
      }
   }

   private boolean a(Calendar var1) {
      return snowman.get(2) + 1 == 10 && snowman.get(5) >= 20 || snowman.get(2) + 1 == 11 && snowman.get(5) <= 3;
   }

   @Override
   public float aS() {
      return this.K / 2.0F;
   }
}
