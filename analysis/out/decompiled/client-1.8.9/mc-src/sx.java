public class sx extends sv {
   private cj f;

   public sx(ps var1, adm var2) {
      super(☃, ☃);
   }

   @Override
   public asx a(cj var1) {
      this.f = ☃;
      return super.a(☃);
   }

   @Override
   public asx a(pk var1) {
      this.f = new cj(☃);
      return super.a(☃);
   }

   @Override
   public boolean a(pk var1, double var2) {
      asx ☃ = this.a(☃);
      if (☃ != null) {
         return this.a(☃, ☃);
      } else {
         this.f = new cj(☃);
         this.e = ☃;
         return true;
      }
   }

   @Override
   public void k() {
      if (!this.m()) {
         super.k();
      } else {
         if (this.f != null) {
            double ☃ = this.b.J * this.b.J;
            if (!(this.b.c(this.f) < ☃) && (!(this.b.t > this.f.o()) || !(this.b.c(new cj(this.f.n(), ns.c(this.b.t), this.f.p())) < ☃))) {
               this.b.q().a(this.f.n(), this.f.o(), this.f.p(), this.e);
            } else {
               this.f = null;
            }
         }
      }
   }
}
