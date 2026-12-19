public class agu extends age {
   public static final amk a = amk.a("open");
   public static final amk b = amk.a("powered");
   public static final amk N = amk.a("in_wall");

   public agu(aio.a var1) {
      super(arm.d, ☃.c());
      this.j(this.M.b().a(a, false).a(b, false).a(N, false));
      this.a(yz.d);
   }

   @Override
   public alz a(alz var1, adq var2, cj var3) {
      cq.a ☃ = ☃.b(O).k();
      if (☃ == cq.a.c && (☃.p(☃.e()).c() == afi.bZ || ☃.p(☃.f()).c() == afi.bZ) || ☃ == cq.a.a && (☃.p(☃.c()).c() == afi.bZ || ☃.p(☃.d()).c() == afi.bZ)) {
         ☃ = ☃.a(N, true);
      }

      return ☃;
   }

   @Override
   public boolean d(adm var1, cj var2) {
      return ☃.p(☃.b()).c().t().a() ? super.d(☃, ☃) : false;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      if (☃.b(a)) {
         return null;
      } else {
         cq.a ☃ = ☃.b(O).k();
         return ☃ == cq.a.c
            ? new aug(☃.n(), ☃.o(), ☃.p() + 0.375F, ☃.n() + 1, ☃.o() + 1.5F, ☃.p() + 0.625F)
            : new aug(☃.n() + 0.375F, ☃.o(), ☃.p(), ☃.n() + 0.625F, ☃.o() + 1.5F, ☃.p() + 1);
      }
   }

   @Override
   public void a(adq var1, cj var2) {
      cq.a ☃ = ☃.p(☃).b(O).k();
      if (☃ == cq.a.c) {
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
      return ☃.p(☃).b(a);
   }

   @Override
   public alz a(adm var1, cj var2, cq var3, float var4, float var5, float var6, int var7, pr var8) {
      return this.Q().a(O, ☃.aP()).a(a, false).a(b, false).a(N, false);
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.b(a)) {
         ☃ = ☃.a(a, false);
         ☃.a(☃, ☃, 2);
      } else {
         cq ☃ = cq.a((double)☃.y);
         if (☃.b(O) == ☃.d()) {
            ☃ = ☃.a(O, ☃);
         }

         ☃ = ☃.a(a, true);
         ☃.a(☃, ☃, 2);
      }

      ☃.a(☃, ☃.b(a) ? 1003 : 1006, ☃, 0);
      return true;
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (!☃.D) {
         boolean ☃ = ☃.z(☃);
         if (☃ || ☃.i()) {
            if (☃ && !☃.b(a) && !☃.b(b)) {
               ☃.a(☃, ☃.a(a, true).a(b, true), 2);
               ☃.a(null, 1003, ☃, 0);
            } else if (!☃ && ☃.b(a) && ☃.b(b)) {
               ☃.a(☃, ☃.a(a, false).a(b, false), 2);
               ☃.a(null, 1006, ☃, 0);
            } else if (☃ != ☃.b(b)) {
               ☃.a(☃, ☃.a(b, ☃), 2);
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
      return this.Q().a(O, cq.b(☃)).a(a, (☃ & 4) != 0).a(b, (☃ & 8) != 0);
   }

   @Override
   public int c(alz var1) {
      int ☃ = 0;
      ☃ |= ☃.b(O).b();
      if (☃.b(b)) {
         ☃ |= 8;
      }

      if (☃.b(a)) {
         ☃ |= 4;
      }

      return ☃;
   }

   @Override
   protected ama e() {
      return new ama(this, O, a, b, N);
   }
}
