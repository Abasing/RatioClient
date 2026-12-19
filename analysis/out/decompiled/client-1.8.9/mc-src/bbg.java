public class bbg extends bbo {
   private bct a;
   private bct b;
   private bct[] c;
   private bct[] d;

   public bbg() {
      this.t = 64;
      this.u = 64;
      this.c = new bct[12];
      this.a = new bct(this);
      this.a.a(0, 0).a(-6.0F, 10.0F, -8.0F, 12, 12, 16);
      this.a.a(0, 28).a(-8.0F, 10.0F, -6.0F, 2, 12, 12);
      this.a.a(0, 28).a(6.0F, 10.0F, -6.0F, 2, 12, 12, true);
      this.a.a(16, 40).a(-6.0F, 8.0F, -6.0F, 12, 2, 12);
      this.a.a(16, 40).a(-6.0F, 22.0F, -6.0F, 12, 2, 12);

      for (int ☃ = 0; ☃ < this.c.length; ☃++) {
         this.c[☃] = new bct(this, 0, 0);
         this.c[☃].a(-1.0F, -4.5F, -1.0F, 2, 9, 2);
         this.a.a(this.c[☃]);
      }

      this.b = new bct(this, 8, 0);
      this.b.a(-1.0F, 15.0F, 0.0F, 2, 2, 1);
      this.a.a(this.b);
      this.d = new bct[3];
      this.d[0] = new bct(this, 40, 0);
      this.d[0].a(-2.0F, 14.0F, 7.0F, 4, 4, 8);
      this.d[1] = new bct(this, 0, 54);
      this.d[1].a(0.0F, 14.0F, 0.0F, 3, 3, 7);
      this.d[2] = new bct(this);
      this.d[2].a(41, 32).a(0.0F, 14.0F, 0.0F, 2, 2, 6);
      this.d[2].a(25, 19).a(1.0F, 10.5F, 3.0F, 1, 9, 9);
      this.a.a(this.d[0]);
      this.d[0].a(this.d[1]);
      this.d[1].a(this.d[2]);
   }

   public int a() {
      return 54;
   }

   @Override
   public void a(pk var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.a(☃, ☃, ☃, ☃, ☃, ☃, ☃);
      this.a.a(☃);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      vt ☃ = (vt)☃;
      float ☃x = ☃ - ☃.W;
      this.a.g = ☃ / (180.0F / (float)Math.PI);
      this.a.f = ☃ / (180.0F / (float)Math.PI);
      float[] ☃xx = new float[]{1.75F, 0.25F, 0.0F, 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.25F, 0.75F, 0.0F, 0.0F};
      float[] ☃xxx = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.25F, 1.75F, 1.25F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F};
      float[] ☃xxxx = new float[]{0.0F, 0.0F, 0.25F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F, 1.25F};
      float[] ☃xxxxx = new float[]{0.0F, 0.0F, 8.0F, -8.0F, -8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F, 8.0F, -8.0F};
      float[] ☃xxxxxx = new float[]{-8.0F, -8.0F, -8.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 8.0F, 8.0F, 8.0F, 8.0F};
      float[] ☃xxxxxxx = new float[]{8.0F, -8.0F, 0.0F, 0.0F, -8.0F, -8.0F, 8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F};
      float ☃xxxxxxxx = (1.0F - ☃.p(☃x)) * 0.55F;

      for (int ☃xxxxxxxxx = 0; ☃xxxxxxxxx < 12; ☃xxxxxxxxx++) {
         this.c[☃xxxxxxxxx].f = (float) Math.PI * ☃xx[☃xxxxxxxxx];
         this.c[☃xxxxxxxxx].g = (float) Math.PI * ☃xxx[☃xxxxxxxxx];
         this.c[☃xxxxxxxxx].h = (float) Math.PI * ☃xxxx[☃xxxxxxxxx];
         this.c[☃xxxxxxxxx].c = ☃xxxxx[☃xxxxxxxxx] * (1.0F + ns.b(☃ * 1.5F + ☃xxxxxxxxx) * 0.01F - ☃xxxxxxxx);
         this.c[☃xxxxxxxxx].d = 16.0F + ☃xxxxxx[☃xxxxxxxxx] * (1.0F + ns.b(☃ * 1.5F + ☃xxxxxxxxx) * 0.01F - ☃xxxxxxxx);
         this.c[☃xxxxxxxxx].e = ☃xxxxxxx[☃xxxxxxxxx] * (1.0F + ns.b(☃ * 1.5F + ☃xxxxxxxxx) * 0.01F - ☃xxxxxxxx);
      }

      this.b.e = -8.25F;
      pk ☃xxxxxxxxx = ave.A().ac();
      if (☃.cp()) {
         ☃xxxxxxxxx = ☃.cq();
      }

      if (☃xxxxxxxxx != null) {
         aui ☃xxxxxxxxxx = ☃xxxxxxxxx.e(0.0F);
         aui ☃xxxxxxxxxxx = ☃.e(0.0F);
         double ☃xxxxxxxxxxxx = ☃xxxxxxxxxx.b - ☃xxxxxxxxxxx.b;
         if (☃xxxxxxxxxxxx > 0.0) {
            this.b.d = 0.0F;
         } else {
            this.b.d = 1.0F;
         }

         aui ☃xxxxxxxxxxxxx = ☃.d(0.0F);
         ☃xxxxxxxxxxxxx = new aui(☃xxxxxxxxxxxxx.a, 0.0, ☃xxxxxxxxxxxxx.c);
         aui ☃xxxxxxxxxxxxxx = new aui(☃xxxxxxxxxxx.a - ☃xxxxxxxxxx.a, 0.0, ☃xxxxxxxxxxx.c - ☃xxxxxxxxxx.c).a().b((float) (Math.PI / 2));
         double ☃xxxxxxxxxxxxxxx = ☃xxxxxxxxxxxxx.b(☃xxxxxxxxxxxxxx);
         this.b.c = ns.c((float)Math.abs(☃xxxxxxxxxxxxxxx)) * 2.0F * (float)Math.signum(☃xxxxxxxxxxxxxxx);
      }

      this.b.j = true;
      float ☃xxxxxxxxxx = ☃.a(☃x);
      this.d[0].g = ns.a(☃xxxxxxxxxx) * (float) Math.PI * 0.05F;
      this.d[1].g = ns.a(☃xxxxxxxxxx) * (float) Math.PI * 0.1F;
      this.d[1].c = -1.5F;
      this.d[1].d = 0.5F;
      this.d[1].e = 14.0F;
      this.d[2].g = ns.a(☃xxxxxxxxxx) * (float) Math.PI * 0.15F;
      this.d[2].c = 0.5F;
      this.d[2].d = 0.5F;
      this.d[2].e = 6.0F;
   }
}
