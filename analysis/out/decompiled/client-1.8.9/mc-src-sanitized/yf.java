public class yf extends yg {
   private final xp a;
   private final wn b;
   private int c;

   public yf(wn var1, xp var2, og var3, int var4, int var5, int var6) {
      super(snowman, snowman, snowman, snowman);
      this.b = snowman;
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
      if (this.c > 0) {
         snowman.a(this.b.o, this.b, this.c);
      }

      this.c = 0;
      if (snowman.b() == zw.a(afi.ai)) {
         this.b.b(mr.h);
      }

      if (snowman.b() instanceof aag) {
         this.b.b(mr.i);
      }

      if (snowman.b() == zw.a(afi.al)) {
         this.b.b(mr.j);
      }

      if (snowman.b() instanceof zv) {
         this.b.b(mr.l);
      }

      if (snowman.b() == zy.P) {
         this.b.b(mr.m);
      }

      if (snowman.b() == zy.aZ) {
         this.b.b(mr.n);
      }

      if (snowman.b() instanceof aag && ((aag)snowman.b()).g() != zw.a.a) {
         this.b.b(mr.o);
      }

      if (snowman.b() instanceof aay) {
         this.b.b(mr.r);
      }

      if (snowman.b() == zw.a(afi.bC)) {
         this.b.b(mr.E);
      }

      if (snowman.b() == zw.a(afi.X)) {
         this.b.b(mr.G);
      }

      if (snowman.b() == zy.ao && snowman.i() == 1) {
         this.b.b(mr.M);
      }
   }

   @Override
   public void a(wn var1, zx var2) {
      this.c(snowman);
      zx[] snowman = abt.a().b(this.a, snowman.o);

      for (int snowmanx = 0; snowmanx < snowman.length; snowmanx++) {
         zx snowmanxx = this.a.a(snowmanx);
         zx snowmanxxx = snowman[snowmanx];
         if (snowmanxx != null) {
            this.a.a(snowmanx, 1);
         }

         if (snowmanxxx != null) {
            if (this.a.a(snowmanx) == null) {
               this.a.a(snowmanx, snowmanxxx);
            } else if (!this.b.bi.a(snowmanxxx)) {
               this.b.a(snowmanxxx, false);
            }
         }
      }
   }
}
