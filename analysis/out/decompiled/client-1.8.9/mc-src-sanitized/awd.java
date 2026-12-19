public abstract class awd extends awi {
   public awd(ave var1, int var2, int var3, int var4, int var5, int var6) {
      super(snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   protected void a(int var1, boolean var2, int var3, int var4) {
   }

   @Override
   protected boolean a(int var1) {
      return false;
   }

   @Override
   protected void a() {
   }

   @Override
   protected void a(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.b(snowman).a(snowman, snowman, snowman, this.c(), snowman, snowman, snowman, this.c(snowman, snowman) == snowman);
   }

   @Override
   protected void a(int var1, int var2, int var3) {
      this.b(snowman).a(snowman, snowman, snowman);
   }

   public boolean b(int var1, int var2, int var3) {
      if (this.g(snowman)) {
         int snowman = this.c(snowman, snowman);
         if (snowman >= 0) {
            int snowmanx = this.g + this.b / 2 - this.c() / 2 + 2;
            int snowmanxx = this.d + 4 - this.n() + snowman * this.h + this.t;
            int snowmanxxx = snowman - snowmanx;
            int snowmanxxxx = snowman - snowmanxx;
            if (this.b(snowman).a(snowman, snowman, snowman, snowman, snowmanxxx, snowmanxxxx)) {
               this.d(false);
               return true;
            }
         }
      }

      return false;
   }

   public boolean c(int var1, int var2, int var3) {
      for (int snowman = 0; snowman < this.b(); snowman++) {
         int snowmanx = this.g + this.b / 2 - this.c() / 2 + 2;
         int snowmanxx = this.d + 4 - this.n() + snowman * this.h + this.t;
         int snowmanxxx = snowman - snowmanx;
         int snowmanxxxx = snowman - snowmanxx;
         this.b(snowman).b(snowman, snowman, snowman, snowman, snowmanxxx, snowmanxxxx);
      }

      this.d(true);
      return false;
   }

   public abstract awd.a b(int var1);

   public interface a {
      void a(int var1, int var2, int var3);

      void a(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8);

      boolean a(int var1, int var2, int var3, int var4, int var5, int var6);

      void b(int var1, int var2, int var3, int var4, int var5, int var6);
   }
}
