public class ox extends ow {
   protected pk q;
   private boolean r = false;

   public ox(String var1, pk var2) {
      super(☃);
      this.q = ☃;
   }

   public ox v() {
      this.r = true;
      return this;
   }

   public boolean w() {
      return this.r;
   }

   @Override
   public pk j() {
      return this.q;
   }

   @Override
   public eu b(pr var1) {
      zx ☃ = this.q instanceof pr ? ((pr)this.q).bA() : null;
      String ☃x = "death.attack." + this.p;
      String ☃xx = ☃x + ".item";
      return ☃ != null && ☃.s() && di.c(☃xx) ? new fb(☃xx, ☃.f_(), this.q.f_(), ☃.C()) : new fb(☃x, ☃.f_(), this.q.f_());
   }

   @Override
   public boolean r() {
      return this.q != null && this.q instanceof pr && !(this.q instanceof wn);
   }
}
