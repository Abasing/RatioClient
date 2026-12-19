public class yd extends oq {
   private alf a;

   public yd() {
      super("container.enderchest", false, 27);
   }

   public void a(alf var1) {
      this.a = snowman;
   }

   public void a(du var1) {
      for (int snowman = 0; snowman < this.o_(); snowman++) {
         this.a(snowman, null);
      }

      for (int snowman = 0; snowman < snowman.c(); snowman++) {
         dn snowmanx = snowman.b(snowman);
         int snowmanxx = snowmanx.d("Slot") & 255;
         if (snowmanxx >= 0 && snowmanxx < this.o_()) {
            this.a(snowmanxx, zx.a(snowmanx));
         }
      }
   }

   public du h() {
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.o_(); snowmanx++) {
         zx snowmanxx = this.a(snowmanx);
         if (snowmanxx != null) {
            dn snowmanxxx = new dn();
            snowmanxxx.a("Slot", (byte)snowmanx);
            snowmanxx.b(snowmanxxx);
            snowman.a(snowmanxxx);
         }
      }

      return snowman;
   }

   @Override
   public boolean a(wn var1) {
      return this.a != null && !this.a.a(snowman) ? false : super.a(snowman);
   }

   @Override
   public void b(wn var1) {
      if (this.a != null) {
         this.a.b();
      }

      super.b(snowman);
   }

   @Override
   public void c(wn var1) {
      if (this.a != null) {
         this.a.d();
      }

      super.c(snowman);
      this.a = null;
   }
}
