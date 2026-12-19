public class ky extends lg {
   private boolean c;
   private boolean d;
   private int e;
   private int f;

   public ky(adm var1) {
      super(☃);
   }

   @Override
   public void a() {
      super.a();
      this.f++;
      long ☃ = this.a.K();
      long ☃x = ☃ / 24000L + 1L;
      if (!this.c && this.f > 20) {
         this.c = true;
         this.b.a.a(new gm(5, 0.0F));
      }

      this.d = ☃ > 120500L;
      if (this.d) {
         this.e++;
      }

      if (☃ % 24000L == 500L) {
         if (☃x <= 6L) {
            this.b.a(new fb("demo.day." + ☃x));
         }
      } else if (☃x == 1L) {
         if (☃ == 100L) {
            this.b.a.a(new gm(5, 101.0F));
         } else if (☃ == 175L) {
            this.b.a.a(new gm(5, 102.0F));
         } else if (☃ == 250L) {
            this.b.a.a(new gm(5, 103.0F));
         }
      } else if (☃x == 5L && ☃ % 24000L == 22000L) {
         this.b.a(new fb("demo.day.warning"));
      }
   }

   private void f() {
      if (this.e > 100) {
         this.b.a(new fb("demo.reminder"));
         this.e = 0;
      }
   }

   @Override
   public void a(cj var1, cq var2) {
      if (this.d) {
         this.f();
      } else {
         super.a(☃, ☃);
      }
   }

   @Override
   public void a(cj var1) {
      if (!this.d) {
         super.a(☃);
      }
   }

   @Override
   public boolean b(cj var1) {
      return this.d ? false : super.b(☃);
   }

   @Override
   public boolean a(wn var1, adm var2, zx var3) {
      if (this.d) {
         this.f();
         return false;
      } else {
         return super.a(☃, ☃, ☃);
      }
   }

   @Override
   public boolean a(wn var1, adm var2, zx var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (this.d) {
         this.f();
         return false;
      } else {
         return super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
      }
   }
}
