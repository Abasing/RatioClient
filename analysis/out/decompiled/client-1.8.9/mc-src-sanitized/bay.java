public class bay extends bbo {
   public bct a = new bct(this).a(0, 0).a(-6.0F, -5.0F, 0.0F, 6, 10, 0);
   public bct b = new bct(this).a(16, 0).a(0.0F, -5.0F, 0.0F, 6, 10, 0);
   public bct c;
   public bct d;
   public bct e;
   public bct f;
   public bct g = new bct(this).a(12, 0).a(-1.0F, -5.0F, 0.0F, 2, 10, 0);

   public bay() {
      this.c = new bct(this).a(0, 10).a(0.0F, -4.0F, -0.99F, 5, 8, 1);
      this.d = new bct(this).a(12, 10).a(0.0F, -4.0F, -0.01F, 5, 8, 1);
      this.e = new bct(this).a(24, 10).a(0.0F, -4.0F, 0.0F, 5, 8, 0);
      this.f = new bct(this).a(24, 10).a(0.0F, -4.0F, 0.0F, 5, 8, 0);
      this.a.a(0.0F, 0.0F, -1.0F);
      this.b.a(0.0F, 0.0F, 1.0F);
      this.g.g = (float) (Math.PI / 2);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a.a(snowman);
      this.b.a(snowman);
      this.g.a(snowman);
      this.c.a(snowman);
      this.d.a(snowman);
      this.e.a(snowman);
      this.f.a(snowman);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      float snowman = (ns.a(snowman * 0.02F) * 0.1F + 1.25F) * snowman;
      this.a.g = (float) Math.PI + snowman;
      this.b.g = -snowman;
      this.c.g = snowman;
      this.d.g = -snowman;
      this.e.g = snowman - snowman * 2.0F * snowman;
      this.f.g = snowman - snowman * 2.0F * snowman;
      this.c.c = ns.a(snowman);
      this.d.c = ns.a(snowman);
      this.e.c = ns.a(snowman);
      this.f.c = ns.a(snowman);
   }
}
