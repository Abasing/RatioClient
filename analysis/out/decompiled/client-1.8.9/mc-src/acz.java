public class acz {
   private zx a;
   private zx b;
   private zx c;
   private int d;
   private int e;
   private boolean f;

   public acz(dn var1) {
      this.a(☃);
   }

   public acz(zx var1, zx var2, zx var3) {
      this(☃, ☃, ☃, 0, 7);
   }

   public acz(zx var1, zx var2, zx var3, int var4, int var5) {
      this.a = ☃;
      this.b = ☃;
      this.c = ☃;
      this.d = ☃;
      this.e = ☃;
      this.f = true;
   }

   public acz(zx var1, zx var2) {
      this(☃, null, ☃);
   }

   public acz(zx var1, zw var2) {
      this(☃, new zx(☃));
   }

   public zx a() {
      return this.a;
   }

   public zx b() {
      return this.b;
   }

   public boolean c() {
      return this.b != null;
   }

   public zx d() {
      return this.c;
   }

   public int e() {
      return this.d;
   }

   public int f() {
      return this.e;
   }

   public void g() {
      this.d++;
   }

   public void a(int var1) {
      this.e += ☃;
   }

   public boolean h() {
      return this.d >= this.e;
   }

   public void i() {
      this.d = this.e;
   }

   public boolean j() {
      return this.f;
   }

   public void a(dn var1) {
      dn ☃ = ☃.m("buy");
      this.a = zx.a(☃);
      dn ☃x = ☃.m("sell");
      this.c = zx.a(☃x);
      if (☃.b("buyB", 10)) {
         this.b = zx.a(☃.m("buyB"));
      }

      if (☃.b("uses", 99)) {
         this.d = ☃.f("uses");
      }

      if (☃.b("maxUses", 99)) {
         this.e = ☃.f("maxUses");
      } else {
         this.e = 7;
      }

      if (☃.b("rewardExp", 1)) {
         this.f = ☃.n("rewardExp");
      } else {
         this.f = true;
      }
   }

   public dn k() {
      dn ☃ = new dn();
      ☃.a("buy", this.a.b(new dn()));
      ☃.a("sell", this.c.b(new dn()));
      if (this.b != null) {
         ☃.a("buyB", this.b.b(new dn()));
      }

      ☃.a("uses", this.d);
      ☃.a("maxUses", this.e);
      ☃.a("rewardExp", this.f);
      return ☃;
   }
}
