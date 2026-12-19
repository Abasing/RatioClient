public class bkx extends bkn<bbj> {
   public bkx(bjl<?> var1) {
      super(snowman);
   }

   @Override
   protected void a() {
      this.c = new bbj(0.5F);
      this.d = new bbj(1.0F);
   }

   protected void a(bbj var1, int var2) {
      this.a(snowman);
      switch (snowman) {
         case 1:
            snowman.j.j = true;
            snowman.k.j = true;
            break;
         case 2:
            snowman.g.j = true;
            snowman.j.j = true;
            snowman.k.j = true;
            break;
         case 3:
            snowman.g.j = true;
            snowman.h.j = true;
            snowman.i.j = true;
            break;
         case 4:
            snowman.e.j = true;
            snowman.f.j = true;
      }
   }

   protected void a(bbj var1) {
      snowman.a(false);
   }
}
