package net.minecraft.realms;

public class Tezzelator {
   public static bfx t = bfx.a();
   public static final Tezzelator instance = new Tezzelator();

   public void end() {
      t.b();
   }

   public Tezzelator vertex(double var1, double var3, double var5) {
      t.c().b(snowman, snowman, snowman);
      return this;
   }

   public void color(float var1, float var2, float var3, float var4) {
      t.c().a(snowman, snowman, snowman, snowman);
   }

   public void tex2(short var1, short var2) {
      t.c().a((int)snowman, (int)snowman);
   }

   public void normal(float var1, float var2, float var3) {
      t.c().c(snowman, snowman, snowman);
   }

   public void begin(int var1, RealmsVertexFormat var2) {
      t.c().a(snowman, snowman.getVertexFormat());
   }

   public void endVertex() {
      t.c().d();
   }

   public void offset(double var1, double var3, double var5) {
      t.c().c(snowman, snowman, snowman);
   }

   public RealmsBufferBuilder color(int var1, int var2, int var3, int var4) {
      return new RealmsBufferBuilder(t.c().b(snowman, snowman, snowman, snowman));
   }

   public Tezzelator tex(double var1, double var3) {
      t.c().a(snowman, snowman);
      return this;
   }
}
