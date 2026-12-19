import java.util.Random;

public class ale extends akw implements km, ol {
   public int a;
   public float f;
   public float g;
   public float h;
   public float i;
   public float j;
   public float k;
   public float l;
   public float m;
   public float n;
   private static Random o = new Random();
   private String p;

   @Override
   public void b(dn var1) {
      super.b(snowman);
      if (this.l_()) {
         snowman.a("CustomName", this.p);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      if (snowman.b("CustomName", 8)) {
         this.p = snowman.j("CustomName");
      }
   }

   @Override
   public void c() {
      this.k = this.j;
      this.m = this.l;
      wn snowman = this.b.a((double)(this.c.n() + 0.5F), (double)(this.c.o() + 0.5F), (double)(this.c.p() + 0.5F), 3.0);
      if (snowman != null) {
         double snowmanx = snowman.s - (this.c.n() + 0.5F);
         double snowmanxx = snowman.u - (this.c.p() + 0.5F);
         this.n = (float)ns.b(snowmanxx, snowmanx);
         this.j += 0.1F;
         if (this.j < 0.5F || o.nextInt(40) == 0) {
            float snowmanxxx = this.h;

            do {
               this.h = this.h + (o.nextInt(4) - o.nextInt(4));
            } while (snowmanxxx == this.h);
         }
      } else {
         this.n += 0.02F;
         this.j -= 0.1F;
      }

      while (this.l >= (float) Math.PI) {
         this.l -= (float) (Math.PI * 2);
      }

      while (this.l < (float) -Math.PI) {
         this.l += (float) (Math.PI * 2);
      }

      while (this.n >= (float) Math.PI) {
         this.n -= (float) (Math.PI * 2);
      }

      while (this.n < (float) -Math.PI) {
         this.n += (float) (Math.PI * 2);
      }

      float snowmanx = this.n - this.l;

      while (snowmanx >= (float) Math.PI) {
         snowmanx -= (float) (Math.PI * 2);
      }

      while (snowmanx < (float) -Math.PI) {
         snowmanx += (float) (Math.PI * 2);
      }

      this.l += snowmanx * 0.4F;
      this.j = ns.a(this.j, 0.0F, 1.0F);
      this.a++;
      this.g = this.f;
      float snowmanxx = (this.h - this.f) * 0.4F;
      float snowmanxxx = 0.2F;
      snowmanxx = ns.a(snowmanxx, -snowmanxxx, snowmanxxx);
      this.i = this.i + (snowmanxx - this.i) * 0.9F;
      this.f = this.f + this.i;
   }

   @Override
   public String e_() {
      return this.l_() ? this.p : "container.enchant";
   }

   @Override
   public boolean l_() {
      return this.p != null && this.p.length() > 0;
   }

   public void a(String var1) {
      this.p = snowman;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xs(snowman, this.b, this.c);
   }

   @Override
   public String k() {
      return "minecraft:enchanting_table";
   }
}
