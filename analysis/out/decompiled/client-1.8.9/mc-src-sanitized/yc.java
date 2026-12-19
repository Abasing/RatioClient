public class yc extends yg {
   private final ya a;
   private wn b;
   private int c;
   private final acy h;

   public yc(wn var1, acy var2, ya var3, int var4, int var5, int var6) {
      super(snowman, snowman, snowman, snowman);
      this.b = snowman;
      this.h = snowman;
      this.a = snowman;
   }

   @Override
   public boolean a(zx var1) {
      return false;
   }

   @Override
   public zx a(int var1) {
      if (this.e()) {
         this.c = this.c + Math.min(snowman, this.d().b);
      }

      return super.a(snowman);
   }

   @Override
   protected void a(zx var1, int var2) {
      this.c += snowman;
      this.c(snowman);
   }

   @Override
   protected void c(zx var1) {
      snowman.a(this.b.o, this.b, this.c);
      this.c = 0;
   }

   @Override
   public void a(wn var1, zx var2) {
      this.c(snowman);
      acz snowman = this.a.i();
      if (snowman != null) {
         zx snowmanx = this.a.a(0);
         zx snowmanxx = this.a.a(1);
         if (this.a(snowman, snowmanx, snowmanxx) || this.a(snowman, snowmanxx, snowmanx)) {
            this.h.a(snowman);
            snowman.b(na.G);
            if (snowmanx != null && snowmanx.b <= 0) {
               snowmanx = null;
            }

            if (snowmanxx != null && snowmanxx.b <= 0) {
               snowmanxx = null;
            }

            this.a.a(0, snowmanx);
            this.a.a(1, snowmanxx);
         }
      }
   }

   private boolean a(acz var1, zx var2, zx var3) {
      zx snowman = snowman.a();
      zx snowmanx = snowman.b();
      if (snowman != null && snowman.b() == snowman.b()) {
         if (snowmanx != null && snowman != null && snowmanx.b() == snowman.b()) {
            snowman.b = snowman.b - snowman.b;
            snowman.b = snowman.b - snowmanx.b;
            return true;
         }

         if (snowmanx == null && snowman == null) {
            snowman.b = snowman.b - snowman.b;
            return true;
         }
      }

      return false;
   }
}
