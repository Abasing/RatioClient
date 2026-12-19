import com.mojang.authlib.GameProfile;

public class bfi {
   public static bfi a = new bfi();
   private aky b = new aky(0);
   private aky c = new aky(1);
   private alf d = new alf();
   private aku e = new aku();
   private alo f = new alo();

   public void a(zx var1) {
      if (snowman.b() == zy.cE) {
         this.e.a(snowman);
         bhc.a.a(this.e, 0.0, 0.0, 0.0, 0.0F);
      } else if (snowman.b() == zy.bX) {
         GameProfile snowman = null;
         if (snowman.n()) {
            dn snowmanx = snowman.o();
            if (snowmanx.b("SkullOwner", 10)) {
               snowman = dy.a(snowmanx.m("SkullOwner"));
            } else if (snowmanx.b("SkullOwner", 8) && snowmanx.j("SkullOwner").length() > 0) {
               GameProfile var4 = new GameProfile(null, snowmanx.j("SkullOwner"));
               snowman = alo.b(var4);
               snowmanx.o("SkullOwner");
               snowmanx.a("SkullOwner", dy.a(new dn(), snowman));
            }
         }

         if (bhk.c != null) {
            bfl.E();
            bfl.b(-0.5F, 0.0F, -0.5F);
            bfl.a(2.0F, 2.0F, 2.0F);
            bfl.p();
            bhk.c.a(0.0F, 0.0F, 0.0F, cq.b, 0.0F, snowman.i(), snowman, -1);
            bfl.o();
            bfl.F();
         }
      } else {
         afh snowmanx = afh.a(snowman.b());
         if (snowmanx == afi.bQ) {
            bhc.a.a(this.d, 0.0, 0.0, 0.0, 0.0F);
         } else if (snowmanx == afi.cg) {
            bhc.a.a(this.c, 0.0, 0.0, 0.0, 0.0F);
         } else {
            bhc.a.a(this.b, 0.0, 0.0, 0.0, 0.0F);
         }
      }
   }
}
