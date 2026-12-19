import java.util.List;

public class ym extends yo {
   public ym() {
      super(afi.cK);
      this.h = 16;
      this.a(yz.c);
      this.a(true);
      this.d(0);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (☃ == cq.a) {
         return false;
      } else if (!☃.p(☃).c().t().a()) {
         return false;
      } else {
         ☃ = ☃.a(☃);
         if (!☃.a(☃, ☃, ☃)) {
            return false;
         } else if (!afi.cK.d(☃, ☃)) {
            return false;
         } else if (☃.D) {
            return true;
         } else {
            if (☃ == cq.b) {
               int ☃ = ns.c((☃.y + 180.0F) * 16.0F / 360.0F + 0.5) & 15;
               ☃.a(☃, afi.cK.Q().a(ajv.a, ☃), 3);
            } else {
               ☃.a(☃, afi.cL.Q().a(akm.a, ☃), 3);
            }

            ☃.b--;
            akw ☃ = ☃.s(☃);
            if (☃ instanceof aku) {
               ((aku)☃).a(☃);
            }

            return true;
         }
      }
   }

   @Override
   public String a(zx var1) {
      String ☃ = "item.banner.";
      zd ☃x = this.h(☃);
      ☃ = ☃ + ☃x.d() + ".name";
      return di.a(☃);
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      dn ☃ = ☃.a("BlockEntityTag", false);
      if (☃ != null && ☃.c("Patterns")) {
         du ☃x = ☃.c("Patterns", 10);

         for (int ☃xx = 0; ☃xx < ☃x.c() && ☃xx < 6; ☃xx++) {
            dn ☃xxx = ☃x.b(☃xx);
            zd ☃xxxx = zd.a(☃xxx.f("Color"));
            aku.a ☃xxxxx = aku.a.a(☃xxx.j("Pattern"));
            if (☃xxxxx != null) {
               ☃.add(di.a("item.banner." + ☃xxxxx.a() + "." + ☃xxxx.d()));
            }
         }
      }
   }

   @Override
   public int a(zx var1, int var2) {
      if (☃ == 0) {
         return 16777215;
      } else {
         zd ☃ = this.h(☃);
         return ☃.e().L;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (zd ☃ : zd.values()) {
         dn ☃x = new dn();
         aku.a(☃x, ☃.b(), null);
         dn ☃xx = new dn();
         ☃xx.a("BlockEntityTag", ☃x);
         zx ☃xxx = new zx(☃, 1, ☃.b());
         ☃xxx.d(☃xx);
         ☃.add(☃xxx);
      }
   }

   @Override
   public yz c() {
      return yz.c;
   }

   private zd h(zx var1) {
      dn ☃ = ☃.a("BlockEntityTag", false);
      zd ☃x = null;
      if (☃ != null && ☃.c("Base")) {
         ☃x = zd.a(☃.f("Base"));
      } else {
         ☃x = zd.a(☃.i());
      }

      return ☃x;
   }
}
