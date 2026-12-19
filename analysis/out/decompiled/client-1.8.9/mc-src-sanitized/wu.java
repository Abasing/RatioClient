public class wu extends ws {
   public int e = 1;

   public wu(adm var1) {
      super(snowman);
   }

   public wu(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   public wu(adm var1, pr var2, double var3, double var5, double var7) {
      super(snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   protected void a(auh var1) {
      if (!this.o.D) {
         if (snowman.d != null) {
            snowman.d.a(ow.a((ws)this, this.a), 6.0F);
            this.a(this.a, snowman.d);
         }

         boolean snowman = this.o.Q().b("mobGriefing");
         this.o.a(null, this.s, this.t, this.u, this.e, snowman, snowman);
         this.J();
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      snowman.a("ExplosionPower", this.e);
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("ExplosionPower", 99)) {
         this.e = snowman.f("ExplosionPower");
      }
   }
}
