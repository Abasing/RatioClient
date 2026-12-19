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
      super.b(☃);
      if (this.l_()) {
         ☃.a("CustomName", this.p);
      }
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      if (☃.b("CustomName", 8)) {
         this.p = ☃.j("CustomName");
      }
   }

   @Override
   public void c() {
      this.k = this.j;
      this.m = this.l;
      wn ☃ = this.b.a((double)(this.c.n() + 0.5F), (double)(this.c.o() + 0.5F), (double)(this.c.p() + 0.5F), 3.0);
      if (☃ != null) {
         double ☃x = ☃.s - (this.c.n() + 0.5F);
         double ☃xx = ☃.u - (this.c.p() + 0.5F);
         this.n = (float)ns.b(☃xx, ☃x);
         this.j += 0.1F;
         if (this.j < 0.5F || o.nextInt(40) == 0) {
            float ☃xxx = this.h;

            do {
               this.h = this.h + (o.nextInt(4) - o.nextInt(4));
            } while (☃xxx == this.h);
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

      float ☃x = this.n - this.l;

      while (☃x >= (float) Math.PI) {
         ☃x -= (float) (Math.PI * 2);
      }

      while (☃x < (float) -Math.PI) {
         ☃x += (float) (Math.PI * 2);
      }

      this.l += ☃x * 0.4F;
      this.j = ns.a(this.j, 0.0F, 1.0F);
      this.a++;
      this.g = this.f;
      float ☃xx = (this.h - this.f) * 0.4F;
      float ☃xxx = 0.2F;
      ☃xx = ns.a(☃xx, -☃xxx, ☃xxx);
      this.i = this.i + (☃xx - this.i) * 0.9F;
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
      this.p = ☃;
   }

   @Override
   public eu f_() {
      return (eu)(this.l_() ? new fa(this.e_()) : new fb(this.e_()));
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xs(☃, this.b, this.c);
   }

   @Override
   public String k() {
      return "minecraft:enchanting_table";
   }
}
