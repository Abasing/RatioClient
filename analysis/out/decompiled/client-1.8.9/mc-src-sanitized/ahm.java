public class ahm extends ajg {
   public ahm() {
      super(arm.b, arn.t);
      this.j(this.M.b().a(N, cq.a.b));
      this.a(yz.b);
   }

   @Override
   public alz a(int var1) {
      cq.a snowman = cq.a.b;
      int snowmanx = snowman & 12;
      if (snowmanx == 4) {
         snowman = cq.a.a;
      } else if (snowmanx == 8) {
         snowman = cq.a.c;
      }

      return this.Q().a(N, snowman);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      cq.a snowmanx = snowman.b(N);
      if (snowmanx == cq.a.a) {
         snowman |= 4;
      } else if (snowmanx == cq.a.c) {
         snowman |= 8;
      }

      return snowman;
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
      return super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman).a(N, snowman.k());
   }
}
