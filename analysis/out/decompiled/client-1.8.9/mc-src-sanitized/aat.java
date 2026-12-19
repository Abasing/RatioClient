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
      if (snowman == cq.a) {
         return false;
      } else {
         alz snowman = snowman.p(snowman);
         afh snowmanx = snowman.c();
         boolean snowmanxx = snowmanx.a(snowman, snowman);
         if (!snowmanxx) {
            if (!snowman.p(snowman).c().t().a()) {
               return false;
            }

            snowman = snowman.a(snowman);
         }

         if (!snowman.a(snowman, snowman, snowman)) {
            return false;
         } else if (!afi.ce.d(snowman, snowman)) {
            return false;
         } else {
            if (!snowman.D) {
               snowman.a(snowman, afi.ce.Q().a(ajm.a, snowman), 3);
               int snowmanxxx = 0;
               if (snowman == cq.b) {
                  snowmanxxx = ns.c(snowman.y * 16.0F / 360.0F + 0.5) & 15;
               }

               akw snowmanxxxx = snowman.s(snowman);
               if (snowmanxxxx instanceof alo) {
                  alo snowmanxxxxx = (alo)snowmanxxxx;
                  if (snowman.i() == 3) {
                     GameProfile snowmanxxxxxx = null;
                     if (snowman.n()) {
                        dn snowmanxxxxxxx = snowman.o();
                        if (snowmanxxxxxxx.b("SkullOwner", 10)) {
                           snowmanxxxxxx = dy.a(snowmanxxxxxxx.m("SkullOwner"));
                        } else if (snowmanxxxxxxx.b("SkullOwner", 8) && snowmanxxxxxxx.j("SkullOwner").length() > 0) {
                           snowmanxxxxxx = new GameProfile(null, snowmanxxxxxxx.j("SkullOwner"));
                        }
                     }

                     snowmanxxxxx.a(snowmanxxxxxx);
                  } else {
                     snowmanxxxxx.a(snowman.i());
                  }

                  snowmanxxxxx.b(snowmanxxx);
                  afi.ce.a(snowman, snowman, snowmanxxxxx);
               }

               snowman.b--;
            }

            return true;
         }
      }
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      for (int snowman = 0; snowman < a.length; snowman++) {
         snowman.add(new zx(snowman, 1, snowman));
      }
   }

   @Override
   public int a(int var1) {
      return snowman;
   }

   @Override
   public String e_(zx var1) {
      int snowman = snowman.i();
      if (snowman < 0 || snowman >= a.length) {
         snowman = 0;
      }

      return super.a() + "." + a[snowman];
   }

   @Override
   public String a(zx var1) {
      if (snowman.i() == 3 && snowman.n()) {
         if (snowman.o().b("SkullOwner", 8)) {
            return di.a("item.skull.player.name", snowman.o().j("SkullOwner"));
         }

         if (snowman.o().b("SkullOwner", 10)) {
            dn snowman = snowman.o().m("SkullOwner");
            if (snowman.b("Name", 8)) {
               return di.a("item.skull.player.name", snowman.j("Name"));
            }
         }
      }

      return super.a(snowman);
   }

   @Override
   public boolean a(dn var1) {
      super.a(snowman);
      if (snowman.b("SkullOwner", 8) && snowman.j("SkullOwner").length() > 0) {
         GameProfile snowman = new GameProfile(null, snowman.j("SkullOwner"));
         snowman = alo.b(snowman);
         snowman.a("SkullOwner", dy.a(new dn(), snowman));
         return true;
      } else {
         return false;
      }
   }
}
