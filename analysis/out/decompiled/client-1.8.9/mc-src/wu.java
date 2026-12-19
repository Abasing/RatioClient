public class wu extends ws {
   public int e = 1;

   public wu(adm var1) {
      super(☃);
   }

   public wu(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   public wu(adm var1, pr var2, double var3, double var5, double var7) {
      super(☃, ☃, ☃, ☃, ☃);
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         if (☃.d != null) {
            ☃.d.a(ow.a((ws)this, this.a), 6.0F);
            this.a(this.a, ☃.d);
         }

         boolean ☃ = this.o.Q().b("mobGriefing");
         this.o.a(null, this.s, this.t, this.u, this.e, ☃, ☃);
         this.J();
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      ☃.a("ExplosionPower", this.e);
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("ExplosionPower", 99)) {
         this.e = ☃.f("ExplosionPower");
      }
   }
}
