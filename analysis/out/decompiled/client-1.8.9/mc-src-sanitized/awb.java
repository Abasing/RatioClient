public class awb extends avs {
   private boolean o;
   private String p;
   private final awg.b q;

   public awb(awg.b var1, int var2, int var3, int var4, String var5, boolean var6) {
      super(snowman, snowman, snowman, 150, 20, "");
      this.p = snowman;
      this.o = snowman;
      this.j = this.c();
      this.q = snowman;
   }

   private String c() {
      return bnq.a(this.p) + ": " + (this.o ? bnq.a("gui.yes") : bnq.a("gui.no"));
   }

   public void b(boolean var1) {
      this.o = snowman;
      this.j = this.c();
      this.q.a(this.k, snowman);
   }

   @Override
   public boolean c(ave var1, int var2, int var3) {
      if (super.c(snowman, snowman, snowman)) {
         this.o = !this.o;
         this.j = this.c();
         this.q.a(this.k, this.o);
         return true;
      } else {
         return false;
      }
   }
}
