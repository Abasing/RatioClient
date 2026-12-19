public class bds extends beb {
   private static final jy a = new jy("textures/particle/footprint.png");
   private int az;
   private int aA;
   private bmj aB;

   protected bds(bmj var1, adm var2, double var3, double var5, double var7) {
      super(☃, ☃, ☃, ☃, 0.0, 0.0, 0.0);
      this.aB = ☃;
      this.v = this.w = this.x = 0.0;
      this.aA = 200;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float ☃ = (this.az + ☃) / this.aA;
      ☃ *= ☃;
      float ☃x = 2.0F - ☃ * 2.0F;
      if (☃x > 1.0F) {
         ☃x = 1.0F;
      }

      ☃x *= 0.2F;
      bfl.f();
      float ☃xx = 0.125F;
      float ☃xxx = (float)(this.s - aw);
      float ☃xxxx = (float)(this.t - ax);
      float ☃xxxxx = (float)(this.u - ay);
      float ☃xxxxxx = this.o.o(new cj(this));
      this.aB.a(a);
      bfl.l();
      bfl.b(770, 771);
      ☃.a(7, bms.i);
      ☃.b((double)(☃xxx - 0.125F), (double)☃xxxx, (double)(☃xxxxx + 0.125F)).a(0.0, 1.0).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, ☃x).d();
      ☃.b((double)(☃xxx + 0.125F), (double)☃xxxx, (double)(☃xxxxx + 0.125F)).a(1.0, 1.0).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, ☃x).d();
      ☃.b((double)(☃xxx + 0.125F), (double)☃xxxx, (double)(☃xxxxx - 0.125F)).a(1.0, 0.0).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, ☃x).d();
      ☃.b((double)(☃xxx - 0.125F), (double)☃xxxx, (double)(☃xxxxx - 0.125F)).a(0.0, 0.0).a(☃xxxxxx, ☃xxxxxx, ☃xxxxxx, ☃x).d();
      bfx.a().b();
      bfl.k();
      bfl.e();
   }

   @Override
   public void t_() {
      this.az++;
      if (this.az == this.aA) {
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
         return new bds(ave.A().P(), ☃, ☃, ☃, ☃);
      }
   }
}
