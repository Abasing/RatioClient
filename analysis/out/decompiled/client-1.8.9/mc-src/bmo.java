public class bmo extends bmi {
   private double j;
   private double k;

   public bmo(String var1) {
      super(☃);
   }

   @Override
   public void j() {
      if (!this.a.isEmpty()) {
         ave ☃ = ave.A();
         double ☃x = 0.0;
         if (☃.f != null && ☃.h != null) {
            ☃x = ☃.f.c(1.0F);
            if (!☃.f.t.d()) {
               ☃x = Math.random();
            }
         }

         double ☃xx = ☃x - this.j;

         while (☃xx < -0.5) {
            ☃xx++;
         }

         while (☃xx >= 0.5) {
            ☃xx--;
         }

         ☃xx = ns.a(☃xx, -1.0, 1.0);
         this.k += ☃xx * 0.1;
         this.k *= 0.8;
         this.j = this.j + this.k;
         int ☃xxx = (int)((this.j + 1.0) * this.a.size()) % this.a.size();

         while (☃xxx < 0) {
            ☃xxx = (☃xxx + this.a.size()) % this.a.size();
         }

         if (☃xxx != this.h) {
            this.h = ☃xxx;
            bml.a(this.a.get(this.h), this.f, this.g, this.d, this.e, false, false);
         }
      }
   }
}
