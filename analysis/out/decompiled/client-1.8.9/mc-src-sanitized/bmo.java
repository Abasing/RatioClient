public class bmo extends bmi {
   private double j;
   private double k;

   public bmo(String var1) {
      super(snowman);
   }

   @Override
   public void j() {
      if (!this.a.isEmpty()) {
         ave snowman = ave.A();
         double snowmanx = 0.0;
         if (snowman.f != null && snowman.h != null) {
            snowmanx = snowman.f.c(1.0F);
            if (!snowman.f.t.d()) {
               snowmanx = Math.random();
            }
         }

         double snowmanxx = snowmanx - this.j;

         while (snowmanxx < -0.5) {
            snowmanxx++;
         }

         while (snowmanxx >= 0.5) {
            snowmanxx--;
         }

         snowmanxx = ns.a(snowmanxx, -1.0, 1.0);
         this.k += snowmanxx * 0.1;
         this.k *= 0.8;
         this.j = this.j + this.k;
         int snowmanxxx = (int)((this.j + 1.0) * this.a.size()) % this.a.size();

         while (snowmanxxx < 0) {
            snowmanxxx = (snowmanxxx + this.a.size()) % this.a.size();
         }

         if (snowmanxxx != this.h) {
            this.h = snowmanxxx;
            bml.a(this.a.get(this.h), this.f, this.g, this.d, this.e, false, false);
         }
      }
   }
}
