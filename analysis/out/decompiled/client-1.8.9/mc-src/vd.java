public abstract class vd extends va implements oo {
   private zx[] a = new zx[36];
   private boolean b = true;

   public vd(adm var1) {
      super(☃);
   }

   public vd(adm var1, double var2, double var4, double var6) {
      super(☃, ☃, ☃, ☃);
   }

   @Override
   public void a(ow var1) {
      super.a(☃);
      if (this.o.Q().b("doEntityDrops")) {
         oi.a(this.o, this, this);
      }
   }

   @Override
   public zx a(int var1) {
      return this.a[☃];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.a[☃] != null) {
         if (this.a[☃].b <= ☃) {
            zx ☃ = this.a[☃];
            this.a[☃] = null;
            return ☃;
         } else {
            zx ☃ = this.a[☃].a(☃);
            if (this.a[☃].b == 0) {
               this.a[☃] = null;
            }

            return ☃;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.a[☃] != null) {
         zx ☃ = this.a[☃];
         this.a[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.a[☃] = ☃;
      if (☃ != null && ☃.b > this.q_()) {
         ☃.b = this.q_();
      }
   }

   @Override
   public void p_() {
   }

   @Override
   public boolean a(wn var1) {
      return this.I ? false : !(☃.h(this) > 64.0);
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   @Override
   public String e_() {
      return this.l_() ? this.aM() : "container.minecart";
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public void c(int var1) {
      this.b = false;
      super.c(☃);
   }

   @Override
   public void J() {
      if (this.b) {
         oi.a(this.o, this, this);
      }

      super.J();
   }

   @Override
   protected void b(dn var1) {
      super.b(☃);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.a.length; ☃x++) {
         if (this.a[☃x] != null) {
            dn ☃xx = new dn();
            ☃xx.a("Slot", (byte)☃x);
            this.a[☃x].b(☃xx);
            ☃.a(☃xx);
         }
      }

      ☃.a("Items", ☃);
   }

   @Override
   protected void a(dn var1) {
      super.a(☃);
      du ☃ = ☃.c("Items", 10);
      this.a = new zx[this.o_()];

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         int ☃xxx = ☃xx.d("Slot") & 255;
         if (☃xxx >= 0 && ☃xxx < this.a.length) {
            this.a[☃xxx] = zx.a(☃xx);
         }
      }
   }

   @Override
   public boolean e(wn var1) {
      if (!this.o.D) {
         ☃.a((og)this);
      }

      return true;
   }

   @Override
   protected void o() {
      int ☃ = 15 - xi.b(this);
      float ☃x = 0.98F + ☃ * 0.001F;
      this.v *= ☃x;
      this.w *= 0.0;
      this.x *= ☃x;
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public boolean r_() {
      return false;
   }

   @Override
   public void a(on var1) {
   }

   @Override
   public on i() {
      return on.a;
   }

   @Override
   public void l() {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃] = null;
      }
   }
}
