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
      return this.g[snowman];
   }

   @Override
   public zx a(int var1, int var2) {
      if (this.g[snowman] != null) {
         if (this.g[snowman].b <= snowman) {
            zx snowman = this.g[snowman];
            this.g[snowman] = null;
            this.p_();
            return snowman;
         } else {
            zx snowman = this.g[snowman].a(snowman);
            if (this.g[snowman].b == 0) {
               this.g[snowman] = null;
            }

            this.p_();
            return snowman;
         }
      } else {
         return null;
      }
   }

   @Override
   public zx b(int var1) {
      if (this.g[snowman] != null) {
         zx snowman = this.g[snowman];
         this.g[snowman] = null;
         return snowman;
      } else {
         return null;
      }
   }

   public int m() {
      int snowman = -1;
      int snowmanx = 1;

      for (int snowmanxx = 0; snowmanxx < this.g.length; snowmanxx++) {
         if (this.g[snowmanxx] != null && f.nextInt(snowmanx++) == 0) {
            snowman = snowmanxx;
         }
      }

      return snowman;
   }

   @Override
   public void a(int var1, zx var2) {
      this.g[snowman] = snowman;
      if (snowman != null && snowman.b > this.q_()) {
         snowman.b = this.q_();
      }

      this.p_();
   }

   public int a(zx var1) {
      for (int snowman = 0; snowman < this.g.length; snowman++) {
         if (this.g[snowman] == null || this.g[snowman].b() == null) {
            this.a(snowman, snowman);
            return snowman;
         }
      }

      return -1;
   }

   @Override
   public String e_() {
      return this.l_() ? this.a : "container.dispenser";
   }

   public void a(String var1) {
      this.a = snowman;
   }

   @Override
   public boolean l_() {
      return this.a != null;
   }

   @Override
   public void a(dn var1) {
      super.a(snowman);
      du snowman = snowman.c("Items", 10);
      this.g = new zx[this.o_()];

      for (int snowmanx = 0; snowmanx < snowman.c(); snowmanx++) {
         dn snowmanxx = snowman.b(snowmanx);
         int snowmanxxx = snowmanxx.d("Slot") & 255;
         if (snowmanxxx >= 0 && snowmanxxx < this.g.length) {
            this.g[snowmanxxx] = zx.a(snowmanxx);
         }
      }

      if (snowman.b("CustomName", 8)) {
         this.a = snowman.j("CustomName");
      }
   }

   @Override
   public void b(dn var1) {
      super.b(snowman);
      du snowman = new du();

      for (int snowmanx = 0; snowmanx < this.g.length; snowmanx++) {
         if (this.g[snowmanx] != null) {
            dn snowmanxx = new dn();
            snowmanxx.a("Slot", (byte)snowmanx);
            this.g[snowmanx].b(snowmanxx);
            snowman.a(snowmanxx);
         }
      }

      snowman.a("Items", snowman);
      if (this.l_()) {
         snowman.a("CustomName", this.a);
      }
   }

   @Override
   public int q_() {
      return 64;
   }

   @Override
   public boolean a(wn var1) {
      return this.b.s(this.c) != this ? false : !(snowman.e(this.c.n() + 0.5, this.c.o() + 0.5, this.c.p() + 0.5) > 64.0);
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
      return new xr(snowman, this);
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
      for (int snowman = 0; snowman < this.g.length; snowman++) {
         this.g[snowman] = null;
      }
   }
}
