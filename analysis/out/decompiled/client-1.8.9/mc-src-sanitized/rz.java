public class rz extends rd {
   private py a;
   private double b;
   private double c;
   private double d;
   private double e;
   private int f;
   private boolean g;

   public rz(py var1, double var2) {
      this(snowman, snowman, 120);
   }

   public rz(py var1, double var2, int var4) {
      this.a = snowman;
      this.e = snowman;
      this.f = snowman;
      this.a(1);
   }

   @Override
   public boolean a() {
      if (!this.g) {
         if (this.a.bh() >= 100) {
            return false;
         }

         if (this.a.bc().nextInt(this.f) != 0) {
            return false;
         }
      }

      aui snowman = tc.a(this.a, 10, 7);
      if (snowman == null) {
         return false;
      } else {
         this.b = snowman.a;
         this.c = snowman.b;
         this.d = snowman.c;
         this.g = false;
         return true;
      }
   }

   @Override
   public boolean b() {
      return !this.a.s().m();
   }

   @Override
   public void c() {
      this.a.s().a(this.b, this.c, this.d, this.e);
   }

   public void f() {
      this.g = true;
   }

   public void b(int var1) {
      this.f = snowman;
   }
}
