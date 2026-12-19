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
      this.b = ☃;
      this.h = ☃.P().u();
      this.i = ☃.P().B();
      this.b();
      this.a();
   }

   protected void a() {
      float ☃ = 0.0F;

      for (int ☃x = 0; ☃x <= 15; ☃x++) {
         float ☃xx = 1.0F - ☃x / 15.0F;
         this.f[☃x] = (1.0F - ☃xx) / (☃xx * 3.0F + 1.0F) * (1.0F - ☃) + ☃;
      }
   }

   protected void b() {
      adr ☃ = this.b.P().u();
      if (☃ == adr.c) {
         apz ☃x = apz.a(this.b.P().B());
         this.c = new aef(ady.a(☃x.a(), ady.ad), 0.5F);
      } else if (☃ == adr.g) {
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
      return this.b.c(new cj(☃, 0, ☃)) == afi.c;
   }

   public float a(long var1, float var3) {
      int ☃ = (int)(☃ % 24000L);
      float ☃x = (☃ + ☃) / 24000.0F - 0.25F;
      if (☃x < 0.0F) {
         ☃x++;
      }

      if (☃x > 1.0F) {
         ☃x--;
      }

      float var7 = 1.0F - (float)((Math.cos(☃x * Math.PI) + 1.0) / 2.0);
      return ☃x + (var7 - ☃x) / 3.0F;
   }

   public int a(long var1) {
      return (int)(☃ / 24000L % 8L + 8L) % 8;
   }

   public boolean d() {
      return true;
   }

   public float[] a(float var1, float var2) {
      float ☃ = 0.4F;
      float ☃x = ns.b(☃ * (float) Math.PI * 2.0F) - 0.0F;
      float ☃xx = -0.0F;
      if (☃x >= ☃xx - ☃ && ☃x <= ☃xx + ☃) {
         float ☃xxx = (☃x - ☃xx) / ☃ * 0.5F + 0.5F;
         float ☃xxxx = 1.0F - (1.0F - ns.a(☃xxx * (float) Math.PI)) * 0.99F;
         ☃xxxx *= ☃xxxx;
         this.j[0] = ☃xxx * 0.3F + 0.7F;
         this.j[1] = ☃xxx * ☃xxx * 0.7F + 0.2F;
         this.j[2] = ☃xxx * ☃xxx * 0.0F + 0.2F;
         this.j[3] = ☃xxxx;
         return this.j;
      } else {
         return null;
      }
   }

   public aui b(float var1, float var2) {
      float ☃ = ns.b(☃ * (float) Math.PI * 2.0F) * 2.0F + 0.5F;
      ☃ = ns.a(☃, 0.0F, 1.0F);
      float ☃x = 0.7529412F;
      float ☃xx = 0.84705883F;
      float ☃xxx = 1.0F;
      ☃x *= ☃ * 0.94F + 0.06F;
      ☃xx *= ☃ * 0.94F + 0.06F;
      ☃xxx *= ☃ * 0.91F + 0.09F;
      return new aui(☃x, ☃xx, ☃xxx);
   }

   public boolean e() {
      return true;
   }

   public static anm a(int var0) {
      if (☃ == -1) {
         return new ann();
      } else if (☃ == 0) {
         return new ano();
      } else {
         return ☃ == 1 ? new anp() : null;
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
