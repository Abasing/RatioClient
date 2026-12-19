public class ake extends afh {
   public static final amk a = amk.a("explode");

   public ake() {
      super(arm.u);
      this.j(this.M.b().a(a, false));
      this.a(yz.d);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(snowman, snowman, snowman);
      if (snowman.z(snowman)) {
         this.d(snowman, snowman, snowman.a(a, true));
         snowman.g(snowman);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (snowman.z(snowman)) {
         this.d(snowman, snowman, snowman.a(a, true));
         snowman.g(snowman);
      }
   }

   @Override
   public void a(adm var1, cj var2, adi var3) {
      if (!snowman.D) {
         vj snowman = new vj(snowman, snowman.n() + 0.5F, snowman.o(), snowman.p() + 0.5F, snowman.c());
         snowman.a = snowman.s.nextInt(snowman.a / 4) + snowman.a / 8;
         snowman.d(snowman);
      }
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      this.a(snowman, snowman, snowman, null);
   }

   public void a(adm var1, cj var2, alz var3, pr var4) {
      if (!snowman.D) {
         if (snowman.b(a)) {
            vj snowman = new vj(snowman, snowman.n() + 0.5F, snowman.o(), snowman.p() + 0.5F, snowman);
            snowman.d(snowman);
            snowman.a(snowman, "game.tnt.primed", 1.0F, 1.0F);
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.bZ() != null) {
         zw snowman = snowman.bZ().b();
         if (snowman == zy.d || snowman == zy.bL) {
            this.a(snowman, snowman, snowman.a(a, true), (pr)snowman);
            snowman.g(snowman);
            if (snowman == zy.d) {
               snowman.bZ().a(1, snowman);
            } else if (!snowman.bA.d) {
               snowman.bZ().b--;
            }

            return true;
         }
      }

      return super.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman, snowman);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!snowman.D && snowman instanceof wq) {
         wq snowman = (wq)snowman;
         if (snowman.at()) {
            this.a(snowman, snowman, snowman.p(snowman).a(a, true), snowman.c instanceof pr ? (pr)snowman.c : null);
            snowman.g(snowman);
         }
      }
   }

   @Override
   public boolean a(adi var1) {
      return false;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (snowman & 1) > 0);
   }

   @Override
   public int c(alz var1) {
      return snowman.b(a) ? 1 : 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
