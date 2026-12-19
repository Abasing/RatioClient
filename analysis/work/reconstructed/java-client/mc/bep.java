package mc;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.d;

public class bep extends beb {
   private pk a;
   private int az;
   private int aA;
   private cy aB;

   public bep(adm var1, pk var2, cy var3) {
      super(var1, var2.s, var2.aR().b + var2.K / 2.0F, var2.u, var2.v, var2.w, var2.x);
      this.a = var2;
      this.aA = 3;
      this.aB = var3;
      this.t_();
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
   }

   @Override
   public void t_() {
      int var1 = 16;
      if (this.aB == cy.j || this.aB == cy.k) {
         d var2 = db.getInstance().getActiveModProfile().getParticles();
         var1 = var2.getParticleSpawnLoopAmount(this.aB == cy.k);
      }

      for (int var15 = 0; var15 < var1; var15++) {
         double var3 = this.V.nextFloat() * 2.0F - 1.0F;
         double var5 = this.V.nextFloat() * 2.0F - 1.0F;
         double var7 = this.V.nextFloat() * 2.0F - 1.0F;
         if (var3 * var3 + var5 * var5 + var7 * var7 <= 1.0) {
            double var9 = this.a.s + var3 * this.a.J / 4.0;
            double var11 = this.a.aR().b + this.a.K / 2.0F + var5 * this.a.K / 4.0;
            double var13 = this.a.u + var7 * this.a.J / 4.0;
            this.o.a(this.aB, false, var9, var11, var13, var3, var5 + 0.2, var7);
         }
      }

      this.az++;
      if (this.az >= this.aA) {
         this.J();
      }
   }

   @Override
   public int a() {
      return 3;
   }
}
