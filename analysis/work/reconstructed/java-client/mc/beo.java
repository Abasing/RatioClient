package mc;
import net.badlion.a.XU;
import net.badlion.a.aCN;
import net.badlion.a.aQp;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.d;

public class beo extends beb {
   private alz a;
   private cj az;

   protected beo(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, alz var14) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.a = var14;
      this.a(ave.A().ae().a().a(var14));
      this.i = var14.c().I;
      this.ar = this.as = this.at = 0.6F;
      this.h /= 2.0F;
   }

   public beo a(cj var1) {
      this.az = var1;
      XU var2 = Wrapper.getInstance().getActiveModProfile().getBedColorChanger().a(this.a.c() instanceof afg, var1.n(), var1.p());
      if (var2 != null) {
         this.a(ave.A().T().a(aQp.cXf[var2.id()].toString()));
      }

      if (this.a.c() == afi.c) {
         return this;
      } else {
         int var3 = this.a.c().d((adq)this.o, var1);
         this.ar *= (var3 >> 16 & 0xFF) / 255.0F;
         this.as *= (var3 >> 8 & 0xFF) / 255.0F;
         this.at *= (var3 & 0xFF) / 255.0F;
         return this;
      }
   }

   public beo l() {
      this.az = new cj(this.s, this.t, this.u);
      afh var1 = this.a.c();
      if (var1 == afi.c) {
         return this;
      } else {
         int var2 = var1.h(this.a);
         this.ar *= (var2 >> 16 & 0xFF) / 255.0F;
         this.as *= (var2 >> 8 & 0xFF) / 255.0F;
         this.at *= (var2 & 0xFF) / 255.0F;
         return this;
      }
   }

   @Override
   public int a() {
      return 1;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (this.b + this.d / 4.0F) / 16.0F;
      float var10 = var9 + 0.015609375F;
      float var11 = (this.c + this.e / 4.0F) / 16.0F;
      float var12 = var11 + 0.015609375F;
      float var13 = 0.1F * this.h;
      if (this.av != null) {
         var9 = this.av.a((double)(this.d / 4.0F * 16.0F));
         var10 = this.av.a((double)((this.d + 1.0F) / 4.0F * 16.0F));
         var11 = this.av.b((double)(this.e / 4.0F * 16.0F));
         var12 = this.av.b((double)((this.e + 1.0F) / 4.0F * 16.0F));
      }

      d var14 = db.getInstance().getWrapper().getActiveModProfile().getParticles();
      if (var14.isEnabled()) {
         net.badlion.a.awv var15 = var14.getParticleSettings(this.getClass());
         if (var15 != null && var15.getEnabled().getValue()) {
            aCN var16 = var15.bkC();
            this.au = var16.getAlpha();
            var13 = var15.bkB().floatValue();
         }
      }

      float var21 = (float)(this.p + (this.s - this.p) * var3 - aw);
      float var22 = (float)(this.q + (this.t - this.q) * var3 - ax);
      float var17 = (float)(this.r + (this.u - this.r) * var3 - ay);
      int var18 = this.b(var3);
      int var19 = var18 >> 16 & 65535;
      int var20 = var18 & 65535;
      var1.b((double)(var21 - var4 * var13 - var7 * var13), (double)(var22 - var5 * var13), (double)(var17 - var6 * var13 - var8 * var13))
         .a((double)var9, (double)var12)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
         .d();
      var1.b((double)(var21 - var4 * var13 + var7 * var13), (double)(var22 + var5 * var13), (double)(var17 - var6 * var13 + var8 * var13))
         .a((double)var9, (double)var11)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
         .d();
      var1.b((double)(var21 + var4 * var13 + var7 * var13), (double)(var22 + var5 * var13), (double)(var17 + var6 * var13 + var8 * var13))
         .a((double)var10, (double)var11)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
         .d();
      var1.b((double)(var21 + var4 * var13 - var7 * var13), (double)(var22 - var5 * var13), (double)(var17 + var6 * var13 - var8 * var13))
         .a((double)var10, (double)var12)
         .a(this.ar, this.as, this.at, this.au)
         .a(var19, var20)
         .d();
   }

   @Override
   public int b(float var1) {
      int var2 = super.b(var1);
      int var3 = 0;
      if (this.o.e(this.az)) {
         var3 = this.o.b(this.az, 0);
      }

      return var2 == 0 ? var3 : var2;
   }

   public static class a implements bed {
      public beb a(int var1, adm var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
         return new beo(var2, var3, var5, var7, var9, var11, var13, afh.d(var15[0])).l();
      }
   }
}
