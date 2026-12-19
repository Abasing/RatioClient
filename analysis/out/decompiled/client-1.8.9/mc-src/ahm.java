public class ahm extends ajg {
   public ahm() {
      super(arm.b, arn.t);
      this.j(this.M.b().a(N, cq.a.b));
      this.a(yz.b);
   }

   @Override
   public alz a(int var1) {
      cq.a ☃ = cq.a.b;
      int ☃x = ☃ & 12;
      if (☃x == 4) {
         ☃ = cq.a.a;
      } else if (☃x == 8) {
         ☃ = cq.a.c;
      }

      return this.Q().a(N, ☃);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      cq.a ☃x = ☃.b(N);
      if (☃x == cq.a.a) {
         ☃ |= 4;
      } else if (☃x == cq.a.c) {
         ☃ |= 8;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, N);
   }

   @Override
   protected zx i(alz var1) {
      return new zx(zw.a(this), 1, 0);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃).a(N, ☃.k());
   }
}
