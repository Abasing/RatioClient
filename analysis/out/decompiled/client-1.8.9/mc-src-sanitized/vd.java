public abstract class vd extends va implements oo {
   private zx[] a = new zx[36];
   private boolean b = true;

   public vd(adm var1) {
      super(snowman);
   }

   public vd(adm var1, double var2, double var4, double var6) {
      super(snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(ow var1) {
      super.a(snowman);
      if (this.o.Q().b("doEntityDrops")) {
         oi.a(this.o, this, this);
      }
   }

   @Override
   public zx a(int var1) {
      return this.a[snowman];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.a[snowman] != null) {
         if (this.a[snowman].b <= snowman) {
            zx snowman = this.a[snowman];
            this.a[snowman] = null;
            return snowman;
         } else {
            zx snowman = this.a[snowman].a(snowman);
            if (this.a[snowman].b == 0) {
               this.a[snowman] = null;
            }

            return snowman;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.a[snowman] != null) {
         zx snowman = this.a[snowman];
         this.a[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.a[snowman] = snowman;
      if (snowman != null && snowman.b > this.q_()) {
         snowman.b = this.q_();
      }
   }

   @Override
   public void p_() {
   }

   @Override
   public boolean a(wn var1) {
      return this.I ? false : !(snowman.h(this) > 64.0);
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
      super.c(snowman);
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
      super.b(snowman);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.a.length; snowmanx++) {
         if (this.a[snowmanx] != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Slot", (byte)snowmanx);
            this.a[snowmanx].b(snowmanxx);
            snowman.a(snowmanxx);
         }
      }

      snowman.a("Items", snowman);
   }

   @Override
   protected void a(dn var1) {
      super.a(snowman);
      du snowman = snowman.c("Items", 10);
      this.a = new zx[this.o_()];

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         int snowmanxxx = snowmanxx.d("Slot") & 255;
         if (snowmanxxx >= 0 && snowmanxxx < this.a.length) {
            this.a[snowmanxxx] = zx.a(snowmanxx);
         }
      }
   }

   @Override
   public boolean e(wn var1) {
      if (!this.o.D) {
         snowman.a((og)this);
      }

      return true;
   }

   @Override
   protected void o() {
      int snowman = 15 - xi.b(this);
      float snowmanx = 0.98F + snowman * 0.001F;
      this.v *= snowmanx;
      this.w *= 0.0;
      this.x *= snowmanx;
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
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman] = null;
      }
   }
}
