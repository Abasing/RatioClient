public abstract class anm {
   public static final float[] a = new float[]{1.0F, 0.75F, 0.5F, 0.25F, 0.0F, 0.25F, 0.5F, 0.75F};
   protected adm b;
   private adr h;
   private String i;
   protected aec c;
   protected boolean d;
   protected boolean e;
   protected final float[] f = new float[16];
   protected int g;
   private final float[] j = new float[4];

   public final void a(adm var1) {
      this.b = snowman;
      this.h = snowman.P().u();
      this.i = snowman.P().B();
      this.b();
      this.a();
   }

   protected void a() {
      float snowman = 0.0F;

      for (int snowmanx = 0; snowmanx <= 15; snowmanx++) {
         float snowmanxx = 1.0F - snowmanx / 15.0F;
         this.f[snowmanx] = (1.0F - snowmanxx) / (snowmanxx * 3.0F + 1.0F) * (1.0F - snowman) + snowman;
      }
   }

   protected void b() {
      adr snowman = this.b.P().u();
      if (snowman == adr.c) {
         apz snowmanx = apz.a(this.b.P().B());
         this.c = new aef(ady.a(snowmanx.a(), ady.ad), 0.5F);
      } else if (snowman == adr.g) {
         this.c = new aef(ady.q, 0.0F);
      } else {
         this.c = new aec(this.b);
      }
   }

   public amv c() {
      if (this.h == adr.c) {
         return new anv(this.b, this.b.J(), this.b.P().s(), this.i);
      } else if (this.h == adr.g) {
         return new anu(this.b);
      } else {
         return this.h == adr.f ? new aoa(this.b, this.b.J(), this.b.P().s(), this.i) : new aoa(this.b, this.b.J(), this.b.P().s(), this.i);
      }
   }

   public boolean a(int var1, int var2) {
      return this.b.c(new cj(snowman, 0, snowman)) == afi.c;
   }

   public float a(long var1, float var3) {
      int snowman = (int)(snowman % 24000L);
      float snowmanx = (snowman + snowman) / 24000.0F - 0.25F;
      if (snowmanx < 0.0F) {
         snowmanx++;
      }

      if (snowmanx > 1.0F) {
         snowmanx--;
      }

      float var7 = 1.0F - (float)((Math.cos(snowmanx * Math.PI) + 1.0) / 2.0);
      return snowmanx + (var7 - snowmanx) / 3.0F;
   }

   public int a(long var1) {
      return (int)(snowman / 24000L % 8L + 8L) % 8;
   }

   public boolean d() {
      return true;
   }

   public float[] a(float var1, float var2) {
      float snowman = 0.4F;
      float snowmanx = ns.b(snowman * (float) Math.PI * 2.0F) - 0.0F;
      float snowmanxx = -0.0F;
      if (snowmanx >= snowmanxx - snowman && snowmanx <= snowmanxx + snowman) {
         float snowmanxxx = (snowmanx - snowmanxx) / snowman * 0.5F + 0.5F;
         float snowmanxxxx = 1.0F - (1.0F - ns.a(snowmanxxx * (float) Math.PI)) * 0.99F;
         snowmanxxxx *= snowmanxxxx;
         this.j[0] = snowmanxxx * 0.3F + 0.7F;
         this.j[1] = snowmanxxx * snowmanxxx * 0.7F + 0.2F;
         this.j[2] = snowmanxxx * snowmanxxx * 0.0F + 0.2F;
         this.j[3] = snowmanxxxx;
         return this.j;
      } else {
         return null;
      }
   }

   public aui b(float var1, float var2) {
      float snowman = ns.b(snowman * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      snowman = ns.a(snowman, 0.0F, 1.0F);
      float snowmanx = 0.7529412F;
      float snowmanxx = 0.84705883F;
      float snowmanxxx = 1.0F;
      snowmanx *= snowman * 0.94F + 0.06F;
      snowmanxx *= snowman * 0.94F + 0.06F;
      snowmanxxx *= snowman * 0.91F + 0.09F;
      return new aui(snowmanx, snowmanxx, snowmanxxx);
   }

   public boolean e() {
      return true;
   }

   public static anm a(int var0) {
      if (snowman == -1) {
         return new ann();
      } else if (snowman == 0) {
         return new ano();
      } else {
         return snowman == 1 ? new anp() : null;
      }
   }

   public float f() {
      return 128.0F;
   }

   public boolean g() {
      return true;
   }

   public cj h() {
      return null;
   }

   public int i() {
      return this.h == adr.c ? 4 : this.b.F() + 1;
   }

   public double j() {
      return this.h == adr.c ? 1.0 : 0.03125;
   }

   public boolean b(int var1, int var2) {
      return false;
   }

   public abstract String k();

   public abstract String l();

   public aec m() {
      return this.c;
   }

   public boolean n() {
      return this.d;
   }

   public boolean o() {
      return this.e;
   }

   public float[] p() {
      return this.f;
   }

   public int q() {
      return this.g;
   }

   public ams r() {
      return new ams();
   }
}
