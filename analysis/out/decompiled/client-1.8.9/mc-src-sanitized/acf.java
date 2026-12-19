public class acf extends aci {
   private static final String[] E = new String[]{"all", "undead", "arthropods"};
   private static final int[] F = new int[]{1, 5, 5};
   private static final int[] G = new int[]{11, 8, 8};
   private static final int[] H = new int[]{20, 20, 20};
   public final int a;

   public acf(int var1, jy var2, int var3, int var4) {
      super(snowman, snowman, snowman, acj.g);
      this.a = snowman;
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
      return 5;
   }

   @Override
   public float a(int var1, pw var2) {
      if (this.a == 0) {
         return snowman * 1.25F;
      } else if (this.a == 1 && snowman == pw.b) {
         return snowman * 2.5F;
      } else {
         return this.a == 2 && snowman == pw.c ? snowman * 2.5F : 0.0F;
      }
   }

   @Override
   public String a() {
      return "enchantment.damage." + E[this.a];
   }

   @Override
   public boolean a(aci var1) {
      return !(snowman instanceof acf);
   }

   @Override
   public boolean a(zx var1) {
      return snowman.b() instanceof yl ? true : super.a(snowman);
   }

   @Override
   public void a(pr var1, pk var2, int var3) {
      if (snowman instanceof pr) {
         pr snowman = (pr)snowman;
         if (this.a == 2 && snowman.bz() == pw.c) {
            int snowmanx = 20 + snowman.bc().nextInt(10 * snowman);
            snowman.c(new pf(pe.d.H, snowmanx, 3));
         }
      }
   }
}
