public class avx extends avs {
   private float p = 1.0F;
   public boolean o;
   private String q;
   private final float r;
   private final float s;
   private final awg.b t;
   private avx.a u;

   public avx(awg.b var1, int var2, int var3, int var4, String var5, float var6, float var7, float var8, avx.a var9) {
      super(snowman, snowman, snowman, 150, 20, "");
      this.q = snowman;
      this.r = snowman;
      this.s = snowman;
      this.p = (snowman - snowman) / (snowman - snowman);
      this.u = snowman;
      this.t = snowman;
      this.j = this.e();
   }

   public float c() {
      return this.r + (this.s - this.r) * this.p;
   }

   public void a(float var1, boolean var2) {
      this.p = (snowman - this.r) / (this.s - this.r);
      this.j = this.e();
      if (snowman) {
         this.t.a(this.k, this.c());
      }
   }

   public float d() {
      return this.p;
   }

   private String e() {
      return this.u == null ? bnq.a(this.q) + ": " + this.c() : this.u.a(this.k, bnq.a(this.q), this.c());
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
            if (this.p < 0.0F) {
               this.p = 0.0F;
            }

            if (this.p > 1.0F) {
               this.p = 1.0F;
            }

            this.j = this.e();
            this.t.a(this.k, this.c());
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.b(this.h + (int)(this.p * (this.f - 8)), this.i, 0, 66, 4, 20);
         this.b(this.h + (int)(this.p * (this.f - 8)) + 4, this.i, 196, 66, 4, 20);
      }
   }

   public void a(float var1) {
      this.p = snowman;
      this.j = this.e();
      this.t.a(this.k, this.c());
   }

   @Override
   public boolean c(ave var1, int var2, int var3) {
      if (super.c(snowman, snowman, snowman)) {
         this.p = (float)(snowman - (this.h + 4)) / (this.f - 8);
         if (this.p < 0.0F) {
            this.p = 0.0F;
         }

         if (this.p > 1.0F) {
            this.p = 1.0F;
         }

         this.j = this.e();
         this.t.a(this.k, this.c());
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

   public interface a {
      String a(int var1, String var2, float var3);
   }
}
