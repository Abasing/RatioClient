public abstract class tz extends ps implements pi {
   public tz(adm var1) {
      super(snowman);
   }

   @Override
   public boolean aY() {
      return true;
   }

   @Override
   public boolean bR() {
      return true;
   }

   @Override
   public boolean bS() {
      return this.o.a(this.aR(), this);
   }

   @Override
   public int w() {
      return 120;
   }

   @Override
   protected boolean C() {
      return true;
   }

   @Override
   protected int b(wn var1) {
      return 1 + this.o.s.nextInt(3);
   }

   @Override
   public void K() {
      int snowman = this.az();
      super.K();
      if (this.ai() && !this.V()) {
         this.h(--snowman);
         if (this.az() == -20) {
            this.h(0);
            this.a(ow.f, 2.0F);
         }
      } else {
         this.h(300);
      }
   }

   @Override
   public boolean aL() {
      return false;
   }
}
