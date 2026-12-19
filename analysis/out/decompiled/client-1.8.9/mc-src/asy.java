public class asy {
   private asu a = new asu();
   private asv[] b = new asv[32];
   private asw c;

   public asy(asw var1) {
      this.c = ☃;
   }

   public asx a(adq var1, pk var2, pk var3, float var4) {
      return this.a(☃, ☃, ☃.s, ☃.aR().b, ☃.u, ☃);
   }

   public asx a(adq var1, pk var2, cj var3, float var4) {
      return this.a(☃, ☃, ☃.n() + 0.5F, ☃.o() + 0.5F, ☃.p() + 0.5F, ☃);
   }

   private asx a(adq var1, pk var2, double var3, double var5, double var7, float var9) {
      this.a.a();
      this.c.a(☃, ☃);
      asv ☃ = this.c.a(☃);
      asv ☃x = this.c.a(☃, ☃, ☃, ☃);
      asx ☃xx = this.a(☃, ☃, ☃x, ☃);
      this.c.a();
      return ☃xx;
   }

   private asx a(pk var1, asv var2, asv var3, float var4) {
      ☃.e = 0.0F;
      ☃.f = ☃.b(☃);
      ☃.g = ☃.f;
      this.a.a();
      this.a.a(☃);
      asv ☃ = ☃;

      while (!this.a.e()) {
         asv ☃x = this.a.c();
         if (☃x.equals(☃)) {
            return this.a(☃, ☃);
         }

         if (☃x.b(☃) < ☃.b(☃)) {
            ☃ = ☃x;
         }

         ☃x.i = true;
         int ☃xx = this.c.a(this.b, ☃, ☃x, ☃, ☃);

         for (int ☃xxx = 0; ☃xxx < ☃xx; ☃xxx++) {
            asv ☃xxxx = this.b[☃xxx];
            float ☃xxxxx = ☃x.e + ☃x.b(☃xxxx);
            if (☃xxxxx < ☃ * 2.0F && (!☃xxxx.a() || ☃xxxxx < ☃xxxx.e)) {
               ☃xxxx.h = ☃x;
               ☃xxxx.e = ☃xxxxx;
               ☃xxxx.f = ☃xxxx.b(☃);
               if (☃xxxx.a()) {
                  this.a.a(☃xxxx, ☃xxxx.e + ☃xxxx.f);
               } else {
                  ☃xxxx.g = ☃xxxx.e + ☃xxxx.f;
                  this.a.a(☃xxxx);
               }
            }
         }
      }

      return ☃ == ☃ ? null : this.a(☃, ☃);
   }

   private asx a(asv var1, asv var2) {
      int ☃ = 1;

      for (asv ☃x = ☃; ☃x.h != null; ☃x = ☃x.h) {
         ☃++;
      }

      asv[] ☃x = new asv[☃];
      asv var7 = ☃;

      for (☃x[--☃] = ☃; var7.h != null; ☃x[--☃] = var7) {
         var7 = var7.h;
      }

      return new asx(☃x);
   }
}
