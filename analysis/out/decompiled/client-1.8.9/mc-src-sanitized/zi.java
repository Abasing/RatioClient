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
      return this.h(snowman).c() > 0 ? aaj.b : super.g(snowman);
   }

   public du h(zx var1) {
      dn snowman = snowman.o();
      return snowman != null && snowman.b("StoredEnchantments", 9) ? (du)snowman.a("StoredEnchantments") : new du();
   }

   @Override
   public void a(zx var1, wn var2, List<String> var3, boolean var4) {
      super.a(snowman, snowman, snowman, snowman);
      du snowman = this.h(snowman);
      if (snowman != null) {
         for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
            int snowmanxx = snowman.b(snowmanx).e("id");
            int snowmanxxx = snowman.b(snowmanx).e("lvl");
            if (aci.c(snowmanxx) != null) {
               snowman.add(aci.c(snowmanxx).d(snowmanxxx));
            }
         }
      }
   }

   public void a(zx var1, acl var2) {
      du snowman = this.h(snowman);
      boolean snowmanx = true;

      for (int snowmanxx = 0; snowmanxx < snowman.c(); snowmanxx++) {
         dn snowmanxxx = snowman.b(snowmanxx);
         if (snowmanxxx.e("id") == snowman.b.B) {
            if (snowmanxxx.e("lvl") < snowman.c) {
               snowmanxxx.a("lvl", (short)snowman.c);
            }

            snowmanx = false;
            break;
         }
      }

      if (snowmanx) {
         dn snowmanxxx = new dn();
         snowmanxxx.a("id", (short)snowman.b.B);
         snowmanxxx.a("lvl", (short)snowman.c);
         snowman.a(snowmanxxx);
      }

      if (!snowman.n()) {
         snowman.d(new dn());
      }

      snowman.o().a("StoredEnchantments", snowman);
   }

   public zx a(acl var1) {
      zx snowman = new zx(this);
      this.a(snowman, snowman);
      return snowman;
   }

   public void a(aci var1, List<zx> var2) {
      for (int snowman = snowman.e(); snowman <= snowman.b(); snowman++) {
         snowman.add(this.a(new acl(snowman, snowman)));
      }
   }

   public ob b(Random var1) {
      return this.a(snowman, 1, 1, 1);
   }

   public ob a(Random var1, int var2, int var3, int var4) {
      zx snowman = new zx(zy.aL, 1, 0);
      ack.a(snowman, snowman, 30);
      return new ob(snowman, snowman, snowman, snowman);
   }
}
