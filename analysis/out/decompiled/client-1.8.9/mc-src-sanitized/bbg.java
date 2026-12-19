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

      for (int snowman = 0; snowman < this.c.length; snowman++) {
         this.c[snowman] = new bct(this, 0, 0);
         this.c[snowman].a(-1.0F, -4.5F, -1.0F, 2, 9, 2);
         this.a.a(this.c[snowman]);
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
      this.a(snowman, snowman, snowman, snowman, snowman, snowman, snowman);
      this.a.a(snowman);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, pk var7) {
      vt snowman = (vt)snowman;
      float snowmanx = snowman - snowman.W;
      this.a.g = snowman / (180.0F / (float)Math.PI);
      this.a.f = snowman / (180.0F / (float)Math.PI);
      float[] snowmanxx = new float[]{1.75F, 0.25F, 0.0F, 0.0F, 0.5F, 0.5F, 0.5F, 0.5F, 1.25F, 0.75F, 0.0F, 0.0F};
      float[] snowmanxxx = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.25F, 1.75F, 1.25F, 0.75F, 0.0F, 0.0F, 0.0F, 0.0F};
      float[] snowmanxxxx = new float[]{0.0F, 0.0F, 0.25F, 1.75F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.75F, 1.25F};
      float[] snowmanxxxxx = new float[]{0.0F, 0.0F, 8.0F, -8.0F, -8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F, 8.0F, -8.0F};
      float[] snowmanxxxxxx = new float[]{-8.0F, -8.0F, -8.0F, -8.0F, 0.0F, 0.0F, 0.0F, 0.0F, 8.0F, 8.0F, 8.0F, 8.0F};
      float[] snowmanxxxxxxx = new float[]{8.0F, -8.0F, 0.0F, 0.0F, -8.0F, -8.0F, 8.0F, 8.0F, 8.0F, -8.0F, 0.0F, 0.0F};
      float snowmanxxxxxxxx = (1.0F - snowman.p(snowmanx)) * 0.55F;

      for (int snowmanxxxxxxxxx = 0; snowmanxxxxxxxxx < 12; snowmanxxxxxxxxx++) {
         this.c[snowmanxxxxxxxxx].f = (float) Math.PI * snowmanxx[snowmanxxxxxxxxx];
         this.c[snowmanxxxxxxxxx].g = (float) Math.PI * snowmanxxx[snowmanxxxxxxxxx];
         this.c[snowmanxxxxxxxxx].h = (float) Math.PI * snowmanxxxx[snowmanxxxxxxxxx];
         this.c[snowmanxxxxxxxxx].c = snowmanxxxxx[snowmanxxxxxxxxx] * (1.0F + ns.b(snowman * 1.5F + snowmanxxxxxxxxx) * 0.01F - snowmanxxxxxxxx);
         this.c[snowmanxxxxxxxxx].d = 16.0F + snowmanxxxxxx[snowmanxxxxxxxxx] * (1.0F + ns.b(snowman * 1.5F + snowmanxxxxxxxxx) * 0.01F - snowmanxxxxxxxx);
         this.c[snowmanxxxxxxxxx].e = snowmanxxxxxxx[snowmanxxxxxxxxx] * (1.0F + ns.b(snowman * 1.5F + snowmanxxxxxxxxx) * 0.01F - snowmanxxxxxxxx);
      }

      this.b.e = -8.25F;
      pk snowmanxxxxxxxxx = ave.A().ac();
      if (snowman.cp()) {
         snowmanxxxxxxxxx = snowman.cq();
      }

      if (snowmanxxxxxxxxx != null) {
         aui snowmanxxxxxxxxxx = snowmanxxxxxxxxx.e(0.0F);
         aui snowmanxxxxxxxxxxx = snowman.e(0.0F);
         double snowmanxxxxxxxxxxxx = snowmanxxxxxxxxxx.b - snowmanxxxxxxxxxxx.b;
         if (snowmanxxxxxxxxxxxx > 0.0) {
            this.b.d = 0.0F;
         } else {
            this.b.d = 1.0F;
         }

         aui snowmanxxxxxxxxxxxxx = snowman.d(0.0F);
         snowmanxxxxxxxxxxxxx = new aui(snowmanxxxxxxxxxxxxx.a, 0.0, snowmanxxxxxxxxxxxxx.c);
         aui snowmanxxxxxxxxxxxxxx = new aui(snowmanxxxxxxxxxxx.a - snowmanxxxxxxxxxx.a, 0.0, snowmanxxxxxxxxxxx.c - snowmanxxxxxxxxxx.c).a().b((float) (Math.PI / 2));
         double snowmanxxxxxxxxxxxxxxx = snowmanxxxxxxxxxxxxx.b(snowmanxxxxxxxxxxxxxx);
         this.b.c = ns.c((float)Math.abs(snowmanxxxxxxxxxxxxxxx)) * 2.0F * (float)Math.signum(snowmanxxxxxxxxxxxxxxx);
      }

      this.b.j = true;
      float snowmanxxxxxxxxxx = snowman.a(snowmanx);
      this.d[0].g = ns.a(snowmanxxxxxxxxxx) * (float) Math.PI * 0.05F;
      this.d[1].g = ns.a(snowmanxxxxxxxxxx) * (float) Math.PI * 0.1F;
      this.d[1].c = -1.5F;
      this.d[1].d = 0.5F;
      this.d[1].e = 14.0F;
      this.d[2].g = ns.a(snowmanxxxxxxxxxx) * (float) Math.PI * 0.15F;
      this.d[2].c = 0.5F;
      this.d[2].d = 0.5F;
      this.d[2].e = 6.0F;
   }
}
