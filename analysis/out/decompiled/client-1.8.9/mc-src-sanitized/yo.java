import java.util.List;
import net.minecraft.server.MinecraftServer;

public class yo extends zw {
   protected final afh a;

   public yo(afh var1) {
      this.a = snowman;
   }

   public yo b(String var1) {
      super.c(snowman);
      return this;
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz snowman = snowman.p(snowman);
      afh snowmanx = snowman.c();
      if (!snowmanx.a(snowman, snowman)) {
         snowman = snowman.a(snowman);
      }

      if (snowman.b == 0) {
         return false;
      } else if (!snowman.a(snowman, snowman, snowman)) {
         return false;
      } else if (snowman.a(this.a, snowman, false, snowman, null, snowman)) {
         int snowmanxx = this.a(snowman.i());
         alz snowmanxxx = this.a.a(snowman, snowman, snowman, snowman, snowman, snowman, snowmanxx, snowman);
         if (snowman.a(snowman, snowmanxxx, 3)) {
            snowmanxxx = snowman.p(snowman);
            if (snowmanxxx.c() == this.a) {
               a(snowman, snowman, snowman, snowman);
               this.a.a(snowman, snowman, snowmanxxx, snowman, snowman);
            }

            snowman.a(snowman.n() + 0.5F, snowman.o() + 0.5F, snowman.p() + 0.5F, this.a.H.b(), (this.a.H.d() + 1.0F) / 2.0F, this.a.H.e() * 0.8F);
            snowman.b--;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean a(adm var0, wn var1, cj var2, zx var3) {
      MinecraftServer snowman = MinecraftServer.N();
      if (snowman == null) {
         return false;
      } else {
         if (snowman.n() && snowman.o().b("BlockEntityTag", 10)) {
            akw snowmanx = snowman.s(snowman);
            if (snowmanx != null) {
               if (!snowman.D && snowmanx.F() && !snowman.ap().h(snowman.cd())) {
                  return false;
               }

               dn snowmanxx = new dn();
               dn snowmanxxx = (dn)snowmanxx.b();
               snowmanx.b(snowmanxx);
               dn snowmanxxxx = (dn)snowman.o().a("BlockEntityTag");
               snowmanxx.a(snowmanxxxx);
               snowmanxx.a("x", snowman.n());
               snowmanxx.a("y", snowman.o());
               snowmanxx.a("z", snowman.p());
               if (!snowmanxx.equals(snowmanxxx)) {
                  snowmanx.a(snowmanxx);
                  snowmanx.p_();
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean a(adm var1, cj var2, cq var3, wn var4, zx var5) {
      afh snowman = snowman.p(snowman).c();
      if (snowman == afi.aH) {
         snowman = cq.b;
      } else if (!snowman.a(snowman, snowman)) {
         snowman = snowman.a(snowman);
      }

      return snowman.a(this.a, snowman, false, snowman, null, snowman);
   }

   @Override
   public String e_(zx var1) {
      return this.a.a();
   }

   @Override
   public String a() {
      return this.a.a();
   }

   @Override
   public yz c() {
      return this.a.L();
   }

   @Override
   public void a(zw var1, yz var2, List<zx> var3) {
      this.a.a(snowman, snowman, snowman);
   }

   public afh d() {
      return this.a;
   }
}
