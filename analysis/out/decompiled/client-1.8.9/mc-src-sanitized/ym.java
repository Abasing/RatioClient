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
      if (snowman == cq.a) {
         return false;
      } else if (!snowman.p(snowman).c().t().a()) {
         return false;
      } else {
         snowman = snowman.a(snowman);
         if (!snowman.a(snowman, snowman, snowman)) {
            return false;
         } else if (!afi.cK.d(snowman, snowman)) {
            return false;
         } else if (snowman.D) {
            return true;
         } else {
            if (snowman == cq.b) {
               int snowman = ns.c((snowman.y + 180.0F) * 16.0F / 360.0F + 0.5) & 15;
               snowman.a(snowman, afi.cK.Q().a(ajv.a, snowman), 3);
            } else {
               snowman.a(snowman, afi.cL.Q().a(akm.a, snowman), 3);
            }

            snowman.b--;
            akw snowman = snowman.s(snowman);
            if (snowman instanceof aku) {
               ((aku)snowman).a(snowman);
            }

            return true;
         }
      }
   }

   @Override
   public String a(zx var1) {
      String snowman = "item.banner.";
      zd snowmanx = this.h(snowman);
      snowman = snowman + snowmanx.d() + ".name";
      return di.a(snowman);
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      dn snowman = snowman.a("BlockEntityTag", false);
      if (snowman != null && snowman.c("Patterns")) {
         du snowmanx = snowman.c("Patterns", 10);

         for (int snowmanxx = 0; snowmanxx < snowmanx.c() && snowmanxx < 6; snowmanxx++) {
            dn snowmanxxx = snowmanx.b(snowmanxx);
            zd snowmanxxxx = zd.a(snowmanxxx.f("Color"));
            aku.a snowmanxxxxx = aku.a.a(snowmanxxx.j("Pattern"));
            if (snowmanxxxxx != null) {
               snowman.add(di.a("item.banner." + snowmanxxxxx.a() + "." + snowmanxxxx.d()));
            }
         }
      }
   }

   @Override
   public int a(zx var1, int var2) {
      if (snowman == 0) {
         return 16777215;
      } else {
         zd snowman = this.h(snowman);
         return snowman.e().L;
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (zd snowman : zd.values()) {
         dn snowmanx = new dn();
         aku.a(snowmanx, snowman.b(), null);
         dn snowmanxx = new dn();
         snowmanxx.a("BlockEntityTag", snowmanx);
         zx snowmanxxx = new zx(snowman, 1, snowman.b());
         snowmanxxx.d(snowmanxx);
         snowman.add(snowmanxxx);
      }
   }

   @Override
   public yz c() {
      return yz.c;
   }

   private zd h(zx var1) {
      dn snowman = snowman.a("BlockEntityTag", false);
      zd snowmanx = null;
      if (snowman != null && snowman.c("Base")) {
         snowmanx = zd.a(snowman.f("Base"));
      } else {
         snowmanx = zd.a(snowman.i());
      }

      return snowmanx;
   }
}
