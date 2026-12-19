public abstract class qx extends rd {
   protected ps a;
   protected cj b = cj.a;
   protected agh c;
   boolean d;
   float e;
   float f;

   public qx(ps var1) {
      this.a = ☃;
      if (!(☃.s() instanceof sv)) {
         throw new IllegalArgumentException("Unsupported mob type for DoorInteractGoal");
      }
   }

   @Override
   public boolean a() {
      if (!this.a.D) {
         return false;
      } else {
         sv ☃ = (sv)this.a.s();
         asx ☃x = ☃.j();
         if (☃x != null && !☃x.b() && ☃.g()) {
            for (int ☃xx = 0; ☃xx < Math.min(☃x.e() + 2, ☃x.d()); ☃xx++) {
               asv ☃xxx = ☃x.a(☃xx);
               this.b = new cj(☃xxx.a, ☃xxx.b + 1, ☃xxx.c);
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
      float ☃ = (float)(this.b.n() + 0.5F - this.a.s);
      float ☃x = (float)(this.b.p() + 0.5F - this.a.u);
      float ☃xx = this.e * ☃ + this.f * ☃x;
      if (☃xx < 0.0F) {
         this.d = true;
      }
   }

   private agh a(cj var1) {
      afh ☃ = this.a.o.p(☃).c();
      return ☃ instanceof agh && ☃.t() == arm.d ? (agh)☃ : null;
   }
}
