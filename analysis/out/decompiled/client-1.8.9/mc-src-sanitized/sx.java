public class sx extends sv {
   private cj f;

   public sx(ps var1, adm var2) {
      super(snowman, snowman);
   }

   @Override
   public asx a(cj var1) {
      this.f = snowman;
      return super.a(snowman);
   }

   @Override
   public asx a(pk var1) {
      this.f = new cj(snowman);
      return super.a(snowman);
   }

   @Override
   public boolean a(pk var1, double var2) {
      asx snowman = this.a(snowman);
      if (snowman != null) {
         return this.a(snowman, snowman);
      } else {
         this.f = new cj(snowman);
         this.e = snowman;
         return true;
      }
   }

   @Override
   public void k() {
      if (!this.m()) {
         super.k();
      } else {
         if (this.f != null) {
            double snowman = this.b.J * this.b.J;
            if (!(this.b.c(this.f) < snowman) && (!(this.b.t > this.f.o()) || !(this.b.c(new cj(this.f.n(), ns.c(this.b.t), this.f.p())) < snowman))) {
               this.b.q().a(this.f.n(), this.f.o(), this.f.p(), this.e);
            } else {
               this.f = null;
            }
         }
      }
   }
}
