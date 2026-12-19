public class agu extends age {
   public static final amk a = amk.a("open");
   public static final amk b = amk.a("powered");
   public static final amk N = amk.a("in_wall");

   public agu(aio.a var1) {
      super(arm.d, snowman.c());
      this.j(this.M.b().a(a, false).a(b, false).a(N, false));
      this.a(yz.d);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      cq.a snowman = snowman.b(O).k();
      if (snowman == cq.a.c && (snowman.p(snowman.e()).c() == afi.bZ || snowman.p(snowman.f()).c() == afi.bZ) || snowman == cq.a.a && (snowman.p(snowman.c()).c() == afi.bZ || snowman.p(snowman.d()).c() == afi.bZ)) {
         snowman = snowman.a(N, true);
      }

      return snowman;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return snowman.p(snowman.b()).c().t().a() ? super.d(snowman, snowman) : false;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      if (snowman.b(a)) {
         return null;
      } else {
         cq.a snowman = snowman.b(O).k();
         return snowman == cq.a.c
            ? new aug(snowman.n(), snowman.o(), snowman.p() + 0.375F, snowman.n() + 1, snowman.o() + 1.5F, snowman.p() + 0.625F)
            : new aug(snowman.n() + 0.375F, snowman.o(), snowman.p(), snowman.n() + 0.625F, snowman.o() + 1.5F, snowman.p() + 1);
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      cq.a snowman = snowman.p(snowman).b(O).k();
      if (snowman == cq.a.c) {
         this.a(0.0F, 0.0F, 0.375F, 1.0F, 1.0F, 0.625F);
      } else {
         this.a(0.375F, 0.0F, 0.0F, 0.625F, 1.0F, 1.0F);
      }
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return snowman.p(snowman).b(a);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(O, snowman.aP()).a(a, false).a(b, false).a(N, false);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (snowman.b(a)) {
         snowman = snowman.a(a, false);
         snowman.a(snowman, snowman, 2);
      } else {
         cq snowman = cq.a((double)snowman.y);
         if (snowman.b(O) == snowman.d()) {
            snowman = snowman.a(O, snowman);
         }

         snowman = snowman.a(a, true);
         snowman.a(snowman, snowman, 2);
      }

      snowman.a(snowman, snowman.b(a) ? 1003 : 1006, snowman, 0);
      return true;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!snowman.D) {
         boolean snowman = snowman.z(snowman);
         if (snowman || snowman.i()) {
            if (snowman && !snowman.b(a) && !snowman.b(b)) {
               snowman.a(snowman, snowman.a(a, true).a(b, true), 2);
               snowman.a(null, 1003, snowman, 0);
            } else if (!snowman && snowman.b(a) && snowman.b(b)) {
               snowman.a(snowman, snowman.a(a, false).a(b, false), 2);
               snowman.a(null, 1006, snowman, 0);
            } else if (snowman != snowman.b(b)) {
               snowman.a(snowman, snowman.a(b, snowman), 2);
            }
         }
      }
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return true;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(O, cq.b(snowman)).a(a, (snowman & 4) != 0).a(b, (snowman & 8) != 0);
   }

   @Override
   public int c(alz var1) {
      int snowman = 0;
      snowman |= snowman.b(O).b();
      if (snowman.b(b)) {
         snowman |= 8;
      }

      if (snowman.b(a)) {
         snowman |= 4;
      }

      return snowman;
   }

   @Override
   protected ama e() {
      return new ama(this, O, a, b, N);
   }
}
