public class xg {
   private int a = 20;
   private float b;
   private float c;
   private int d;
   private int e = 20;

   public xg() {
      this.b = 5.0F;
   }

   public void a(int var1, float var2) {
      this.a = Math.min(snowman + this.a, 20);
      this.b = Math.min(this.b + snowman * snowman * 2.0F, (float)this.a);
   }

   public void a(zs var1, zx var2) {
      this.a(snowman.h(snowman), snowman.i(snowman));
   }

   public void a(wn var1) {
      oj snowman = snowman.o.aa();
      this.e = this.a;
      if (this.c > 4.0F) {
         this.c -= 4.0F;
         if (this.b > 0.0F) {
            this.b = Math.max(this.b - 1.0F, 0.0F);
         } else if (snowman != oj.a) {
            this.a = Math.max(this.a - 1, 0);
         }
      }

      if (snowman.o.Q().b("naturalRegeneration") && this.a >= 18 && snowman.cm()) {
         this.d++;
         if (this.d >= 80) {
            snowman.h(1.0F);
            this.a(3.0F);
            this.d = 0;
         }
      } else if (this.a <= 0) {
         this.d++;
         if (this.d >= 80) {
            if (snowman.bn() > 10.0F || snowman == oj.d || snowman.bn() > 1.0F && snowman == oj.c) {
               snowman.a(ow.g, 1.0F);
            }

            this.d = 0;
         }
      } else {
         this.d = 0;
      }
   }

   public void a(dn var1) {
      if (snowman.b("foodLevel", 99)) {
         this.a = snowman.f("foodLevel");
         this.d = snowman.f("foodTickTimer");
         this.b = snowman.h("foodSaturationLevel");
         this.c = snowman.h("foodExhaustionLevel");
      }
   }

   public void b(dn var1) {
      snowman.a("foodLevel", this.a);
      snowman.a("foodTickTimer", this.d);
      snowman.a("foodSaturationLevel", this.b);
      snowman.a("foodExhaustionLevel", this.c);
   }

   public int a() {
      return this.a;
   }

   public int b() {
      return this.e;
   }

   public boolean c() {
      return this.a < 20;
   }

   public void a(float var1) {
      this.c = Math.min(this.c + snowman, 40.0F);
   }

   public float e() {
      return this.b;
   }

   public void a(int var1) {
      this.a = snowman;
   }

   public void b(float var1) {
      this.b = snowman;
   }
}
