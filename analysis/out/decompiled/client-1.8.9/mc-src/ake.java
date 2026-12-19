public class ake extends afh {
   public static final amk a = amk.a("explode");

   public ake() {
      super(arm.u);
      this.j(this.M.b().a(a, false));
      this.a(yz.d);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      super.c(☃, ☃, ☃);
      if (☃.z(☃)) {
         this.d(☃, ☃, ☃.a(a, true));
         ☃.g(☃);
      }
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      if (☃.z(☃)) {
         this.d(☃, ☃, ☃.a(a, true));
         ☃.g(☃);
      }
   }

   @Override
   public void a(adm var1, cj var2, adi var3) {
      if (!☃.D) {
         vj ☃ = new vj(☃, ☃.n() + 0.5F, ☃.o(), ☃.p() + 0.5F, ☃.c());
         ☃.a = ☃.s.nextInt(☃.a / 4) + ☃.a / 8;
         ☃.d(☃);
      }
   }

   @Override
   public void d(adm var1, cj var2, alz var3) {
      this.a(☃, ☃, ☃, null);
   }

   public void a(adm var1, cj var2, alz var3, pr var4) {
      if (!☃.D) {
         if (☃.b(a)) {
            vj ☃ = new vj(☃, ☃.n() + 0.5F, ☃.o(), ☃.p() + 0.5F, ☃);
            ☃.d(☃);
            ☃.a(☃, "game.tnt.primed", 1.0F, 1.0F);
         }
      }
   }

   @Override
   public boolean a(adm var1, cj var2, alz var3, wn var4, cq var5, float var6, float var7, float var8) {
      if (☃.bZ() != null) {
         zw ☃ = ☃.bZ().b();
         if (☃ == zy.d || ☃ == zy.bL) {
            this.a(☃, ☃, ☃.a(a, true), (pr)☃);
            ☃.g(☃);
            if (☃ == zy.d) {
               ☃.bZ().a(1, ☃);
            } else if (!☃.bA.d) {
               ☃.bZ().b--;
            }

            return true;
         }
      }

      return super.a(☃, ☃, ☃, ☃, ☃, ☃, ☃, ☃);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, pk var4) {
      if (!☃.D && ☃ instanceof wq) {
         wq ☃ = (wq)☃;
         if (☃.at()) {
            this.a(☃, ☃, ☃.p(☃).a(a, true), ☃.c instanceof pr ? (pr)☃.c : null);
            ☃.g(☃);
         }
      }
   }

   @Override
   public boolean a(adi var1) {
      return false;
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(a, (☃ & 1) > 0);
   }

   @Override
   public int c(alz var1) {
      return ☃.b(a) ? 1 : 0;
   }

   @Override
   protected ama e() {
      return new ama(this, a);
   }
}
