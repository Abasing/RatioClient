public class acr extends aci {
   private static final String[] E = new String[]{"all", "fire", "fall", "explosion", "projectile"};
   private static final int[] F = new int[]{1, 10, 5, 5, 3};
   private static final int[] G = new int[]{11, 8, 6, 8, 6};
   private static final int[] H = new int[]{20, 12, 10, 12, 15};
   public final int a;

   public acr(int var1, jy var2, int var3, int var4) {
      super(snowman, snowman, snowman, acj.b);
      this.a = snowman;
      if (snowman == 2) {
         this.C = acj.c;
      }
   }

   @Override
   public int a(int var1) {
      return F[this.a] + (snowman - 1) * G[this.a];
   }

   @Override
   public int b(int var1) {
      return this.a(snowman) + H[this.a];
   }

   @Override
   public int b() {
      return 4;
   }

   @Override
   public int a(int var1, ow var2) {
      if (snowman.g()) {
         return 0;
      } else {
         float snowman = (6 + snowman * snowman) / 3.0F;
         if (this.a == 0) {
            return ns.d(snowman * 0.75F);
         } else if (this.a == 1 && snowman.o()) {
            return ns.d(snowman * 1.25F);
         } else if (this.a == 2 && snowman == ow.i) {
            return ns.d(snowman * 2.5F);
         } else if (this.a == 3 && snowman.c()) {
            return ns.d(snowman * 1.5F);
         } else {
            return this.a == 4 && snowman.a() ? ns.d(snowman * 1.5F) : 0;
         }
      }
   }

   @Override
   public String a() {
      return "enchantment.protect." + E[this.a];
   }

   @Override
   public boolean a(aci var1) {
      if (snowman instanceof acr) {
         acr snowman = (acr)snowman;
         return snowman.a == this.a ? false : this.a == 2 || snowman.a == 2;
      } else {
         return super.a(snowman);
      }
   }

   public static int a(pk var0, int var1) {
      int snowman = ack.a(aci.d.B, snowman.as());
      if (snowman > 0) {
         snowman -= ns.d(snowman * (snowman * 0.15F));
      }

      return snowman;
   }

   public static double a(pk var0, double var1) {
      int snowman = ack.a(aci.f.B, snowman.as());
      if (snowman > 0) {
         snowman -= ns.c(snowman * (snowman * 0.15F));
      }

      return snowman;
   }
}
