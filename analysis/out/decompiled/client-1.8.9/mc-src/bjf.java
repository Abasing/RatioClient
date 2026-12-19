import java.util.Random;

public class bjf extends biv<uz> {
   private final bjh a;
   private Random e = new Random();

   public bjf(biu var1, bjh var2) {
      super(☃);
      this.a = ☃;
      this.c = 0.15F;
      this.d = 0.75F;
   }

   private int a(uz var1, double var2, double var4, double var6, float var8, boq var9) {
      zx ☃ = ☃.l();
      zw ☃x = ☃.b();
      if (☃x == null) {
         return 0;
      } else {
         boolean ☃xx = ☃.c();
         int ☃xxx = this.a(☃);
         float ☃xxxx = 0.25F;
         float ☃xxxxx = ns.a((☃.o() + ☃) / 10.0F + ☃.a) * 0.1F + 0.1F;
         float ☃xxxxxx = ☃.f().b(bgr.b.f).d.y;
         bfl.b((float)☃, (float)☃ + ☃xxxxx + 0.25F * ☃xxxxxx, (float)☃);
         if (☃xx || this.b.g != null) {
            float ☃xxxxxxx = ((☃.o() + ☃) / 20.0F + ☃.a) * (180.0F / (float)Math.PI);
            bfl.b(☃xxxxxxx, 0.0F, 1.0F, 0.0F);
         }

         if (!☃xx) {
            float ☃xxxxxxx = -0.0F * (☃xxx - 1) * 0.5F;
            float ☃xxxxxxxx = -0.0F * (☃xxx - 1) * 0.5F;
            float ☃xxxxxxxxx = -0.046875F * (☃xxx - 1) * 0.5F;
            bfl.b(☃xxxxxxx, ☃xxxxxxxx, ☃xxxxxxxxx);
         }

         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         return ☃xxx;
      }
   }

   private int a(zx var1) {
      int ☃ = 1;
      if (☃.b > 48) {
         ☃ = 5;
      } else if (☃.b > 32) {
         ☃ = 4;
      } else if (☃.b > 16) {
         ☃ = 3;
      } else if (☃.b > 1) {
         ☃ = 2;
      }

      return ☃;
   }

   public void a(uz var1, double var2, double var4, double var6, float var8, float var9) {
      zx ☃ = ☃.l();
      this.e.setSeed(187L);
      boolean ☃x = false;
      if (this.c(☃)) {
         this.b.a.b(this.a(☃)).b(false, false);
         ☃x = true;
      }

      bfl.B();
      bfl.a(516, 0.1F);
      bfl.l();
      bfl.a(770, 771, 1, 0);
      bfl.E();
      boq ☃xx = this.a.a().a(☃);
      int ☃xxx = this.a(☃, ☃, ☃, ☃, ☃, ☃xx);

      for (int ☃xxxx = 0; ☃xxxx < ☃xxx; ☃xxxx++) {
         if (☃xx.c()) {
            bfl.E();
            if (☃xxxx > 0) {
               float ☃xxxxx = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
               float ☃xxxxxx = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
               float ☃xxxxxxx = (this.e.nextFloat() * 2.0F - 1.0F) * 0.15F;
               bfl.b(☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
            }

            bfl.a(0.5F, 0.5F, 0.5F);
            ☃xx.f().a(bgr.b.f);
            this.a.a(☃, ☃xx);
            bfl.F();
         } else {
            bfl.E();
            ☃xx.f().a(bgr.b.f);
            this.a.a(☃, ☃xx);
            bfl.F();
            float ☃xxxxx = ☃xx.f().o.d.x;
            float ☃xxxxxx = ☃xx.f().o.d.y;
            float ☃xxxxxxx = ☃xx.f().o.d.z;
            bfl.b(0.0F * ☃xxxxx, 0.0F * ☃xxxxxx, 0.046875F * ☃xxxxxxx);
         }
      }

      bfl.F();
      bfl.C();
      bfl.k();
      this.c(☃);
      if (☃x) {
         this.b.a.b(this.a(☃)).a();
      }

      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(uz var1) {
      return bmh.g;
   }
}
