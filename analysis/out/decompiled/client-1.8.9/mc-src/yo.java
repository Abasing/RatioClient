import java.util.List;
import net.minecraft.server.MinecraftServer;

public class yo extends zw {
   protected final afh a;

   public yo(afh var1) {
      this.a = ☃;
   }

   public yo b(String var1) {
      super.c(☃);
      return this;
   }

   @Override
   public boolean a(zx var1, wn var2, adm var3, cj var4, cq var5, float var6, float var7, float var8) {
      alz ☃ = ☃.p(☃);
      afh ☃x = ☃.c();
      if (!☃x.a(☃, ☃)) {
         ☃ = ☃.a(☃);
      }

      if (☃.b == 0) {
         return false;
      } else if (!☃.a(☃, ☃, ☃)) {
         return false;
      } else if (☃.a(this.a, ☃, false, ☃, null, ☃)) {
         int ☃xx = this.a(☃.i());
         alz ☃xxx = this.a.a(☃, ☃, ☃, ☃, ☃, ☃, ☃xx, ☃);
         if (☃.a(☃, ☃xxx, 3)) {
            ☃xxx = ☃.p(☃);
            if (☃xxx.c() == this.a) {
               a(☃, ☃, ☃, ☃);
               this.a.a(☃, ☃, ☃xxx, ☃, ☃);
            }

            ☃.a(☃.n() + 0.5F, ☃.o() + 0.5F, ☃.p() + 0.5F, this.a.H.b(), (this.a.H.d() + 1.0F) / 2.0F, this.a.H.e() * 0.8F);
            ☃.b--;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean a(adm var0, wn var1, cj var2, zx var3) {
      MinecraftServer ☃ = MinecraftServer.N();
      if (☃ == null) {
         return false;
      } else {
         if (☃.n() && ☃.o().b("BlockEntityTag", 10)) {
            akw ☃x = ☃.s(☃);
            if (☃x != null) {
               if (!☃.D && ☃x.F() && !☃.ap().h(☃.cd())) {
                  return false;
               }

               dn ☃xx = new dn();
               dn ☃xxx = (dn)☃xx.b();
               ☃x.b(☃xx);
               dn ☃xxxx = (dn)☃.o().a("BlockEntityTag");
               ☃xx.a(☃xxxx);
               ☃xx.a("x", ☃.n());
               ☃xx.a("y", ☃.o());
               ☃xx.a("z", ☃.p());
               if (!☃xx.equals(☃xxx)) {
                  ☃x.a(☃xx);
                  ☃x.p_();
                  return true;
               }
            }
         }

         return false;
      }
   }

   public boolean a(adm var1, cj var2, cq var3, wn var4, zx var5) {
      afh ☃ = ☃.p(☃).c();
      if (☃ == afi.aH) {
         ☃ = cq.b;
      } else if (!☃.a(☃, ☃)) {
         ☃ = ☃.a(☃);
      }

      return ☃.a(this.a, ☃, false, ☃, null, ☃);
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
      this.a.a(☃, ☃, ☃);
   }

   public afh d() {
      return this.a;
   }
}
