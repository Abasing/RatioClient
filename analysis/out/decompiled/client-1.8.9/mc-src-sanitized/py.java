import java.util.UUID;

public abstract class py extends ps {
   public static final UUID bk = UUID.fromString("E199AD21-BA8A-4C53-8D13-6182D5C69D3A");
   public static final qd bl = new qd(bk, "Fleeing speed bonus", 2.0, 2).a(false);
   private cj a;
   private float b;
   private rd c;
   private boolean bm;

   public py(adm var1) {
      super(snowman);
      this.a = cj.a;
      this.b = -1.0F;
      this.c = new rp(this, 1.0);
   }

   public float a(cj var1) {
      return 0.0F;
   }

   @Override
   public boolean bR() {
      return super.bR() && this.a(new cj(this.s, this.aR().b, this.u)) >= 0.0F;
   }

   public boolean cf() {
      return !this.h.m();
   }

   public boolean cg() {
      return this.e(new cj(this));
   }

   public boolean e(cj var1) {
      return this.b == -1.0F ? true : this.a.i(snowman) < this.b * this.b;
   }

   public void a(cj var1, int var2) {
      this.a = snowman;
      this.b = snowman;
   }

   public cj ch() {
      return this.a;
   }

   public float ci() {
      return this.b;
   }

   public void cj() {
      this.b = -1.0F;
   }

   public boolean ck() {
      return this.b != -1.0F;
   }

   @Override
   protected void ca() {
      super.ca();
      if (this.cc() && this.cd() != null && this.cd().o == this.o) {
         pk snowman = this.cd();
         this.a(new cj((int)snowman.s, (int)snowman.t, (int)snowman.u), 5);
         float snowmanx = this.g(snowman);
         if (this instanceof qa && ((qa)this).cn()) {
            if (snowmanx > 10.0F) {
               this.a(true, true);
            }

            return;
         }

         if (!this.bm) {
            this.i.a(2, this.c);
            if (this.s() instanceof sv) {
               ((sv)this.s()).a(false);
            }

            this.bm = true;
         }

         this.o(snowmanx);
         if (snowmanx > 4.0F) {
            this.s().a(snowman, 1.0);
         }

         if (snowmanx > 6.0F) {
            double snowmanxx = (snowman.s - this.s) / snowmanx;
            double snowmanxxx = (snowman.t - this.t) / snowmanx;
            double snowmanxxxx = (snowman.u - this.u) / snowmanx;
            this.v = this.v + snowmanxx * Math.abs(snowmanxx) * 0.4;
            this.w = this.w + snowmanxxx * Math.abs(snowmanxxx) * 0.4;
            this.x = this.x + snowmanxxxx * Math.abs(snowmanxxxx) * 0.4;
         }

         if (snowmanx > 10.0F) {
            this.a(true, true);
         }
      } else if (!this.cc() && this.bm) {
         this.bm = false;
         this.i.a(this.c);
         if (this.s() instanceof sv) {
            ((sv)this.s()).a(true);
         }

         this.cj();
      }
   }

   protected void o(float var1) {
   }
}
