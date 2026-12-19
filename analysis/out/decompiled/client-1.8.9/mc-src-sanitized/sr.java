public class sr extends st {
   qa a;
   pr b;
   private int c;

   public sr(qa var1) {
      super(snowman, false);
      this.a = snowman;
      this.a(1);
   }

   @Override
   public boolean a() {
      if (!this.a.cl()) {
         return false;
      } else {
         pr snowman = this.a.co();
         if (snowman == null) {
            return false;
         } else {
            this.b = snowman.bd();
            int snowmanx = snowman.be();
            return snowmanx != this.c && this.a(this.b, false) && this.a.a(this.b, snowman);
         }
      }
   }

   @Override
   public void c() {
      this.e.d(this.b);
      pr snowman = this.a.co();
      if (snowman != null) {
         this.c = snowman.be();
      }

      super.c();
   }
}
