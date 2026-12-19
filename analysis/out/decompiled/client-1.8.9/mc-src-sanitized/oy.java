public class oy extends ox {
   private pk r;

   public oy(String var1, pk var2, pk var3) {
      super(snowman, snowman);
      this.r = snowman;
   }

   @Override
   public pk i() {
      return this.q;
   }

   @Override
   public pk j() {
      return this.r;
   }

   @Override
   public eu b(pr var1) {
      eu snowman = this.r == null ? this.q.f_() : this.r.f_();
      zx snowmanx = this.r instanceof pr ? ((pr)this.r).bA() : null;
      String snowmanxx = "death.attack." + this.p;
      String snowmanxxx = snowmanxx + ".item";
      return snowmanx != null && snowmanx.s() && di.c(snowmanxxx) ? new fb(snowmanxxx, snowman.f_(), snowman, snowmanx.C()) : new fb(snowmanxx, snowman.f_(), snowman);
   }
}
