public abstract class qx extends rd {
   protected ps a;
   protected cj b = cj.a;
   protected agh c;
   boolean d;
   float e;
   float f;

   public qx(ps var1) {
      this.a = snowman;
      if (!(snowman.s() instanceof sv)) {
         throw new IllegalArgumentException("Unsupported mob type for DoorInteractGoal");
      }
   }

   @Override
   public boolean a() {
      if (!this.a.D) {
         return false;
      } else {
         sv snowman = (sv)this.a.s();
         asx snowmanx = snowman.j();
         if (snowmanx != null && !snowmanx.b() && snowman.g()) {
            for (int snowmanxx = 0; snowmanxx < Math.min(snowmanx.e() + 2, snowmanx.d()); snowmanxx++) {
               asv snowmanxxx = snowmanx.a(snowmanxx);
               this.b = new cj(snowmanxxx.a, snowmanxxx.b + 1, snowmanxxx.c);
               if (!(this.a.e(this.b.n(), this.a.t, this.b.p()) > 2.25)) {
                  this.c = this.a(this.b);
                  if (this.c != null) {
                     return true;
                  }
               }
            }

            this.b = new cj(this.a).a();
            this.c = this.a(this.b);
            return this.c != null;
         } else {
            return false;
         }
      }
   }

   @Override
   public boolean b() {
      return !this.d;
   }

   @Override
   public void c() {
      this.d = false;
      this.e = (float)(this.b.n() + 0.5F - this.a.s);
      this.f = (float)(this.b.p() + 0.5F - this.a.u);
   }

   @Override
   public void e() {
      float snowman = (float)(this.b.n() + 0.5F - this.a.s);
      float snowmanx = (float)(this.b.p() + 0.5F - this.a.u);
      float snowmanxx = this.e * snowman + this.f * snowmanx;
      if (snowmanxx < 0.0F) {
         this.d = true;
      }
   }

   private agh a(cj var1) {
      afh snowman = this.a.o.p(snowman).c();
      return snowman instanceof agh && snowman.t() == arm.d ? (agh)snowman : null;
   }
}
