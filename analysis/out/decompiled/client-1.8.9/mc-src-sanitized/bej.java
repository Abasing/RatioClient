import java.util.Random;

public class bej extends beb {
   private static final Random a = new Random();
   private int az = 128;

   protected bej(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, 0.5 - a.nextDouble(), snowman, 0.5 - a.nextDouble());
      this.w *= 0.2F;
      if (snowman == 0.0 && snowman == 0.0) {
         this.v *= 0.1F;
         this.x *= 0.1F;
      }

      this.h *= 0.75F;
      this.g = (int)(8.0 / (Math.random() * 0.8 + 0.2));
      this.T = false;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float snowman = (this.f + snowman) / this.g * 32.0F;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public void t_() {
      this.p = this.s;
      this.q = this.t;
      this.r = this.u;
      if (this.f++ >= this.g) {
         this.J();
      }

      this.k(this.az + (7 - this.f * 8 / this.g));
      this.w += 0.004;
      this.d(this.v, this.w, this.x);
      if (this.t == this.q) {
         this.v *= 1.1;
         this.x *= 1.1;
      }

      this.v *= 0.96F;
      this.w *= 0.96F;
      this.x *= 0.96F;
      if (this.C) {
         this.v *= 0.7F;
         this.x *= 0.7F;
      }
   }

   public void a(int var1) {
      this.az = snowman;
   }

   public static class a implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         beb snowman = new bej(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         snowman.i(0.15F);
         snowman.b((float)snowman, (float)snowman, (float)snowman);
         return snowman;
      }
   }

   public static class b implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         beb snowman = new bej(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         ((bej)snowman).a(144);
         return snowman;
      }
   }

   public static class c implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         beb snowman = new bej(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         snowman.b((float)snowman, (float)snowman, (float)snowman);
         return snowman;
      }
   }

   public static class d implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new bej(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      }
   }

   public static class e implements bed {
      @Override
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         beb snowman = new bej(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
         ((bej)snowman).a(144);
         float snowmanx = snowman.s.nextFloat() * 0.5F + 0.35F;
         snowman.b(1.0F * snowmanx, 0.0F * snowmanx, 1.0F * snowmanx);
         return snowman;
      }
   }
}
