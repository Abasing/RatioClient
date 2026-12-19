public class uf extends pk {
   public int a;
   public int b;

   public uf(adm var1) {
      super(snowman);
      this.k = true;
      this.a(2.0F, 2.0F);
      this.b = 5;
      this.a = this.V.nextInt(100000);
   }

   public uf(adm var1, double var2, double var4, double var6) {
      this(snowman);
      this.b(snowman, snowman, snowman);
   }

   @Override
   protected boolean s_() {
      return false;
   }

   @Override
   protected void h() {
      this.ac.a(8, Integer.valueOf(this.b));
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.a++;
      this.ac.b(8, this.b);
      int snowman = ns.c(this.s);
      int snowmanx = ns.c(this.t);
      int snowmanxx = ns.c(this.u);
      if (this.o.t instanceof anp && this.o.p(new cj(snowman, snowmanx, snowmanxx)).c() != afi.ab) {
         this.o.a(new cj(snowman, snowmanx, snowmanxx), afi.ab.Q());
      }
   }

   @Override
   protected void b(dn var1) {
   }

   @Override
   protected void a(dn var1) {
   }

   @Override
   public boolean ad() {
      return true;
   }

   @Override
   public boolean a(ow var1, float var2) {
      if (this.b(snowman)) {
         return false;
      } else {
         if (!this.I && !this.o.D) {
            this.b = 0;
            if (this.b <= 0) {
               this.J();
               if (!this.o.D) {
                  this.o.a(null, this.s, this.t, this.u, 6.0F, true);
               }
            }
         }

         return true;
      }
   }
}
