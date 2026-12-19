public class baw extends bbo {
   private bct[] a = new bct[12];
   private bct b;

   public baw() {
      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman] = new bct(this, 0, 16);
         this.a[snowman].a(0.0F, 0.0F, 0.0F, 2, 8, 2);
      }

      this.b = new bct(this, 0, 0);
      this.b.a(-4.0F, -4.0F, -4.0F, 8, 8, 8);
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.b.a(snowman);

      for (int snowman = 0; snowman < this.a.length; snowman++) {
         this.a[snowman].a(snowman);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      float snowman = snowman * (float) Math.PI * -0.1F;

      for (int snowmanx = 0; snowmanx < 4; snowmanx++) {
         this.a[snowmanx].d = -2.0F + ns.b((snowmanx * 2 + snowman) * 0.25F);
         this.a[snowmanx].c = ns.b(snowman) * 9.0F;
         this.a[snowmanx].e = ns.a(snowman) * 9.0F;
         snowman++;
      }

      snowman = (float) (Math.PI / 4) + snowman * (float) Math.PI * 0.03F;

      for (int snowmanx = 4; snowmanx < 8; snowmanx++) {
         this.a[snowmanx].d = 2.0F + ns.b((snowmanx * 2 + snowman) * 0.25F);
         this.a[snowmanx].c = ns.b(snowman) * 7.0F;
         this.a[snowmanx].e = ns.a(snowman) * 7.0F;
         snowman++;
      }

      snowman = 0.47123894F + snowman * (float) Math.PI * -0.05F;

      for (int snowmanx = 8; snowmanx < 12; snowmanx++) {
         this.a[snowmanx].d = 11.0F + ns.b((snowmanx * 1.5F + snowman) * 0.5F);
         this.a[snowmanx].c = ns.b(snowman) * 5.0F;
         this.a[snowmanx].e = ns.a(snowman) * 5.0F;
         snowman++;
      }

      this.b.g = snowman / (180.0F / (float)Math.PI);
      this.b.f = snowman / (180.0F / (float)Math.PI);
   }
}
