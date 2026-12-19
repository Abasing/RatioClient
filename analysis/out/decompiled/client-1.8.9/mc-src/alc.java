import java.util.Random;

public class alc extends alk implements og {
   private static final Random f = new Random();
   private zx[] g = new zx[9];
   protected String a;

   @Override
   public int o_() {
      return 9;
   }

   @Override
   public zx a(int var1) {
      return this.g[☃];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.g[☃] != null) {
         if (this.g[☃].b <= ☃) {
            zx ☃ = this.g[☃];
            this.g[☃] = null;
            this.p_();
            return ☃;
         } else {
            zx ☃ = this.g[☃].a(☃);
            if (this.g[☃].b == 0) {
               this.g[☃] = null;
            }

            this.p_();
            return ☃;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.g[☃] != null) {
         zx ☃ = this.g[☃];
         this.g[☃] = null;
         return ☃;
      } else {
         return null;
      }
   }

   public int m() {
      int ☃ = -1;
      int ☃x = 1;

      for (int ☃xx = 0; ☃xx < this.g.length; ☃xx++) {
         if (this.g[☃xx] != null && f.nextInt(☃x++) == 0) {
            ☃ = ☃xx;
         }
      }

      return ☃;
   }

   @Override
   public void a(int var1, zx var2) {
      this.g[☃] = ☃;
      if (☃ != null && ☃.b > this.q_()) {
         ☃.b = this.q_();
      }

      this.p_();
   }

   public int a(zx var1) {
      for (int ☃ = 0; ☃ < this.g.length; ☃++) {
         if (this.g[☃] == null || this.g[☃].b() == null) {
            this.a(☃, ☃);
            return ☃;
         }
      }

      return -1;
   }

   @Override
   public String e_() {
      return this.l_() ? this.a : "container.dispenser";
   }

   public void a(String var1) {
      this.a = ☃;
   }

   @Override
   public boolean l_() {
      return this.a != null;
   }

   @Override
   public void a(dn var1) {
      super.a(☃);
      du ☃ = ☃.c("Items", 10);
      this.g = new zx[this.o_()];

      for (int ☃x = 0; ☃x < ☃.c(); ☃x++) {
         dn ☃xx = ☃.b(☃x);
         int ☃xxx = ☃xx.d("Slot") & 255;
         if (☃xxx >= 0 && ☃xxx < this.g.length) {
            this.g[☃xxx] = zx.a(☃xx);
         }
      }

      if (☃.b("CustomName", 8)) {
         this.a = ☃.j("CustomName");
      }
   }

   @Override
   public void b(dn var1) {
      super.b(☃);
      du ☃ = new du();

      for (int ☃x = 0; ☃x < this.g.length; ☃x++) {
         if (this.g[☃x] != null) {
            dn ☃xx = new dn();
            ☃xx.a("Slot", (byte)☃x);
            this.g[☃x].b(☃xx);
            ☃.a(☃xx);
         }
      }

      ☃.a("Items", ☃);
      if (this.l_()) {
         ☃.a("CustomName", this.a);
      }
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public boolean a(wn var1) {
      return this.b.s(this.c) != this ? false : !(☃.e(this.c.n() + 0.5, this.c.o() + 0.5, this.c.p() + 0.5) > 64.0);
   }

   @Override
   public void b(wn var1) {
   }

   @Override
   public void c(wn var1) {
   }

   @Override
   public boolean b(int var1, zx var2) {
      return true;
   }

   @Override
   public String k() {
      return "minecraft:dispenser";
   }

   @Override
   public xi a(wm var1, wn var2) {
      return new xr(☃, this);
   }

   @Override
   public int a_(int var1) {
      return 0;
   }

   @Override
   public void b(int var1, int var2) {
   }

   @Override
   public int g() {
      return 0;
   }

   @Override
   public void l() {
      for (int ☃ = 0; ☃ < this.g.length; ☃++) {
         this.g[☃] = null;
      }
   }
}
