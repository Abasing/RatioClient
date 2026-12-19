public class asx {
   private final asv[] a;
   private int b;
   private int c;

   public asx(asv[] var1) {
      this.a = snowman;
      this.c = snowman.length;
   }

   public void a() {
      this.b++;
   }

   public boolean b() {
      return this.b >= this.c;
   }

   public asv c() {
      return this.c > 0 ? this.a[this.c - 1] : null;
   }

   public asv a(int var1) {
      return this.a[snowman];
   }

   public int d() {
      return this.c;
   }

   public void b(int var1) {
      this.c = snowman;
   }

   public int e() {
      return this.b;
   }

   public void c(int var1) {
      this.b = snowman;
   }

   public aui a(pk var1, int var2) {
      double snowman = this.a[snowman].a + (int)(snowman.J + 1.0F) * 0.5;
      double snowmanx = this.a[snowman].b;
      double snowmanxx = this.a[snowman].c + (int)(snowman.J + 1.0F) * 0.5;
      return new aui(snowman, snowmanx, snowmanxx);
   }

   public aui a(pk var1) {
      return this.a(snowman, this.b);
   }

   public boolean a(asx var1) {
      if (snowman == null) {
         return false;
      } else if (snowman.a.length != this.a.length) {
         return false;
      } else {
         for (int snowman = 0; snowman < this.a.length; snowman++) {
            if (this.a[snowman].a != snowman.a[snowman].a || this.a[snowman].b != snowman.a[snowman].b || this.a[snowman].c != snowman.a[snowman].c) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean b(aui var1) {
      asv snowman = this.c();
      return snowman == null ? false : snowman.a == (int)snowman.a && snowman.c == (int)snowman.c;
   }
}
