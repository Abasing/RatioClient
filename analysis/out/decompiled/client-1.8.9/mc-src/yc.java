public class yc extends yg {
   private final ya a;
   private wn b;
   private int c;
   private final acy h;

   public yc(wn var1, acy var2, ya var3, int var4, int var5, int var6) {
      super(☃, ☃, ☃, ☃);
      this.b = ☃;
      this.h = ☃;
      this.a = ☃;
   }

   @Override
   public boolean a(zx var1) {
      return false;
   }

   @Override
   public zx a(int var1) {
      if (this.e()) {
         this.c = this.c + Math.min(☃, this.d().b);
      }

      return super.a(☃);
   }

   @Override
   protected void a(zx var1, int var2) {
      this.c += ☃;
      this.c(☃);
   }

   @Override
   protected void c(zx var1) {
      ☃.a(this.b.o, this.b, this.c);
      this.c = 0;
   }

   @Override
   public void a(wn var1, zx var2) {
      this.c(☃);
      acz ☃ = this.a.i();
      if (☃ != null) {
         zx ☃x = this.a.a(0);
         zx ☃xx = this.a.a(1);
         if (this.a(☃, ☃x, ☃xx) || this.a(☃, ☃xx, ☃x)) {
            this.h.a(☃);
            ☃.b(na.G);
            if (☃x != null && ☃x.b <= 0) {
               ☃x = null;
            }

            if (☃xx != null && ☃xx.b <= 0) {
               ☃xx = null;
            }

            this.a.a(0, ☃x);
            this.a.a(1, ☃xx);
         }
      }
   }

   private boolean a(acz var1, zx var2, zx var3) {
      zx ☃ = ☃.a();
      zx ☃x = ☃.b();
      if (☃ != null && ☃.b() == ☃.b()) {
         if (☃x != null && ☃ != null && ☃x.b() == ☃.b()) {
            ☃.b = ☃.b - ☃.b;
            ☃.b = ☃.b - ☃x.b;
            return true;
         }

         if (☃x == null && ☃ == null) {
            ☃.b = ☃.b - ☃.b;
            return true;
         }
      }

      return false;
   }
}
