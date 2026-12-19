public class acr extends aci {
   private static final String[] E = new String[]{"all", "fire", "fall", "explosion", "projectile"};
   private static final int[] F = new int[]{1, 10, 5, 5, 3};
   private static final int[] G = new int[]{11, 8, 6, 8, 6};
   private static final int[] H = new int[]{20, 12, 10, 12, 15};
   public final int a;

   public acr(int var1, jy var2, int var3, int var4) {
      super(☃, ☃, ☃, acj.b);
      this.a = ☃;
      if (☃ == 2) {
         this.C = acj.c;
      }
   }

   @Override
   public int a(int var1) {
      return F[this.a] + (☃ - 1) * G[this.a];
   }

   @Override
   public int b(int var1) {
      return this.a(☃) + H[this.a];
   }

   @Override
   public int b() {
      return 4;
   }

   @Override
   public int a(int var1, ow var2) {
      if (☃.g()) {
         return 0;
      } else {
         float ☃ = (6 + ☃ * ☃) / 3.0F;
         if (this.a == 0) {
            return ns.d(☃ * 0.75F);
         } else if (this.a == 1 && ☃.o()) {
            return ns.d(☃ * 1.25F);
         } else if (this.a == 2 && ☃ == ow.i) {
            return ns.d(☃ * 2.5F);
         } else if (this.a == 3 && ☃.c()) {
            return ns.d(☃ * 1.5F);
         } else {
            return this.a == 4 && ☃.a() ? ns.d(☃ * 1.5F) : 0;
         }
      }
   }

   @Override
   public String a() {
      return "enchantment.protect." + E[this.a];
   }

   @Override
   public boolean a(aci var1) {
      if (☃ instanceof acr) {
         acr ☃ = (acr)☃;
         return ☃.a == this.a ? false : this.a == 2 || ☃.a == 2;
      } else {
         return super.a(☃);
      }
   }

   public static int a(pk var0, int var1) {
      int ☃ = ack.a(aci.d.B, ☃.as());
      if (☃ > 0) {
         ☃ -= ns.d(☃ * (☃ * 0.15F));
      }

      return ☃;
   }

   public static double a(pk var0, double var1) {
      int ☃ = ack.a(aci.f.B, ☃.as());
      if (☃ > 0) {
         ☃ -= ns.c(☃ * (☃ * 0.15F));
      }

      return ☃;
   }
}
