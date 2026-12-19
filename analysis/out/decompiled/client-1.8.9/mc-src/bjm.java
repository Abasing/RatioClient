public class bjm<T extends va> extends biv<T> {
   private static final jy e = new jy("textures/entity/minecart.png");
   protected bbo a = new bbn();

   public bjm(biu var1) {
      super(☃);
      this.c = 0.5F;
   }

   public void a(T var1, double var2, double var4, double var6, float var8, float var9) {
      bfl.E();
      this.c(☃);
      long ☃ = ☃.F() * 493286711L;
      ☃ = ☃ * ☃ * 4392167121L + ☃ * 98761L;
      float ☃x = (((float)(☃ >> 16 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      float ☃xx = (((float)(☃ >> 20 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      float ☃xxx = (((float)(☃ >> 24 & 7L) + 0.5F) / 8.0F - 0.5F) * 0.004F;
      bfl.b(☃x, ☃xx, ☃xxx);
      double ☃xxxx = ☃.P + (☃.s - ☃.P) * ☃;
      double ☃xxxxx = ☃.Q + (☃.t - ☃.Q) * ☃;
      double ☃xxxxxx = ☃.R + (☃.u - ☃.R) * ☃;
      double ☃xxxxxxx = 0.3F;
      aui ☃xxxxxxxx = ☃.k(☃xxxx, ☃xxxxx, ☃xxxxxx);
      float ☃xxxxxxxxx = ☃.B + (☃.z - ☃.B) * ☃;
      if (☃xxxxxxxx != null) {
         aui ☃xxxxxxxxxx = ☃.a(☃xxxx, ☃xxxxx, ☃xxxxxx, ☃xxxxxxx);
         aui ☃xxxxxxxxxxx = ☃.a(☃xxxx, ☃xxxxx, ☃xxxxxx, -☃xxxxxxx);
         if (☃xxxxxxxxxx == null) {
            ☃xxxxxxxxxx = ☃xxxxxxxx;
         }

         if (☃xxxxxxxxxxx == null) {
            ☃xxxxxxxxxxx = ☃xxxxxxxx;
         }

         ☃ += ☃xxxxxxxx.a - ☃xxxx;
         ☃ += (☃xxxxxxxxxx.b + ☃xxxxxxxxxxx.b) / 2.0 - ☃xxxxx;
         ☃ += ☃xxxxxxxx.c - ☃xxxxxx;
         aui ☃xxxxxxxxxxxx = ☃xxxxxxxxxxx.b(-☃xxxxxxxxxx.a, -☃xxxxxxxxxx.b, -☃xxxxxxxxxx.c);
         if (☃xxxxxxxxxxxx.b() != 0.0) {
            ☃xxxxxxxxxxxx = ☃xxxxxxxxxxxx.a();
            ☃ = (float)(Math.atan2(☃xxxxxxxxxxxx.c, ☃xxxxxxxxxxxx.a) * 180.0 / Math.PI);
            ☃xxxxxxxxx = (float)(Math.atan(☃xxxxxxxxxxxx.b) * 73.0);
         }
      }

      bfl.b((float)☃, (float)☃ + 0.375F, (float)☃);
      bfl.b(180.0F - ☃, 0.0F, 1.0F, 0.0F);
      bfl.b(-☃xxxxxxxxx, 0.0F, 0.0F, 1.0F);
      float ☃xxxxxxxxxxxx = ☃.q() - ☃;
      float ☃xxxxxxxxxxxxx = ☃.p() - ☃;
      if (☃xxxxxxxxxxxxx < 0.0F) {
         ☃xxxxxxxxxxxxx = 0.0F;
      }

      if (☃xxxxxxxxxxxx > 0.0F) {
         bfl.b(ns.a(☃xxxxxxxxxxxx) * ☃xxxxxxxxxxxx * ☃xxxxxxxxxxxxx / 10.0F * ☃.r(), 1.0F, 0.0F, 0.0F);
      }

      int ☃xxxxxxxxxxxxxx = ☃.v();
      alz ☃xxxxxxxxxxxxxxx = ☃.t();
      if (☃xxxxxxxxxxxxxxx.c().b() != -1) {
         bfl.E();
         this.a(bmh.g);
         float ☃xxxxxxxxxxxxxxxx = 0.75F;
         bfl.a(☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx, ☃xxxxxxxxxxxxxxxx);
         bfl.b(-0.5F, (☃xxxxxxxxxxxxxx - 8) / 16.0F, 0.5F);
         this.a(☃, ☃, ☃xxxxxxxxxxxxxxx);
         bfl.F();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.c(☃);
      }

      bfl.a(-1.0F, -1.0F, 1.0F);
      this.a.a(☃, 0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F);
      bfl.F();
      super.a(☃, ☃, ☃, ☃, ☃, ☃);
   }

   protected jy a(T var1) {
      return e;
   }

   protected void a(T var1, float var2, alz var3) {
      bfl.E();
      ave.A().ae().a(☃, ☃.c(☃));
      bfl.F();
   }
}
