public class awj extends avs {
   private float p = 1.0F;
   public boolean o;
   private avh.a q;
   private final float r;
   private final float s;

   public awj(int var1, int var2, int var3, avh.a var4) {
      this(snowman, snowman, snowman, snowman, 0.0F, 1.0F);
   }

   public awj(int var1, int var2, int var3, avh.a var4, float var5, float var6) {
      super(snowman, snowman, snowman, 150, 20, "");
      this.q = snowman;
      this.r = snowman;
      this.s = snowman;
      ave snowman = ave.A();
      this.p = snowman.c(snowman.t.a(snowman));
      this.j = snowman.t.c(snowman);
   }

   @Override
   protected int a(boolean var1) {
      return 0;
   }

   @Override
   protected void b(ave var1, int var2, int var3) {
      if (this.m) {
         if (this.o) {
            this.p = (float)(snowman - (this.h + 4)) / (this.f - 8);
            this.p = ns.a(this.p, 0.0F, 1.0F);
            float snowman = this.q.d(this.p);
            snowman.t.a(this.q, snowman);
            this.p = this.q.c(snowman);
            this.j = snowman.t.c(this.q);
         }

         snowman.P().a(a);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.b(this.h + (int)(this.p * (this.f - 8)), this.i, 0, 66, 4, 20);
         this.b(this.h + (int)(this.p * (this.f - 8)) + 4, this.i, 196, 66, 4, 20);
      }
   }

   @Override
   public boolean c(ave var1, int var2, int var3) {
      if (super.c(snowman, snowman, snowman)) {
         this.p = (float)(snowman - (this.h + 4)) / (this.f - 8);
         this.p = ns.a(this.p, 0.0F, 1.0F);
         snowman.t.a(this.q, this.q.d(this.p));
         this.j = snowman.t.c(this.q);
         this.o = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(int var1, int var2) {
      this.o = false;
   }
}
