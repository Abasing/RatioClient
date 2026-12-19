import com.mojang.authlib.GameProfile;
import java.util.List;

public class aat extends zw {
   private static final String[] a = new String[]{"skeleton", "wither", "zombie", "char", "creeper"};

   public aat() {
      this.a(yz.c);
      this.d(0);
      this.a(true);
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      if (☃ == cq.a) {
         return false;
      } else {
         alz ☃ = ☃.p(☃);
         afh ☃x = ☃.c();
         boolean ☃xx = ☃x.a(☃, ☃);
         if (!☃xx) {
            if (!☃.p(☃).c().t().a()) {
               return false;
            }

            ☃ = ☃.a(☃);
         }

         if (!☃.a(☃, ☃, ☃)) {
            return false;
         } else if (!afi.ce.d(☃, ☃)) {
            return false;
         } else {
            if (!☃.D) {
               ☃.a(☃, afi.ce.Q().a(ajm.a, ☃), 3);
               int ☃xxx = 0;
               if (☃ == cq.b) {
                  ☃xxx = ns.c(☃.y * 16.0F / 360.0F + 0.5) & 15;
               }

               akw ☃xxxx = ☃.s(☃);
               if (☃xxxx instanceof alo) {
                  alo ☃xxxxx = (alo)☃xxxx;
                  if (☃.i() == 3) {
                     GameProfile ☃xxxxxx = null;
                     if (☃.n()) {
                        dn ☃xxxxxxx = ☃.o();
                        if (☃xxxxxxx.b("SkullOwner", 10)) {
                           ☃xxxxxx = dy.a(☃xxxxxxx.m("SkullOwner"));
                        } else if (☃xxxxxxx.b("SkullOwner", 8) && ☃xxxxxxx.j("SkullOwner").length() > 0) {
                           ☃xxxxxx = new GameProfile(null, ☃xxxxxxx.j("SkullOwner"));
                        }
                     }

                     ☃xxxxx.a(☃xxxxxx);
                  } else {
                     ☃xxxxx.a(☃.i());
                  }

                  ☃xxxxx.b(☃xxx);
                  afi.ce.a(☃, ☃, ☃xxxxx);
               }

               ☃.b--;
            }

            return true;
         }
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (int ☃ = 0; ☃ < a.length; ☃++) {
         ☃.add(new zx(☃, 1, ☃));
      }
   }

   @Override
   public int a(int var1) {
      return ☃;
   }

   @Override
   public String e_(zx var1) {
      int ☃ = ☃.i();
      if (☃ < 0 || ☃ >= a.length) {
         ☃ = 0;
      }

      return super.a() + "." + a[☃];
   }

   @Override
   public String a(zx var1) {
      if (☃.i() == 3 && ☃.n()) {
         if (☃.o().b("SkullOwner", 8)) {
            return di.a("item.skull.player.name", ☃.o().j("SkullOwner"));
         }

         if (☃.o().b("SkullOwner", 10)) {
            dn ☃ = ☃.o().m("SkullOwner");
            if (☃.b("Name", 8)) {
               return di.a("item.skull.player.name", ☃.j("Name"));
            }
         }
      }

      return super.a(☃);
   }

   @Override
   public boolean a(dn var1) {
      super.a(☃);
      if (☃.b("SkullOwner", 8) && ☃.j("SkullOwner").length() > 0) {
         GameProfile ☃ = new GameProfile(null, ☃.j("SkullOwner"));
         ☃ = alo.b(☃);
         ☃.a("SkullOwner", dy.a(new dn(), ☃));
         return true;
      } else {
         return false;
      }
   }
}
