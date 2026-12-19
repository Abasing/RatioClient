public abstract class ro extends rd {
   private final py c;
   private final double d;
   protected int a;
   private int e;
   private int f;
   protected cj b = cj.a;
   private boolean g;
   private int h;

   public ro(py var1, double var2, int var4) {
      this.c = ☃;
      this.d = ☃;
      this.h = ☃;
      this.a(5);
   }

   @Override
   public boolean a() {
      if (this.a > 0) {
         this.a--;
         return false;
      } else {
         this.a = 200 + this.c.bc().nextInt(200);
         return this.g();
      }
   }

   @Override
   public boolean b() {
      return this.e >= -this.f && this.e <= 1200 && this.a(this.c.o, this.b);
   }

   @Override
   public void c() {
      this.c.s().a(this.b.n() + 0.5, this.b.o() + 1, this.b.p() + 0.5, this.d);
      this.e = 0;
      this.f = this.c.bc().nextInt(this.c.bc().nextInt(1200) + 1200) + 1200;
   }

   @Override
   public void d() {
   }

   @Override
   public void e() {
      if (this.c.c(this.b.a()) > 1.0) {
         this.g = false;
         this.e++;
         if (this.e % 40 == 0) {
            this.c.s().a(this.b.n() + 0.5, this.b.o() + 1, this.b.p() + 0.5, this.d);
         }
      } else {
         this.g = true;
         this.e--;
      }
   }

   protected boolean f() {
      return this.g;
   }

   private boolean g() {
      int ☃ = this.h;
      int ☃x = 1;
      cj ☃xx = new cj(this.c);

      for (int ☃xxx = 0; ☃xxx <= 1; ☃xxx = ☃xxx > 0 ? -☃xxx : 1 - ☃xxx) {
         for (int ☃xxxx = 0; ☃xxxx < ☃; ☃xxxx++) {
            for (int ☃xxxxx = 0; ☃xxxxx <= ☃xxxx; ☃xxxxx = ☃xxxxx > 0 ? -☃xxxxx : 1 - ☃xxxxx) {
               for (int ☃xxxxxx = ☃xxxxx < ☃xxxx && ☃xxxxx > -☃xxxx ? ☃xxxx : 0; ☃xxxxxx <= ☃xxxx; ☃xxxxxx = ☃xxxxxx > 0 ? -☃xxxxxx : 1 - ☃xxxxxx) {
                  cj ☃xxxxxxx = ☃xx.a(☃xxxxx, ☃xxx - 1, ☃xxxxxx);
                  if (this.c.e(☃xxxxxxx) && this.a(this.c.o, ☃xxxxxxx)) {
                     this.b = ☃xxxxxxx;
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   protected abstract boolean a(adm var1, cj var2);
}
