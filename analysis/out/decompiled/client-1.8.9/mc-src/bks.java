import com.mojang.authlib.GameProfile;

public class bks implements blb<pr> {
   private final bct a;

   public bks(bct var1) {
      this.a = ☃;
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      zx ☃ = ☃.q(3);
      if (☃ != null && ☃.b() != null) {
         zw ☃x = ☃.b();
         ave ☃xx = ave.A();
         bfl.E();
         if (☃.av()) {
            bfl.b(0.0F, 0.2F, 0.0F);
         }

         boolean ☃xxx = ☃ instanceof wi || ☃ instanceof we && ((we)☃).co();
         if (!☃xxx && ☃.j_()) {
            float ☃xxxx = 2.0F;
            float ☃xxxxx = 1.4F;
            bfl.a(☃xxxxx / ☃xxxx, ☃xxxxx / ☃xxxx, ☃xxxxx / ☃xxxx);
            bfl.b(0.0F, 16.0F * ☃, 0.0F);
         }

         this.a.c(0.0625F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         if (☃x instanceof yo) {
            float ☃xxxx = 0.625F;
            bfl.b(0.0F, -0.25F, 0.0F);
            bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            bfl.a(☃xxxx, -☃xxxx, -☃xxxx);
            if (☃xxx) {
               bfl.b(0.0F, 0.1875F, 0.0F);
            }

            ☃xx.ah().a(☃, ☃, bgr.b.d);
         } else if (☃x == zy.bX) {
            float ☃xxxx = 1.1875F;
            bfl.a(☃xxxx, -☃xxxx, -☃xxxx);
            if (☃xxx) {
               bfl.b(0.0F, 0.0625F, 0.0F);
            }

            GameProfile ☃xxxxx = null;
            if (☃.n()) {
               dn ☃xxxxxx = ☃.o();
               if (☃xxxxxx.b("SkullOwner", 10)) {
                  ☃xxxxx = dy.a(☃xxxxxx.m("SkullOwner"));
               } else if (☃xxxxxx.b("SkullOwner", 8)) {
                  String ☃xxxxxxx = ☃xxxxxx.j("SkullOwner");
                  if (!nx.b(☃xxxxxxx)) {
                     ☃xxxxx = alo.b(new GameProfile(null, ☃xxxxxxx));
                     ☃xxxxxx.a("SkullOwner", dy.a(new dn(), ☃xxxxx));
                  }
               }
            }

            bhk.c.a(-0.5F, 0.0F, -0.5F, cq.b, 180.0F, ☃.i(), ☃xxxxx, -1);
         }

         bfl.F();
      }
   }

   @Override
   public boolean b() {
      return true;
   }
}
