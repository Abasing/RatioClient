import java.util.List;
import java.util.Random;

public class zi extends zw {
   @Override
   public boolean f(zx var1) {
      return true;
   }

   @Override
   public boolean f_(zx var1) {
      return false;
   }

   @Override
   public aaj g(zx var1) {
      return this.h(☃).c() > 0 ? aaj.b : super.g(☃);
   }

   public du h(zx var1) {
      dn ☃ = ☃.o();
      return ☃ != null && ☃.b("StoredEnchantments", 9) ? (du)☃.a("StoredEnchantments") : new du();
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      super.a(☃, ☃, ☃, ☃);
      du ☃ = this.h(☃);
      if (☃ != null) {
         for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
            int ☃xx = ☃.b(☃x).e("id");
            int ☃xxx = ☃.b(☃x).e("lvl");
            if (aci.c(☃xx) != null) {
               ☃.add(aci.c(☃xx).d(☃xxx));
            }
         }
      }
   }

   public void a(zx var1, acl var2) {
      du ☃ = this.h(☃);
      boolean ☃x = true;

      for (int ☃xx = 0; ☃xx < ☃.c(); ☃xx++) {
         dn ☃xxx = ☃.b(☃xx);
         if (☃xxx.e("id") == ☃.b.B) {
            if (☃xxx.e("lvl") < ☃.c) {
               ☃xxx.a("lvl", (short)☃.c);
            }

            ☃x = false;
            break;
         }
      }

      if (☃x) {
         dn ☃xxx = new dn();
         ☃xxx.a("id", (short)☃.b.B);
         ☃xxx.a("lvl", (short)☃.c);
         ☃.a(☃xxx);
      }

      if (!☃.n()) {
         ☃.d(new dn());
      }

      ☃.o().a("StoredEnchantments", ☃);
   }

   public zx a(acl var1) {
      zx ☃ = new zx(this);
      this.a(☃, ☃);
      return ☃;
   }

   public void a(aci var1, List<zx> var2) {
      for (int ☃ = ☃.e(); ☃ <= ☃.b(); ☃++) {
         ☃.add(this.a(new acl(☃, ☃)));
      }
   }

   public ob b(Random var1) {
      return this.a(☃, 1, 1, 1);
   }

   public ob a(Random var1, int var2, int var3, int var4) {
      zx ☃ = new zx(zy.aL, 1, 0);
      ack.a(☃, ☃, 30);
      return new ob(☃, ☃, ☃, ☃);
   }
}
