import net.minecraft.realms.RealmsButton;

public class awp extends avs {
   private RealmsButton o;

   public awp(RealmsButton var1, int var2, int var3, int var4, String var5) {
      super(snowman, snowman, snowman, snowman);
      this.o = snowman;
   }

   public awp(RealmsButton var1, int var2, int var3, int var4, String var5, int var6, int var7) {
      super(snowman, snowman, snowman, snowman, snowman, snowman);
      this.o = snowman;
   }

   public int c() {
      return super.k;
   }

   public boolean d() {
      return super.l;
   }

   public void b(boolean var1) {
      super.l = snowman;
   }

   public void a(String var1) {
      super.j = snowman;
   }

   @Override
   public int b() {
      return super.b();
   }

   public int e() {
      return super.i;
   }

   @Override
   public boolean c(ave var1, int var2, int var3) {
      if (super.c(snowman, snowman, snowman)) {
         this.o.clicked(snowman, snowman);
      }

      return super.c(snowman, snowman, snowman);
   }

   @Override
   public void a(int var1, int var2) {
      this.o.released(snowman, snowman);
   }

   @Override
   public void b(ave var1, int var2, int var3) {
      this.o.renderBg(snowman, snowman);
   }

   public RealmsButton f() {
      return this.o;
   }

   @Override
   public int a(boolean var1) {
      return this.o.getYImage(snowman);
   }

   public int c(boolean var1) {
      return super.a(snowman);
   }

   public int g() {
      return this.g;
   }
}
