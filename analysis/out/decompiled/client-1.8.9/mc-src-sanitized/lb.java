import net.minecraft.server.MinecraftServer;

public class lb implements ado {
   private MinecraftServer a;
   private le b;

   public lb(MinecraftServer var1, le var2) {
      this.a = snowman;
      this.b = snowman;
   }

   @Override
   public void a(int var1, boolean var2, double var3, double var5, double var7, double var9, double var11, double var13, int... var15) {
   }

   @Override
   public void a(pk var1) {
      this.b.s().a(snowman);
   }

   @Override
   public void b(pk var1) {
      this.b.s().b(snowman);
      this.b.Z().a(snowman);
   }

   @Override
   public void a(String var1, double var2, double var4, double var6, float var8, float var9) {
      this.a.ap().a(snowman, snowman, snowman, snowman > 1.0F ? 16.0F * snowman : 16.0, this.b.t.q(), new gs(snowman, snowman, snowman, snowman, snowman, snowman));
   }

   @Override
   public void a(wn var1, String var2, double var3, double var5, double var7, float var9, float var10) {
      this.a.ap().a(snowman, snowman, snowman, snowman, snowman > 1.0F ? 16.0F * snowman : 16.0, this.b.t.q(), new gs(snowman, snowman, snowman, snowman, snowman, snowman));
   }

   @Override
   public void a(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   @Override
   public void a(cj var1) {
      this.b.t().a(snowman);
   }

   @Override
   public void b(cj var1) {
   }

   @Override
   public void a(String var1, cj var2) {
   }

   @Override
   public void a(wn var1, int var2, cj var3, int var4) {
      this.a.ap().a(snowman, snowman.n(), snowman.o(), snowman.p(), 64.0, this.b.t.q(), new gq(snowman, snowman, snowman, false));
   }

   @Override
   public void a(int var1, cj var2, int var3) {
      this.a.ap().a(new gq(snowman, snowman, snowman, true));
   }

   @Override
   public void b(int var1, cj var2, int var3) {
      for (lf snowman : this.a.ap().v()) {
         if (snowman != null && snowman.o == this.b && snowman.F() != snowman) {
            double snowmanx = snowman.n() - snowman.s;
            double snowmanxx = snowman.o() - snowman.t;
            double snowmanxxx = snowman.p() - snowman.u;
            if (snowmanx * snowmanx + snowmanxx * snowmanxx + snowmanxxx * snowmanxxx < 1024.0) {
               snowman.a.a(new fs(snowman, snowman, snowman));
            }
         }
      }
   }
}
