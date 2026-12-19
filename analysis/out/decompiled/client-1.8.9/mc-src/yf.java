public class yf extends yg {
   private final xp a;
   private final wn b;
   private int c;

   public yf(wn var1, xp var2, og var3, int var4, int var5, int var6) {
      super(☃, ☃, ☃, ☃);
      this.b = ☃;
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
      if (this.c > 0) {
         ☃.a(this.b.o, this.b, this.c);
      }

      this.c = 0;
      if (☃.b() == zw.a(afi.ai)) {
         this.b.b(mr.h);
      }

      if (☃.b() instanceof aag) {
         this.b.b(mr.i);
      }

      if (☃.b() == zw.a(afi.al)) {
         this.b.b(mr.j);
      }

      if (☃.b() instanceof zv) {
         this.b.b(mr.l);
      }

      if (☃.b() == zy.P) {
         this.b.b(mr.m);
      }

      if (☃.b() == zy.aZ) {
         this.b.b(mr.n);
      }

      if (☃.b() instanceof aag && ((aag)☃.b()).g() != zw.a.a) {
         this.b.b(mr.o);
      }

      if (☃.b() instanceof aay) {
         this.b.b(mr.r);
      }

      if (☃.b() == zw.a(afi.bC)) {
         this.b.b(mr.E);
      }

      if (☃.b() == zw.a(afi.X)) {
         this.b.b(mr.G);
      }

      if (☃.b() == zy.ao && ☃.i() == 1) {
         this.b.b(mr.M);
      }
   }

   @Override
   public void a(wn var1, zx var2) {
      this.c(☃);
      zx[] ☃ = abt.a().b(this.a, ☃.o);

      for (int ☃x = 0; ☃x < ☃.length; ☃x++) {
         zx ☃xx = this.a.a(☃x);
         zx ☃xxx = ☃[☃x];
         if (☃xx != null) {
            this.a.a(☃x, 1);
         }

         if (☃xxx != null) {
            if (this.a.a(☃x) == null) {
               this.a.a(☃x, ☃xxx);
            } else if (!this.b.bi.a(☃xxx)) {
               this.b.a(☃xxx, false);
            }
         }
      }
   }
}
