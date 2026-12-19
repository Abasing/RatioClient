import com.mojang.authlib.GameProfile;

public class bks implements blb<pr> {
   private final bct a;

   public bks(bct var1) {
      this.a = snowman;
   }

   @Override
   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      zx snowman = snowman.q(3);
      if (snowman != null && snowman.b() != null) {
         zw snowmanx = snowman.b();
         ave snowmanxx = ave.A();
         bfl.E();
         if (snowman.av()) {
            bfl.b(0.0F, 0.2F, 0.0F);
         }

         boolean snowmanxxx = snowman instanceof wi || snowman instanceof we && ((we)snowman).co();
         if (!snowmanxxx && snowman.j_()) {
            float snowmanxxxx = 2.0F;
            float snowmanxxxxx = 1.4F;
            bfl.a(snowmanxxxxx / snowmanxxxx, snowmanxxxxx / snowmanxxxx, snowmanxxxxx / snowmanxxxx);
            bfl.b(0.0F, 16.0F * snowman, 0.0F);
         }

         this.a.c(0.0625F);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         if (snowmanx instanceof yo) {
            float snowmanxxxx = 0.625F;
            bfl.b(0.0F, -0.25F, 0.0F);
            bfl.b(180.0F, 0.0F, 1.0F, 0.0F);
            bfl.a(snowmanxxxx, -snowmanxxxx, -snowmanxxxx);
            if (snowmanxxx) {
               bfl.b(0.0F, 0.1875F, 0.0F);
            }

            snowmanxx.ah().a(snowman, snowman, bgr.b.d);
         } else if (snowmanx == zy.bX) {
            float snowmanxxxx = 1.1875F;
            bfl.a(snowmanxxxx, -snowmanxxxx, -snowmanxxxx);
            if (snowmanxxx) {
               bfl.b(0.0F, 0.0625F, 0.0F);
            }

            GameProfile snowmanxxxxx = null;
            if (snowman.n()) {
               dn snowmanxxxxxx = snowman.o();
               if (snowmanxxxxxx.b("SkullOwner", 10)) {
                  snowmanxxxxx = dy.a(snowmanxxxxxx.m("SkullOwner"));
               } else if (snowmanxxxxxx.b("SkullOwner", 8)) {
                  String snowmanxxxxxxx = snowmanxxxxxx.j("SkullOwner");
                  if (!nx.b(snowmanxxxxxxx)) {
                     snowmanxxxxx = alo.b(new GameProfile(null, snowmanxxxxxxx));
                     snowmanxxxxxx.a("SkullOwner", dy.a(new dn(), snowmanxxxxx));
                  }
               }
            }

            bhk.c.a(-0.5F, 0.0F, -0.5F, cq.b, 180.0F, snowman.i(), snowmanxxxxx, -1);
         }

         bfl.F();
      }
   }

   @Override
   public boolean b() {
      return true;
   }
}
