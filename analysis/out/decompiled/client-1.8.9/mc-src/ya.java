public class ya implements og {
   private final acy a;
   private zx[] b = new zx[3];
   private final wn c;
   private acz d;
   private int e;

   public ya(wn var1, acy var2) {
      this.c = ☃;
      this.a = ☃;
   }

   @Override
   public int o_() {
      return this.b.length;
   }

   @Override
   public zx a(int var1) {
      return this.b[☃];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.b[☃] != null) {
         if (☃ == 2) {
            zx ☃ = this.b[☃];
            this.b[☃] = null;
            return ☃;
         } else if (this.b[☃].b <= ☃) {
            zx ☃ = this.b[☃];
            this.b[☃] = null;
            if (this.e(☃)) {
               this.h();
            }

            return ☃;
         } else {
            zx ☃ = this.b[☃].a(☃);
            if (this.b[☃].b == 0) {
               this.b[☃] = null;
            }

            if (this.e(☃)) {
               this.h();
            }

            return ☃;
         }
      } else {
         return null;
      }
   }

   private boolean e(int var1) {
      return ☃ == 0 || ☃ == 1;
   }

   @Override
   public zx b(int var1) {
      if (this.b[☃] != null) {
         zx ☃ = this.b[☃];
         this.b[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   @Override
   public void a(int var1, zx var2) {
      this.b[☃] = ☃;
      if (☃ != null && ☃.b > this.q_()) {
         ☃.b = this.q_();
      }

      if (this.e(☃)) {
         this.h();
      }
   }

   @Override
   public String e_() {
      return "mob.villager";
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
   public int q_() {
      return 64;
   }

   @Override
   public boolean a(wn var1) {
      return this.a.v_() == ☃;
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
   public void p_() {
      this.h();
   }

   public void h() {
      this.d = null;
      zx ☃ = this.b[0];
      zx ☃x = this.b[1];
      if (☃ == null) {
         ☃ = ☃x;
         ☃x = null;
      }

      if (☃ == null) {
         this.a(2, null);
      } else {
         ada ☃xx = this.a.b_(this.c);
         if (☃xx != null) {
            acz ☃xxx = ☃xx.a(☃, ☃x, this.e);
            if (☃xxx != null && !☃xxx.h()) {
               this.d = ☃xxx;
               this.a(2, ☃xxx.d().k());
            } else if (☃x != null) {
               ☃xxx = ☃xx.a(☃x, ☃, this.e);
               if (☃xxx != null && !☃xxx.h()) {
                  this.d = ☃xxx;
                  this.a(2, ☃xxx.d().k());
               } else {
                  this.a(2, null);
               }
            } else {
               this.a(2, null);
            }
         }
      }

      this.a.a_(this.a(2));
   }

   public acz i() {
      return this.d;
   }

   public void d(int var1) {
      this.e = ☃;
      this.h();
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
      for (int ☃ = 0; ☃ < this.b.length; ☃++) {
         this.b[☃] = null;
      }
   }
}
