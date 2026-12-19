public class xp implements og {
   private final zx[] a;
   private final int b;
   private final int c;
   private final xi d;

   public xp(xi var1, int var2, int var3) {
      int ☃ = ☃ * ☃;
      this.a = new zx[☃];
      this.d = ☃;
      this.b = ☃;
      this.c = ☃;
   }

   @Override
   public int o_() {
      return this.a.length;
   }

   @Override
   public zx a(int var1) {
      return ☃ >= this.o_() ? null : this.a[☃];
   }

   public zx c(int var1, int var2) {
      return ☃ >= 0 && ☃ < this.b && ☃ >= 0 && ☃ <= this.c ? this.a(☃ + ☃ * this.b) : null;
   }

   @Override
   public String e_() {
      return "container.crafting";
   }

   @Override
   public boolean l_() {
      return false;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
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
   public zx a(int var1, int var2) {
      if (this.a[☃] != null) {
         if (this.a[☃].b <= ☃) {
            zx ☃ = this.a[☃];
            this.a[☃] = null;
            this.d.a(this);
            return ☃;
         } else {
            zx ☃ = this.a[☃].a(☃);
            if (this.a[☃].b == 0) {
               this.a[☃] = null;
            }

            this.d.a(this);
            return ☃;
         }
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.a[☃] = ☃;
      this.d.a(this);
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public void p_() {
   }

   @Override
   public boolean a(wn var1) {
      return true;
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
   public void l() {
      for (int ☃ = 0; ☃ < this.a.length; ☃++) {
         this.a[☃] = null;
      }
   }

   public int h() {
      return this.c;
   }

   public int i() {
      return this.b;
   }
}
