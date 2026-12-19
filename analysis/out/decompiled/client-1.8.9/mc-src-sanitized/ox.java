public class ox extends ow {
   protected pk q;
   private boolean r = false;

   public ox(String var1, pk var2) {
      super(snowman);
      this.q = snowman;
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
      zx snowman = this.q instanceof pr ? ((pr)this.q).bA() : null;
      String snowmanx = "death.attack." + this.p;
      String snowmanxx = snowmanx + ".item";
      return snowman != null && snowman.s() && di.c(snowmanxx) ? new fb(snowmanxx, snowman.f_(), this.q.f_(), snowman.C()) : new fb(snowmanx, snowman.f_(), this.q.f_());
   }

   @Override
   public boolean r() {
      return this.q != null && this.q instanceof pr && !(this.q instanceof wn);
   }
}
