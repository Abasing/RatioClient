public class yd extends oq {
   private alf a;

   public yd() {
      super("container.enderchest", false, 27);
   }

   public void a(alf var1) {
      this.a = ☃;
   }

   public void a(du var1) {
      for (int ☃ = 0; ☃ < this.o_(); ☃++) {
         this.a(☃, null);
      }

      for (int ☃ = 0; ☃ < ☃.c(); ☃++) {
         dn ☃x = ☃.b(☃);
         int ☃xx = ☃x.d("Slot") & 255;
         if (☃xx >= 0 && ☃xx < this.o_()) {
            this.a(☃xx, zx.a(☃x));
         }
      }
   }

   public du h() {
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.o_(); ☃x++) {
         zx ☃xx = this.a(☃x);
         if (☃xx != null) {
            dn ☃xxx = new dn();
            ☃xxx.a("Slot", (byte)☃x);
            ☃xx.b(☃xxx);
            ☃.a(☃xxx);
         }
      }

      return ☃;
   }

   @Override
   public boolean a(wn var1) {
      return this.a != null && !this.a.a(☃) ? false : super.a(☃);
   }

   @Override
   public void b(wn var1) {
      if (this.a != null) {
         this.a.b();
      }

      super.b(☃);
   }

   @Override
   public void c(wn var1) {
      if (this.a != null) {
         this.a.d();
      }

      super.c(☃);
      this.a = null;
   }
}
