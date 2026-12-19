public class up extends un {
   public up(adm var1) {
      super(☃);
   }

   public up(adm var1, cj var2) {
      super(☃, ☃);
      this.b(☃.n() + 0.5, ☃.o() + 0.5, ☃.p() + 0.5);
      float ☃ = 0.125F;
      float ☃x = 0.1875F;
      float ☃xx = 0.25F;
      this.a(new aug(this.s - 0.1875, this.t - 0.25 + 0.125, this.u - 0.1875, this.s + 0.1875, this.t + 0.25 + 0.125, this.u + 0.1875));
   }

   @Override
   protected void h() {
      super.h();
   }

   @Override
   public void a(cq var1) {
   }

   @Override
   public int l() {
      return 9;
   }

   @Override
   public int m() {
      return 9;
   }

   @Override
   public float aS() {
      return -0.0625F;
   }

   @Override
   public boolean a(double var1) {
      return ☃ < 1024.0;
   }

   @Override
   public void b(pk var1) {
   }

   @Override
   public boolean d(dn var1) {
      return false;
   }

   @Override
   public void b(dn var1) {
   }

   @Override
   public void a(dn var1) {
   }

   @Override
   public boolean e(wn var1) {
      zx ☃ = ☃.bA();
      boolean ☃x = false;
      if (☃ != null && ☃.b() == zy.cn && !this.o.D) {
         double ☃xx = 7.0;

         for (ps ☃xxx : this.o.a(ps.class, new aug(this.s - ☃xx, this.t - ☃xx, this.u - ☃xx, this.s + ☃xx, this.t + ☃xx, this.u + ☃xx))) {
            if (☃xxx.cc() && ☃xxx.cd() == ☃) {
               ☃xxx.a(this, true);
               ☃x = true;
            }
         }
      }

      if (!this.o.D && !☃x) {
         this.J();
         if (☃.bA.d) {
            double ☃xx = 7.0;

            for (ps ☃xxxx : this.o.a(ps.class, new aug(this.s - ☃xx, this.t - ☃xx, this.u - ☃xx, this.s + ☃xx, this.t + ☃xx, this.u + ☃xx))) {
               if (☃xxxx.cc() && ☃xxxx.cd() == this) {
                  ☃xxxx.a(true, false);
               }
            }
         }
      }

      return true;
   }

   @Override
   public boolean j() {
      return this.o.p(this.a).c() instanceof agt;
   }

   public static up a(adm var0, cj var1) {
      up ☃ = new up(☃, ☃);
      ☃.n = true;
      ☃.d(☃);
      return ☃;
   }

   public static up b(adm var0, cj var1) {
      int ☃ = ☃.n();
      int ☃x = ☃.o();
      int ☃xx = ☃.p();

      for (up ☃xxx : ☃.a(up.class, new aug(☃ - 1.0, ☃x - 1.0, ☃xx - 1.0, ☃ + 1.0, ☃x + 1.0, ☃xx + 1.0))) {
         if (☃xxx.n().equals(☃)) {
            return ☃xxx;
         }
      }

      return null;
   }
}
