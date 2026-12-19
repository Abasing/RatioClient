public class bdu extends beb {
   private static final jy a = new jy("textures/entity/explosion.png");
   private static final bmu az = new bmu().a(bms.m).a(bms.o).a(bms.n).a(bms.p).a(bms.q).a(bms.r);
   private int aA;
   private int aB;
   private bmj aC;
   private float aD;

   protected bdu(bmj var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13) {
      super(snowman, snowman, snowman, snowman, 0.0, 0.0, 0.0);
      this.aC = snowman;
      this.aB = 6 + this.V.nextInt(4);
      this.ar = this.as = this.at = this.V.nextFloat() * 0.6F + 0.4F;
      this.aD = 1.0F - (float)snowman * 0.5F;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      int snowman = (int)((this.aA + snowman) * 15.0F / this.aB);
      if (snowman <= 15) {
         this.aC.a(a);
         float snowmanx = snowman % 4 / 4.0F;
         float snowmanxx = snowmanx + 0.24975F;
         float snowmanxxx = snowman / 4 / 4.0F;
         float snowmanxxxx = snowmanxxx + 0.24975F;
         float snowmanxxxxx = 2.0F * this.aD;
         float snowmanxxxxxx = (float)(this.p + (this.s - this.p) * snowman - aw);
         float snowmanxxxxxxx = (float)(this.q + (this.t - this.q) * snowman - ax);
         float snowmanxxxxxxxx = (float)(this.r + (this.u - this.r) * snowman - ay);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.f();
         avc.a();
         snowman.a(7, az);
         snowman.b((double)(snowmanxxxxxx - snowman * snowmanxxxxx - snowman * snowmanxxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxxx), (double)(snowmanxxxxxxxx - snowman * snowmanxxxxx - snowman * snowmanxxxxx))
            .a((double)snowmanxx, (double)snowmanxxxx)
            .a(this.ar, this.as, this.at, 1.0F)
            .a(0, 240)
            .c(0.0F, 1.0F, 0.0F)
            .d();
         snowman.b((double)(snowmanxxxxxx - snowman * snowmanxxxxx + snowman * snowmanxxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxxx), (double)(snowmanxxxxxxxx - snowman * snowmanxxxxx + snowman * snowmanxxxxx))
            .a((double)snowmanxx, (double)snowmanxxx)
            .a(this.ar, this.as, this.at, 1.0F)
            .a(0, 240)
            .c(0.0F, 1.0F, 0.0F)
            .d();
         snowman.b((double)(snowmanxxxxxx + snowman * snowmanxxxxx + snowman * snowmanxxxxx), (double)(snowmanxxxxxxx + snowman * snowmanxxxxx), (double)(snowmanxxxxxxxx + snowman * snowmanxxxxx + snowman * snowmanxxxxx))
            .a((double)snowmanx, (double)snowmanxxx)
            .a(this.ar, this.as, this.at, 1.0F)
            .a(0, 240)
            .c(0.0F, 1.0F, 0.0F)
            .d();
         snowman.b((double)(snowmanxxxxxx + snowman * snowmanxxxxx - snowman * snowmanxxxxx), (double)(snowmanxxxxxxx - snowman * snowmanxxxxx), (double)(snowmanxxxxxxxx + snowman * snowmanxxxxx - snowman * snowmanxxxxx))
            .a((double)snowmanx, (double)snowmanxxxx)
            .a(this.ar, this.as, this.at, 1.0F)
            .a(0, 240)
            .c(0.0F, 1.0F, 0.0F)
            .d();
         bfx.a().b();
         bfl.e();
      }
   }

   @Override
   public int b(float var1) {
      return 61680;
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      this.aA++;
      if (this.aA == this.aB) {
         this.J();
      }
   }

   @Override
   public int a() {
      return 3;
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bdu(ave.A().P(), snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }
}
